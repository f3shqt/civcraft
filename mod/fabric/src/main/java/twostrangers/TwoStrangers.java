package twostrangers;

import com.mojang.serialization.Codec;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerChunkEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.LevelResource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import twostrangers.core.Options;
import twostrangers.core.Snapshot;
import twostrangers.core.World;
import twostrangers.world.Chests;
import twostrangers.world.CityGenerator;
import twostrangers.world.Image;
import twostrangers.world.LandBiomes;
import twostrangers.world.Painter;

/** The server side: opens the history that belongs to a world, keeps the blocks equal to it, and closes it again. Only wakes up in worlds of the Two Strangers type. */
public class TwoStrangers implements ModInitializer {
	public static final String ID = "twostrangers";
	public static final Logger LOG = LoggerFactory.getLogger(ID);
	/** The signature each chunk was last painted with. Saved with the chunk. 0 or missing: paint it. */
	public static final AttachmentType<Long> PAINTED = AttachmentRegistry.createPersistent(id("painted"), Codec.LONG);
	/** Which land (seed) the chunk's biomes were made for. */
	public static final AttachmentType<Integer> LAND = AttachmentRegistry.createPersistent(id("land"), Codec.INT);
	/** Months a second, as in the web version: a year a minute. */
	public static final double SLOW = .2;

	private static volatile Host host;

	private record Drawn(long sig, CompletableFuture<Image> image) {}

	/** One running world. */
	private static final class Host {
		final MinecraftServer server;
		final Path folder;
		volatile World world;
		ServerLevel level;
		Painter painter;
		Chests chests;
		volatile double speed = SLOW;
		volatile boolean broken;
		volatile String error;
		final Map<Integer, Drawn> drawing = new ConcurrentHashMap<>();
		final Map<UUID, Painter.Focus> cameras = new ConcurrentHashMap<>();
		Host(MinecraftServer server, Path folder) { this.server = server; this.folder = folder; }
	}

	public static Identifier id(String path) { return Identifier.fromNamespaceAndPath(ID, path); }

