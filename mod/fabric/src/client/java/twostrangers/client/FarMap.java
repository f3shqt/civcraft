package twostrangers.client;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Optional;
import java.util.OptionalDouble;
import java.util.function.Consumer;
import java.util.zip.GZIPInputStream;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.ViewArea;
import net.minecraft.client.renderer.chunk.CompiledSectionMesh;
import net.minecraft.client.renderer.chunk.SectionMesh;
import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.status.ChunkStatus;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.phys.AABB;
import org.joml.Matrix4f;
import org.joml.Vector4f;

/**
 * Semi-loaded 1x1 block LoD for visited chunks (mini-Voxy), plus coarse fallback for discovered-but-unvisited tiles.
 * Loaded real Minecraft chunks are NEVER drawn here (zero bleed-through or z-fighting).
 * Automatically yields terrain drawing when Voxy is installed.
 */
public final class FarMap {
	private FarMap() {}
	static final int T = 96, R = 24, RT = 4; // 96x96 tiles, 24x24 regions of 4x4 chunks (64x64 blocks)
	private static final boolean VOXY = FabricLoader.getInstance().isModLoaded("voxy");

	private static final class ChunkSnap {
		final short[] y = new short[256];
		final int[] col = new int[256];
		int minY = 62, maxY = 62;
	}

	private static final short[] tileY = new short[T * T];
	private static final int[] tileC = new int[T * T];
	private static boolean known;
	private static final ChunkSnap[] snaps = new ChunkSnap[T * T];
	private static final byte[] snapLive = new byte[T * T];    // 1 once captured directly from a real loaded ClientLevel chunk
	private static final byte[] under = new byte[T * T];       // 1 while solidly inside Minecraft's rendered core (zero bleed-through)
	private static final byte[] steady = new byte[T * T];      // 2-tick hysteresis counter to prevent rim flicker while zooming
	private static final int[] seenTick = new int[T * T];      // last tick this chunk appeared in LevelRenderer.visibleSections()
	private static final Region[] regions = new Region[R * R];
	private static int sweepPos, refreshPos, tickSeq;
	static {
		Arrays.fill(tileY, (short) 62);
		for (int i = 0; i < regions.length; i++) regions[i] = new Region(i % R, i / R);
	}

