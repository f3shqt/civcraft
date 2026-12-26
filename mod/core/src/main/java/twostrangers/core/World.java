package twostrangers.core;

import static twostrangers.core.Js.*;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.locks.LockSupport;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

/** One history, living on a thread of its own. Every method may be called from any thread. None of them wait, except close(). Futures finish on the world's thread, so do little in their callbacks. */
public final class World implements AutoCloseable {
	public static final int W = 96, N = W * W;
	private static final int EVENTS = 6000, TILES = 400;
	private static final Names NAMES = new Names();
	private interface Job<T> { T run() throws Exception; }

	private final Options opt;
	private final Thread thread, watchThread;
	private final Object bell = new Object();
	private final ConcurrentLinkedDeque<Runnable> asked = new ConcurrentLinkedDeque<>();
	private final ConcurrentLinkedDeque<CompletableFuture<?>> open = new ConcurrentLinkedDeque<>();
	private final ConcurrentLinkedDeque<CompletableFuture<Void>> pendingSaves = new ConcurrentLinkedDeque<>();
	private final java.util.concurrent.atomic.AtomicInteger sideQueued = new java.util.concurrent.atomic.AtomicInteger();
	private final ExecutorService side;
	private final List<Consumer<String>> ears = new java.util.concurrent.CopyOnWriteArrayList<>();
	private final CompletableFuture<World> ready = new CompletableFuture<>();
	private final Timings timings = new Timings();
	private final AtomicLongArray sigs = new AtomicLongArray(N);
	private final java.util.concurrent.ConcurrentHashMap<Integer, Boolean> changed = new java.util.concurrent.ConcurrentHashMap<>();
	private final ExecutorService disk;
	private volatile int seed;

	private volatile boolean closing, saveWanted, focusNew, keepBackup;
	private volatile double speed;
	private volatile Snapshot snap;
	private volatile byte[] terrain;
	private volatile Far far;
	private volatile Event[] events = {};
	private volatile String trouble;
	private volatile long busySince;
	private volatile String busyWith = "";
	private volatile int[] focus = {};

	// world's thread only
	private Js js;
	private Read read;
	private Function step, sig, farOf, calm;
	private long rev;
	private int lastEvent;
	private byte[] good; // the last save that is known to be whole, packed
	private int goodMonth, failedMonth = -1;
	private volatile boolean dirty, calmOn, snapDue;
	private long snapAt, savedAt = System.nanoTime();
	private int scan;
	private volatile int scanLeft;
	private short[] farY; private int[] farRgb; private String[] farKind; private int farRev; private boolean farDirty;
	private final ArrayDeque<Skip> skips = new ArrayDeque<>();
	private final java.util.LinkedHashMap<Integer, Tile> kept = new java.util.LinkedHashMap<>(64, .75f, true) { @Override protected boolean removeEldestEntry(java.util.Map.Entry<Integer, Tile> e) { return size() > TILES; } };

	private static final class Skip { int left, all; DoubleConsumer tell; CompletableFuture<Snapshot> done; }

	// ---------- opening ----------

	/** A new world: two strangers on a shore. */
	public static World create(Options o, int seed) { return new World(o, seed, null); }
	public static World create(Options o, long seed) { return create(o, (int) ((seed ^ seed >>> 32) & 0x7fffffff)); }
	/** The world kept in this folder. A damaged newest save falls back to the one before, and says so through onError and Snapshot.trouble. */
	public static World load(Options o, Path folder) throws IOException { SaveFile.Data d = SaveFile.read(folder); return new World(o, d.seed(), d); }
	public static World load(Options o) throws IOException { return load(o, o.folder); }
	public static boolean exists(Path folder) { return folder != null && SaveFile.exists(folder); }

	private World(Options o, int seed, SaveFile.Data from) {
		opt = o; this.seed = seed;
		disk = Executors.newSingleThreadExecutor(r -> { Thread t = new Thread(r, "Two Strangers disk"); t.setDaemon(true); return t; });
		side = Executors.newFixedThreadPool(2, r -> { Thread t = new Thread(null, r, "Two Strangers aside", 64 << 20); t.setDaemon(true); t.setPriority(Thread.MIN_PRIORITY + 1); return t; });
		thread = new Thread(null, () -> live(from), "Two Strangers history", 64 << 20);
		thread.setDaemon(true);
		thread.setPriority(Math.max(Thread.MIN_PRIORITY, Thread.NORM_PRIORITY - 1)); // the picture comes first
		thread.start();
		watchThread = new Thread(this::watch, "Two Strangers watch"); watchThread.setDaemon(true); watchThread.start();
	}

