package twostrangers.core;

/** Everything standing in one tile (16 x 16 columns), ready to paint. Read only. Column c = dx + dz * 16. Names are numbers into World.names(); read them with & 0xffff through Names.get. */
public final class Tile {
	/** Tile number, tx + tz * 96. */
	public final int i;
	/** Hash of the City.sig this was built from; compare with World.sig(i). */
	public final long sig;
	/** Top solid block of each column, its material and its Minecraft block state. */
	public final short[] ground, top, topMc;
	public final short under, underMc;
	/** Columns with water over the ground, or null. wl = top water block per column, -999 where dry, or null when it is 62 everywhere. */
	public final boolean[] water;
	public final short[] wl;
	/** Blocks: world coordinates, material, shape number, turn, cloth colour 0xrrggbb or -1, door wood (0 none), full Minecraft block state. */
	public final int n;
	public final short[] x, y, z, mat, door, mc;
	public final byte[] shape, rot;
	public final int[] rgb;
	/** Shapes by number, as in the contract. */
	public static final String[] SHAPES = { "", "st", "so", "si", "sl", "fe", "pl", "la", "x", "do", "fl", "lo", "wa" };

	Tile(int i, long sig, short[] ground, short[] top, short[] topMc, short under, short underMc, boolean[] water, short[] wl, int n, short[] x, short[] y, short[] z, short[] mat, short[] door, short[] mc, byte[] shape, byte[] rot, int[] rgb) {
		this.i = i; this.sig = sig; this.ground = ground; this.top = top; this.topMc = topMc; this.under = under; this.underMc = underMc; this.water = water; this.wl = wl; this.n = n;
		this.x = x; this.y = y; this.z = z; this.mat = mat; this.door = door; this.mc = mc; this.shape = shape; this.rot = rot; this.rgb = rgb;
	}
}
