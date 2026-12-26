package twostrangers.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CrossCollisionBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.levelgen.Heightmap;

/** Fences, panes and garden walls hold hands across the edge between two chunks. The city works one tile at a time, so this is the only place that can see both sides. */
final class Joins {
	private Joins() {}
	static boolean joins(Block b) { return b instanceof CrossCollisionBlock || b instanceof WallBlock; }
	static boolean edge(int x, int z) { return x == 0 || z == 0 || x == 15 || z == 15; }

	private static LevelChunk near(ServerLevel level, LevelChunk c, int dx, int dz) { return level.getChunkSource().getChunkNow(c.getPos().x() + dx, c.getPos().z() + dz); }

	static void after(ServerLevel level, LevelChunk c) {
		LevelChunk e = near(level, c, 1, 0), w = near(level, c, -1, 0), s = near(level, c, 0, 1), n = near(level, c, 0, -1);
		for (int k = 0; k < 16; k++) {
			if (w != null) { column(level, c, 0, k); column(level, w, 15, k); }
			if (e != null) { column(level, c, 15, k); column(level, e, 0, k); }
			if (n != null) { column(level, c, k, 0); column(level, n, k, 15); }
			if (s != null) { column(level, c, k, 15); column(level, s, k, 0); }
		}
	}

	private static void column(ServerLevel level, LevelChunk c, int x, int z) {
		// corners look at two neighbours: leave them until both are here
		if ((x == 0 || x == 15) && (z == 0 || z == 15) && (near(level, c, x == 0 ? -1 : 1, 0) == null || near(level, c, 0, z == 0 ? -1 : 1) == null)) return;
		int top = c.getHeight(Heightmap.Types.WORLD_SURFACE, x, z);
		BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
		int bx = c.getPos().getMinBlockX() + x, bz = c.getPos().getMinBlockZ() + z;
		for (int y = top, deep = 0; y > 1 && deep < 40; y--, deep++) {
			BlockState s = c.getBlockState(p.set(bx, y, bz));
			if (s == States.STONE || s == States.DIRT) return;
			if (!joins(s.getBlock())) continue;
			BlockState j = Block.updateFromNeighbourShapes(s, level, p);
			if (j != s && j.getBlock() == s.getBlock()) level.setBlock(p, j, Painter.FLAGS);
		}
	}
}
