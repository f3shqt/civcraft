package twostrangers.world;

import java.util.Arrays;
import net.minecraft.world.level.block.state.BlockState;
import twostrangers.core.Names;
import twostrangers.core.Tile;

/** What one chunk should look like: everything the city says stands in one tile, as real blocks. Never changes once made, so any thread may read it. */
public final class Image {
	public static final int SEA = 62;
	public final int i;
	/** The signature of the piece of history this was made from. */
	public final long sig;
	/** Below y0 is plain stone, from y1 up is plain air. */
	public final int y0, y1;
	private final BlockState[] v;
	/** The highest solid ground per column, for spawning and for biomes. */
	public final short[] ground;
	public final String[] top;

	private Image(int i, long sig, int y0, int y1, BlockState[] v, short[] ground, String[] top) {
		this.i = i; this.sig = sig; this.y0 = y0; this.y1 = y1; this.v = v; this.ground = ground; this.top = top;
	}

	public BlockState at(int x, int y, int z) {
		if (y >= y1) return States.AIR;
		if (y <= 0) return States.BEDROCK;
		return y < y0 ? States.STONE : v[(y - y0) << 8 | z << 4 | x];
	}

	public static Image of(Tile t, Names names) {
		int lo = 255, hi = SEA + 1;
		for (int c = 0; c < 256; c++) { lo = Math.min(lo, t.ground[c]); hi = Math.max(hi, Math.max(t.ground[c], t.wl == null ? 0 : t.wl[c]) + 1); }
		for (int k = 0; k < t.n; k++) { hi = Math.max(hi, t.y[k] + 1); lo = Math.min(lo, t.y[k]); }
		int y0 = Math.max(1, Math.min(lo - 3, 250)), y1 = Math.min(256, hi);
		BlockState[] v = new BlockState[(y1 - y0) << 8];
		Arrays.fill(v, States.AIR);
		BlockState under = States.of(names.get(t.underMc));
		String[] top = new String[256];
		for (int c = 0; c < 256; c++) {
			int g = Math.max(1, Math.min(254, t.ground[c]));
			for (int y = y0; y < g; y++) v[(y - y0) << 8 | c] = y >= g - 3 ? under : States.STONE;
			top[c] = names.get(t.topMc[c]);
			v[(g - y0) << 8 | c] = States.of(top[c]);
			int w = t.water != null && t.water[c] ? (t.wl != null && t.wl[c] > 0 ? t.wl[c] : SEA) : -1;
			for (int y = g + 1; y <= w && y < y1; y++) v[(y - y0) << 8 | c] = States.WATER;
		}
		int x0 = (t.i % 96) << 4, z0 = (t.i / 96) << 4;
		for (int k = 0; k < t.n; k++) {
			int x = t.x[k] - x0, y = t.y[k], z = t.z[k] - z0;
			if (x < 0 || z < 0 || x > 15 || z > 15 || y < y0 || y >= y1) continue;
			int at = (y - y0) << 8 | z << 4 | x;
			BlockState s = States.of(names.get(t.mc[k]));
			v[at] = v[at] == States.WATER ? States.wet(s) : s;
		}
		return new Image(t.i, t.sig, y0, y1, v, t.ground, top);
	}

	private static volatile Image sea;
	/** Beyond the edge of the map: open water, sand under it, and nobody. */
	public static Image sea() {
		Image s = sea;
		if (s != null) return s;
		int bed = 46;
		BlockState[] v = new BlockState[(SEA + 1 - (bed - 3)) << 8];
		short[] ground = new short[256];
		String[] top = new String[256];
		for (int k = 0; k < v.length; k++) v[k] = (k >> 8) + bed - 3 <= bed ? States.SAND : States.WATER;
		for (int c = 0; c < 256; c++) { ground[c] = (short) bed; top[c] = "minecraft:sand"; }
		return sea = new Image(-1, 1, bed - 3, SEA + 1, v, ground, top);
	}
}
