package twostrangers.client;

import com.google.gson.JsonArray;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import java.util.Arrays;
import java.util.Collection;
import org.joml.Vector4f;

/**
 * Fog-of-war clouds over unexplored parts of the island.
 * Clouds part organically around settled towns, buildings, and roads as civilisation expands or new villages appear.
 * Rendered as sculpted, multi-tier Minecraft-style 3D cumulus cloud banks with sunlit domes and cool sky-shaded sides.
 */
final class Clouds {
	private Clouds() {}
	private static final int T = 96, N = T * T;
	static boolean on = true;

	private static final byte[] lit = new byte[N];
	private static final float[] fog = new float[N];
	private static final float[] targetFog = new float[N];
	private static final int[] dist = new int[N];
	private static final int[] queue = new int[N];
	private static boolean ready, dirty = true, animating;
	private static int lastHash;
	private static long lastStepNs, lastBuildNs;

	private static ByteBufferBuilder scratch;
	private static GpuBuffer solidBuf, fringeBuf, crownBuf;
	private static int solidQuads, fringeQuads, crownQuads;

	static void forget() {
		ready = false; dirty = true; animating = false; lastHash = 0; lastStepNs = 0; lastBuildNs = 0; on = true;
		Arrays.fill(lit, (byte) 0); Arrays.fill(fog, 0f); Arrays.fill(targetFog, 0f);
		if (solidBuf != null) { solidBuf.close(); solidBuf = null; }
		if (fringeBuf != null) { fringeBuf.close(); fringeBuf = null; }
		if (crownBuf != null) { crownBuf.close(); crownBuf = null; }
		if (scratch != null) { scratch.close(); scratch = null; }
		solidQuads = fringeQuads = crownQuads = 0;
	}

	static void markDirty() { dirty = true; }
	/** True when tile i is deeply veiled by the opaque cloud deck (never hides tiles whose clouds are parting). */
	static boolean hidden(int i) { return on && ready && Drape.lens <= 1 && fog[i] > 0.86f && targetFog[i] > 0.86f; }

	/** Recompute the fog-of-war distance field whenever town territory, roads, or villages change. */
	static void update(JsonArray visRle, int[] own, Collection<Drape.Town> towns) {
		Arrays.fill(lit, (byte) 0);
		if (visRle != null && !visRle.isEmpty()) {
			int i = 0;
			for (int k = 0; k + 1 < visRle.size(); k += 2) {
				int v = visRle.get(k).getAsInt();
				for (int n = visRle.get(k + 1).getAsInt(); n > 0 && i < N; n--) lit[i++] = (byte) (v != 0 ? 1 : 0);
			}
		} else {
			for (int i = 0; i < N; i++) if (own[i] != 0) lit[i] = 1;
		}
		for (Drape.Town t : towns) {
			int tx = Math.max(0, Math.min(T - 1, (int) t.x() >> 4));
			int tz = Math.max(0, Math.min(T - 1, (int) t.z() >> 4));
			for (int dz = -1; dz <= 1; dz++) for (int dx = -1; dx <= 1; dx++) {
				int x = tx + dx, z = tz + dz;
				if (x >= 0 && z >= 0 && x < T && z < T) lit[x + z * T] = 1;
			}
		}
		int h = Arrays.hashCode(lit);
		if (ready && h == lastHash) return;
		boolean first = !ready;
		lastHash = h;
		ready = true;

		// Multi-source 8-way distance transform (10 = orthogonal, 14 = diagonal) so clearings are naturally rounded, not diamond-shaped
		Arrays.fill(dist, 999);
		int head = 0, tail = 0;
		for (int i = 0; i < N; i++) if (lit[i] != 0) { dist[i] = 0; queue[tail++] = i; }
		final int[] dx8 = { 1, -1, 0, 0, 1, 1, -1, -1 }, dz8 = { 0, 0, 1, -1, 1, -1, 1, -1 }, dc8 = { 10, 10, 10, 10, 14, 14, 14, 14 };
		while (head < tail) {
			int i = queue[head++], d = dist[i];
			if (d >= 90) continue;
			int x = i % T, z = i / T;
			for (int k = 0; k < 8; k++) {
				int nx = x + dx8[k], nz = z + dz8[k];
				if (nx < 0 || nz < 0 || nx >= T || nz >= T) continue;
				int j = nx + nz * T, nd = d + dc8[k];
				if (nd < dist[j]) { dist[j] = nd; queue[tail++] = j; }
			}
		}
		// Organic undulating cloud frontier: crystal clear around settled land/roads (0..2 tiles), billowing transition over tiles 2..5
		for (int i = 0; i < N; i++) {
			int x = i % T, z = i / T;
			float d = dist[i] * 0.1f;
			float wob = (noise(x * 0.24f, z * 0.24f) - 0.5f) * 1.9f + (noise(x * 0.53f + 17f, z * 0.53f + 31f) - 0.5f) * 0.75f;
			float t = (d + wob - 2.2f) / 2.9f;
			float v = t <= 0 ? 0f : t >= 1 ? 1f : t * t * (3f - 2f * t);
			targetFog[i] = v;
			if (first) fog[i] = v;
		}
		if (first) dirty = true;
		else { animating = true; lastStepNs = System.nanoTime(); }
		FarMap.markAllDirty();
	}

