package twostrangers.core;

import java.lang.management.ManagementFactory;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/** Everything the core promises, without Minecraft. Run by mod/core/test.sh: history DIR YEARS SEED... | tiles SAVE STEP OUT | world DIR | numbers FILE */
public final class CoreTest {
	private static int checks;
	private static void ok(boolean b, String what) { checks++; if (!b) throw new AssertionError(what); }
	private static long cpu() { return ManagementFactory.getThreadMXBean().getCurrentThreadCpuTime(); }

	public static void main(String[] a) throws Exception {
		switch (a[0]) {
			case "history" -> history(Path.of(a[1]), Integer.parseInt(a[2]), Arrays.copyOfRange(a, 3, a.length));
			case "tiles" -> tiles(Path.of(a[1]), Integer.parseInt(a[2]), Path.of(a[3]));
			case "world" -> world(Path.of(a[1]));
			case "numbers" -> numbers(Path.of(a[1]));
			default -> throw new IllegalArgumentException(a[0]);
		}
		System.out.println(a[0] + " ok" + (checks > 0 ? ", " + checks + " checks" : ""));
		System.exit(0);
	}

	// ---------- the same history as Node, to the last byte ----------
	private static void history(Path dir, int years, String[] seeds) throws Exception {
		Js.Code code = Js.code(null);
		System.out.println("rules ready in " + code.compileNanos / 1000000 + " ms, left to Rhino: " + code.rhino);
		for (String s : seeds) {
			Js j = new Js(code);
			j.sim("create", Integer.parseInt(s));
			var step = j.simFunction("step");
			StringBuilder said = new StringBuilder(), line = new StringBuilder();
			String[] p = { "harvest", "lightning", "star", "people", "settle" };
			long t = cpu(), q = t;
			for (int m = 0; m < years * 12; m++) {
				j.run(step);
				if (m % 700 == 699) { var tl = Js.obj(Js.obj(j.sim("S")), "tl"); var T = Js.obj(tl.get(0, tl)); String k = p[m / 700 % 5]; int i = T == null ? 0 : Js.whole(T, "x", 0) + Js.whole(T, "y", 0) * 96 + (k.equals("settle") ? 12 : 0); said.append(Js.str(j.bridge("nudge", k, i))).append('\n'); }
				if (m == years * 6) same(dir.resolve("half." + s + ".json"), Js.str(j.sim("save")), "seed " + s + " half way");
				if (m % 720 == 719) { line.append(' ').append((cpu() - q) / 1000000); q = cpu(); }
			}
			System.out.printf("java seed %s: %d years, %.1f s of CPU; per 60 years in ms:%s%n", s, years, (cpu() - t) / 1e9, line);
			String end = Js.str(j.sim("save"));
			Files.writeString(dir.resolve("java." + s + ".json"), end);
			same(dir.resolve("node." + s + ".txt"), said.toString(), "what the nudges said, seed " + s);
			same(dir.resolve("node." + s + ".json"), end, "seed " + s);
			// and once more from the half-way save: loading must not change anything
			t = cpu();
			j.sim("load", Files.readString(dir.resolve("half." + s + ".json")));
			ok(Js.str(j.sim("save")).equals(Files.readString(dir.resolve("half." + s + ".json"))), "a save changed by being loaded, seed " + s);
			j.close();
		}
	}
	private static void same(Path file, String mine, String what) throws Exception {
		String theirs = Files.readString(file, StandardCharsets.UTF_8);
		if (!theirs.equals(mine)) { int k = 0; while (k < Math.min(theirs.length(), mine.length()) && theirs.charAt(k) == mine.charAt(k)) k++; ok(false, what + " differs at " + k + ": node ..." + theirs.substring(Math.max(0, k - 60), Math.min(theirs.length(), k + 60)) + "... java ..." + mine.substring(Math.max(0, k - 60), Math.min(mine.length(), k + 60)) + "..."); }
		checks++;
	}

