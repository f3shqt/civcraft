package twostrangers.world;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.LevelChunk;

/**
 * Building work that somebody is near enough to watch: the old goes, the new comes up a layer at a time behind scaffolding, and the scaffolding comes down.
 * Only theatre. When it ends, or is cut short, the painter compares every block with the history as usual.
 */
final class Rising {
	private record Step(int at, int x, int y, int z, BlockState b) {}
	private static final int DOWN = 16, LEAST = 14;
	static final BlockState SCAFFOLD = Blocks.SCAFFOLDING.defaultBlockState().setValue(BlockStateProperties.STABILITY_DISTANCE, 0);
	private final List<Step> steps;
	private int next, t;

	private Rising(List<Step> steps) { this.steps = steps; }

	private static boolean solid(BlockState b) { return !b.isAir() && !b.getCollisionShape(net.minecraft.world.level.EmptyBlockGetter.INSTANCE, net.minecraft.core.BlockPos.ZERO).isEmpty(); }

	/** Null when the change is too small to make a show of. */
	static Rising plan(LevelChunk c, Image m, int seed) {
		int lo = 999, hi = 0, added = 0;
		int cx = c.getPos().getMinBlockX(), cz = c.getPos().getMinBlockZ();
		List<int[]> on = new ArrayList<>(), off = new ArrayList<>();
		net.minecraft.core.BlockPos.MutableBlockPos p = new net.minecraft.core.BlockPos.MutableBlockPos();
		int top = Math.max(m.y1, 0);
		for (int s = c.getSections().length - 1; s >= 0; s--) if (!c.getSections()[s].hasOnlyAir()) { top = Math.max(top, (s + 1) << 4); break; }
		for (int y = m.y0; y < top; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
			BlockState is = c.getBlockState(p.set(cx + x, y, cz + z)), be = m.at(x, y, z);
			if (is == be) continue;
			if (!be.isAir()) {
				on.add(new int[] { x, y, z });
				if (solid(be) && y > m.ground[z << 4 | x]) { added++; lo = Math.min(lo, y); hi = Math.max(hi, y); }
			}
			if (!is.isAir() && be.isAir()) off.add(new int[] { x, y, z });
		}
		if (added < LEAST || hi - lo < 1) return null;
		int each = Math.max(3, Math.min(10, 200 / (hi - lo + 1)));
		List<Step> steps = new ArrayList<>();
		for (int[] q : off) steps.add(new Step(Math.max(0, DOWN - (q[1] - m.y0) / 4), q[0], q[1], q[2], States.AIR));
		boolean[] wall = new boolean[256];
		for (int[] q : on) {
			int at = DOWN + Math.max(0, q[1] - lo + 1) * each + (q[0] * 7 + q[2] * 3 & 3);
			steps.add(new Step(at, q[0], q[1], q[2], m.at(q[0], q[1], q[2])));
			if (q[1] >= lo && solid(m.at(q[0], q[1], q[2]))) wall[q[2] << 4 | q[0]] = true;
		}
		int end = DOWN + (hi - lo + 3) * each;
		for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
			if (wall[z << 4 | x] || ((x * 5 + z * 3 + seed) & 3) == 0) continue;
			boolean beside = x > 0 && wall[z << 4 | x - 1] || x < 15 && wall[z << 4 | x + 1] || z > 0 && wall[z - 1 << 4 | x] || z < 15 && wall[z + 1 << 4 | x];
			if (!beside) continue;
			for (int y = m.ground[z << 4 | x] + 1; y <= hi; y++) {
				if (!m.at(x, y, z).isAir()) break;
				steps.add(new Step(DOWN + Math.max(0, y - lo) * each, x, y, z, SCAFFOLD));
				steps.add(new Step(end + (hi - y), x, y, z, States.AIR));
			}
		}
		steps.sort(Comparator.comparingInt(Step::at));
		return new Rising(steps);
	}

	/** False when the work is done. */
	boolean tick(Painter painter, Painter.Slot s) {
		for (; next < steps.size() && steps.get(next).at <= t; next++) { Step q = steps.get(next); painter.put(s, q.x, q.y, q.z, q.b); }
		t++;
		return next < steps.size();
	}
}
