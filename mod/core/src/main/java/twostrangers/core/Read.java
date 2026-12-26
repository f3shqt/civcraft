package twostrangers.core;

import static twostrangers.core.Js.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

/** Turns what the rules hand back into plain Java. World's thread only. */
final class Read {
	private final Js js;
	private final Names names;
	private final Map<String, Short> cubes = new HashMap<>();
	private final Map<String, Byte> shapes = new HashMap<>();
	private final Scriptable[] grid = new Scriptable[384 << 8];
	private final At at = new At();
	private final Function mcFn;
	private int x0, z0;

	Read(Js js, Names names) { this.js = js; this.names = names; this.mcFn = js.bridgeFunction("mc"); for (int k = 0; k < Tile.SHAPES.length; k++) shapes.put(Tile.SHAPES[k], (byte) k); }

	/** at(x, y, z) for Blocks.mc: the block next door inside this tile, or null. */
	private final class At extends BaseFunction {
		@Override public Object call(Context cx, Scriptable s, Scriptable self, Object[] a) {
			if (a.length < 3) return null;
			int x = (int) num(a[0], -1) - x0, y = (int) num(a[1], -999) + 64, z = (int) num(a[2], -1) - z0;
			return x < 0 || z < 0 || x > 15 || z > 15 || y < 0 || y > 383 ? null : grid[y << 8 | z << 4 | x];
		}
	}

	static long hash(CharSequence s) { // 64-bit, never 0
		long h = 0xcbf29ce484222325L;
		for (int k = 0, n = s.length(); k < n; k++) { h ^= s.charAt(k); h *= 0x100000001b3L; }
		h ^= h >>> 32; h *= 0xd6e8feb86659fd93L; h ^= h >>> 32;
		return h == 0 ? 1 : h;
	}

	private short cube(Object material) {
		String t = str(material);
		if (t == null || t.isEmpty()) t = "stone";
		Short had = cubes.get(t);
		if (had != null) return had;
		Scriptable b = js.cx.newObject(js.scope);
		ScriptableObject.putProperty(b, "t", t); ScriptableObject.putProperty(b, "s", ""); ScriptableObject.putProperty(b, "r", 0);
		short id = names.id(str(js.run(mcFn, b, null)));
		cubes.put(t, id);
		return id;
	}

	private short coloredCube(String mat, String col, Scriptable b) {
		String key = mat + "#" + col;
		Short had = cubes.get(key);
		if (had != null) return had;
		short id = names.id(str(js.run(mcFn, b, null)));
		cubes.put(key, id);
		return id;
	}

	private static boolean skipTop(String t) {
		return t == null || t.isEmpty() || t.equals("air") || t.equals("torch") || t.equals("lantern")
			|| t.equals("candle") || t.equals("glass") || t.equals("pane") || t.equals("bars")
			|| t.equals("sign") || t.equals("ladder") || t.equals("vine") || t.equals("flower");
	}

	/** Fast top-surface extraction for 1x1 LoD: skips interior Blocks.mc neighbour calls entirely. */
	Surface surface(int i, long sig) {
		Scriptable t = obj(js.city("tile", i));
		if (t == null) throw new ScriptFault("Tile " + i + " came back empty.", "", null);
		int tx0 = i % 96 << 4, tz0 = i / 96 << 4;
		short[] ground = shorts(obj(t, "ground"), 256), wl = obj(t, "wl") == null ? null : shorts(obj(t, "wl"), 256);
		short[] sy = new short[256], smc = new short[256];
		Scriptable tops = obj(t, "top"), wet = obj(t, "water");
		short waterId = names.id("minecraft:water");
		for (int c = 0; c < 256; c++) {
			sy[c] = ground[c];
			Object m = tops == null ? "stone" : tops.get(c, tops);
			smc[c] = cube(m);
			if (wet != null) {
				Object v = wet.get(c, wet);
				boolean isW = v instanceof Boolean bb ? bb : num(v, 0) != 0;
				if (isW) {
					int wy = wl != null && wl[c] > 0 ? wl[c] : 62;
					if (wy >= sy[c]) { sy[c] = (short) wy; smc[c] = waterId; }
				}
			}
		}
		Scriptable list = obj(t, "blocks");
		int n = length(list);
		for (int k = 0; k < n; k++) {
			Scriptable b = obj(list.get(k, list));
			if (b == null) continue;
			int dx = whole(b, "x", -1) - tx0, dz = whole(b, "z", -1) - tz0;
			if (dx < 0 || dz < 0 || dx > 15 || dz > 15) continue;
			int by = whole(b, "y", -999);
			int c = dx + (dz << 4);
			if (by <= sy[c]) continue;
			String mat = str(b, "t");
			if (skipTop(mat)) continue;
			String col = str(b, "c");
			sy[c] = (short) by;
			smc[c] = col != null && !col.isEmpty() ? coloredCube(mat, col, b) : cube(mat);
		}
		return new Surface(i, sig, sy, smc);
	}