	private static RenderPipeline.Builder base(String name, boolean blend, DepthStencilState depth) {
		RenderPipeline.Builder b = RenderPipeline.builder(RenderPipelines.GLOBALS_SNIPPET).withBindGroupLayout(BindGroupLayouts.PROJECTION).withBindGroupLayout(BindGroupLayouts.DYNAMIC_TRANSFORMS)
			.withLocation(Identifier.fromNamespaceAndPath("twostrangers", "pipeline/" + name)).withVertexShader("core/position_color").withFragmentShader("core/position_color")
			.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR).withPrimitiveTopology(PrimitiveTopology.QUADS).withCull(false)
			.withColorTargetState(blend ? new ColorTargetState(BlendFunction.TRANSLUCENT) : ColorTargetState.DEFAULT);
		return depth == null ? b : b.withDepthStencilState(depth);
	}
	static final RenderPipeline LAND = RenderPipelines.register(base("far_land", false, DepthStencilState.DEFAULT).build());
	static final RenderPipeline CLOUDS = RenderPipelines.register(base("clouds", true, new DepthStencilState(CompareOp.LESS_THAN_OR_EQUAL, false)).build());
	static final RenderPipeline DRAPE = RenderPipelines.register(base("drape", true, new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false)).build());
	static final RenderPipeline OVER = RenderPipelines.register(base("over", true, new DepthStencilState(CompareOp.ALWAYS_PASS, false)).build());
	static void init() { /* loads the class, and with it the pipelines, before shaders compile */ }

	static void forget() {
		known = false; sweepPos = 0; refreshPos = 0; tickSeq = 0;
		Arrays.fill(tileY, (short) 62); Arrays.fill(tileC, 0);
		Arrays.fill(snaps, null); Arrays.fill(snapLive, (byte) 0); Arrays.fill(under, (byte) 0); Arrays.fill(steady, (byte) 0); Arrays.fill(seenTick, 0);
		for (Region r : regions) { if (r.buf != null) { r.buf.close(); r.buf = null; } r.quads = 0; r.dirty = true; r.soon = true; r.built = 0; }
		if (sea != null) { sea.close(); sea = null; }
		if (scratch != null) { scratch.close(); scratch = null; }
		Drape.dirty = true;
	}

	/** GZIP-compressed batch of 1x1 surface snapshots streamed from the server so the whole discovered map loads at once like a Civ game. */
	static void readSnaps(byte[] gz) {
		if (gz == null || gz.length == 0 || VOXY) return;
		try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(gz))) {
			byte[] raw = in.readAllBytes();
			final int REC = 2 + 256 + 768;
			for (int off = 0; off + REC <= raw.length; off += REC) {
				int ti = ((raw[off] & 255) << 8) | (raw[off + 1] & 255);
				if (ti < 0 || ti >= T * T) continue;
				if (under[ti] != 0 && snapLive[ti] != 0) continue; // currently loaded locally; live capture stays authoritative
				ChunkSnap s = snaps[ti];
				boolean fresh = s == null;
				if (fresh) s = snaps[ti] = new ChunkSnap();
				boolean changed = fresh;
				int minY = 999, maxY = -999;
				int yBase = off + 2, rgbBase = off + 258;
				for (int c = 0; c < 256; c++) {
					short sy = (short) ((raw[yBase + c] & 255) + 32);
					int o = rgbBase + c * 3;
					int col = 0xff000000 | (raw[o] & 255) << 16 | (raw[o + 1] & 255) << 8 | (raw[o + 2] & 255);
					if (s.y[c] != sy || s.col[c] != col) { s.y[c] = sy; s.col[c] = col; changed = true; }
					if (sy < minY) minY = sy;
					if (sy > maxY) maxY = sy;
				}
				s.minY = minY; s.maxY = maxY;
				if (changed) {
					snapLive[ti] = 0;
					touch(ti % T, ti / T, under[ti] == 0);
				}
			}
		} catch (IOException | RuntimeException ignored) { }
	}

	/** Called when fog-of-war coverage changes so newly uncovered unvisited regions rebuild cleanly. */
	static void markAllDirty() { for (Region r : regions) r.dirty = true; }

	/** Bytes from the server: for every tile a big-endian short height and three bytes of colour. */
	static void read(byte[] b) {
		if (b.length < T * T * 5) return;
		ByteBuffer q = ByteBuffer.wrap(b);
		boolean[] hit = new boolean[R * R];
		boolean any = false;
		for (int i = 0; i < T * T; i++) {
			short y = q.getShort();
			int c = 0xff000000 | (q.get() & 255) << 16 | (q.get() & 255) << 8 | q.get() & 255;
			if (known && tileY[i] == y && tileC[i] == c) continue;
			tileY[i] = y; tileC[i] = c; any = true;
			int tx = i % T, tz = i / T;
			hit[tx / RT + tz / RT * R] = true;
		}
		known = true;
		if (!any) return;
		int deep = 0xff2d508a;
		if (deep != seaC) { seaC = deep; if (sea != null) { sea.close(); sea = null; } }
		for (int i = 0; i < hit.length; i++) if (hit[i]) regions[i].dirty = true;
		Clouds.markDirty();
		Drape.dirty = true;
	}

	static double tileHeightAt(int tx, int tz) { return tileHeight(tx, tz); }
	private static double tileHeight(int x, int z) { return Math.max(62, tileY[Math.max(0, Math.min(T - 1, x)) + Math.max(0, Math.min(T - 1, z)) * T]); }

	/** Bilinear fallback height for unvisited block (bx, bz). */
	private static int guessY(int bx, int bz) {
		int tx = Math.max(0, Math.min(T - 1, bx >> 4)), tz = Math.max(0, Math.min(T - 1, bz >> 4));
		if (tileY[tx + tz * T] <= 62) return 62;
		double gx = (bx + 0.5) / 16.0 - 0.5, gz = (bz + 0.5) / 16.0 - 0.5;
		int x0 = (int) Math.floor(gx), z0 = (int) Math.floor(gz);
		double a = gx - x0, b = gz - z0;
		double y = (tileHeight(x0, z0) * (1 - a) + tileHeight(x0 + 1, z0) * a) * (1 - b) + (tileHeight(x0, z0 + 1) * (1 - a) + tileHeight(x0 + 1, z0 + 1) * a) * b;
		return Math.max(63, (int) Math.round(y));
	}

	/** Exact block height if visited, else smooth fallback. */
	private static int blockY(int bx, int bz) {
		if (bx < 0 || bz < 0 || bx >= T * 16 || bz >= T * 16) return 62;
		ChunkSnap s = snaps[(bx >> 4) + (bz >> 4) * T];
		return s != null ? s.y[(bx & 15) + ((bz & 15) << 4)] : guessY(bx, bz);
	}

	/** Smooth height of the ground, for the camera and overlays. Works everywhere, loaded or not. */
	static double height(double x, double z) {
		int bx = (int) Math.floor(x), bz = (int) Math.floor(z);
		if (bx >= 0 && bz >= 0 && bx < T * 16 && bz < T * 16) {
			ChunkSnap s = snaps[(bx >> 4) + (bz >> 4) * T];
			if (s != null) return s.y[(bx & 15) + ((bz & 15) << 4)] + 1;
		}
		double gx = x / 16.0 - 0.5, gz = z / 16.0 - 0.5;
		int x0 = (int) Math.floor(gx), z0 = (int) Math.floor(gz);
		double a = gx - x0, b = gz - z0;
		return (tileHeight(x0, z0) * (1 - a) + tileHeight(x0 + 1, z0) * a) * (1 - b) + (tileHeight(x0, z0 + 1) * (1 - a) + tileHeight(x0 + 1, z0 + 1) * a) * b + 1;
	}

	/** Every tick: sync exact rendered-chunk mask from LevelRenderer's visibleSections + circular render distance (zero bleed-through AND zero blue rim!), and capture 1x1 snapshots of loaded chunks. */
	static void tick(ClientLevel level) {
		if (level == null || !known) return;
		Minecraft mc = Minecraft.getInstance();
		var src = level.getChunkSource();
		var lr = mc.levelRenderer;
		ViewArea va = lr.viewArea();
		int seq = ++tickSeq;
		// Stamp every chunk that LevelRenderer actually drew in its visible sections list
		var vis = lr.visibleSections();
		for (int k = 0, n = vis.size(); k < n; k++) {
			SectionRenderDispatcher.RenderSection rs = vis.get(k);
			SectionMesh m = rs.getSectionMesh();
			if (m == null || m == CompiledSectionMesh.UNCOMPILED || !m.hasRenderableLayers()) continue;
			BlockPos o = rs.getRenderOrigin();
			int tx = o.getX() >> 4, tz = o.getZ() >> 4;
			if (tx >= 0 && tz >= 0 && tx < T && tz < T) seenTick[tx + tz * T] = seq;
		}
		int cx = Math.max(0, Math.min(T - 1, (int) View.fx >> 4)), cz = Math.max(0, Math.min(T - 1, (int) View.fz >> 4));
		int bx = Math.max(0, Math.min(T - 1, (int) CivClient.body.x >> 4)), bz = Math.max(0, Math.min(T - 1, (int) CivClient.body.z >> 4));
		// Hide FarMap only strictly inside the rock-solid inner core (rd - 1) so the outer 1-chunk rim never flickers when zooming!
		int innerR = Math.max(1, mc.options.getEffectiveRenderDistance() - 1);
		int rd2 = innerR * innerR;
		scanBox(src, va, bx, bz, rd2, seq, cx, cz, 20);
		if (Math.abs(bx - cx) > 2 || Math.abs(bz - cz) > 2) scanBox(src, va, bx, bz, rd2, seq, bx, bz, 20);
		// Sweep the rest of the 96x96 grid over 4 ticks so unloaded chunks anywhere revert immediately
		for (int n = 0; n < T * T / 4; n++) {
			int i = sweepPos; sweepPos = (sweepPos + 1) % (T * T);
			syncLoaded(src, va, bx, bz, rd2, seq, i % T, i / T, i);
		}
		if (VOXY) return;
		// Capture newly loaded chunks closest to the camera for exact client-side biome tints
		long stopNew = System.nanoTime() + 2_000_000L;
		int captured = 0;
		for (int ring = 0; ring <= 16 && captured < 12 && System.nanoTime() < stopNew; ring++) {
			for (int dz = -ring; dz <= ring && captured < 12 && System.nanoTime() < stopNew; dz++) {
				for (int dx = -ring; dx <= ring && captured < 12 && System.nanoTime() < stopNew; dx++) {
					if (Math.max(Math.abs(dx), Math.abs(dz)) != ring) continue;
					int tx = cx + dx, tz = cz + dz;
					if (tx < 0 || tz < 0 || tx >= T || tz >= T) continue;
					int i = tx + tz * T;
					if (snapLive[i] != 0) continue;
					LevelChunk ch = src.getChunk(tx, tz, ChunkStatus.FULL, false);
					if (ch == null) continue;
					if (capture(level, ch, tx, tz, i)) touch(tx, tz, under[i] == 0);
					snapLive[i] = 1;
					captured++;
				}
			}
		}
		// Gently refresh already-captured loaded chunks so newly built houses update their 1x1 LoD
		long stopRef = System.nanoTime() + 350_000L;
		for (int n = 0; n < 256 && System.nanoTime() < stopRef; n++) {
			int i = refreshPos; refreshPos = (refreshPos + 1) % (T * T);
			if (snapLive[i] == 0) continue;
			LevelChunk ch = src.getChunk(i % T, i / T, ChunkStatus.FULL, false);
			if (ch != null && capture(level, ch, i % T, i / T, i)) touch(i % T, i / T, false);
		}
	}

	private static void scanBox(net.minecraft.client.multiplayer.ClientChunkCache src, ViewArea va, int bx, int bz, int rd2, int seq, int cx, int cz, int r) {
		int x0 = Math.max(0, cx - r), x1 = Math.min(T - 1, cx + r), z0 = Math.max(0, cz - r), z1 = Math.min(T - 1, cz + r);
		for (int tz = z0; tz <= z1; tz++) for (int tx = x0; tx <= x1; tx++) syncLoaded(src, va, bx, bz, rd2, seq, tx, tz, tx + tz * T);
	}

	private static boolean sectionReady(ViewArea va, int x0, int y, int z0) {
		SectionRenderDispatcher.RenderSection rs = va.getRenderSectionAt(POS.set(x0, y, z0));
		if (rs == null) return false;
		BlockPos o = rs.getRenderOrigin();
		if (o.getX() != x0 || o.getZ() != z0) return false;
		SectionMesh m = rs.getSectionMesh();
		return m != null && m != CompiledSectionMesh.UNCOMPILED && m.hasRenderableLayers();
	}

	private static void syncLoaded(net.minecraft.client.multiplayer.ClientChunkCache src, ViewArea va, int bx, int bz, int rd2, int seq, int tx, int tz, int i) {
		int dx = tx - bx, dz = tz - bz;
		boolean ready = dx * dx + dz * dz <= rd2 && va != null && src.getChunk(tx, tz, ChunkStatus.FULL, false) != null;
		if (ready) {
			int x0 = tx << 4, z0 = tz << 4;
			ChunkSnap s = snaps[i];
			int sy = Math.max(48, Math.min(240, s != null ? s.minY : tileY[i]));
			ready = sectionReady(va, x0, sy, z0) || (sy >= 64 && sectionReady(va, x0, sy - 16, z0)) || (s != null && s.maxY > sy + 15 && sectionReady(va, x0, Math.min(240, s.maxY), z0));
		}
		if (under[i] == 0) {
			if (ready && seenTick[i] == seq) {
				if (steady[i] < 2) steady[i]++;
				if (steady[i] >= 2) { under[i] = 1; steady[i] = 0; touch(tx, tz, true); }
			} else {
				steady[i] = 0;
			}
		} else {
			if (!ready) {
				under[i] = 0; steady[i] = 0; touch(tx, tz, true);
			}
		}
	}

	private static void touch(int tx, int tz, boolean now) {
		int rx = tx / RT, rz = tz / RT;
		markRegion(rx, rz, now);
		if (tx % RT == 0 && rx > 0) markRegion(rx - 1, rz, now);
		if (tx % RT == RT - 1 && rx < R - 1) markRegion(rx + 1, rz, now);
		if (tz % RT == 0 && rz > 0) markRegion(rx, rz - 1, now);
		if (tz % RT == RT - 1 && rz < R - 1) markRegion(rx, rz + 1, now);
	}
	private static void markRegion(int rx, int rz, boolean now) {
		Region r = regions[rx + rz * R];
		r.dirty = true;
		r.soon |= now;
	}

	private static final BlockPos.MutableBlockPos POS = new BlockPos.MutableBlockPos();
	private static boolean capture(ClientLevel level, LevelChunk ch, int tx, int tz, int i) {
		ChunkSnap s = snaps[i];
		boolean freshSnap = s == null;
		if (freshSnap) s = snaps[i] = new ChunkSnap();
		boolean changed = freshSnap;
		int minY = 999, maxY = -999;
		int x0 = tx << 4, z0 = tz << 4;
		for (int lz = 0; lz < 16; lz++) {
			for (int lx = 0; lx < 16; lx++) {
				int y = ch.getHeight(Heightmap.Types.WORLD_SURFACE, lx, lz);
				int col = 0;
				for (int d = 0; d < 8; d++) {
					BlockState st = ch.getBlockState(POS.set(x0 + lx, y, z0 + lz));
					MapColor m = st.getMapColor(level, POS);
					if (m != MapColor.NONE) { col = colour(level, st, m); break; }
					y--;
				}
				if (col == 0) { y = 62; col = seaC; }
				int k = lx + (lz << 4);
				short sy = (short) y;
				if (s.y[k] != sy || s.col[k] != col) { s.y[k] = sy; s.col[k] = col; changed = true; }
				if (y < minY) minY = y;
				if (y > maxY) maxY = y;
			}
		}
		s.minY = minY; s.maxY = maxY;
		return changed;
	}

	/** Daylight-matched block colours using real Minecraft biome tints for grass, foliage, and water. */
	private static int colour(ClientLevel level, BlockState st, MapColor m) {
		if (m == MapColor.GRASS) return Bits.lit(0xff000000 | level.getBlockTint(POS, BiomeColors.GRASS_COLOR_RESOLVER), .72);
		if (m == MapColor.PLANT && !(st.getBlock() instanceof LeavesBlock)) return Bits.lit(0xff000000 | level.getBlockTint(POS, BiomeColors.GRASS_COLOR_RESOLVER), .68);
		if (m == MapColor.PLANT) return Bits.lit(0xff000000 | level.getBlockTint(POS, BiomeColors.FOLIAGE_COLOR_RESOLVER), .62);
		if (m == MapColor.WATER) return Bits.mix(0xff000000 | level.getBlockTint(POS, BiomeColors.WATER_COLOR_RESOLVER), 0xff1e3c72, .48);
		return m.calculateARGBColor(MapColor.Brightness.NORMAL);
	}

	/** 4x4 chunks (64x64 blocks) in one static vertex buffer. */
	private static final class Region {
		final int rx, rz;
		boolean dirty = true, soon = true;
		long built;
		GpuBuffer buf;
		int quads, lo = 40, hi = 70;
		Region(int rx, int rz) { this.rx = rx; this.rz = rz; }

		void build(ByteBufferBuilder bytes) {
			dirty = soon = false; built = System.nanoTime();
			if (buf != null) { buf.close(); buf = null; }
			quads = 0; lo = 999; hi = -999;
			BufferBuilder b = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
			int tx0 = rx * RT, tz0 = rz * RT;
			for (int dtz = 0; dtz < RT; dtz++) {
				int tz = tz0 + dtz;
				for (int dtx = 0; dtx < RT; dtx++) {
					int tx = tx0 + dtx, ti = tx + tz * T;
					if (under[ti] != 0) continue; // REAL MINECRAFT CHUNK IS LOADED: draw NOTHING here!
					ChunkSnap snap = snaps[ti];
					if (snap != null) buildSnapChunk(b, tx, tz, snap);
					else if (!Clouds.hidden(ti)) buildGuessChunk(b, tx, tz, ti);
				}
			}
			if (quads > 0) {
				try (MeshData m = b.buildOrThrow()) {
					buf = RenderSystem.getDevice().createBuffer(() -> "Far map", GpuBuffer.USAGE_VERTEX, m.vertexBuffer());
				}
			} else {
				try (MeshData m = b.build()) { /* empty region: all loaded or cloud-covered */ }
			}
		}

		private void buildSnapChunk(BufferBuilder b, int tx, int tz, ChunkSnap snap) {
			int bx0 = tx << 4, bz0 = tz << 4;
			if (snap.minY < lo) lo = snap.minY;
			if (snap.maxY > hi) hi = snap.maxY;
			for (int lz = 0; lz < 16; lz++) {
				int bz = bz0 + lz, row = lz << 4;
				int runStart = 0, runY = Integer.MIN_VALUE, runC = 0;
				for (int lx = 0; lx <= 16; lx++) {
					int y = 0, c = 0;
					boolean valid = lx < 16;
					if (valid) {
						int k = row + lx;
						y = snap.y[k];
						int bx = bx0 + lx;
						int nY = lz > 0 ? snap.y[k - 16] : blockY(bx, bz - 1);
						int wY = lx > 0 ? snap.y[k - 1] : blockY(bx - 1, bz);
						double shade = y > nY ? 1.04 : y < nY ? 0.90 : 0.98;
						if (wY > y) shade *= 0.95;
						c = Bits.lit(snap.col[k], shade);
						// Side skirts where this 1x1 block stands higher than a neighbour
						float X = bx, Z = bz, Y = y + 1 - (y <= 62 ? 0.12f : 0);
						int eY = lx < 15 ? snap.y[k + 1] : blockY(bx + 1, bz);
						int sY = lz < 15 ? snap.y[k + 16] : blockY(bx, bz + 1);
						if (eY < y) { float bot = Math.max(eY, y - 16); quad(b, X + 1, Y, Z, X + 1, Y, Z + 1, X + 1, bot, Z + 1, X + 1, bot, Z, Bits.lit(snap.col[k], .76)); quads++; }
						if (wY < y) { float bot = Math.max(wY, y - 16); quad(b, X, Y, Z, X, Y, Z + 1, X, bot, Z + 1, X, bot, Z, Bits.lit(snap.col[k], .76)); quads++; }
						if (sY < y) { float bot = Math.max(sY, y - 16); quad(b, X, Y, Z + 1, X + 1, Y, Z + 1, X + 1, bot, Z + 1, X, bot, Z + 1, Bits.lit(snap.col[k], .86)); quads++; }
						if (nY < y) { float bot = Math.max(nY, y - 16); quad(b, X, Y, Z, X + 1, Y, Z, X + 1, bot, Z, X, bot, Z, Bits.lit(snap.col[k], .86)); quads++; }
					}
					if (!valid || y != runY || c != runC) {
						if (runY != Integer.MIN_VALUE) {
							float X0 = bx0 + runStart, X1 = bx0 + lx, Z = bz, Y = runY + 1 - (runY <= 62 ? 0.12f : 0);
							quad(b, X0, Y, Z, X0, Y, Z + 1, X1, Y, Z + 1, X1, Y, Z, runC);
							quads++;
						}
						runStart = lx; runY = valid ? y : Integer.MIN_VALUE; runC = c;
					}
				}
			}
		}

		private int blendGuessCol(int tx, int tz, int bx, int bz, boolean wet) {
			if (wet) return seaC;
			int ti = tx + tz * T, base = tileC[ti];
			// Softly blend coarse unvisited land colour with neighbouring land tiles to remove 16x16 grid borders
			double fx = (bx + 2) / 16.0 - 0.5, fz = (bz + 2) / 16.0 - 0.5;
			int x0 = Math.max(0, Math.min(T - 1, (int) Math.floor(fx))), z0 = Math.max(0, Math.min(T - 1, (int) Math.floor(fz)));
			int x1 = Math.min(T - 1, x0 + 1), z1 = Math.min(T - 1, z0 + 1);
			double ax = Math.max(0, Math.min(1, fx - x0)), az = Math.max(0, Math.min(1, fz - z0));
			double r = 0, g = 0, bl = 0, w = 0;
			int[] xs = { x0, x1, x0, x1 }, zs = { z0, z0, z1, z1 };
			double[] ws = { (1 - ax) * (1 - az), ax * (1 - az), (1 - ax) * az, ax * az };
			for (int k = 0; k < 4; k++) {
				int j = xs[k] + zs[k] * T;
				if (tileY[j] <= 62) continue;
				int c = tileC[j];
				r += (c >> 16 & 255) * ws[k]; g += (c >> 8 & 255) * ws[k]; bl += (c & 255) * ws[k]; w += ws[k];
			}
			if (w < 0.01) return base;
			return 0xff000000 | (int) Math.round(r / w) << 16 | (int) Math.round(g / w) << 8 | (int) Math.round(bl / w);
		}

		private void buildGuessChunk(BufferBuilder b, int tx, int tz, int ti) {
			boolean wet = tileY[ti] <= 62;
			for (int cz = 0; cz < 4; cz++) {
				for (int cx = 0; cx < 4; cx++) {
					int bx = tx * 16 + cx * 4, bz = tz * 16 + cz * 4;
					int y = wet ? 62 : guessY(bx + 2, bz + 2);
					if (y < lo) lo = y;
					if (y > hi) hi = y;
					int n = guessY(bx + 2, bz - 2);
					int h = ((bx * 0x9E3779B1 ^ bz * 0x85EBCA6B) >>> 28);
					int baseCol = blendGuessCol(tx, tz, bx, bz, wet);
					int c = Bits.lit(baseCol, (wet ? 1.0 : 0.94 + h * 0.008) * (y > n ? 1.05 : y < n ? 0.90 : 0.98));
					float X = bx, Z = bz, Y = y + 1 - (wet ? 0.12f : 0);
					quad(b, X, Y, Z, X, Y, Z + 4, X + 4, Y, Z + 4, X + 4, Y, Z, c); quads++;
					int e = guessY(bx + 6, bz + 2), w = guessY(bx - 2, bz + 2), s = guessY(bx + 2, bz + 6);
					if (e < y) { quad(b, X + 4, Y, Z, X + 4, Y, Z + 4, X + 4, e, Z + 4, X + 4, e, Z, Bits.lit(c, .76)); quads++; }
					if (w < y) { quad(b, X, Y, Z, X, Y, Z + 4, X, w, Z + 4, X, w, Z, Bits.lit(c, .76)); quads++; }
					if (s < y) { quad(b, X, Y, Z + 4, X + 4, Y, Z + 4, X + 4, s, Z + 4, X, s, Z + 4, Bits.lit(c, .86)); quads++; }
					if (n < y) { quad(b, X, Y, Z, X + 4, Y, Z, X + 4, n, Z, X, n, Z, Bits.lit(c, .86)); quads++; }
				}
			}
		}
	}

	static void quad(BufferBuilder b, float x0, float y0, float z0, float x1, float y1, float z1, float x2, float y2, float z2, float x3, float y3, float z3, int c) {
		b.addVertex(x0, y0, z0).setColor(c); b.addVertex(x1, y1, z1).setColor(c); b.addVertex(x2, y2, z2).setColor(c); b.addVertex(x3, y3, z3).setColor(c);
	}

	private static ByteBufferBuilder scratch;
	private static GpuBuffer sea;
	private static int seaC = 0xff2d508a;

	/** Runs before the real terrain is drawn, depressed cleanly below real terrain depth so rim overlap never z-fights at any zoom. */
	static void draw(float light) {
		if (!known || VOXY) return;
		if (scratch == null) scratch = new ByteBufferBuilder(1 << 20);
		long t0 = System.nanoTime();
		int max = 12;
		// Priority pass: rebuild visible regions whose loaded/unloaded state just flipped (zero bleed-through!)
		for (int n = 0; n < regions.length && max > 0; n++) {
			Region r = regions[n];
			if (r.dirty && r.soon && visible(r)) { r.build(scratch); if (System.nanoTime() - t0 > 2_200_000L) max = 0; else max--; }
		}
		// Background pass: refresh dirty visible regions
		for (int n = 0; n < regions.length && max > 0; n++) {
			Region r = regions[n];
			if (r.dirty && (r.buf == null || t0 - r.built > 1_200_000_000L) && visible(r)) { r.build(scratch); if (System.nanoTime() - t0 > 2_200_000L) max = 0; else max--; }
		}
		if (sea == null) {
			BufferBuilder b = new BufferBuilder(scratch, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
			float a = -9000, z = 1536 + 9000, y = 62.86f; int c = seaC;
			quad(b, a, y, a, a, y, 0, z, y, 0, z, y, a, c); quad(b, a, y, 1536, a, y, z, z, y, z, z, y, 1536, c);
			quad(b, a, y, 0, a, y, 1536, 0, y, 1536, 0, y, 0, c); quad(b, 1536, y, 0, 1536, y, 1536, z, y, 1536, z, y, 0, c);
			try (MeshData m = b.buildOrThrow()) { sea = RenderSystem.getDevice().createBuffer(() -> "Far sea", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
		}
		int maxQuads = 20000;
		for (Region r : regions) if (r.buf != null && r.quads > maxQuads) maxQuads = r.quads;
		// Scale tiny vertical sink with camera distance so real terrain ALWAYS beats FarMap in the 24-bit depth buffer at any zoom (zero rim z-fighting)
		float sink = Math.max(0.08f, Math.min(1.25f, (float) (View.dist * 0.0014)));
		pass("Far map", LAND, new Vector4f(light, light, light, 1), maxQuads, 0f, -sink, 0f, p -> {
			bind(p, sea, 4);
			for (Region r : regions) if (r.buf != null && visible(r)) bind(p, r.buf, r.quads);
		});
	}

	private static boolean visible(Region r) {
		Frustum f = Minecraft.getInstance().gameRenderer.mainCamera().getCullFrustum();
		int x0 = r.rx * RT * 16, z0 = r.rz * RT * 16;
		return f.isVisible(new AABB(x0, Math.min(r.lo, 40), z0, x0 + RT * 16, Math.max(r.hi, 70) + 2, z0 + RT * 16));
	}

	static void bind(RenderPass p, GpuBuffer buf, int quads) {
		if (buf == null || quads == 0) return;
		RenderSystem.AutoStorageIndexBuffer q = RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS);
		p.setIndexBuffer(q.getBuffer(), q.type());
		p.setVertexBuffer(0, buf.slice());
		p.drawIndexed(quads * 6, 1, 0, 0, 0);
	}

	/** World coordinates in, one draw list out: coloured quads over whatever is already in the picture. */
	static void pass(String name, RenderPipeline pipe, Vector4f tint, Consumer<RenderPass> work) { pass(name, pipe, tint, 20000, work); }
	static void pass(String name, RenderPipeline pipe, Vector4f tint, int needQuads, Consumer<RenderPass> work) { pass(name, pipe, tint, needQuads, 0, 0, 0, work); }
	static void pass(String name, RenderPipeline pipe, Vector4f tint, int needQuads, float ox, float oy, float oz, Consumer<RenderPass> work) {
		RenderSystem.getSequentialBuffer(PrimitiveTopology.QUADS).requestIndexCount(6 * Math.max(20000, needQuads));
		Matrix4f m = RenderSystem.getModelViewMatrixCopy().translate((float) -View.x + ox, (float) -View.y + oy, (float) -View.z + oz);
		GpuBufferSlice u = RenderSystem.getDynamicUniforms().writeTransform(m, tint);
		RenderTarget to = Minecraft.getInstance().gameRenderer.mainRenderTarget();
		try (RenderPass p = RenderSystem.getDevice().createCommandEncoder().createRenderPass(() -> name, to.getColorTextureView(), Optional.empty(), to.getDepthTextureView(), OptionalDouble.empty())) {
			p.setPipeline(RenderSystem.getCompiledPipeline(pipe));
			RenderSystem.bindDefaultUniforms(p);
			p.setUniform("DynamicTransforms", u);
			work.accept(p);
		}
	}
}
