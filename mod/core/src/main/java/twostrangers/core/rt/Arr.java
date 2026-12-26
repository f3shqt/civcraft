package twostrangers.core.rt;

import java.util.Arrays;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

/** An array. Holes are kept as NOT_FOUND. */
public final class Arr extends Thing {
	public Object[] a;
	public int n;
	private Ob extra; // names put on an array, such as match.index or blocks.smoke
	public Arr() { a = new Object[8]; }
	public Arr(int room) { a = new Object[Math.max(room, 4)]; }
	public Arr(Object[] a, int n) { this.a = a; this.n = n; }
	public static Arr of(Object... v) { return new Arr(v, v.length); }

	int family() { return Rt.ARRAY; }
	@Override public String getClassName() { return "Array"; }
	public void add(Object v) { if (n == a.length) a = Arrays.copyOf(a, n < 8 ? 8 : n + (n >> 1)); a[n++] = v; }
	Object at(int i) { if (i < 0 || i >= n) return U; Object v = a[i]; return v == NOT_FOUND ? U : v; }
	void set(int i, Object v) {
		if (i < n) { a[i] = v; return; }
		if (i > 50_000_000) throw ScriptRuntime.rangeError("array far too long");
		size(i + 1); a[i] = v;
	}
	void size(int m) {
		if (m > a.length) a = Arrays.copyOf(a, Math.max(m, a.length + (a.length >> 1)));
		if (m > n) Arrays.fill(a, n, m, NOT_FOUND); else Arrays.fill(a, m, n, null);
		n = m;
	}
	Object named(String k) { return k == "length" ? (Object) Rt.box(n) : extra == null ? NOT_FOUND : extra.named(k); }
	void name(String k, Object v) { if (k == "length") { size(Rt.i32(Rt.n(v))); return; } if (extra == null) extra = new Ob(); extra.name(k, v); }
	Ob extra() { return extra; }
	@Override Object own(Object key) { if (key instanceof Integer i) return i < 0 || i >= n ? NOT_FOUND : a[i]; int i = Ob.index((String) key); return i >= 0 ? own(i) : named(Rt.canon((String) key)); }
	@Override public Object get(int i, Scriptable s) { return i < 0 || i >= n ? NOT_FOUND : a[i]; }
	@Override public void put(int i, Scriptable s, Object v) { if (i >= 0) set(i, v); }
	@Override public void put(String k, Scriptable s, Object v) { int i = Ob.index(k); if (i >= 0) set(i, v); else name(Rt.canon(k), v); }
	@Override public void delete(int i) { if (i >= 0 && i < n) a[i] = NOT_FOUND; }
	@Override public void delete(String k) { int i = Ob.index(k); if (i >= 0) delete(i); else if (extra != null) extra.drop(k); }
	@Override public Object[] getIds() { Object[] o = new Object[n]; int m = 0; for (int i = 0; i < n; i++) if (a[i] != NOT_FOUND) o[m++] = i; if (extra == null) return m == n ? o : Arrays.copyOf(o, m); Object[] x = extra.getIds(); o = Arrays.copyOf(o, m + x.length); System.arraycopy(x, 0, o, m, x.length); return o; }
}
