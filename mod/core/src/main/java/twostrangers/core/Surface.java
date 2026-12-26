package twostrangers.core;

/** Top visible block of every column in one tile (16 x 16), for fast Civ-style full-island 1x1 LoD streaming. Read only. */
public final class Surface {
	/** Tile number, tx + tz * 96. */
	public final int i;
	/** Hash of the City.sig this was built from. */
	public final long sig;
	/** Highest visible block Y per column c = dx + dz * 16. */
	public final short[] y;
	/** Interned Minecraft block state id (via World.names()) of the top visible block per column. */
	public final short[] mc;

	Surface(int i, long sig, short[] y, short[] mc) {
		this.i = i; this.sig = sig; this.y = y; this.mc = mc;
	}
}
