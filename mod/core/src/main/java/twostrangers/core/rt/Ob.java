package twostrangers.core.rt;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import org.mozilla.javascript.Scriptable;

/** A plain object. Small ones have a shape and a row of values; ones used as tables (number keys, or very many names) keep number keys in order, as JavaScript does. */
public final class Ob extends Thing {
	Shape shape;
	Object[] v;
	private Table ints; // number keys, null until there are any
	private LinkedHashMap<String, Object> many; // instead of shape when there are very many names
	Map<String, Object[]> traps; // getters and setters: [get, set]

	private static final Object[] NONE = {};
	public Ob() { shape = Shape.EMPTY; v = NONE; }
	public Ob(Shape s, Object... values) { shape = s; v = values; }

	int family() { return Rt.OBJECT; }
	@Override public String getClassName() { return "Object"; }

	/** An array index written the only way JavaScript recognises, or -1. */
	static int index(String k) {
		int n = k.length();
		if (n == 0 || n > 9) return -1;
		char c = k.charAt(0);
		if (c < '0' || c > '9' || c == '0' && n > 1) return -1;
		int o = c - '0';
		for (int i = 1; i < n; i++) { c = k.charAt(i); if (c < '0' || c > '9') return -1; o = o * 10 + c - '0'; }
		return o;
	}

	private void toMany() {
		int n = shape.names.length;
		many = new LinkedHashMap<>(Math.max(16, n * 2));
		for (int q = 0; q < n; q++) many.put(shape.names[q], v[q]);
		shape = Shape.EMPTY; v = NONE;
	}
	/** Name known to be canonical and not a number. */
	Object named(String k) {
		if (many != null) { Object o = many.get(k); return o == null && !many.containsKey(k) ? NOT_FOUND : o; }
		int i = shape.find(k);
		return i < 0 ? traps == null ? NOT_FOUND : trapped(k) : v[i];
	}
	private Object trapped(String k) { Object[] t = traps.get(k); return t == null ? NOT_FOUND : t[0] == null ? U : Rt.now().call(t[0]); }
	Object at(int i) { return ints == null ? NOT_FOUND : ints.get(i); }
	@Override Object own(Object key) { return key instanceof String s ? dyn(s) : at((Integer) key); }
	Object dyn(String k) {
		int i = index(k);
		if (i >= 0) return at(i);
		if (many != null) { Object o = many.get(k); return o == null && !many.containsKey(k) ? NOT_FOUND : o; }
		int f = shape.findEq(k);
		return f < 0 ? traps == null ? NOT_FOUND : trapped(k) : v[f];
	}

	void name(String k, Object x) {
		if (many != null) { many.put(k, x); return; }
		int i = shape.find(k);
		if (i >= 0) { v[i] = x; return; }
		if (traps != null && traps.containsKey(k)) { Object[] t = traps.get(k); if (t[1] != null) Rt.now().call(t[1], x); return; }
		int n = shape.names.length;
		Shape next = shape.withDyn(k);
		if (next == null) { toMany(); many.put(k, x); return; }
		if (n >= v.length) v = Arrays.copyOf(v, n < 4 ? 4 : n + (n >> 1));
		v[n] = x;
		shape = next;
	}
	void put(int i, Object x) { if (ints == null) ints = new Table(); ints.put(i, x); }
	void dyn(String k, Object x) {
		int i = index(k);
		if (i >= 0) { put(i, x); return; }
		if (many != null) { many.put(k, x); return; }
		int f = shape.findEq(k);
		if (f >= 0) { v[f] = x; return; }
		if (traps != null && traps.containsKey(k)) { Object[] t = traps.get(k); if (t[1] != null) Rt.now().call(t[1], x); return; }
		int n = shape.names.length;
		Shape next = shape.withDyn(k);
		if (next == null) { toMany(); many.put(k, x); return; }
		if (n >= v.length) v = Arrays.copyOf(v, n < 4 ? 4 : n + (n >> 1));
		v[n] = x;
		shape = next;
	}
	boolean drop(String k) {
		int n = index(k);
		if (n >= 0) { drop(n); return true; }
		if (many != null) { many.remove(k); return true; }
		int i = shape.findEq(k);
		if (i < 0) return true;
		Shape next = shape.without(i);
		if (next == null) { toMany(); many.remove(k); return true; }
		int all = shape.names.length;
		System.arraycopy(v, i + 1, v, i, all - i - 1);
		v[all - 1] = null;
		shape = next;
		return true;
	}
	void drop(int i) { if (ints != null) ints.remove(i); }
	int size() { return (ints == null ? 0 : ints.count) + (many != null ? many.size() : shape.names.length); }
	/** All keys in JavaScript's order, as strings. */
	String[] keys() {
		int a = ints == null ? 0 : ints.count, n = size(), k = 0;
		String[] o = new String[n];
		if (a > 0) for (int i : ints.sorted()) { if (k >= a) break; o[k++] = Rt.num(i); }
		if (many != null) for (String s : many.keySet()) o[k++] = s; else System.arraycopy(shape.names, 0, o, k, shape.names.length);
		return o;
	}
	Object[] values() {
		int a = ints == null ? 0 : ints.count, n = size(), k = 0;
		Object[] o = new Object[n];
		if (a > 0) for (int i : ints.sorted()) { if (k >= a) break; o[k++] = ints.get(i); }
		if (many != null) for (Object x : many.values()) o[k++] = x; else System.arraycopy(v, 0, o, k, shape.names.length);
		return o;
	}
	void putAll(Ob from) {
		if (from.ints != null) { int[] s = from.ints.sorted(); for (int k = 0; k < from.ints.count; k++) put(s[k], from.ints.get(s[k])); }
		if (from.many != null) for (Map.Entry<String, Object> e : from.many.entrySet()) dyn(e.getKey(), e.getValue());
		else if (shape == Shape.EMPTY && many == null) { shape = from.shape; v = Arrays.copyOf(from.v, Math.max(from.shape.names.length, 4)); }
		else for (int k = 0; k < from.shape.names.length; k++) name(from.shape.names[k], from.v[k]);
	}

