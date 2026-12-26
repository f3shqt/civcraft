package twostrangers.test;

import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;
import twostrangers.Rule;
import twostrangers.TwoStrangers;
import twostrangers.core.Snapshot;
import twostrangers.core.World;
import twostrangers.world.Chests;
import twostrangers.world.Image;
import twostrangers.world.Painter;
import twostrangers.world.States;

/** Runs a real history in a real level and checks, block by block, that the two agree. */
public class PaintingTest {
	private static final int R = 5;

	/** Every spelling the city could ever use, against the real registry. The lists are made by mod/tools/states.js. */
	@GameTest public void everyBlockExists(GameTestHelper t) throws Exception {
		List<String> wrong = new ArrayList<>();
		int n = 0;
		for (String s : lines("states.txt")) { n++; try { States.parse(s); } catch (Exception e) { wrong.add(s + " (" + e.getMessage() + ")"); } }
		for (String s : lines("items.txt")) { n++; if (Chests.item(s) == null) wrong.add("item " + s); }
		System.out.println("[strangers-test] " + n + " spellings checked, " + wrong.size() + " wrong " + wrong.stream().limit(20).toList());
		t.assertTrue(n > 1000 && wrong.isEmpty(), wrong.size() + " unknown blocks or items, first: " + wrong.stream().limit(5).toList());
		t.succeed();
	}

	private static List<String> lines(String f) throws Exception {
		try (var in = PaintingTest.class.getResourceAsStream("/strangers-test/" + f)) { return new String(in.readAllBytes(), StandardCharsets.UTF_8).lines().filter(q -> !q.isBlank()).toList(); }
	}

	private ServerLevel level; private World w; private Painter painter; private MinecraftServer server;
	private int cx, cz; private BlockPos hole; private BlockState was; private long t0; private int waited;