	/** Finishes when the first snapshot and the terrain are there; fails when the world could not be opened. */
	public CompletableFuture<World> ready() { return ready; }
	public int seed() { return seed; }

	// ---------- what is known already: never waits ----------

	/** The newest picture of the world, or null before ready(). */
	public Snapshot snapshot() { return snap; }
	/** Sim.ter().type for all 9216 tiles, or null before ready(). Read only. */
	public byte[] terrain() { return terrain; }
	/** The map from far away, or null until it has been drawn once. */
	public Far far() { return far; }
	/** Latest known hash of City.sig(i); 0 = not looked at yet. */
	public long sig(int i) { return i < 0 || i >= N ? 0 : sigs.get(i); }
	/** True while signatures are still catching up after a change or speed switch. */
	public boolean scanning() { return scanLeft > 0 || (calm != null && calmOn != (skipping >= 0 || speed >= 2.5)); }
	public Names names() { return NAMES; }
	public Timings timings() { return timings; }
	/** Tiles whose look changed since they were last drained, at most max. A hint: sig(i) is the truth. */
	public int[] drainChanged(int max) {
		int[] o = new int[Math.min(max, N)];
		int n = 0;
		for (Integer i : changed.keySet()) { if (n >= o.length) break; if (changed.remove(i) != null) o[n++] = i; }
		return java.util.Arrays.copyOf(o, n);
	}
	/** Events after this id, oldest first, at most max of them (the newest are kept when there are more). */
	public List<Event> eventsSince(int id, int max) {
		Event[] e = events;
		int from = e.length;
		while (from > 0 && e[from - 1].id() > id && e.length - from < max) from--;
		return List.of(java.util.Arrays.copyOfRange(e, from, e.length));
	}
	/** Called with one plain sentence when something goes wrong. */
	public void onError(Consumer<String> ear) { ears.add(ear); String t = trouble; if (t != null) ear.accept(t); }

	// ---------- time ----------

	/** Months per second, 0 = stop. */
	public void speed(double monthsPerSecond) { speed = Double.isFinite(monthsPerSecond) ? Math.max(0, monthsPerSecond) : 0; ring(); }
	public double speed() { return speed; }
	/** Run this many months as fast as they go. progress gets 0..1. Tiles and people are still served meanwhile. Skips queue up. */
	public CompletableFuture<Snapshot> skip(int months, DoubleConsumer progress) {
		Skip s = new Skip();
		s.left = s.all = Math.max(0, months); s.tell = progress; s.done = track(new CompletableFuture<>());
		if (!s.done.isDone()) { asked.add(() -> skips.add(s)); ring(); }
		return s.done;
	}
	/** Stop skipping where it is now. The futures finish with the world as it stands. */
	public void stopSkip() { asked.addFirst(() -> { for (Skip s : skips) s.left = 0; }); ring(); }
	/** Tiles near the players: looked at first when the world has changed. */
	public void focus(int[] tiles) { focus = tiles == null ? new int[0] : tiles.clone(); focusNew = true; ring(); }

	// ---------- asking ----------