	private static float fogAt(float wx, float wz) {
		float gx = wx / 16f - 0.5f, gz = wz / 16f - 0.5f;
		int x0 = Math.max(0, Math.min(T - 1, (int) Math.floor(gx)));
		int z0 = Math.max(0, Math.min(T - 1, (int) Math.floor(gz)));
		int x1 = Math.min(T - 1, x0 + 1), z1 = Math.min(T - 1, z0 + 1);
		float a = Math.max(0f, Math.min(1f, gx - x0)), b = Math.max(0f, Math.min(1f, gz - z0));
		float f0 = fog[x0 + z0 * T] * (1f - a) + fog[x1 + z0 * T] * a;
		float f1 = fog[x0 + z1 * T] * (1f - a) + fog[x1 + z1 * T] * a;
		return f0 * (1f - b) + f1 * b;
	}

	private static float hash(int x, int z) {
		int h = (x * 0x9E3779B1) ^ (z * 0x85EBCA6B) ^ 0x27D4EB2D;
		h = (h ^ (h >>> 15)) * 0x2C1B3C6D;
		return ((h ^ (h >>> 13)) >>> 8) / (float) (1 << 24);
	}
	private static float noise(float x, float z) {
		int X = (int) Math.floor(x), Z = (int) Math.floor(z);
		float u = x - X, v = z - Z;
		u = u * u * (3 - 2 * u); v = v * v * (3 - 2 * v);
		float a = hash(X, Z), b = hash(X + 1, Z), c = hash(X, Z + 1), d = hash(X + 1, Z + 1);
		return a + (b - a) * u + (c + (d - c) * u - a - (b - a) * u) * v;
	}

	private static void puff(BufferBuilder b, float x0, float y0, float z0, float x1, float y1, float z1, int top, int sideNS, int sideEW) {
		FarMap.quad(b, x0, y1, z0, x0, y1, z1, x1, y1, z1, x1, y1, z0, top);
		FarMap.quad(b, x0, y1, z0, x1, y1, z0, x1, y0, z0, x0, y0, z0, sideNS);
		FarMap.quad(b, x0, y1, z1, x1, y1, z1, x1, y0, z1, x0, y0, z1, sideNS);
		FarMap.quad(b, x0, y1, z0, x0, y1, z1, x0, y0, z1, x0, y0, z0, sideEW);
		FarMap.quad(b, x1, y1, z0, x1, y1, z1, x1, y0, z1, x1, y0, z0, sideEW);
	}

	private static float cloudBaseY(float wx, float wz) {
		int tx = Math.max(0, Math.min(T - 1, (int) wx >> 4));
		int tz = Math.max(0, Math.min(T - 1, (int) wz >> 4));
		double m = Math.max(Math.max(FarMap.tileHeightAt(tx, tz), FarMap.tileHeightAt(tx + 1, tz)),
			Math.max(FarMap.tileHeightAt(tx, tz + 1), FarMap.tileHeightAt(tx + 1, tz + 1)));
		return (float) Math.max(106.0, m + 14.0);
	}