	// Rhino's view
	@Override public void put(String k, Scriptable s, Object x) { dyn(k, x); }
	@Override public void put(int i, Scriptable s, Object x) { if (i >= 0) put(i, x); else dyn(Integer.toString(i), x); }
	@Override public void delete(String k) { drop(k); }
	@Override public void delete(int i) { drop(i); }
	@Override public Object[] getIds() {
		Object[] o = new Object[size()];
		int k = 0;
		if (ints != null) for (int i : ints.sorted()) { if (k >= ints.count) break; o[k++] = i; }
		if (many != null) for (String s : many.keySet()) o[k++] = s; else System.arraycopy(shape.names, 0, o, k, shape.names.length);
		return o;
	}

	/** Whole numbers to values, open addressing, with the keys in order when asked. */
	static final class Table {
		private int[] keys = new int[16];
		private Object[] vals = new Object[16]; // null = free, GONE = removed, NIL = null
		private static final Object GONE = new Object(), NIL = new Object();
		int count;
		private int used;
		private int[] order;
		private int slot(int k) { int h = k * 0x9E3779B9; return (h ^ h >>> 15) & keys.length - 1; }
		Object get(int k) {
			int h = slot(k);
			for (Object o; (o = vals[h]) != null; h = h + 1 & keys.length - 1) if (keys[h] == k && o != GONE) return o == NIL ? null : o;
			return NOT_FOUND;
		}
		void put(int k, Object x) {
			if (x == null) x = NIL;
			int h = slot(k), free = -1;
			for (Object o; (o = vals[h]) != null; h = h + 1 & keys.length - 1) { if (o == GONE) { if (free < 0) free = h; } else if (keys[h] == k) { vals[h] = x; return; } }
			if (free >= 0) h = free; else used++;
			keys[h] = k; vals[h] = x; count++;
			if (order != null) { if (order.length > count - 1 && (count == 1 || order[count - 2] < k)) order[count - 1] = k; else order = null; }
			if (used * 2 > keys.length) grow();
		}
		private void grow() {
			int[] ok = keys; Object[] ov = vals;
			int size = count * 4 > keys.length ? keys.length * 2 : keys.length;
			keys = new int[size]; vals = new Object[size]; used = count;
			for (int i = 0; i < ok.length; i++) if (ov[i] != null && ov[i] != GONE) { int h = slot(ok[i]); while (vals[h] != null) h = h + 1 & size - 1; keys[h] = ok[i]; vals[h] = ov[i]; }
		}
		void remove(int k) {
			int h = slot(k);
			for (Object o; (o = vals[h]) != null; h = h + 1 & keys.length - 1) if (keys[h] == k && o != GONE) { vals[h] = GONE; count--; order = null; return; }
		}
		/** First count entries are the keys, ascending. */
		int[] sorted() {
			if (order != null) return order;
			int[] o = new int[count + (count >> 2) + 4];
			int n = 0;
			for (int i = 0; i < keys.length; i++) if (vals[i] != null && vals[i] != GONE) o[n++] = keys[i];
			Arrays.sort(o, 0, n);
			return order = o;
		}
	}
}