	public CompletableFuture<Tile> tile(int i) { return ask("tile", () -> { if (i < 0 || i >= N) throw new IllegalArgumentException("no tile " + i); long s = look(i); Tile t = kept.get(i); if (t != null && t.sig == s) return t; t = read.tile(i, s); kept.put(i, t); return t; }); }
	/** Top-surface 1x1 snapshots for a batch of tiles, computed off-thread for Civ-style full-island LoD. */
	public CompletableFuture<List<Surface>> surfaces(int[] tiles) {
		int[] q = tiles == null ? new int[0] : tiles.clone();
		return ask("snap", () -> {
			List<Surface> out = new ArrayList<>(q.length);
			for (int i : q) if (i >= 0 && i < N) out.add(read.surface(i, look(i)));
			return out;
		});
	}
	/** People standing in these tiles (null = everybody) at this second of the city's clock. */
	public CompletableFuture<List<Person>> people(int[] tiles, double clock) { int[] q = tiles == null ? null : tiles.clone(); return ask("people", () -> read.people(q, clock)); }
	/** The same, with everything Life says about them, as JSON. */
	public CompletableFuture<String> peopleJson(int[] tiles, double clock) { return call("City.people", "[{\"i\":" + (tiles == null ? "null" : java.util.Arrays.toString(tiles)) + ",\"clock\":" + clock + "}]"); }
	/** City.info: what is this block and why is it there. JSON, "null" when nothing. */
	public CompletableFuture<String> info(int bx, int by, int bz) { return ask("info", () -> str(js.bridge("info", bx, by, bz))); }
	/** Pages.page(kind, arg) as JSON. arg is JSON or null. */
	public CompletableFuture<String> page(String kind, String argJson) { return ask("page", () -> str(js.bridge("page", kind, argJson))); }
	/** Pages.act(verb, arg): may change the world. */
	public CompletableFuture<String> act(String verb, String argJson) { return ask("act", () -> { String s = str(js.bridge("act", verb, argJson)); touched(); return s; }); }
	/** Any function by name, such as "Sim.mod.gods.info.person" or "Chests.at". argsJson is a JSON list of arguments, or null. */
	public CompletableFuture<String> call(String path, String argsJson) { return ask("call", () -> str(js.bridge("call", path, argsJson))); }
	/** One of Sim.power on a tile. Gives the sentence to show. */
	public CompletableFuture<String> nudge(String kind, int tile) { return ask("nudge", () -> { String s = str(js.bridge("nudge", kind, tile)); touched(); return s; }); }

	/** What if you had not? The last nudge undone, compared this many years from now, in a world of its own on a thread of its own. JSON as gods.without gives it. Cancel the future to stop it. */
	public CompletableFuture<String> without(int years, DoubleConsumer progress) {
		CompletableFuture<String> out = track(new CompletableFuture<>());
		ask("copy", () -> new String[] { str(js.bridge("last")), text() }).whenComplete((q, e) -> {
			if (e != null) { out.completeExceptionally(e); return; }
			if (q[0] == null) { out.completeExceptionally(new IllegalStateException("Nothing has been nudged yet.")); return; }
			aside(out, "Two Strangers without you", b -> {
				b.sim("load", q[1]);
				b.bridge("without", q[0], years, function(a -> { if (a[0] instanceof CharSequence) out.complete(a[0].toString()); else out.completeExceptionally(new IllegalStateException(String.valueOf(a[1]))); }), function(a -> { if (progress != null) progress.accept(num(a[0], 0)); }));
				while (!out.isDone() && !closing && Context.toBoolean(b.bridge("pump"))) { }
				if (!out.isDone()) out.completeExceptionally(new CancellationException(closing ? "The world was closed." : "It stopped before the end."));
			});
		});
		return out;
	}
	public CompletableFuture<String> without(int years) { return without(years, null); }
	/** Call a function in a copy of the world on its own thread, after running the copy on for some months. The real world never notices. */
	public CompletableFuture<String> aside(int months, String path, String argsJson) {
		CompletableFuture<String> out = track(new CompletableFuture<>());
		ask("copy", this::text).whenComplete((q, e) -> {
			if (e != null) { out.completeExceptionally(e); return; }
			aside(out, "Two Strangers aside", b -> { b.sim("load", q); b.bridge("begin"); Function f = b.simFunction("step"); for (int k = 0; k < months && !out.isDone() && !closing; k++) b.run(f); if (!out.isDone() && !closing) out.complete(str(b.bridge("call", path, argsJson))); else if (!out.isDone()) out.completeExceptionally(new CancellationException("The world was closed.")); });
		});
		return out;
	}
	private void aside(CompletableFuture<String> out, String name, Consumer<Js> work) {
		if (closing) { out.completeExceptionally(new CancellationException("The world is closed.")); return; }
		if (sideQueued.incrementAndGet() > 8) { sideQueued.decrementAndGet(); out.completeExceptionally(new IllegalStateException("Already working out too many questions.")); return; }
		try {
			side.execute(() -> {
				String prev = Thread.currentThread().getName();
				Thread.currentThread().setName(name);
				try {
					if (closing || out.isDone()) { out.completeExceptionally(new CancellationException("The world is closed.")); return; }
					try (Js b = new Js(Js.code(opt.bundle))) { work.accept(b); }
				} catch (Throwable x) { out.completeExceptionally(x); }
				finally { Thread.currentThread().setName(prev); sideQueued.decrementAndGet(); }
			});
		} catch (java.util.concurrent.RejectedExecutionException e) {
			sideQueued.decrementAndGet();
			out.completeExceptionally(new CancellationException("The world is closed."));
		}
	}
	private static BaseFunction function(Consumer<Object[]> f) { return new BaseFunction() { @Override public Object call(Context cx, Scriptable s, Scriptable self, Object[] a) { f.accept(a); return null; } }; }