	// ---------- the same blocks as Node ----------
	private static String line(Tile t, Names n) {
		StringBuilder b = new StringBuilder().append(t.i).append(' ');
		for (int c = 0; c < 256; c++) b.append(t.ground[c]).append(',').append(n.get(t.top[c])).append(',').append(n.get(t.topMc[c])).append(',').append(t.water != null && t.water[c] ? t.wl == null ? 62 : t.wl[c] : 0).append(' ');
		b.append(n.get(t.under)).append('|');
		for (int k = 0; k < t.n; k++) b.append(t.x[k]).append(',').append(t.y[k]).append(',').append(t.z[k]).append(',').append(n.get(t.mat[k])).append(',').append(Tile.SHAPES[t.shape[k]]).append(',').append(t.rot[k]).append(',').append(t.rgb[k]).append(',').append(n.get(t.door[k])).append(',').append(n.get(t.mc[k])).append(' ');
		return b.toString();
	}
	private static void tiles(Path save, int every, Path out) throws Exception {
		Js j = new Js(Js.code(null));
		j.sim("load", Files.readString(save));
		j.bridge("begin");
		Names n = new Names();
		Read r = new Read(j, n);
		var sig = j.cityFunction("sig");
		for (int k = 0; k < 3; k++) { long t = cpu(); for (int i = 0; i < 9216; i++) j.run(sig, i); System.out.println("all 9216 signatures: " + (cpu() - t) / 1000000 + " ms"); }
		for (int round = 0; round < 2; round++) {
			List<Double> ms = new ArrayList<>(), town = new ArrayList<>();
			StringBuilder b = new StringBuilder();
			var bl = Js.obj(Js.obj(j.sim("S")), "bl");
			for (int i = 0; i < 9216; i += every) {
				String s = j.run(sig, i).toString();
				long t = cpu();
				Tile q = r.tile(i, 1);
				double m = (cpu() - t) / 1e6;
				ms.add(m); if (bl.has(i, bl)) town.add(m);
				if (round == 0) b.append(s).append(' ').append(line(q, n)).append('\n');
			}
			Collections.sort(ms); Collections.sort(town);
			System.out.printf("round %d: %d tiles, average %.2f ms, median %.2f, 95%% under %.2f, worst %.1f; %d with a building: median %.2f, 95%% under %.2f%n", round + 1, ms.size(), ms.stream().mapToDouble(q -> q).average().orElse(0), ms.get(ms.size() / 2), ms.get(ms.size() * 95 / 100), ms.get(ms.size() - 1), town.size(), town.isEmpty() ? 0 : town.get(town.size() / 2), town.isEmpty() ? 0 : town.get(town.size() * 95 / 100));
			if (round == 0) Files.writeString(out, b);
		}
		System.out.println("faults noted by City: " + (Js.str(j.bridge("faults")).isEmpty() ? "none" : Js.str(j.bridge("faults"))));
	}

	// ---------- the same arithmetic as V8 ----------
	private static void numbers(Path file) throws Exception {
		int bad = 0;
		for (String l : Files.readAllLines(file)) {
			String[] p = l.split(" ");
			double x = Double.longBitsToDouble(Long.parseUnsignedLong(p[1], 16)), y = Double.longBitsToDouble(Long.parseUnsignedLong(p[2], 16));
			if (p[0].equals("text")) { checks++; if (!twostrangers.core.rt.Num.text(x).equals(p[3])) { bad++; System.out.println("text " + p[3] + " but java " + twostrangers.core.rt.Num.text(x)); } continue; }
			double want = Double.longBitsToDouble(Long.parseUnsignedLong(p[3], 16)), got = switch (p[0]) {
				case "hypot" -> twostrangers.core.rt.Num.hypot(x, y); case "hypot3" -> twostrangers.core.rt.Num.hypot(x, y, 1.5); case "pow" -> twostrangers.core.rt.Num.pow(x, y); case "sin" -> StrictMath.sin(x); case "cos" -> StrictMath.cos(x); case "tan" -> StrictMath.tan(x); case "exp" -> StrictMath.exp(x); case "log" -> StrictMath.log(x); case "atan2" -> StrictMath.atan2(x, y); case "round" -> twostrangers.core.rt.Num.round(x); case "mod" -> x % y;
				default -> throw new IllegalArgumentException(p[0]); };
			checks++;
			if (Double.compare(want, got) != 0) { if (bad++ < 40) System.out.println(p[0] + "(" + x + ", " + y + ") is " + want + " in Node, " + got + " here"); }
		}
		ok(bad == 0, bad + " results differ from Node");
	}

