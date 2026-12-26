package twostrangers.core.rt;

/** Walks through anything a for-of loop accepts. v is the current one. Also stands in for the iterators of Map and Set. */
public final class It extends Thing {
	public Object v;
	private final Arr a;
	private final TArr t;
	private final String s;
	private Bag.Node at;
	private final int what; // of a bag: 0 keys, 1 values, 2 pairs
	private int i;
	It(Arr a) { this.a = a; t = null; s = null; what = 0; }
	It(TArr t) { a = null; this.t = t; s = null; what = 0; }
	It(String s) { a = null; t = null; this.s = s; what = 0; }
	It(Bag b, int what) { a = null; t = null; s = null; at = b.head; this.what = what; }
	public boolean next() {
		if (a != null) { if (i >= a.n) return false; Object x = a.a[i++]; v = x == NOT_FOUND ? U : x; return true; }
		if (at != null) { Bag.Node n = Bag.after(at); if (n == null) return false; at = n; v = what == 0 ? n.k : what == 1 ? n.v : Arr.of(n.k, n.v); return true; }
		if (t != null) { if (i >= t.n) return false; v = Rt.box(t.at(i++)); return true; }
		if (i >= s.length()) return false;
		int c = s.codePointAt(i), w = Character.charCount(c);
		v = s.substring(i, i + w); i += w;
		return true;
	}
	int family() { return Rt.OBJECT; }
	@Override public String getClassName() { return "Iterator"; }
	private static final Shape STEP = Shape.of("value", "done");
	Ob step() { return next() ? new Ob(STEP, v, false) : new Ob(STEP, U, true); }
	@Override Object own(Object k) { return "next".equals(k) ? Fn.java("next", (f, n, x, y, z, r) -> step()) : NOT_FOUND; }
}