	@GameTest(maxTicks = 100000) public void blocksAndHistoryAgree(GameTestHelper t) {
		server = t.getLevel().getServer();
		level = server.getLevel(ResourceKey.create(Registries.DIMENSION, TwoStrangers.id("test")));
		t.assertTrue(level != null, "the test level with our generator is missing");
		w = TwoStrangers.world(server);
		t.assertTrue(w != null, "no history is running");
		Deque<BooleanSupplier> steps = new ArrayDeque<>();
		CompletableFuture<?>[] job = new CompletableFuture<?>[1];
		step(steps, () -> { Rule.speed(server, 0); job[0] = Rule.skip(server, 80, p -> {}); t0 = System.nanoTime(); });
		wait(steps, t, "80 years", () -> job[0].isDone());
		step(steps, () -> {
			Snapshot s = w.snapshot();
			Snapshot.Town big = s.towns().stream().max(java.util.Comparator.comparingInt(Snapshot.Town::pop)).orElseThrow();
			say("80 years in " + (System.nanoTime() - t0) / 1000000 + " ms: year " + s.year() + ", " + s.people() + " people, " + s.towns().size() + " towns, biggest " + big.name() + " " + big.pop());
			cx = Math.max(R, Math.min(95 - R, big.x())); cz = Math.max(R, Math.min(95 - R, big.z()));
			hold(true); painter = TwoStrangers.painter(server); painter = null; t0 = System.nanoTime();
		});
		wait(steps, t, "chunks to generate and settle", this::settled);
		step(steps, () -> { say((2 * R + 1) * (2 * R + 1) + " chunks drawn in " + (System.nanoTime() - t0) / 1000000 + " ms"); compare(t, "freshly made"); });
		step(steps, () -> { // the present moves on under loaded chunks
			painter.show = false; job[0] = Rule.skip(server, 30, p -> {}); });
		wait(steps, t, "30 years", () -> job[0].isDone());
		wait(steps, t, "repainting", this::settled);
		step(steps, () -> { compare(t, "after 30 years"); measure("30 years of repainting"); light(t); });
		step(steps, () -> { // with the show on, and history running at a year a second
			painter.show = true; TwoStrangers.camera(null, 0, 0, 0); Rule.speed(server, 12); waited = 0; });
		wait(steps, t, "a running history", () -> ++waited > 400);
		step(steps, () -> Rule.speed(server, 0));
		wait(steps, t, "repainting", this::settled);
		step(steps, () -> { compare(t, "after running"); measure("a year a second"); });
		step(steps, () -> { // a hole, a pillar and a flood
			int x = cx * 16 + 5, z = cz * 16 + 5, y = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) - 1;
			hole = new BlockPos(x, y, z); was = level.getBlockState(hole);
			for (int d = 0; d < 4; d++) level.setBlock(hole.below(d), Blocks.AIR.defaultBlockState(), 3);
			level.setBlock(hole.above(3), Blocks.WATER.defaultBlockState(), 3);
			level.setBlock(hole.offset(16, 9, 0), Blocks.GOLD_BLOCK.defaultBlockState(), 3);
			waited = 0; });
		wait(steps, t, "a while", () -> ++waited > 150);
		wait(steps, t, "the repair", this::settled);
		step(steps, () -> { compare(t, "after vandalism"); if (level.getBlockState(hole) != was) t.fail("the hole is still a hole"); });
		step(steps, () -> hold(false));
		wait(steps, t, "chunks to unload", () -> level.getChunkSource().getChunkNow(cx, cz) == null);
		step(steps, () -> job[0] = Rule.skip(server, 15, p -> {}));
		wait(steps, t, "15 years", () -> job[0].isDone());
		step(steps, () -> hold(true));
		wait(steps, t, "chunks to come back and settle", this::settled);
		step(steps, () -> compare(t, "unloaded for 15 years"));
		step(steps, () -> chests(t));
		step(steps, () -> { painter.show = false; Rule.anew(server, 4242); w = TwoStrangers.world(server); job[0] = w.ready(); });
		wait(steps, t, "two new strangers", () -> job[0].isDone());
		wait(steps, t, "a new land", this::settled);
		step(steps, () -> { compare(t, "in a new world"); if (!States.bad.isEmpty()) t.fail("unknown blocks: " + States.bad.keySet().stream().limit(8).toList()); });
		step(steps, () -> { hold(false); t.succeed(); });
		t.onEachTick(() -> { if (!steps.isEmpty() && steps.peek().getAsBoolean()) steps.poll(); });
	}

	private static void say(String s) { System.out.println("[strangers-test] " + s); }
	private static void step(Deque<BooleanSupplier> q, Runnable r) { q.add(() -> { r.run(); return true; }); }
	private static void wait(Deque<BooleanSupplier> q, GameTestHelper t, String what, BooleanSupplier done) {
		long[] from = new long[1];
		q.add(() -> {
			if (from[0] == 0) from[0] = System.nanoTime();
			if (done.getAsBoolean()) return true;
			if (System.nanoTime() - from[0] > 200_000_000_000L) t.fail("gave up waiting for " + what);
			return false;
		});
	}

	private void hold(boolean on) { for (int z = -R; z <= R; z++) for (int x = -R; x <= R; x++) level.setChunkForced(cx + x, cz + z, on); }

	private boolean settled() {
		painter = TwoStrangers.painter(server);
		if (painter == null) return false;
		for (int z = -R; z <= R; z++) for (int x = -R; x <= R; x++) if (level.getChunkSource().getChunkNow(cx + x, cz + z) == null || !painter.settled(cx + x + (cz + z) * 96)) return false;
		return true;
	}

	/** Every block of every loaded chunk against a fresh drawing of the same tile. Fence joins at chunk edges are allowed to differ, that is what they are for. */
	private void compare(GameTestHelper t, String when) {
		int off = 0, all = 0; String first = "";
		for (int z = -R; z <= R; z++) for (int x = -R; x <= R; x++) {
			Image m = TwoStrangers.image(cx + x, cz + z).join();
			LevelChunk c = level.getChunk(cx + x, cz + z);
			BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
			for (int y = 0; y < 256; y++) for (int k = 0; k < 256; k++) {
				int lx = k & 15, lz = k >> 4;
				BlockState is = c.getBlockState(p.set(c.getPos().getMinBlockX() + lx, y, c.getPos().getMinBlockZ() + lz)), be = m.at(lx, y, lz);
				all++;
				if (is == be || (lx == 0 || lz == 0 || lx == 15 || lz == 15) && is.getBlock() == be.getBlock()) continue;
				if (off++ == 0) first = p.toShortString() + " is " + is + ", should be " + be;
			}
		}
		say(when + ": " + all + " blocks compared, " + off + " differ " + first);
		if (off > 0) t.fail(when + ": " + off + " blocks differ, first " + first);
	}

	private void measure(String what) {
		double[] q = painter.timing();
		say(String.format("%s: painter avg %.3f ms, p95 %.2f, p99 %.2f, worst %.2f; painted %d chunks, %d blocks, %d shows, %d repairs", what, q[0], q[1], q[2], q[3], painter.painted, painter.blocks, painter.shows, painter.repairs));
	}

	/** Open sky is bright, and lamps shine, after all that repainting. */
	private void light(GameTestHelper t) {
		int dark = 0, dim = 0, lamps = 0, n = 0; String first = "";
		BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
		for (int z = -(R - 1) * 16; z < R * 16; z++) for (int x = -(R - 1) * 16; x < R * 16; x++) {
			int bx = cx * 16 + x, bz = cz * 16 + z, top = level.getHeight(Heightmap.Types.WORLD_SURFACE, bx, bz);
			n++;
			if (level.getBrightness(LightLayer.SKY, p.set(bx, top, bz)) != 15) { if (dark++ == 0) first = p.toShortString(); }
			for (int y = top; y > top - 20 && y > 0; y--) { int e = level.getBlockState(p.set(bx, y, bz)).getLightEmission(); if (e > 0) { lamps++; if (level.getBrightness(LightLayer.BLOCK, p) < e) dim++; } }
		}
		say("light: " + n + " columns, " + dark + " dark under open sky " + first + ", " + lamps + " lamps, " + dim + " of them dim");
		if (dark > 0 || dim > 0) t.fail("light is wrong: " + dark + " dark columns, " + dim + " dim lamps");
	}

	private void chests(GameTestHelper t) {
		int boxes = 0, full = 0, stacks = 0;
		Chests c = TwoStrangers.chests(server);
		for (int z = -R; z <= R; z++) for (int x = -R; x <= R; x++) {
			c.fillNow(w, cx + x + (cz + z) * 96);
			for (BlockEntity b : level.getChunk(cx + x, cz + z).getBlockEntities().values()) if (b instanceof BaseContainerBlockEntity q && b.getBlockState().is(Blocks.CHEST)) { boxes++; int k = 0; for (int s = 0; s < q.getContainerSize(); s++) if (!q.getItem(s).isEmpty()) k++; if (k > 0) full++; stacks += k; }
		}
		say("chests: " + boxes + ", with something in: " + full + ", stacks " + stacks);
		if (boxes > 0 && full == 0) t.fail("every chest is empty");
	}
}
