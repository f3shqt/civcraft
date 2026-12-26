package twostrangers.core;

import java.nio.file.Path;

/** How a world is run. folder is where its history is kept (made when missing); null means it is never written. */
public final class Options {
	/** Where the save lives. */
	public final Path folder;
	/** Seconds between saves while time is passing. 0 = only when asked, and on close. */
	public int autosaveSeconds = 300;
	/** Milliseconds of history run in one go before anybody waiting gets a turn. */
	public int sliceMs = 12;
	/** At most this many seconds of owed time are made up when the machine falls behind; the rest is let go. */
	public double catchUpSeconds = 10;
	/** Another bundle to run instead of the one inside the jar. For tests. */
	public Path bundle;
	/** Look for tiles that changed. Turn off for tests that only need the history. */
	public boolean watchTiles = true;

	public Options(Path folder) { this.folder = folder; }
	public Options autosave(int seconds) { autosaveSeconds = seconds; return this; }
	public Options bundle(Path file) { bundle = file; return this; }
	public Options watchTiles(boolean on) { watchTiles = on; return this; }
}