	// ---------- saving ----------

	/** Written beside the old file and swapped in when whole. Fails, and leaves the old file alone, when the world is in trouble. */
	public CompletableFuture<Void> save() {
		CompletableFuture<Void> out = new CompletableFuture<>();
		if (closing) { out.completeExceptionally(new CancellationException("The world is closed.")); return out; }
		pendingSaves.add(out);
		saveWanted = true;
		asked.add(() -> {
			if (out.isDone()) return;
			try { timed("save", () -> { store(out); return null; }); }
			catch (Throwable e) { pendingSaves.remove(out); out.completeExceptionally(e); }
		});
		ring();
		return out;
	}
	/** The whole save as the web page would write it. */
	public CompletableFuture<String> json() { return ask("json", this::text); }

	/** Saves, stops the thread and waits for both, at most a minute. Whatever was still being asked fails. */
	@Override public void close() {
		if (!closing) { closing = true; ring(); }
		LockSupport.unpark(watchThread);
		side.shutdownNow();
		if (Thread.currentThread() == thread) return;
		try { thread.join(60000); disk.awaitTermination(30, TimeUnit.SECONDS); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
	}

	// ================================================================ the world's thread

	private <T> CompletableFuture<T> track(CompletableFuture<T> f) {
		if (closing) { f.completeExceptionally(new CancellationException("The world is closed.")); return f; }
		open.add(f);
		f.whenComplete((v, e) -> open.remove(f));
		if (closing) f.completeExceptionally(new CancellationException("The world is closed."));
		return f;
	}
	private <T> CompletableFuture<T> ask(String what, Job<T> job) {
		CompletableFuture<T> f = track(new CompletableFuture<>());
		if (f.isDone()) return f;
		asked.add(() -> {
			if (f.isDone()) return;
			T v;
			try { v = timed(what, job); }
			catch (Throwable e) { f.completeExceptionally(e); return; }
			f.complete(v);
		});
		ring();
		return f;
	}
	private <T> T timed(String what, Job<T> job) throws Exception {
		long t = System.nanoTime();
		busyWith = what; busySince = t;
		try { return job.run(); } finally { busySince = 0; timings.add(what, System.nanoTime() - t); }
	}
	private void ring() { synchronized (bell) { bell.notifyAll(); } }
	private void complain(String m) { trouble = m; snapDue = true; for (Consumer<String> e : ears) try { e.accept(m); } catch (RuntimeException x) { /* an ear's own problem */ } }

	private void live(SaveFile.Data from) {
		try {
			Js.Code code = timed("compile", () -> Js.code(opt.bundle));
			if (from != null) {
				keepBackup = from.fromBackup();
				final String firstJson = from.json();
				try { timed("open", () -> { open(code, firstJson); return null; }); }
				catch (ScriptFault f) {
					if (from.fromBackup() || opt.folder == null) throw f;
					SaveFile.Data bak = SaveFile.readBackup(opt.folder, f.getMessage());
					from = bak; seed = bak.seed(); keepBackup = true;
					final String bakJson = bak.json();
					timed("open", () -> { open(code, bakJson); return null; });
				}
			} else timed("open", () -> { open(code, null); return null; });
			if (from != null) { good = SaveFile.pack(from.json(), from.seed(), from.months(), from.people()); goodMonth = from.months(); if (from.trouble() != null) complain(from.trouble()); }
			if (!code.slow.isEmpty()) complain("Running slowly: Rhino could not compile " + String.join(", ", code.slow) + ".");
			publish();
			ready.complete(this);
			loop();
		} catch (Throwable e) {
			String m = e instanceof ScriptFault f ? f.getMessage() : String.valueOf(e.getMessage() == null ? e : e.getMessage());
			if (!ready.isDone()) { complain("The world could not be opened: " + m); ready.completeExceptionally(e); }
			else complain("The history stopped: " + m + " The last good save is untouched.");
		} finally {
			closing = true;
			try { if (js != null && ready.isDone() && !ready.isCompletedExceptionally() && (dirty || saveWanted || !pendingSaves.isEmpty()) && opt.folder != null && !broken()) store(null); } catch (Throwable e) { complain("The world could not be saved on closing: " + e.getMessage()); }
			disk.shutdown();
			try { disk.awaitTermination(30, TimeUnit.SECONDS); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
			for (CompletableFuture<Void> f; (f = pendingSaves.poll()) != null; ) f.completeExceptionally(new CancellationException("The world is closed."));
			for (CompletableFuture<?> f : open) f.completeExceptionally(new CancellationException("The world is closed."));
			side.shutdownNow();
			if (js != null) try { js.close(); } catch (RuntimeException e) { /* leaving anyway */ }
			synchronized (bell) { bell.notifyAll(); }
			LockSupport.unpark(watchThread);
		}
	}

	private void open(Js.Code code, String json) {
		if (js != null) js.close();
		js = new Js(code);
		if (json == null) js.sim("create", seed); else js.sim("load", json);
		js.bridge("begin");
		read = new Read(js, NAMES);
		step = js.simFunction("step");
		sig = js.hasCity() ? js.cityFunction("sig") : null; farOf = js.hasCity() ? js.cityFunction("far") : null; calm = js.hasCity() ? js.cityFunction("calm") : null; calmOn = false;
		Scriptable type = obj(obj(js.sim("ter")), "type");
		byte[] t = new byte[N];
		for (int k = 0; k < N; k++) t[k] = (byte) num(type.get(k, type), 0);
		terrain = t;
		lastEvent = 0; events = new Event[0]; kept.clear(); scanLeft = N;
	}

	private void loop() {
		long owedAt = System.nanoTime();
		double owed = 0;
		boolean behind = false;
		while (!closing) {
			// 1. whoever is waiting
			for (Runnable r; !closing && (r = asked.poll()) != null; ) r.run();
			if (closing) break;
			long now = System.nanoTime();
			double sp = speed;
			// 2. time
			if (!skips.isEmpty()) { setCalm(true); skipSome(); owedAt = System.nanoTime(); owed = 0; }
			else if (sp > 0 && !broken()) {
				setCalm(sp >= 2.5);
				owed += (now - owedAt) / 1e9 * sp; owedAt = now;
				double most = Math.max(1, sp * opt.catchUpSeconds);
				boolean late = owed > Math.max(2, sp);
				if (owed > most) owed = most;
				if (late != behind) { behind = late; snapDue = true; }
				if (owed >= 1) { long until = now + opt.sliceMs * 1_000_000L; do { if (!month()) { owed = 0; break; } owed--; } while (owed >= 1 && asked.isEmpty() && !closing && System.nanoTime() < until); }
			} else { setCalm(false); owedAt = now; owed = 0; behind = false; }
			this.behind = behind;
			pump();
			// 3. looking after things
			now = System.nanoTime();
			if (snapDue && now - snapAt > 50_000_000L) publish();
			if (dirty && opt.folder != null && opt.autosaveSeconds > 0 && now - savedAt > opt.autosaveSeconds * 1_000_000_000L && !broken()) try { timed("save", () -> { store(null); return null; }); } catch (Exception e) { savedAt = now; complain("The world could not be saved: " + e.getMessage()); }
			boolean more = skips.isEmpty() && opt.watchTiles && (scanLeft > 0 || focusNew) && asked.isEmpty() && scanSome(6);
			// 4. rest
			if (!closing && asked.isEmpty() && skips.isEmpty() && !more && owed < 1) {
				long wait = snapDue ? 20 : speed > 0 && !broken() ? (long) Math.min(250, Math.max(1, (1 - owed) / speed * 1000)) : 250;
				synchronized (bell) { if (asked.isEmpty() && !closing) try { bell.wait(wait); } catch (InterruptedException e) { closing = true; } }
			}
		}
	}
	private boolean behind;
	private boolean broken() { return failedMonth >= 0; }
	private void pump() { try { js.bridge("pump"); } catch (ScriptFault e) { complain("Something put off for later went wrong: " + e.getMessage()); } }

	private void setCalm(boolean on) {
		if (calm == null || calmOn == on) return;
		scanLeft = N;
		js.run(calm, on);
		calmOn = on;
	}

	private void skipSome() {
		Skip s = skips.peek();
		long until = System.nanoTime() + Math.max(opt.sliceMs, 25) * 1_000_000L;
		while (s.left > 0 && !s.done.isDone() && !closing && asked.isEmpty() && System.nanoTime() < until) { if (broken() || !month()) { if (broken()) { skips.poll(); skipping = skips.isEmpty() ? -1 : 0; if (skips.isEmpty()) setCalm(speed >= 2.5); s.done.completeExceptionally(new ScriptFault(String.valueOf(trouble), "", null)); return; } } else s.left--; }
		skipping = s.all == 0 ? 1 : 1 - (double) s.left / s.all;
		if (s.left <= 0 || s.done.isDone()) {
			boolean cancelled = s.done.isDone();
			skips.poll(); skipping = skips.isEmpty() ? -1 : 0;
			if (skips.isEmpty()) setCalm(speed >= 2.5);
			publish();
			if (!cancelled && opt.watchTiles && skips.isEmpty()) while (scanLeft > 0 && !closing) { for (Runnable r; !closing && (r = asked.poll()) != null; ) r.run(); scanSome(50); }
			s.done.complete(snap);
		}
		if (s.tell != null) try { s.tell.accept(s.all == 0 ? 1 : 1 - (double) s.left / s.all); } catch (RuntimeException e) { s.tell = null; }
	}
	private volatile double skipping = -1;

	/** One month. False when it went wrong: the world has then been put back to the last good save, and tried again once from there. */
	private boolean month() {
		int m = -1;
		long t = System.nanoTime();
		busyWith = "a month of history"; busySince = t;
		try {
			js.run(step);
			touched();
			return true;
		} catch (ScriptFault e) {
			m = whole(obj(js.sim("S")), "m", 0);
			recover(m, e);
			return false;
		} finally { busySince = 0; timings.add("month", System.nanoTime() - t); }
	}
	private int twice = -1;
	private void recover(int m, ScriptFault e) {
		String when = "In year " + (m / 12 + 1) + " something went wrong in the rules: " + e.getMessage();
		boolean again = twice >= 0 && m <= twice + 1;
		twice = m;
		if (good == null || again) { failedMonth = m; speed = 0; complain(when + " Time has stopped here. The last good save (" + (good == null ? "none yet" : "year " + (goodMonth / 12 + 1)) + ") is untouched."); if (e.where() != null && !e.where().isEmpty()) complain(when + "\n" + e.where().strip()); if (good == null) return; }
		else complain(when + " Going back to year " + (goodMonth / 12 + 1) + " and trying once more.");
		try { open(Js.code(opt.bundle), unpack(good)); touched(); }
		catch (Exception x) { failedMonth = m; speed = 0; complain("The last good save could not be put back: " + x.getMessage()); }
	}
	private static String unpack(byte[] b) throws IOException {
		int head = 36; // magic 8, format, seed, months, people, length 4 each, checksum 8
		try (var z = new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(b, head, b.length - head))) { return new String(z.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8); }
	}

	private void touched() { dirty = true; snapDue = true; scanLeft = N; }

	private void publish() {
		long t = System.nanoTime();
		snapDue = false; snapAt = t;
		gather();
		snap = read.snapshot(++rev, speed, behind, skipping, trouble);
		timings.add("snapshot", System.nanoTime() - t);
	}
	/** New lines of Sim's log, copied out before the sim forgets them. */
	private void gather() {
		Scriptable log = obj(obj(js.sim("S")), "log");
		int n = length(log), from = n;
		while (from > 0 && whole(obj(log.get(from - 1, log)), "id", 0) > lastEvent) from--;
		if (from == n) return;
		Event[] old = events;
		int fresh = n - from, keep = Math.min(old.length, Math.max(0, EVENTS - fresh));
		Event[] all = new Event[keep + fresh];
		System.arraycopy(old, old.length - keep, all, 0, keep);
		for (int k = 0; k < fresh; k++) all[keep + k] = read.event(obj(log.get(from + k, log)));
		events = all;
		lastEvent = all[all.length - 1].id();
	}

	/** This tile's signature now, noted for everybody. */
	private long look(int i) {
		if (sig == null) return 1;
		long s = Read.hash((CharSequence) js.run(sig, i));
		if (s != sigs.get(i)) {
			sigs.set(i, s); changed.put(i, Boolean.TRUE);
			if (farOf != null) {
				if (farY == null) { farY = new short[N]; farRgb = new int[N]; farKind = new String[N]; }
				Scriptable f = obj(js.run(farOf, i));
				farY[i] = (short) num(f, "y", 62); farRgb[i] = rgb(str(f, "col"), 0x808080); farKind[i] = str(f, "kind"); farDirty = true;
			}
		}
		return s;
	}
	/** Goes round all tiles looking for changes, a few milliseconds at a time, the watched ones first. True while there is more to do. */
	private boolean scanSome(int ms) {
		if (sig == null) { scanLeft = 0; return false; }
		long t = System.nanoTime(), until = t + ms * 1_000_000L;
		try {
			if (scanLeft == N || focusNew) { focusNew = false; for (int i : focus) if (i >= 0 && i < N) look(i); }
			while (scanLeft > 0) {
				look(scan); scan = scan + 1 == N ? 0 : scan + 1; scanLeft--;
				if ((scanLeft & 15) == 0 && (System.nanoTime() > until || !asked.isEmpty() || closing)) break;
			}
		} catch (ScriptFault e) { scan = scan + 1 == N ? 0 : scan + 1; scanLeft--; complain("A tile could not be looked at: " + e.getMessage()); }
		if (farDirty && (scanLeft == 0 || far == null && scan == 0)) { far = new Far(++farRev, farY.clone(), farRgb.clone(), farKind.clone()); farDirty = false; }
		timings.add("look", System.nanoTime() - t);
		return scanLeft > 0;
	}

	private String text() { return str(js.sim("save")); }
	private void store(CompletableFuture<Void> out) throws IOException {
		List<CompletableFuture<Void>> waiters = new ArrayList<>();
		if (out != null) { pendingSaves.remove(out); waiters.add(out); }
		for (CompletableFuture<Void> f; (f = pendingSaves.poll()) != null; ) waiters.add(f);
		if (broken()) { IOException x = new IOException("Not saved: the world is in trouble, and the last good save is worth more."); for (var f : waiters) f.completeExceptionally(x); throw x; }
		if (opt.folder == null) { saveWanted = false; for (var f : waiters) f.complete(null); return; }
		String s = text();
		Scriptable w = obj(js.sim("S"));
		int m = whole(w, "m", 0), people = length(obj(w, "people"));
		savedAt = System.nanoTime(); dirty = false; saveWanted = false;
		final boolean keep = keepBackup;
		disk.execute(() -> {
			long t = System.nanoTime();
			try {
				byte[] b = SaveFile.pack(s, seed, m, people);
				SaveFile.write(opt.folder, b, keep);
				keepBackup = false;
				timings.add("disk", System.nanoTime() - t);
				if (!closing) asked.addFirst(() -> { good = b; goodMonth = m; });
				for (var f : waiters) f.complete(null);
			} catch (IOException | RuntimeException e) {
				dirty = true;
				complain("The world could not be saved: " + e.getMessage() + ". The save before it is untouched.");
				for (var f : waiters) f.completeExceptionally(e);
			}
		});
	}

	/** Says so, once, when one single thing has kept the world's thread for a very long time. */
	private void watch() {
		long told = 0;
		while (!closing && thread.isAlive()) {
			LockSupport.parkNanos(1_000_000_000L);
			if (closing) break;
			long b = busySince;
			if (b != 0 && b != told && System.nanoTime() - b > 30_000_000_000L && ready.isDone()) { told = b; complain("The history has been busy with " + busyWith + " for half a minute. Everything else waits for it."); }
		}
	}
}