	@Override public void onInitialize() {
		Registry.register(BuiltInRegistries.CHUNK_GENERATOR, id("city"), CityGenerator.CODEC);
		Registry.register(BuiltInRegistries.BIOME_SOURCE, id("land"), LandBiomes.CODEC);
		ServerLifecycleEvents.SERVER_STARTING.register(TwoStrangers::open);
		ServerLifecycleEvents.SERVER_STARTED.register(TwoStrangers::started);
		ServerLifecycleEvents.BEFORE_SAVE.register((server, flush, force) -> save(server, flush));
		ServerLifecycleEvents.SERVER_STOPPED.register(TwoStrangers::close);
		ServerChunkEvents.CHUNK_LOAD.register((level, chunk, fresh) -> { Painter p = painterOf(level); if (p != null) p.loaded(chunk); });
		ServerChunkEvents.CHUNK_UNLOAD.register((level, chunk) -> { Painter p = painterOf(level); if (p != null) p.unloaded(chunk); });
		ServerTickEvents.END_SERVER_TICK.register(TwoStrangers::tick);
		CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> StrangersCommand.register(dispatcher));
		try { Class.forName("twostrangers.net.ClientLink").getMethod("init").invoke(null); }
		catch (ClassNotFoundException e) { LOG.info("No client link in this build."); }
		catch (ReflectiveOperationException e) { LOG.error("The client link did not start", e); }
	}

	// ---------- what everybody else may ask ----------

	/** The history behind this server, or null when the world is not one of ours (or could not be opened). */
	public static World world(MinecraftServer server) { Host h = host; return h != null && h.server == server ? h.world : null; }
	public static boolean hasHost(MinecraftServer server) { Host h = host; return h != null && h.server == server; }
	public static String brokenReason(MinecraftServer server) { Host h = host; return h != null && h.server == server && h.broken ? h.error : null; }
	public static World current() { Host h = host; return h == null ? null : h.world; }
	public static Painter painter(MinecraftServer server) { Host h = host; return h != null && h.server == server ? h.painter : null; }
	public static Chests chests(MinecraftServer server) { Host h = host; return h != null && h.server == server ? h.chests : null; }
	public static double speed(MinecraftServer server) { Host h = host; return h != null && h.server == server ? h.speed : 0; }

	/** Seconds on the city's clock: 1200 to a day, 0 is six in the morning of the first day. The sun and everybody's plans both follow this. */
	public static double clock(MinecraftServer server) {
		ServerClockManager.ServerClockInstance c = server.clockManager().getInstance(sun(server));
		return (c.totalTicks() + c.partialTick()) / 20.0;
	}
	/** A strategy camera looks at a place its player is not standing in: that place counts as watched. reach 0 = no longer. Blocks. */
	public static void camera(ServerPlayer player, double x, double z, double reach) {
		Host h = host;
		if (h == null || player == null) return;
		if (reach <= 0) h.cameras.remove(player.getUUID()); else h.cameras.put(player.getUUID(), new Painter.Focus(x, z, reach));
	}

	static Holder<WorldClock> sun(MinecraftServer server) { return server.registryAccess().getOrThrow(WorldClocks.OVERWORLD); }

	static void speed(MinecraftServer server, double monthsPerSecond) {
		Host h = host;
		if (h == null || h.world == null) return;
		h.speed = Math.max(0, Math.min(120, monthsPerSecond));
		if (h.speed <= 0) h.world.stopSkip();
		h.world.speed(h.speed);
		remember(h);
	}

	/** Everything written in this place is thrown away and two new people begin. The blocks follow by themselves, because every signature is different. */
	static void anew(MinecraftServer server, int seed) {
		Host h = host;
		if (h == null || h.server != server) return;
		World old = h.world;
		h.world = null;
		h.drawing.clear();
		if (old != null) { old.stopSkip(); old.close(); }
		World w = null;
		try {
			Path was = h.folder.resolve("before-" + System.currentTimeMillis());
			if (Files.isDirectory(history(h))) Files.move(history(h), was);
			w = World.create(options(h), seed);
			listen(h, w);
			w.ready().get(60, TimeUnit.SECONDS);
			w.speed(h.speed);
			h.broken = false; h.error = null;
			h.world = w;
			if (h.painter == null) {
				for (ServerLevel lvl : server.getAllLevels()) {
					if (lvl.getChunkSource().getGenerator() instanceof CityGenerator) { painterOf(lvl); break; }
				}
			}
			if (h.chests != null) h.chests.clear();
			if (h.painter != null) h.painter.newLand();
			try { Class.forName("twostrangers.net.ClientLink").getMethod("reset", MinecraftServer.class).invoke(null, server); } catch (ReflectiveOperationException ignored) {}
		} catch (Exception e) {
			if (w != null) w.close();
			h.broken = true; h.error = e.getMessage();
			LOG.error("A new history could not begin", e);
		}
	}

	// ---------- opening and closing ----------

	private static Path history(Host h) { return h.folder.resolve("history"); }
	private static Options options(Host h) { return new Options(history(h)); }
	private static void listen(Host h, World w) { w.onError(m -> LOG.error("History: {}", m)); }

	private static void open(MinecraftServer server) {
		host = null;
		if (server.registryAccess().lookupOrThrow(Registries.LEVEL_STEM).stream().noneMatch(q -> q.generator() instanceof CityGenerator)) return;
		Host h = new Host(server, server.getWorldPath(LevelResource.ROOT).resolve(ID));
		host = h;
		try {
			Files.createDirectories(h.folder);
			Path notes = h.folder.resolve("settings.properties");
			if (Files.exists(notes)) {
				Properties p = new Properties();
				try (var in = Files.newInputStream(notes)) { p.load(in); }
				h.speed = Double.parseDouble(p.getProperty("speed", String.valueOf(SLOW)));
			}
			long seed = server.getWorldGenSettings().options().seed();
			World w = World.exists(history(h)) ? World.load(options(h), history(h)) : World.create(options(h), (int) ((seed ^ seed >>> 32) & 0x7fffffff));
			listen(h, w);
			try { w.ready().get(120, TimeUnit.SECONDS); }
			catch (Exception e) { w.close(); throw e; }
			w.speed(h.speed);
			h.world = w;
		} catch (Exception e) {
			h.broken = true; h.error = e.getMessage();
			LOG.error("The history of this world could not be opened. The blocks stay as they are and nothing is overwritten.", e);
		}
	}

	private static void started(MinecraftServer server) {
		Host h = host;
		if (h == null || h.server != server) return;
		GameRules r = server.getGlobalGameRules();
		// Everything that would change a block, or bring in an animal, behind the history's back.
		r.set(GameRules.RANDOM_TICK_SPEED, 0, server);
		r.set(GameRules.ADVANCE_WEATHER, false, server);
		r.set(GameRules.MAX_SNOW_ACCUMULATION_HEIGHT, 0, server);
		r.set(GameRules.SPAWN_MOBS, false, server);
		r.set(GameRules.SPAWN_MONSTERS, false, server);
		r.set(GameRules.SPAWN_PATROLS, false, server);
		r.set(GameRules.SPAWN_PHANTOMS, false, server);
		r.set(GameRules.SPAWN_WANDERING_TRADERS, false, server);
		r.set(GameRules.SPAWN_WARDENS, false, server);
		r.set(GameRules.RAIDS, false, server);
		r.set(GameRules.MOB_GRIEFING, false, server);
		r.set(GameRules.FIRE_SPREAD_RADIUS_AROUND_PLAYER, 0, server);
		r.set(GameRules.TNT_EXPLODES, false, server);
		r.set(GameRules.SPREAD_VINES, false, server);
		r.set(GameRules.BLOCK_DROPS, false, server);
		r.set(GameRules.ADVANCE_TIME, true, server); // the sun is on our clock, see Rule.day
		server.clockManager().setPaused(sun(server), false);
	}

	private static Painter painterOf(ServerLevel level) {
		Host h = host;
		if (h == null || h.server != level.getServer() || h.broken || !(level.getChunkSource().getGenerator() instanceof CityGenerator)) return null;
		if (h.painter == null) { h.level = level; h.painter = new Painter(level); h.chests = new Chests(level); }
		return h.painter;
	}

	public static void touched(ServerLevel level, LevelChunk chunk) {
		Host h = host;
		if (h != null && h.painter != null && h.level == level) h.painter.touched(chunk);
	}

	private static void tick(MinecraftServer server) {
		Host h = host;
		if (h == null || h.server != server || h.world == null || h.painter == null) return;
		List<Painter.Focus> focus = new ArrayList<>(h.cameras.values());
		for (ServerPlayer p : server.getPlayerList().getPlayers()) if (p.level() == h.level) focus.add(new Painter.Focus(p.getX(), p.getZ(), 0));
		h.painter.tick(h.world, focus, h.speed);
		h.chests.tick(h.world);
		if (server.getTickCount() % 40 == 0) h.world.focus(h.painter.near(focus, 400)); // the history looks at these first when something changes
		if (server.getTickCount() % 200 == 0) h.cameras.keySet().removeIf(u -> server.getPlayerList().getPlayer(u) == null);
	}

	private static void remember(Host h) {
		Properties p = new Properties();
		p.setProperty("speed", String.valueOf(h.speed));
		try (var out = Files.newOutputStream(h.folder.resolve("settings.properties"))) { p.store(out, "Two Strangers"); }
		catch (Exception e) { LOG.warn("Settings could not be saved: {}", e.toString()); }
	}

	private static void save(MinecraftServer server, boolean flush) {
		Host h = host;
		if (h == null || h.server != server || h.world == null) return;
		CompletableFuture<Void> f = h.world.save();
		if (flush) try { f.get(5, TimeUnit.SECONDS); } catch (Exception e) { LOG.warn("Save wait interrupted: {}", e.toString()); }
	}

	private static void close(MinecraftServer server) {
		Host h = host;
		if (h == null || h.server != server) return;
		host = null;
		if (h.world != null) h.world.close();
	}

	// ---------- for the chunk generator (any thread) ----------

	/** What chunk (x, z) looks like now. Null inside means it could not be drawn, and will be painted later. */
	public static CompletableFuture<Image> image(int x, int z) {
		if (x < 0 || z < 0 || x > 95 || z > 95) return CompletableFuture.completedFuture(Image.sea());
		Host h = host;
		World w = h == null ? null : h.world;
		if (w == null) return CompletableFuture.completedFuture(null);
		int i = x + z * 96;
		return w.tile(i).thenApply(t -> Image.of(t, w.names())).exceptionally(e -> { LOG.warn("Tile {} could not be drawn: {}", i, e.toString()); return null; });
	}

	/** Same as image(x, z), paired once between biome and terrain generation for the same chunk signature. */
	public static CompletableFuture<Image> imageForChunk(int x, int z) {
		if (x < 0 || z < 0 || x > 95 || z > 95) return CompletableFuture.completedFuture(Image.sea());
		Host h = host;
		World w = h == null ? null : h.world;
		if (w == null) return CompletableFuture.completedFuture(null);
		int i = x + z * 96;
		long sig = w.sig(i);
		if (sig == 0) return w.tile(i).thenApply(t -> Image.of(t, w.names())).exceptionally(e -> { LOG.warn("Tile {} could not be drawn: {}", i, e.toString()); return null; });
		CompletableFuture<Image>[] out = new CompletableFuture[1];
		h.drawing.compute(i, (k, had) -> {
			if (had != null && had.sig == sig) { out[0] = had.image; return null; }
			if (h.drawing.size() > 256) h.drawing.clear();
			CompletableFuture<Image> f = w.tile(i).thenApply(t -> Image.of(t, w.names())).exceptionally(e -> { LOG.warn("Tile {} could not be drawn: {}", i, e.toString()); return null; });
			out[0] = f;
			return new Drawn(sig, f);
		});
		return out[0];
	}

	/** The tile where the first town stands (or the biggest one still standing). */
	public static int birthplace() {
		World w = current();
		Snapshot s = w == null ? null : w.snapshot();
		if (s == null || s.towns().isEmpty()) return 48 + 48 * 96;
		var t = s.towns().stream().max(java.util.Comparator.comparingInt(q -> q.pop())).get();
		return t.x() + t.z() * 96;
	}
}
