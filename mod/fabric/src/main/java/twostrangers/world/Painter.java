package twostrangers.world;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.chunk.LevelChunkSection;
import twostrangers.TwoStrangers;
import twostrangers.core.World;

/**
 * Keeps every loaded chunk equal to the history. A chunk remembers the signature it was painted with (TwoStrangers.PAINTED, saved with the chunk);
 * the moment that differs from the history's own signature the chunk is painted again. The mark is taken away before the first block changes and
 * comes back after the last, so a crash in the middle only means the chunk is painted once more. Main thread only, except the queue of finished images.
 */
public final class Painter {
	/** Tell the clients, and nothing else: no neighbours, no drops, no falling sand, no spilt chests. */
	static final int FLAGS = 2 | 16 | 32 | 256 | 512;
	private static final int SIZE = 96, ASKED_AT_ONCE = 8, REPAIR_AFTER = 100;

	public static final class Slot {
		final LevelChunk chunk;
		final int i;
		long painted;       // the signature on the chunk, 0 while it is being changed
		Image next;         // what to paint, once it is here
		boolean wanted, asked, repair;
		int since, touched; // ticks
		int section;        // how far the painting got
		boolean begun;
		Rising rising;
		Slot(LevelChunk chunk, int i) { this.chunk = chunk; this.i = i; }
	}

	/** Something that has the player's attention: the player, or the strategy camera. */
	public record Focus(double x, double z, double reach) {}

	private final ServerLevel level;
	private final Slot[] tiles = new Slot[SIZE * SIZE];
	private final Map<Long, Slot> beyond = new HashMap<>();
	private final List<Slot> waiting = new ArrayList<>();   // wanted or being painted
	private record Arrived(Slot slot, Image image, int gen) {}
	private final ConcurrentLinkedQueue<Arrived> arrived = new ConcurrentLinkedQueue<>();
	private final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
	private int now, asked, rising, scan, gen;
	private boolean busy;
	public long budget = 4_000_000;
	public boolean show = true;
	// measured
	public long painted, blocks, repairs, shows, worst, total, ticks;
	private final long[] recent = new long[1200];

	public Painter(ServerLevel level) { this.level = level; }

	static int tile(ChunkPos p) { return p.x() < 0 || p.z() < 0 || p.x() >= SIZE || p.z() >= SIZE ? -1 : p.x() + p.z() * SIZE; }

	public void loaded(LevelChunk c) {
		int i = tile(c.getPos());
		if (i < 0) return;
		Slot s = tiles[i] = new Slot(c, i);
		Long mark = c.getAttached(TwoStrangers.PAINTED);
		s.painted = mark == null ? 0 : mark;
		var poi = level.getPoiManager();
		ChunkPos cp = c.getPos();
		LevelChunkSection[] secs = c.getSections();
		int min = c.getMinSectionY();
		for (int sec = 0; sec < secs.length; sec++) if (!secs[sec].hasOnlyAir()) poi.checkConsistencyWithBlocks(SectionPos.of(cp, min + sec), secs[sec]);
	}

	public void unloaded(LevelChunk c) {
		int i = tile(c.getPos());
		Slot s = i < 0 ? beyond.remove(c.getPos().pack()) : tiles[i];
		if (s == null || s.chunk != c) return;
		if (i >= 0) tiles[i] = null;
		drop(s);
	}

	private void drop(Slot s) {
		waiting.remove(s);
		if (s.rising != null) { rising--; s.rising = null; }
		s.wanted = false;
	}

	/** A block changed and it was not us. */
	public void touched(LevelChunk c) {
		if (busy) return;
		int i = tile(c.getPos());
		Slot s = i >= 0 ? tiles[i] : beyond.computeIfAbsent(c.getPos().pack(), k -> new Slot(c, -1));
		if (s != null && s.chunk == c) s.touched = Math.max(1, now);
	}

	/** Loaded chunks that do not show the present yet. */
	public int behind() { return waiting.size(); }
	public int loadedTiles() { int n = 0; for (Slot s : tiles) if (s != null) n++; return n; }
	public boolean settled(int i) { Slot s = tiles[i]; World w = TwoStrangers.current(); return s != null && w != null && !w.scanning() && s.painted != 0 && s.painted == w.sig(i) && !s.repair && s.touched == 0; }