	Tile tile(int i, long sig) {
		Scriptable t = obj(js.city("tile", i));
		if (t == null) throw new ScriptFault("Tile " + i + " came back empty.", "", null);
		x0 = i % 96 << 4; z0 = i / 96 << 4;
		short[] ground = shorts(obj(t, "ground"), 256), wl = obj(t, "wl") == null ? null : shorts(obj(t, "wl"), 256), top = new short[256], topMc = new short[256];
		Scriptable tops = obj(t, "top"), wet = obj(t, "water");
		for (int c = 0; c < 256; c++) { Object m = tops == null ? "stone" : tops.get(c, tops); topMc[c] = cube(m); top[c] = names.id(m instanceof CharSequence ? m.toString() : "stone"); }
		boolean[] water = null;
		if (wet != null) { water = new boolean[256]; for (int c = 0; c < 256; c++) { Object v = wet.get(c, wet); water[c] = v instanceof Boolean b ? b : num(v, 0) != 0; } if (wl != null) for (int c = 0; c < 256; c++) if (!water[c]) wl[c] = -999; }
		Scriptable list = obj(t, "blocks");
		int n = length(list), m = 0;
		short[] x = new short[n], y = new short[n], z = new short[n], mat = new short[n], door = new short[n], mc = new short[n];
		byte[] shape = new byte[n], rot = new byte[n];
		int[] rgb = new int[n], cell = new int[n];
		Scriptable[] from = new Scriptable[n];
		for (int k = 0; k < n; k++) {
			Scriptable b = obj(list.get(k, list));
			if (b == null) continue;
			int bx = whole(b, "x", -1), by = whole(b, "y", -999), bz = whole(b, "z", -1);
			x[m] = (short) bx; y[m] = (short) by; z[m] = (short) bz;
			int dx = bx - x0, dy = by + 64, dz = bz - z0;
			if (dx < 0 || dz < 0 || dx > 15 || dz > 15 || dy < 0 || dy > 383) continue;
			grid[cell[m] = dy << 8 | dz << 4 | dx] = b; from[m] = b;
			String s = str(b, "s"), d = str(b, "d");
			mat[m] = names.id(str(b, "t")); shape[m] = s == null ? 0 : shapes.getOrDefault(s, (byte) 0); rot[m] = (byte) whole(b, "r", 0); rgb[m] = rgb(str(b, "c"), -1); door[m] = d == null ? 0 : names.id(d);
			m++;
		}
		try { for (int k = 0; k < m; k++) mc[k] = names.id(str(js.run(mcFn, from[k], at))); }
		finally { for (int k = 0; k < m; k++) grid[cell[k]] = null; }
		if (m < n) { x = Arrays.copyOf(x, m); y = Arrays.copyOf(y, m); z = Arrays.copyOf(z, m); mat = Arrays.copyOf(mat, m); door = Arrays.copyOf(door, m); mc = Arrays.copyOf(mc, m); shape = Arrays.copyOf(shape, m); rot = Arrays.copyOf(rot, m); rgb = Arrays.copyOf(rgb, m); }
		Object under = t.get("under", t);
		return new Tile(i, sig, ground, top, topMc, names.id(under instanceof CharSequence ? under.toString() : "dirt"), cube(under), water, wl, m, x, y, z, mat, door, mc, shape, rot, rgb);
	}
	private static short[] shorts(Scriptable a, int n) { short[] o = new short[n]; if (a != null) for (int k = 0; k < n; k++) o[k] = (short) num(a.get(k, a), 0); return o; }

