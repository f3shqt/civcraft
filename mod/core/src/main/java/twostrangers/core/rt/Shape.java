package twostrangers.core.rt;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/** The order and place of an object's names. Shared by all objects that got the same names in the same order, in every world. Names are canonical (interned), so finding one is a pointer comparison. */
public final class Shape {
	static final Shape EMPTY = new Shape(new String[0]);
	static final int MOST = 48; // more names than this and the object turns into a table
	private static final int MAX_ROOT_NEXT = 256, MAX_NEXT = 24, MAX_DYN_SHAPES = 8000;
	private static final AtomicInteger DYN_SHAPES = new AtomicInteger();
	final String[] names;
	private final String[] at;
	private final int[] where;
	private final int mask;
	private final ConcurrentHashMap<String, Shape> next = new ConcurrentHashMap<>(2);

	private Shape(String[] names) {
		this.names = names;
		int size = Integer.highestOneBit(Math.max(4, names.length * 2)) * 2;
		at = new String[size]; where = new int[size]; mask = size - 1;
		for (int k = 0; k < names.length; k++) { int h = names[k].hashCode(); h = (h ^ h >>> 7) & mask; while (at[h] != null) h = h + 1 & mask; at[h] = names[k]; where[h] = k; }
	}
	/** Place of a canonical name, or -1. */
	int find(String k) {
		int h = k.hashCode();
		h = (h ^ h >>> 7) & mask;
		for (String s; (s = at[h]) != null; h = h + 1 & mask) if (s == k) return where[h];
		return -1;
	}
	/** Place of any String name by value, without interning it, or -1. */
	int findEq(String k) {
		int h = k.hashCode();
		h = (h ^ h >>> 7) & mask;
		for (String s; (s = at[h]) != null; h = h + 1 & mask) if (s == k || s.equals(k)) return where[h];
		return -1;
	}
	Shape with(String k) {
		Shape s = next.get(k);
		if (s != null) return s;
		String[] n = Arrays.copyOf(names, names.length + 1);
		n[names.length] = k;
		Shape made = new Shape(n), had = next.putIfAbsent(k, made);
		return had == null ? made : had;
	}
	/** Dynamic transition: reuses existing shapes, or creates a new one only within tight branching & global caps. Returns null when the object should switch to table mode. */
	Shape withDyn(String k) {
		Shape s = next.get(k);
		if (s != null) return s;
		int limit = this == EMPTY ? MAX_ROOT_NEXT : MAX_NEXT;
		if (names.length >= MOST || next.size() >= limit || DYN_SHAPES.get() >= MAX_DYN_SHAPES) return null;
		String ck = Rt.canon(k);
		String[] n = Arrays.copyOf(names, names.length + 1);
		n[names.length] = ck;
		Shape made = new Shape(n), had = next.putIfAbsent(ck, made);
		if (had == null) { DYN_SHAPES.incrementAndGet(); return made; }
		return had;
	}
	Shape without(int i) {
		Shape s = EMPTY;
		for (int k = 0; k < names.length; k++) if (k != i) { s = s.withDyn(names[k]); if (s == null) return null; }
		return s;
	}
	static Shape of(String... names) { Shape s = EMPTY; for (String n : names) s = s.with(n.intern()); return s; }
}