	private static void build() {
		dirty = false;
		if (solidBuf != null) { solidBuf.close(); solidBuf = null; }
		if (fringeBuf != null) { fringeBuf.close(); fringeBuf = null; }
		if (crownBuf != null) { crownBuf.close(); crownBuf = null; }
		solidQuads = fringeQuads = crownQuads = 0;
		if (scratch == null) scratch = new ByteBufferBuilder(4 << 20);

		// Layer 1A: solid cloud deck (subtle misty valleys + sculpted 2-tier 3D cumulus domes on a fine 12-block grid)
		BufferBuilder b = new BufferBuilder(scratch, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
		// Continuous sealed under-carpet deep inside the fog so zero pinholes ever appear over unexplored land
		for (int tz = 0; tz < T; tz++) {
			for (int tx = 0; tx < T; tx++) {
				if (fog[tx + tz * T] < 0.78f) continue;
				float x0 = tx * 16f, z0 = tz * 16f;
				float y = cloudBaseY(x0 + 8f, z0 + 8f);
				float n = noise(tx * 0.22f, tz * 0.22f);
				int valley = Bits.mix(0xffdce5f0, 0xffeaf0f7, n);
				FarMap.quad(b, x0, y, z0, x0, y, z0 + 16f, x0 + 16f, y, z0 + 16f, x0 + 16f, y, z0, valley);
				solidQuads++;
			}
		}
		// Sculpted billowing cumulus blocks sampled every 12 blocks (organic curved outline, never 32-block squares!)
		final int STEP = 12, CELLS = (T * 16) / STEP;
		for (int gz = 0; gz < CELLS; gz++) {
			for (int gx = 0; gx < CELLS; gx++) {
				float r1 = hash(gx * 3 + 5, gz * 5 + 11), r2 = hash(gx * 7 + 17, gz * 3 + 23), r3 = hash(gx * 11 + 1, gz * 13 + 7);
				float cx = gx * STEP + 6f + (r1 - 0.5f) * 8f;
				float cz = gz * STEP + 6f + (r2 - 0.5f) * 8f;
				float f = fogAt(cx, cz) + (noise(cx * 0.022f, cz * 0.022f) - 0.5f) * 0.16f;
				if (f < 0.56f) continue;
				boolean frontier = f < 0.88f;
				if (!frontier && r3 < 0.22f) continue; // breathe gentle cool-blue cloud valleys inside the deep sea
				float y0 = cloudBaseY(cx, cz) - 0.5f + r2 * 2.5f;
				float thick = 3.2f + r3 * 3.6f + (f - 0.56f) * 4.0f;
				float hw = 7.5f + r3 * 5.0f, hd = 7.5f + r1 * 5.0f;
				float billow = noise(cx * 0.018f + 9f, cz * 0.018f + 4f);
				int midTop = Bits.mix(0xffe9eff7, 0xfff7f9fc, billow);
				puff(b, cx - hw, y0, cz - hd, cx + hw, y0 + thick, cz + hd, midTop, 0xffd3dfee, 0xffc3d2e6);
				solidQuads += 5;
				// Sunlit upper cumulus dome on prominent billows (gives genuine 3D relief even straight from above)
				if (r1 > 0.34f && f > 0.64f) {
					float dh = 2.4f + r2 * 3.6f;
					float dw = hw * (0.55f + r2 * 0.18f), dd = hd * (0.55f + r3 * 0.18f);
					float ox = (r3 - 0.5f) * 3.5f, oz = (r1 - 0.5f) * 3.5f;
					puff(b, cx + ox - dw, y0 + thick - 0.4f, cz + oz - dd, cx + ox + dw, y0 + thick + dh, cz + oz + dd, 0xfffefdfa, 0xffe2eaf5, 0xffd2dfee);
					solidQuads += 5;
				}
			}
		}
		if (solidQuads > 0) try (MeshData m = b.buildOrThrow()) { solidBuf = RenderSystem.getDevice().createBuffer(() -> "Fog clouds solid", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
		else try (MeshData m = b.build()) {}

		// Layer 1B: airy translucent frontier wisps (spaced cleanly so alpha quads don't stack into rectangular bands)
		b = new BufferBuilder(scratch, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
		final int FSTEP = 14, FCELLS = (T * 16) / FSTEP;
		for (int gz = 0; gz < FCELLS; gz++) {
			for (int gx = 0; gx < FCELLS; gx++) {
				float r1 = hash(gx * 5 + 13, gz * 7 + 3), r2 = hash(gx * 11 + 19, gz * 5 + 29), r3 = hash(gx * 3 + 31, gz * 13 + 17);
				float cx = gx * FSTEP + 7f + (r1 - 0.5f) * 8f;
				float cz = gz * FSTEP + 7f + (r2 - 0.5f) * 8f;
				float f = fogAt(cx, cz) + (noise(cx * 0.03f + 40f, cz * 0.03f + 12f) - 0.5f) * 0.16f;
				if (f < 0.14f || f >= 0.58f) continue;
				if (f < 0.28f && r3 < 0.45f) continue;
				float t = (f - 0.14f) / 0.44f;
				float hw = (4.2f + r3 * 3.4f) * (0.7f + 0.45f * t);
				float hd = (4.2f + r1 * 3.4f) * (0.7f + 0.45f * t);
				float y0 = cloudBaseY(cx, cz) + 0.6f + r2 * 3.0f;
				float y1 = y0 + (1.8f + r3 * 2.6f) * (0.65f + 0.5f * t);
				float alpha = 0.18f + 0.36f * t;
				puff(b, cx - hw, y0, cz - hd, cx + hw, y1, cz + hd,
					Bits.alpha(0xfff9fafd, alpha), Bits.alpha(0xffdce6f2, alpha * 0.80f), Bits.alpha(0xffccd9ea, alpha * 0.80f));
				fringeQuads += 5;
			}
		}
		if (fringeQuads > 0) try (MeshData m = b.buildOrThrow()) { fringeBuf = RenderSystem.getDevice().createBuffer(() -> "Fog clouds fringe", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
		else try (MeshData m = b.build()) {}

		// Layer 2: gently drifting upper cumulus crowns across deep unexplored lands
		b = new BufferBuilder(scratch, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
		for (int tz = 1; tz < T - 1; tz += 2) {
			for (int tx = 1; tx < T - 1; tx += 2) {
				float f = fog[tx + tz * T];
				if (f < 0.66f) continue;
				float r1 = hash(tx * 13 + 3, tz * 17 + 5), r2 = hash(tx * 19 + 9, tz * 23 + 11), r3 = hash(tx * 29 + 7, tz * 31 + 13);
				if (r1 < 0.48f) continue;
				float cx = (tx + 0.5f) * 16f + (r1 - 0.5f) * 14f;
				float cz = (tz + 0.5f) * 16f + (r2 - 0.5f) * 14f;
				float hw = 8f + r2 * 10f, hd = 8f + r3 * 10f;
				float y0 = cloudBaseY(cx, cz) + 8.5f + r1 * 4f, y1 = y0 + 3.2f + r2 * 3.8f;
				float alpha = Math.min(0.62f, (f - 0.55f) * 1.25f);
				puff(b, cx - hw, y0, cz - hd, cx + hw, y1, cz + hd,
					Bits.alpha(0xffffffff, alpha), Bits.alpha(0xffe7eff8, alpha * 0.85f), Bits.alpha(0xffd7e3f1, alpha * 0.85f));
				crownQuads += 5;
			}
		}
		if (crownQuads > 0) try (MeshData m = b.buildOrThrow()) { crownBuf = RenderSystem.getDevice().createBuffer(() -> "Cloud crowns", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
		else try (MeshData m = b.build()) {}
	}

	static void draw(float light, float time) {
		if (!on || !ready) return;
		if (animating) {
			long now = System.nanoTime();
			float dt = lastStepNs == 0 ? 0.016f : Math.min(0.1f, (now - lastStepNs) / 1e9f);
			lastStepNs = now;
			float step = Math.min(1f, dt * 1.25f);
			boolean more = false;
			for (int i = 0; i < N; i++) {
				float diff = targetFog[i] - fog[i];
				if (Math.abs(diff) <= step) fog[i] = targetFog[i];
				else { fog[i] += diff > 0 ? step : -step; more = true; }
			}
			if (!more) { animating = false; dirty = true; }
			else if (now - lastBuildNs > 150_000_000L) dirty = true;
		}
		if (dirty) { lastBuildNs = System.nanoTime(); build(); }
		float l = Math.max(0.58f, light);
		boolean lens = Drape.lens >= 2;
		float swayX = (float) Math.sin(time * 0.14) * 2.2f, swayZ = (float) Math.cos(time * 0.11) * 1.6f;
		if (solidBuf != null && solidQuads > 0) {
			if (lens) FarMap.pass("Fog clouds", FarMap.CLOUDS, new Vector4f(l, l, l, 0.40f), solidQuads, swayX, 0f, swayZ, p -> FarMap.bind(p, solidBuf, solidQuads));
			else FarMap.pass("Fog clouds", FarMap.LAND, new Vector4f(l, l, l, 1f), solidQuads, swayX, 0f, swayZ, p -> FarMap.bind(p, solidBuf, solidQuads));
		}
		if (fringeBuf != null && fringeQuads > 0) {
			FarMap.pass("Fog fringe", FarMap.CLOUDS, new Vector4f(l, l, l, lens ? 0.32f : 1f), fringeQuads, swayX, 0f, swayZ, p -> FarMap.bind(p, fringeBuf, fringeQuads));
		}
		if (crownBuf != null && crownQuads > 0) {
			float cx = (float) Math.sin(time * 0.20 + 1.1) * 6.5f, cz = (float) Math.cos(time * 0.16 + 0.4) * 4.5f;
			FarMap.pass("Cloud crowns", FarMap.CLOUDS, new Vector4f(l, l, l, lens ? 0.30f : 1f), crownQuads, cx, 0f, cz, p -> FarMap.bind(p, crownBuf, crownQuads));
		}
	}
}