	public void tick(World w, List<Focus> focus, double monthsPerSecond) {
		now++;
		long t0 = System.nanoTime();
		busy = true;
		try {
			look(w);
			receive();
			ask(w, focus);
			paint(t0 + budget, focus, monthsPerSecond);
		} finally { busy = false; }
		long t = System.nanoTime() - t0;
		recent[(int) (ticks++ % recent.length)] = t;
		total += t; worst = Math.max(worst, t);
	}

	/** An eighth of the map each tick: does each chunk still say what the history says? */
	private void look(World w) {
		for (int k = 0; k < tiles.length / 8; k++, scan = (scan + 1) % tiles.length) check(w, tiles[scan]);
		if (now % 20 == 0) for (Slot s : beyond.values()) check(w, s);
	}

	private void check(World w, Slot s) {
		if (s == null || s.wanted) return;
		boolean off = false;
		if (s.i >= 0) {
			Integer land = s.chunk.getAttached(TwoStrangers.LAND);
			if (land != null && land != w.seed()) { s.painted = 0; off = true; }
			else { long sig = w.sig(s.i); off = sig != 0 && sig != s.painted; }
		}
		if (s.touched > 0 && now - s.touched > REPAIR_AFTER) { off = true; s.repair = true; s.touched = 0; }
		if (off) { s.wanted = true; s.since = now; waiting.add(s); }
	}

	private void receive() {
		for (Arrived a; (a = arrived.poll()) != null; ) {
			if (a.gen != gen) continue;
			asked--;
			Slot s = a.slot;
			s.asked = false;
			if (!s.wanted) continue;
			if (a.image == null) { s.since = now + 100; continue; } // could not be drawn: try again in a while
			s.next = a.image; s.begun = false;
		}
	}

	private static double far(Slot s, List<Focus> focus) {
		double x = s.chunk.getPos().getMinBlockX() + 8, z = s.chunk.getPos().getMinBlockZ() + 8, d = 1e9;
		for (Focus f : focus) d = Math.min(d, Math.hypot(f.x - x, f.z - z));
		return d;
	}

	/** The loaded tiles closest to whoever is looking. */
	public int[] near(List<Focus> focus, int most) {
		List<Slot> l = new ArrayList<>();
		for (Slot s : tiles) if (s != null) l.add(s);
		if (l.size() > most) { Map<Slot, Double> d = new HashMap<>(); for (Slot s : l) d.put(s, far(s, focus)); l.sort(java.util.Comparator.comparingDouble(d::get)); l = l.subList(0, most); }
		return l.stream().mapToInt(s -> s.i).toArray();
	}

	private Slot nearest(List<Focus> focus, boolean ready) {
		Slot best = null; double b = 1e18;
		for (Slot s : waiting) {
			if (ready ? s.next == null || s.rising != null : s.asked || s.next != null || s.since > now) continue;
			double d = far(s, focus) - (now - s.since) * .5; // whoever has waited long enough goes first
			if (d < b) { b = d; best = s; }
		}
		return best;
	}

	private void ask(World w, List<Focus> focus) {
		while (asked < ASKED_AT_ONCE) {
			Slot s = nearest(focus, false);
			if (s == null) return;
			s.asked = true; asked++;
			final int g = gen;
			if (s.i < 0) { arrived.add(new Arrived(s, Image.sea(), g)); continue; }
			w.tile(s.i).whenComplete((t, e) -> {
				Image m = null;
				if (e == null && t != null) try { m = Image.of(t, w.names()); } catch (RuntimeException x) { TwoStrangers.LOG.warn("Tile {} could not be drawn", s.i, x); }
				arrived.add(new Arrived(s, m, g));
			});
		}
	}

