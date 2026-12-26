package twostrangers.net;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.zip.GZIPOutputStream;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.EmptyBlockGetter;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.material.MapColor;
import twostrangers.Rule;
import twostrangers.TwoStrangers;
import twostrangers.core.Far;
import twostrangers.core.Names;
import twostrangers.core.Person;
import twostrangers.core.Surface;
import twostrangers.core.World;
import twostrangers.world.CityGenerator;
import twostrangers.world.States;

/** The server's half of the strategy view: answers questions, says where people are, and keeps the watcher's body out of harm where the camera looks. */
public final class ClientLink {
	private ClientLink() {}
	private static final double[] SPEED = { 0, .2, 1.2, 12 };

	private static final class Seat {
		boolean on;
		volatile boolean busyHud, busyMap, busyFolk, busyJobs, busyWithout, busySnap;
		int x, z, dist = 900, farRev = -1, bodyX = Integer.MIN_VALUE, bodyZ;
		volatile int follow, mapHash;
		GameType was;
		volatile Map<Integer, String[]> jobs = new HashMap<>();
		final long[] snapSig = new long[9216];
		final byte[] disc = new byte[9216]; // 2 = settled/built/road, 1 = uncovered near settled, 0 = unexplored
	}
	private static final Map<UUID, Seat> seats = new HashMap<>();

	private static boolean allowed(MinecraftServer server, ServerPlayer p) {
		return server.isSingleplayerOwner(p.nameAndId()) || server.getPlayerList().isOp(p.nameAndId());
	}
	private static boolean inWorld(ServerPlayer p) {
		return p.level().getChunkSource().getGenerator() instanceof CityGenerator;
	}