	private static twostrangers.core.rt.Arr tiles(int[] t) { Object[] o = new Object[t.length]; for (int k = 0; k < o.length; k++) o[k] = (double) t[k]; return new twostrangers.core.rt.Arr(o, o.length); }
	List<Person> people(int[] tiles, double clock) {
		Scriptable list = obj(js.bridge("people", tiles == null ? null : tiles(tiles), clock));
		Function name = js.simFunction("name");
		int n = length(list);
		List<Person> o = new ArrayList<>(n);
		for (int k = 0; k < n; k++) {
			Scriptable p = obj(list.get(k, list));
			if (p == null) continue;
			int id = whole(p, "id", 0);
			Object say = p.get("say", p);
			Scriptable s = obj(say);
			String words = s != null ? str(s, "t") : str(say), act = str(p, "act");
			o.add(new Person(id, str(js.run(name, id)), num(p, "x", 0), num(p, "y", 0), num(p, "z", 0), num(p, "a", 0), str(p, "pose"), act, str(p, "hold"), yes(p, "in"), yes(p, "kid"), num(p, "sp", 0), words, s == null ? 0 : whole(s, "e", 0), s == null ? 0 : whole(s, "to", 0)));
		}
		return List.copyOf(o);
	}

	Event event(Scriptable e) {
		return new Event(whole(e, "id", 0), whole(e, "y", 1), whole(e, "m", 0), whole(e, "i", 1), str(e, "k"), str(e, "ty"), str(e, "t"), whole(e, "x", -1), whole(e, "z", -1), ints(obj(e, "T")), ints(obj(e, "P")), ints(obj(e, "C")), ints(obj(e, "by")), str(e, "w"));
	}

	Snapshot snapshot(long rev, double speed, boolean behind, double skipping, String trouble) {
		Scriptable s = obj(js.sim("S")), tl = obj(s, "tl"), clans = obj(s, "clans");
		int n = length(tl), m = whole(s, "m", 0);
		List<Snapshot.Town> towns = new ArrayList<>(n);
		Map<Integer, int[]> count = new HashMap<>();
		for (int k = 0; k < n; k++) {
			Scriptable t = obj(tl.get(k, tl));
			int clan = whole(t, "clan", 0), pop = whole(t, "pop", 0);
			int[] c = count.computeIfAbsent(clan, q -> new int[2]);
			c[0]++; c[1] += pop;
			towns.add(new Snapshot.Town(whole(t, "id", 0), str(t, "n"), clan, whole(t, "x", 0), whole(t, "y", 0), pop, whole(t, "f", 0), whole(t, "tool", 0), str(t, "gov"), whole(t, "y0", 1), num(t, "food", 0), num(t, "wood", 0), num(t, "stone", 0), num(t, "iron", 0), num(t, "loy", 100)));
		}
		List<Snapshot.Clan> cl = new ArrayList<>();
		for (Object id : clans.getIds()) {
			Scriptable c = obj(id instanceof Integer k ? clans.get(k, clans) : clans.get(id.toString(), clans));
			if (c == null || yes(c, "end")) continue;
			int[] q = count.getOrDefault(whole(c, "id", 0), new int[2]);
			cl.add(new Snapshot.Clan(whole(c, "id", 0), str(c, "n"), rgb(str(c, "col"), 0x888888), whole(c, "y", 1), whole(c, "lead", 0), whole(c, "seat", 0), q[0], q[1]));
		}
		return new Snapshot(rev, whole(s, "seed", 0), m / 12 + 1, m % 12, m, length(obj(s, "people")), List.copyOf(towns), List.copyOf(cl), whole(s, "eid", 0), speed, behind, skipping, trouble);
	}
}