	private void paint(long until, List<Focus> focus, double speed) {
		if (rising > 0) for (int k = waiting.size() - 1; k >= 0; k--) {
			Slot s = waiting.get(k);
			if (s.rising == null) continue;
			World w = TwoStrangers.current();
			// history has moved on, or everyone has walked away: finish at once
			if (w.sig(s.i) != s.next.sig || far(s, focus) > 160 || !s.rising.tick(this, s)) { s.rising = null; rising--; }
		}
		while (System.nanoTime() < until) {
			Slot s = nearest(focus, true);
			if (s == null) return;
			if (!s.begun) {
				s.begun = true; s.section = 0;
				if (show && s.i >= 0 && s.painted != 0 && !s.repair && speed <= 2 && rising < 6 && far(s, focus) < 96) {
					Rising r = Rising.plan(s.chunk, s.next, now);
					if (r != null) { unmark(s); s.rising = r; rising++; shows++; continue; }
				}
			}
			if (!fill(s, until)) return;
			Joins.after(level, s.chunk);
			if (s.i >= 0) recolour(s);
			if (s.i >= 0) { s.painted = s.next.sig; s.chunk.setAttached(TwoStrangers.PAINTED, s.painted); }
			if (s.repair) repairs++; else painted++;
			s.next = null; s.wanted = false; s.repair = false;
			waiting.remove(s);
			if (s.i < 0) beyond.remove(s.chunk.getPos().pack());
		}
	}

	/** A new world in the same place: other grass, other weather. */
	private void recolour(Slot s) {
		World w = TwoStrangers.current();
		Integer was = s.chunk.getAttached(TwoStrangers.LAND);
		if (w == null || was != null && was == w.seed() || !(level.getChunkSource().getGenerator().getBiomeSource() instanceof LandBiomes land)) return;
		s.chunk.fillBiomesFromNoise(land.of(s.next));
		s.chunk.setAttached(TwoStrangers.LAND, w.seed());
		if (!level.getChunkSource().chunkMap.getPlayers(s.chunk.getPos(), false).isEmpty()) level.getChunkSource().chunkMap.resendBiomesForChunks(List.of(s.chunk));
	}

	/** The history was replaced. Whatever was being drawn is about people who never lived. */
	public void newLand() {
		gen++; asked = 0; arrived.clear();
		for (Slot s : waiting) { s.next = null; s.rising = null; s.wanted = false; s.asked = false; }
		waiting.clear(); rising = 0;
		for (Slot s : tiles) if (s != null) { s.painted = 0; s.asked = false; s.wanted = false; s.chunk.setAttached(TwoStrangers.PAINTED, 0L); }
	}

	private void unmark(Slot s) {
		if (s.i < 0 || s.painted == 0) return;
		s.painted = 0;
		s.chunk.setAttached(TwoStrangers.PAINTED, 0L);
	}

	/** Compares and corrects, one section of 16 at a time. False: out of time, carry on next tick. */
	private boolean fill(Slot s, long until) {
		LevelChunkSection[] sections = s.chunk.getSections();
		Image m = s.next;
		for (; s.section < sections.length; s.section++) {
			if (System.nanoTime() > until) return false;
			LevelChunkSection q = sections[s.section];
			int base = s.section << 4;
			if (base >= m.y1 && q.hasOnlyAir()) continue;
			if (base > 0 && base + 16 <= m.y0 && !q.maybeHas(b -> b != States.STONE)) continue;
			for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
				BlockState is = q.getBlockState(x, y, z), be = m.at(x, base + y, z);
				if (is == be || Joins.edge(x, z) && is.getBlock() == be.getBlock() && Joins.joins(be.getBlock())) continue;
				unmark(s);
				put(s, x, base + y, z, be);
			}
		}
		return true;
	}

	void put(Slot s, int x, int y, int z, BlockState b) {
		ChunkPos p = s.chunk.getPos();
		level.setBlock(pos.set(p.getMinBlockX() + x, y, p.getMinBlockZ() + z), b, FLAGS);
		blocks++;
	}

	/** Milliseconds a tick over the last minute: average, 95th percentile, 99th, worst. */
	public double[] timing() {
		int n = (int) Math.min(ticks, recent.length);
		if (n == 0) return new double[4];
		long[] a = java.util.Arrays.copyOf(recent, n);
		java.util.Arrays.sort(a);
		long sum = 0; for (long v : a) sum += v;
		return new double[] { sum / 1e6 / n, a[(int) ((n - 1) * .95)] / 1e6, a[(int) ((n - 1) * .99)] / 1e6, a[n - 1] / 1e6 };
	}
}