	public static void init() {
		Net.register();
		ServerPlayNetworking.registerGlobalReceiver(Net.Up.TYPE, (m, c) -> up(c.server(), c.player(), m));
		ServerLifecycleEvents.SERVER_STOPPED.register(s -> seats.clear());
		ServerPlayConnectionEvents.JOIN.register((h, sender, server) -> {
			String err = TwoStrangers.brokenReason(server);
			if (err != null) h.player.sendSystemMessage(Component.literal("Two Strangers: the history of this world could not be opened (" + err + "). Blocks are untouched; run /strangers new to begin again."));
			if (TwoStrangers.world(server) != null && inWorld(h.player) && h.player.getY() >= 245) {
				GameType cur = h.player.gameMode.getGameModeForPlayer();
				GameType mode = cur == GameType.SPECTATOR ? (allowed(server, h.player) ? GameType.CREATIVE : GameType.SURVIVAL) : cur;
				land(h.player, h.player.getBlockX(), h.player.getBlockZ(), mode);
			}
		});
		ServerPlayConnectionEvents.DISCONNECT.register((h, server) -> {
			Seat s = seats.remove(h.player.getUUID());
			if (s != null && s.on) {
				TwoStrangers.camera(h.player, 0, 0, 0);
				h.player.setGameMode(s.was == null ? GameType.CREATIVE : s.was);
				int cx = Math.max(0, Math.min(1535, s.x)), cz = Math.max(0, Math.min(1535, s.z));
				ServerLevel l = h.player.level();
				l.getChunk(cx >> 4, cz >> 4);
				int y = l.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, cx, cz);
				h.player.setPos(cx + .5, Math.max(63, y) + 1, cz + .5);
				h.player.resetFallDistance();
			}
		});
		ServerTickEvents.END_SERVER_TICK.register(ClientLink::tick);
	}

	/** Called when /strangers new replaces the world: clients clear their cached map and figures. */
	public static void reset(MinecraftServer server) {
		for (Seat s : seats.values()) { s.farRev = -1; s.mapHash = 0; s.jobs = new HashMap<>(); s.follow = 0; Arrays.fill(s.snapSig, 0L); Arrays.fill(s.disc, (byte) 0); }
		for (ServerPlayer p : List.copyOf(server.getPlayerList().getPlayers())) {
			if (ServerPlayNetworking.canSend(p, Net.Down.TYPE)) ServerPlayNetworking.send(p, new Net.Down(0, "reset", new byte[0]));
		}
	}

	private static void land(ServerPlayer p, int x, int z, GameType mode) {
		p.setGameMode(mode);
		int cx = Math.max(0, Math.min(1535, x)), cz = Math.max(0, Math.min(1535, z));
		ServerLevel l = p.level();
		l.getChunk(cx >> 4, cz >> 4);
		int y = l.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, cx, cz);
		p.connection.teleport(cx + .5, Math.max(63, y) + 1, cz + .5, p.getYRot(), 20);
		p.resetFallDistance();
	}

	private static byte[] bytes(String s) { return s.getBytes(StandardCharsets.UTF_8); }
	private static void send(MinecraftServer server, ServerPlayer p, int id, String what, byte[] data) { server.execute(() -> { if (server.getPlayerList().getPlayer(p.getUUID()) == p) ServerPlayNetworking.send(p, new Net.Down(id, what, data)); }); }
	private static String quote(String s) { return new JsonPrimitive(s).toString(); }
	private static String say(String s) { JsonObject o = new JsonObject(); o.addProperty("say", s); return o.toString(); }

	private static void up(MinecraftServer server, ServerPlayer p, Net.Up m) {
		World w = TwoStrangers.world(server); if (w == null || !inWorld(p)) return;
		Seat s = seats.computeIfAbsent(p.getUUID(), u -> new Seat()); int cut = m.arg().indexOf('\n'); String a = cut < 0 ? m.arg() : m.arg().substring(0, cut), b = cut < 0 ? "" : m.arg().substring(cut + 1);
		switch (m.what()) {
			case "cam" -> {
				try {
					String[] q = a.split(" ");
					boolean on = q[3].equals("1");
					if (on && !allowed(server, p)) return;
					s.x = Math.max(0, Math.min(1535, Integer.parseInt(q[0]))); s.z = Math.max(0, Math.min(1535, Integer.parseInt(q[1])));
					s.dist = Integer.parseInt(q[2]); s.follow = Integer.parseInt(q[4]);
					seat(p, s, on);
				} catch (RuntimeException e) { TwoStrangers.LOG.warn("A camera said something odd: {}", m.arg()); }
			}
			case "ask" -> {
				CompletableFuture<String> f;
				if (a.equals("without")) {
					if (!allowed(server, p)) { send(server, p, m.id(), "reply", bytes("{\"title\":\"Only watching\",\"sub\":\"\",\"b\":[{\"k\":\"p\",\"t\":\"Only the owner of the world may ask what might have been.\"}]}")); return; }
					if (s.busyWithout) { send(server, p, m.id(), "reply", bytes("{\"title\":\"Still working\",\"sub\":\"\",\"b\":[{\"k\":\"p\",\"t\":\"Wait a moment while the last question finishes.\"}]}")); return; }
					int years; try { years = Integer.parseInt(b); } catch (NumberFormatException e) { years = 20; }
					years = Math.max(1, Math.min(200, years));
					s.busyWithout = true;
					f = w.without(years).thenCompose(r -> w.page("without", quote(r)));
					f.whenComplete((r, e) -> { s.busyWithout = false; send(server, p, m.id(), "reply", bytes(e == null && r != null ? r : lost(a, e))); });
				} else {
					f = w.page(a, quote(b));
					f.whenComplete((r, e) -> send(server, p, m.id(), "reply", bytes(e == null && r != null ? r : lost(a, e))));
				}
			}
			case "act" -> act(server, p, w, a, b).whenComplete((r, e) -> send(server, p, m.id(), "reply", bytes(say(e == null ? r : "That did not work."))));
			default -> { }
		}
	}
	private static String lost(String kind, Throwable e) { TwoStrangers.LOG.warn("Page {} could not be written: {}", kind, String.valueOf(e)); return "{\"title\":\"A torn page\",\"sub\":\"\",\"b\":[{\"k\":\"p\",\"t\":\"This page could not be read. The game's log says why.\"}]}"; }

	/** Only the owner of the world, or somebody trusted with commands, may push history about. */
	private static CompletableFuture<String> act(MinecraftServer server, ServerPlayer p, World w, String verb, String arg) {
		if (!allowed(server, p)) return CompletableFuture.completedFuture("You may only watch here.");
		try {
			switch (verb) {
				case "speed" -> { int sp = Math.max(0, Math.min(3, Integer.parseInt(arg))); if (sp == 0) w.stopSkip(); Rule.speed(server, SPEED[sp]); return CompletableFuture.completedFuture(""); }
				case "nudge" -> { String[] q = arg.split(" "); return Rule.nudge(server, q[0], Integer.parseInt(q[1])); }
				case "skip" -> { int years = Math.max(1, Math.min(1000, Integer.parseInt(arg))); return w.page("tally", quote("")).thenCompose(mark -> Rule.skip(server, years, d -> { }).thenCompose(x -> w.page("report", quote(mark))).thenApply(r -> { send(server, p, 0, "report", bytes(r)); return years + " years have gone by."; })); }
				default -> { return w.act(verb, quote(arg)).thenApply(r -> r.startsWith("\"") ? JsonParser.parseString(r).getAsString() : r); }
			}
		} catch (RuntimeException e) { return CompletableFuture.completedFuture("Nobody knows how to do that."); }
	}

	/** While somebody watches from above, the body floats unseen near where they look. It comes down to earth when they do. */
	private static void seat(ServerPlayer p, Seat s, boolean on) {
		if (on && !s.on) { s.was = p.gameMode.getGameModeForPlayer(); if (s.was == GameType.SPECTATOR) s.was = GameType.CREATIVE; p.setGameMode(GameType.SPECTATOR); s.bodyX = Integer.MIN_VALUE; }
		if (!on && s.on) { land(p, s.x, s.z, s.was == null ? GameType.CREATIVE : s.was); TwoStrangers.camera(p, 0, 0, 0); }
		s.on = on; if (!on) return;
		boolean far = s.dist > 1500 && s.bodyX != Integer.MIN_VALUE; // so high that nobody could tell a house from a haystack: leave the body be
		if (!far && (s.bodyX == Integer.MIN_VALUE || Math.abs(s.x - s.bodyX) + Math.abs(s.z - s.bodyZ) > 20)) { s.bodyX = s.x; s.bodyZ = s.z; p.connection.teleport(s.x + .5, 250, s.z + .5, 0, 0); }
		TwoStrangers.camera(p, s.x, s.z, Math.max(48, Math.min(512, s.dist * .8)));
	}

	private static void tick(MinecraftServer server) {
		World w = TwoStrangers.world(server); if (w == null) return; int t = server.getTickCount();
		for (ServerPlayer p : List.copyOf(server.getPlayerList().getPlayers())) {
			if (!inWorld(p) || !ServerPlayNetworking.canSend(p, Net.Down.TYPE)) continue;
			Seat s = seats.computeIfAbsent(p.getUUID(), u -> new Seat());
			if (t % 20 == 0 && !s.busyHud) {
				s.busyHud = true;
				w.page("hud", quote("")).whenComplete((r, e) -> {
					try {
						if (r != null && r.endsWith("}")) {
							double v = TwoStrangers.speed(server);
							int k = v <= 0 ? 0 : v < .7 ? 1 : v < 6 ? 2 : 3;
							var sn = w.snapshot();
							int sk = sn != null && sn.skipping() >= 0 ? 1 : 0;
							send(server, p, 0, "hud", bytes(r.substring(0, r.length() - 1) + ",\"sp\":" + k + ",\"skip\":" + sk + "}"));
						}
					} finally { server.execute(() -> s.busyHud = false); }
				});
			}
			if (t % 40 == 5 && (s.on || s.farRev == -1)) { Far f = w.far(); if (f != null && f.rev() != s.farRev) { s.farRev = f.rev(); ServerPlayNetworking.send(p, new Net.Down(0, "far", far(f))); } }
			if (t % 40 == 10 && !s.busyMap) {
				s.busyMap = true;
				w.page("map", quote("")).whenComplete((r, e) -> {
					try {
						if (r != null && r.hashCode() != s.mapHash) {
							s.mapHash = r.hashCode();
							updateDiscovered(s, r);
							send(server, p, 0, "map", bytes(r));
						}
					} finally { server.execute(() -> s.busyMap = false); }
				});
			}
			if ((s.on || s.farRev != -1) && !s.busySnap) {
				var sn = w.snapshot();
				if (sn != null && sn.skipping() < 0) streamSnaps(server, p, s, w);
			}
			if ((t % 100 == 15 || (s.jobs.isEmpty() && t % 20 == 2)) && !s.busyJobs) {
				s.busyJobs = true;
				w.page("folk", quote("")).whenComplete((r, e) -> {
					try {
						if (r == null) return;
						Map<Integer, String[]> j = new HashMap<>();
						for (var el : JsonParser.parseString(r).getAsJsonObject().getAsJsonArray("p")) {
							JsonArray a = el.getAsJsonArray();
							j.put(a.get(0).getAsInt(), new String[] { a.get(1).getAsString(), a.get(2).getAsString() });
						}
						s.jobs = j;
					} catch (RuntimeException x) { TwoStrangers.LOG.warn("Folk jobs parse failed: {}", x.toString()); }
					finally { server.execute(() -> s.busyJobs = false); }
				});
			}
			if (t % 5 == 0 && !s.busyFolk && (!s.on || s.dist < 450)) folk(server, p, s, w);
		}
	}

	private static byte[] far(Far f) { ByteBuffer b = ByteBuffer.allocate(9216 * 5); for (int i = 0; i < 9216; i++) { b.putShort(f.y()[i]); int c = f.rgb()[i]; b.put((byte) (c >> 16)).put((byte) (c >> 8)).put((byte) c); } return b.array(); }

	/** Updates the per-seat discovered mask (2 = settled/road/town, 1 = within 5 tiles of settled, 0 = unexplored) from map JSON. */
	private static void updateDiscovered(Seat s, String mapJson) {
		try {
			JsonObject o = JsonParser.parseString(mapJson).getAsJsonObject();
			byte[] d = new byte[9216];
			int[] q = new int[9216], dist = new int[9216];
			Arrays.fill(dist, 99);
			int head = 0, tail = 0;
			JsonArray vis = o.has("vis") && o.get("vis").isJsonArray() ? o.getAsJsonArray("vis") : null;
			if (vis != null) {
				int i = 0;
				for (int k = 0; k + 1 < vis.size(); k += 2) {
					int v = vis.get(k).getAsInt();
					for (int n = vis.get(k + 1).getAsInt(); n > 0 && i < 9216; n--, i++) {
						if (v != 0) { d[i] = 2; dist[i] = 0; q[tail++] = i; }
					}
				}
			}
			if (o.has("towns") && o.get("towns").isJsonArray()) {
				for (var el : o.getAsJsonArray("towns")) {
					JsonArray a = el.getAsJsonArray();
					int tx = Math.max(0, Math.min(95, a.get(2).getAsInt()));
					int tz = Math.max(0, Math.min(95, a.get(3).getAsInt()));
					for (int dz = -5; dz <= 5; dz++) for (int dx = -5; dx <= 5; dx++) {
						int x = tx + dx, z = tz + dz;
						if (x >= 0 && z >= 0 && x < 96 && z < 96) {
							int i = x + z * 96;
							d[i] = 3; // highest priority: every town & its buildings stream at 1x1 first across the whole island
							if (dx >= -1 && dx <= 1 && dz >= -1 && dz <= 1 && dist[i] != 0) { dist[i] = 0; q[tail++] = i; }
						}
					}
				}
			}
			while (head < tail) {
				int i = q[head++], dd = dist[i];
				if (dd >= 5) continue;
				int x = i % 96, z = i / 96;
				if (x > 0 && dist[i - 1] > dd + 1) { dist[i - 1] = dd + 1; if (d[i - 1] == 0) d[i - 1] = 1; q[tail++] = i - 1; }
				if (x < 95 && dist[i + 1] > dd + 1) { dist[i + 1] = dd + 1; if (d[i + 1] == 0) d[i + 1] = 1; q[tail++] = i + 1; }
				if (z > 0 && dist[i - 96] > dd + 1) { dist[i - 96] = dd + 1; if (d[i - 96] == 0) d[i - 96] = 1; q[tail++] = i - 96; }
				if (z < 95 && dist[i + 96] > dd + 1) { dist[i + 96] = dd + 1; if (d[i + 96] == 0) d[i + 96] = 1; q[tail++] = i + 96; }
			}
			System.arraycopy(d, 0, s.disc, 0, 9216);
		} catch (RuntimeException ignored) { }
	}

	/** Streams 1x1 block surface snapshots for all towns first, then all discovered land, then the whole island. */
	private static void streamSnaps(MinecraftServer server, ServerPlayer p, Seat s, World w) {
		byte[] ter = w.terrain();
		if (ter == null) return;
		final int MAX = 64;
		int[] pick = new int[MAX];
		int[] best = new int[MAX];
		int count = 0;
		int cx = (s.on ? s.x : p.getBlockX()) >> 4, cz = (s.on ? s.z : p.getBlockZ()) >> 4;
		for (int i = 0; i < 9216; i++) {
			long sig = w.sig(i);
			// Stream even if sig == 0 (look() computes it on demand!) so distant towns never linger as big 16x16 blocks
			if (sig != 0 && sig == s.snapSig[i]) continue;
			byte d = s.disc[i];
			if (d == 0 && (ter[i] & 7) == 0) continue; // deep unexplored ocean already matches seaC cleanly
			int dx = (i % 96) - cx, dz = (i / 96) - cz;
			int d2 = dx * dx + dz * dz;
			int score = d == 3 ? d2 : d == 2 ? 15_000 + d2 : d == 1 ? 35_000 + d2 : 70_000 + d2;
			if (count < MAX) {
				pick[count] = i; best[count] = score; count++;
			} else {
				int wi = 0;
				for (int k = 1; k < MAX; k++) if (best[k] > best[wi]) wi = k;
				if (score < best[wi]) { pick[wi] = i; best[wi] = score; }
			}
		}
		if (count == 0) return;
		int[] batch = Arrays.copyOf(pick, count);
		s.busySnap = true;
		Names names = w.names();
		w.surfaces(batch).whenComplete((list, err) -> {
			byte[] gz = null;
			if (err == null && list != null && !list.isEmpty()) {
				try { gz = packSnaps(list, names, ter); } catch (IOException | RuntimeException ignored) { }
			}
			final byte[] payload = gz;
			final List<Surface> done = list;
			server.execute(() -> {
				try {
					if (payload != null && done != null && server.getPlayerList().getPlayer(p.getUUID()) == p) {
						for (Surface sf : done) s.snapSig[sf.i] = sf.sig;
						ServerPlayNetworking.send(p, new Net.Down(0, "snap", payload));
					}
				} finally { s.busySnap = false; }
			});
		});
	}

	private static byte[] packSnaps(List<Surface> list, Names names, byte[] ter) throws IOException {
		ByteArrayOutputStream raw = new ByteArrayOutputStream(list.size() * 1026 + 4);
		try (GZIPOutputStream gz = new GZIPOutputStream(raw)) {
			byte[] buf = new byte[2 + 256 + 768];
			for (Surface sf : list) {
				int ty = ter[sf.i] & 7;
				buf[0] = (byte) (sf.i >> 8);
				buf[1] = (byte) sf.i;
				for (int c = 0; c < 256; c++) {
					int y = Math.max(32, Math.min(287, sf.y[c]));
					buf[2 + c] = (byte) (y - 32);
					int rgb = surfaceRgb(States.of(names.get(sf.mc[c])), ty);
					int o = 258 + c * 3;
					buf[o] = (byte) (rgb >> 16);
					buf[o + 1] = (byte) (rgb >> 8);
					buf[o + 2] = (byte) rgb;
				}
				gz.write(buf);
			}
		}
		return raw.toByteArray();
	}

	private static int scaleRgb(int rgb, double k) {
		int r = Math.min(255, (int) Math.round(((rgb >> 16) & 255) * k));
		int g = Math.min(255, (int) Math.round(((rgb >> 8) & 255) * k));
		int b = Math.min(255, (int) Math.round((rgb & 255) * k));
		return r << 16 | g << 8 | b;
	}

	/** Daylight-matched block RGB mirroring FarMap.colour(...) so server-streamed 1x1 LoD blends seamlessly with real chunks. */
	private static int surfaceRgb(BlockState st, int terType) {
		MapColor m = st.getMapColor(EmptyBlockGetter.INSTANCE, BlockPos.ZERO);
		if (m == MapColor.GRASS) {
			int tint = terType == 4 ? 0xbfb755 : terType == 5 ? 0x83bb6d : terType == 6 ? 0x80b497 : 0x91bd59;
			return scaleRgb(tint, 0.72);
		}
		if (m == MapColor.PLANT) {
			if (st.getBlock() instanceof LeavesBlock) {
				if (st.is(Blocks.SPRUCE_LEAVES)) return scaleRgb(0x619961, 0.62);
				if (st.is(Blocks.BIRCH_LEAVES)) return scaleRgb(0x80a755, 0.62);
				int tint = terType == 4 ? 0xaea42a : 0x77ab2f;
				return scaleRgb(tint, 0.62);
			}
			int tint = terType == 4 ? 0xbfb755 : terType == 5 ? 0x83bb6d : 0x91bd59;
			return scaleRgb(tint, 0.68);
		}
		if (m == MapColor.WATER) return 0x2d508a;
		return m.calculateARGBColor(MapColor.Brightness.NORMAL) & 0x00ffffff;
	}

	private static void folk(MinecraftServer server, ServerPlayer p, Seat s, World w) {
		int x = s.on ? s.x : p.getBlockX(), z = s.on ? s.z : p.getBlockZ(), r = Math.max(4, Math.min(8, (s.on ? s.dist : 80) / 26)), tx = x >> 4, tz = z >> 4, n = 0; int[] L = new int[(2 * r + 1) * (2 * r + 1)];
		for (int d = 0; d <= r; d++) for (int b = -d; b <= d; b++) for (int a = -d; a <= d; a++) if (Math.max(Math.abs(a), Math.abs(b)) == d && tx + a >= 0 && tz + b >= 0 && tx + a < 96 && tz + b < 96) L[n++] = tx + a + (tz + b) * 96;
		s.busyFolk = true; final int fx = x, fz = z;
		w.people(Arrays.copyOf(L, n), TwoStrangers.clock(server)).whenComplete((list, e) -> {
			try {
				if (list != null) {
					int fol = s.follow;
					Map<Integer, String[]> jobs = s.jobs;
					JsonArray out = new JsonArray();
					list.stream().sorted((a, b) -> a.id() == fol ? -1 : b.id() == fol ? 1 : Double.compare(far(a, fx, fz), far(b, fx, fz))).limit(180).forEach(q -> out.add(one(q, jobs.get(q.id()))));
					JsonObject o = new JsonObject(); o.add("p", out);
					send(server, p, 0, "folk", bytes(o.toString()));
				}
			} catch (RuntimeException x2) { TwoStrangers.LOG.warn("Folk packet failed: {}", x2.toString()); }
			finally { server.execute(() -> s.busyFolk = false); }
		});
	}
	private static double far(Person p, double x, double z) { return (p.x() - x) * (p.x() - x) + (p.z() - z) * (p.z() - z); }
	private static int safeInt(String s) { try { return Integer.parseInt(s); } catch (NumberFormatException e) { return 0; } }
	private static JsonArray one(Person q, String[] j) {
		JsonArray a = new JsonArray(16); a.add(q.id()); a.add(Math.round(q.x() * 100) / 100.0); a.add(Math.round(q.y() * 100) / 100.0); a.add(Math.round(q.z() * 100) / 100.0); a.add(Math.round(q.a() * 100) / 100.0); a.add(q.pose() == null ? "stand" : q.pose()); a.add(q.hold() == null ? "" : q.hold()); a.add(q.kid() ? 1 : 0); a.add(q.inside() ? 1 : 0);
		a.add(j == null ? 0 : safeInt(j[0])); a.add(q.id()); a.add(q.name() == null ? "" : q.name()); a.add(j == null ? "" : j[1]); a.add(q.act() == null ? "" : q.act()); a.add(q.say() == null ? "" : q.say()); a.add(q.sayEvent()); return a;
	}
}