	// ---------- the World object ----------
	private static <T> T get(CompletableFuture<T> f) throws Exception { return f.get(120, TimeUnit.SECONDS); }
	private static boolean fails(CompletableFuture<?> f) throws Exception { try { f.get(120, TimeUnit.SECONDS); return false; } catch (ExecutionException | java.util.concurrent.CancellationException e) { return true; } }
	private static void world(Path dir) throws Exception {
		Path home = dir.resolve("history");
		List<String> said = Collections.synchronizedList(new ArrayList<>());
		ok(!World.exists(home), "nothing there yet");
		long t = System.nanoTime();
		World w = World.create(new Options(home), 4242);
		w.onError(said::add);
		get(w.ready());
		System.out.println("ready after " + (System.nanoTime() - t) / 1000000 + " ms");
		ok(w.snapshot().year() == 1 && w.snapshot().people() == 2 && w.snapshot().towns().size() == 1 && w.terrain().length == 9216, "two people, one town");
		// asked from many threads during a skip, answered quickly
		double[] seen = { 0 };
		CompletableFuture<Snapshot> skip = w.skip(100 * 12, p -> { if (p < seen[0]) seen[0] = 9; else if (seen[0] <= 1) seen[0] = p; });
		List<Double> waits = Collections.synchronizedList(new ArrayList<>());
		Thread[] many = new Thread[4];
		for (int k = 0; k < many.length; k++) { int n = k; many[k] = new Thread(() -> { try { for (int i = 0; i < 60; i++) { long q = System.nanoTime(); Tile x = get(w.tile((i * 37 + n * 1511) % 9216)); waits.add((System.nanoTime() - q) / 1e6); ok(x.n == x.mc.length && x.ground.length == 256, "a whole tile"); w.snapshot(); w.drainChanged(50); w.eventsSince(0, 10); } } catch (Throwable e) { said.add("asker: " + e); } }); many[k].start(); }
		for (Thread m : many) m.join();
		Snapshot s = get(skip);
		ok(s.months() == 1200 && s.year() == 101 && s.month() == 0, "a hundred years, not " + s.months() + " months");
		ok(seen[0] == 1, "progress went from 0 to 1, not " + seen[0]);
		Collections.sort(waits);
		System.out.printf("%d tiles asked by 4 threads during the skip: half within %.1f ms, 95%% within %.1f, worst %.1f%n", waits.size(), waits.get(waits.size() / 2), waits.get(waits.size() * 95 / 100), waits.get(waits.size() - 1));
		String here = get(w.json());
		// the same without any of that
		Js j = new Js(Js.code(null));
		j.sim("create", 4242);
		for (int k = 0; k < 1200; k++) j.sim("step");
		ok(Js.str(j.sim("save")).equals(here), "being looked at changed history");
		j.close();
		// events, signatures, the far map
		List<Event> ev = w.eventsSince(0, 100000);
		ok(ev.size() > 100 && ev.get(ev.size() - 1).id() == s.lastEvent(), "events up to now");
		for (int k = 1; k < ev.size(); k++) ok(ev.get(k).id() > ev.get(k - 1).id(), "events in order");
		ok(w.eventsSince(s.lastEvent() - 3, 100).size() == 3, "only the new ones");
		for (int k = 0; k < 200 && w.far() == null; k++) Thread.sleep(50);
		ok(w.far() != null && w.far().kind()[0] != null, "a far map");
		int town = s.towns().get(0).x() + s.towns().get(0).z() * 96;
		Tile middle = get(w.tile(town));
		ok(middle.sig == w.sig(town) && middle.n > 0, "the signature belongs to the tile");
		ok(w.names().get(middle.mc[0]).startsWith("minecraft:"), "a block state: " + w.names().get(middle.mc[0]));
		// questions
		ok(get(w.info(s.towns().get(0).x() * 16 + 8, 70, s.towns().get(0).z() * 16 + 8)).contains("title"), "City.info");
		ok(get(w.call("Sim.year", null)).equals("101"), "a function by name");
		ok(get(w.call("Sim.mod.places.info.world", "[]")).startsWith("["), "a function of a module");
		ok(fails(w.call("Sim.nothing", null)) && fails(w.tile(-1)) && fails(w.tile(9216)), "wrong questions fail alone");
		List<Person> folk = List.of();
		for (int k = 0; k < 60 && folk.isEmpty(); k++) folk = get(w.people(null, 300 + k));
		ok(!folk.isEmpty() && folk.get(0).name() != null, "people are about");
		// nudges and without you
		ok(fails(w.without(1)), "nothing nudged yet");
		ok(!get(w.nudge("harvest", town)).isEmpty() && get(w.nudge("nonsense", town)).startsWith("Nobody knows"), "a nudge answers");
		double[] got = { 0 };
		CompletableFuture<String> wo = w.without(20, p -> got[0] = p);
		get(w.skip(24, null)); // meanwhile the real world goes on
		String other = get(wo);
		ok(other.contains("\"here\"") && other.contains("\"from\"") && got[0] > .5, "without you: " + other);
		ok(get(w.aside(120, "Sim.year", null)).equals("113") && w.snapshot().year() == 103, "a copy goes ten years on, the world does not");
		// speed
		int m0 = w.snapshot().months();
		w.speed(20);
		Thread.sleep(3000);
		int ran = w.snapshot().months() - m0;
		w.speed(0);
		ok(ran > 35 && ran < 75, "three seconds at 20 months a second gave " + ran);
		Thread.sleep(300);
		int m1 = w.snapshot().months();
		Thread.sleep(500);
		ok(w.snapshot().months() == m1, "stopped means stopped");
		// saving, twice so that there is a backup
		get(w.save());
		String saved = get(w.json());
		get(w.skip(12, null));
		get(w.save());
		String later = get(w.json());
		get(w.skip(6, null));
		String last = get(w.json());
		CompletableFuture<Snapshot> endless = w.skip(100000, null);
		w.close();
		ok(fails(endless) && fails(w.tile(1)), "closing ends what was still wanted");
		System.out.print(w.timings());
		World v = World.load(new Options(home));
		get(v.ready());
		String back = get(v.json());
		ok(v.snapshot().months() >= m1 + 18 && v.seed() == 4242, "closed and opened again");
		v.close();
		// what was written on closing is a point on the same line of history
		// a damaged save: the one before is used, and somebody is told
		Path file = home.resolve(SaveFile.NAME), bak = home.resolve(SaveFile.BACKUP);
		SaveFile.write(home, SaveFile.pack(saved, 4242, m1, 1));
		SaveFile.write(home, SaveFile.pack(later, 4242, m1 + 12, 1));
		byte[] b = Files.readAllBytes(file);
		b[b.length / 2] ^= 0x55;
		Files.write(file, b);
		List<String> heard = Collections.synchronizedList(new ArrayList<>());
		World d = World.load(new Options(home).autosave(0));
		get(d.ready());
		d.onError(heard::add);
		ok(d.snapshot().months() == m1 && !heard.isEmpty(), "the backup was opened and said so: " + heard);
		get(d.skip(18, null));
		ok(get(d.json()).equals(last), "the backup carries on to the very same history");
		d.close();
		Files.write(home.resolve(SaveFile.NAME), new byte[100]); Files.write(bak, new byte[100]);
		try { World.load(new Options(home)); ok(false, "opened rubbish"); } catch (java.io.IOException e) { ok(e.getMessage().contains("cannot be read"), e.getMessage()); }
		mistakes(dir);
		ok(said.isEmpty(), "complaints: " + said);
	}
	/** Rules that throw: the message says where, the last good save stays, and time stops rather than going on wrong. */
	private static void mistakes(Path dir) throws Exception {
		String all; try (var in = Js.class.getResourceAsStream("/twostrangers/bundle.es5.js")) { all = new String(in.readAllBytes(), StandardCharsets.UTF_8); }
		Path file = dir.resolve("broken.js"), home = dir.resolve("broken");
		Files.writeString(file, all + "\n/* src/rules/bad.js */\n;(function(){ var n = 0; Sim.use('bad', function (k) { return { load: function () {}, month: function () { if (k.S().m === 30 && window.once !== 1 || k.S().m >= 50) { if (k.S().m === 30) window.once = 1; k.S().people = null; null.gone; } } }; }); })();\n");
		World w = World.create(new Options(home).bundle(file).autosave(0).watchTiles(false), 5);
		List<String> heard = Collections.synchronizedList(new ArrayList<>());
		w.onError(heard::add);
		get(w.ready());
		get(w.skip(24, null)); get(w.save()); Thread.sleep(200);
		byte[] kept = Files.readAllBytes(home.resolve(SaveFile.NAME));
		boolean stopped = fails(w.skip(60, null));
		ok(stopped && heard.stream().anyMatch(m -> m.contains("Going back to year 3")) && heard.stream().anyMatch(m -> m.contains("Time has stopped")), "told what went wrong: " + heard);
		System.out.println("a broken rule is reported as: " + heard.get(0));
		ok(w.snapshot().people() > 1 && get(w.call("Sim.year", null)).equals("3"), "still answers, from the last good save");
		ok(fails(w.save()), "does not save over the good one");
		w.close();
		ok(Arrays.equals(kept, Files.readAllBytes(home.resolve(SaveFile.NAME))), "the good save is untouched");
	}
}
