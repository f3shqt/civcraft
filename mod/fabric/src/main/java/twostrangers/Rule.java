package twostrangers;

import java.util.concurrent.CompletableFuture;
import java.util.function.DoubleConsumer;
import net.minecraft.core.BlockPos;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.level.levelgen.Heightmap;
import twostrangers.core.Snapshot;
import twostrangers.core.World;

/** Everything a player may do to the world, for commands and for the menus alike. Call from the server thread. Futures finish on another thread. */
public final class Rule {
	private Rule() {}

	/** Months of history a second. 0 stops it. A year a minute is 0.2, a year every ten seconds 1.2, a year a second 12. */
	public static void speed(MinecraftServer server, double monthsPerSecond) { TwoStrangers.speed(server, monthsPerSecond); }

	/** Lets the years go by as fast as the machine can think. The blocks catch up afterwards. */
	public static CompletableFuture<?> skip(MinecraftServer server, int years, DoubleConsumer progress) {
		World w = TwoStrangers.world(server);
		if (w == null) return CompletableFuture.failedFuture(new IllegalStateException("no history here"));
		return w.skip(Math.max(1, Math.min(5000, years)) * 12, progress);
	}

	/** One small push: kind as in the web version's menu, tile = x + z * 96. Answers with a sentence. */
	public static CompletableFuture<String> nudge(MinecraftServer server, String kind, int tile) {
		World w = TwoStrangers.world(server);
		return w == null ? CompletableFuture.failedFuture(new IllegalStateException("no history here")) : w.nudge(kind, tile);
	}

	public static void anew(MinecraftServer server, int seed) { TwoStrangers.anew(server, seed & 0x7fffffff); }

	/** Hour of the day, 0..24, moving forward only, so nobody's plans run backwards. */
	public static void hour(MinecraftServer server, double hour) {
		ServerClockManager c = server.clockManager();
		var sun = TwoStrangers.sun(server);
		long at = c.getInstance(sun).totalTicks(), want = Math.round(((hour - 6) / 24 % 1 + 1) % 1 * 24000), step = Math.floorMod(want - at, 24000L);
		c.setTotalTicks(sun, at + step);
	}

	/** How fast the sun goes: 1 is a day in twenty minutes, 0 stands still. Nothing to do with how fast the years go. */
	public static void day(MinecraftServer server, float rate) { server.clockManager().setRate(TwoStrangers.sun(server), Math.max(0, Math.min(100, rate))); }

	/** Puts a player down in the open, facing nothing in particular. Block coordinates. */
	public static void go(ServerPlayer player, int x, int z) {
		ServerLevel level = player.level();
		level.getChunk(x >> 4, z >> 4);
		int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
		player.teleportTo(x + .5, y + (player.isSpectator() || player.getAbilities().flying ? 12 : 0), z + .5);
	}

	/** A town by name (any part of it will do), or null. */
	public static Snapshot.Town town(MinecraftServer server, String name) {
		World w = TwoStrangers.world(server);
		if (w == null) return null;
		String n = name.toLowerCase(java.util.Locale.ROOT);
		Snapshot.Town best = null;
		for (Snapshot.Town t : w.snapshot().towns()) {
			String q = t.name().toLowerCase(java.util.Locale.ROOT);
			if (q.equals(n)) return t;
			if (q.contains(n) && (best == null || t.pop() > best.pop())) best = t;
		}
		return best;
	}

	static int tileAt(BlockPos p) { int x = p.getX() >> 4, z = p.getZ() >> 4; return x < 0 || z < 0 || x > 95 || z > 95 ? -1 : x + z * 96; }
}
