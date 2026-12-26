package twostrangers.core.rt;

import java.util.Arrays;
import org.mozilla.javascript.Scriptable;

/** Typed arrays, over plain Java arrays. */
public abstract class TArr extends Thing {
	public final int n;
	TArr(int n) { this.n = n; }
	int family() { return Rt.TYPED; }
	public abstract double at(int i); // no bounds check beyond Java's own
	public abstract void set(int i, double v);
	abstract TArr same(int n);
	abstract void copy(TArr from, int at, int off, int len);
	abstract void fill(double v, int a, int b);
	abstract Object raw();
	@Override Object own(Object key) { if (key instanceof Integer i) return i < 0 || i >= n ? NOT_FOUND : (Object) Rt.box(at(i)); String s = (String) key; int i = Ob.index(s); if (i >= 0) return own(i); return s.equals("length") ? (Object) Rt.box(n) : s.equals("byteLength") ? (Object) Rt.box(n * bytes()) : NOT_FOUND; }
	abstract int bytes();
	@Override public void put(int i, Scriptable s, Object v) { if (i >= 0 && i < n) set(i, Rt.n(v)); }
	@Override public void put(String k, Scriptable s, Object v) { int i = Ob.index(k); if (i >= 0) put(i, s, v); }
	@Override public Object[] getIds() { Object[] o = new Object[n]; for (int i = 0; i < n; i++) o[i] = i; return o; }

	private static void check(TArr a, TArr b) { if (a.getClass() != b.getClass()) throw new ClassCastException(); }
	public static final class F64 extends TArr { public final double[] a; F64(int n) { super(n); a = new double[n]; } public double at(int i) { return a[i]; } public void set(int i, double v) { a[i] = v; } TArr same(int n) { return new F64(n); } void copy(TArr f, int at, int o, int l) { check(this, f); System.arraycopy(((F64) f).a, o, a, at, l); } void fill(double v, int x, int y) { Arrays.fill(a, x, y, v); } Object raw() { return a; } int bytes() { return 8; } public String getClassName() { return "Float64Array"; } }
	public static final class F32 extends TArr { public final float[] a; F32(int n) { super(n); a = new float[n]; } public double at(int i) { return a[i]; } public void set(int i, double v) { a[i] = (float) v; } TArr same(int n) { return new F32(n); } void copy(TArr f, int at, int o, int l) { check(this, f); System.arraycopy(((F32) f).a, o, a, at, l); } void fill(double v, int x, int y) { Arrays.fill(a, x, y, (float) v); } Object raw() { return a; } int bytes() { return 4; } public String getClassName() { return "Float32Array"; } }
	public static final class I32 extends TArr { public final int[] a; final boolean un; I32(int n, boolean un) { super(n); a = new int[n]; this.un = un; } public double at(int i) { return un ? a[i] & 0xffffffffL : a[i]; } public void set(int i, double v) { a[i] = Rt.i32(v); } TArr same(int n) { return new I32(n, un); } void copy(TArr f, int at, int o, int l) { check(this, f); System.arraycopy(((I32) f).a, o, a, at, l); } void fill(double v, int x, int y) { Arrays.fill(a, x, y, Rt.i32(v)); } Object raw() { return a; } int bytes() { return 4; } public String getClassName() { return un ? "Uint32Array" : "Int32Array"; } }
	public static final class I16 extends TArr { public final short[] a; final boolean un; I16(int n, boolean un) { super(n); a = new short[n]; this.un = un; } public double at(int i) { return un ? a[i] & 0xffff : a[i]; } public void set(int i, double v) { a[i] = (short) Rt.i32(v); } TArr same(int n) { return new I16(n, un); } void copy(TArr f, int at, int o, int l) { check(this, f); System.arraycopy(((I16) f).a, o, a, at, l); } void fill(double v, int x, int y) { Arrays.fill(a, x, y, (short) Rt.i32(v)); } Object raw() { return a; } int bytes() { return 2; } public String getClassName() { return un ? "Uint16Array" : "Int16Array"; } }
	public static final class I8 extends TArr { public final byte[] a; final int kind; I8(int n, int kind) { super(n); a = new byte[n]; this.kind = kind; } public double at(int i) { return kind > 0 ? a[i] & 0xff : a[i]; } public void set(int i, double v) { a[i] = kind == 2 ? (byte) (v > 0 ? v >= 255 ? 255 : (int) Math.rint(v) : 0) : (byte) Rt.i32(v); } TArr same(int n) { return new I8(n, kind); } void copy(TArr f, int at, int o, int l) { check(this, f); System.arraycopy(((I8) f).a, o, a, at, l); } void fill(double v, int x, int y) { if (y > x) { set(x, v); Arrays.fill(a, x, y, a[x]); } } Object raw() { return a; } int bytes() { return 1; } public String getClassName() { return kind == 0 ? "Int8Array" : kind == 1 ? "Uint8Array" : "Uint8ClampedArray"; } }

	static TArr make(String kind, int n) {
		return switch (kind) {
			case "Float64Array" -> new F64(n); case "Float32Array" -> new F32(n);
			case "Int32Array" -> new I32(n, false); case "Uint32Array" -> new I32(n, true);
			case "Int16Array" -> new I16(n, false); case "Uint16Array" -> new I16(n, true);
			case "Int8Array" -> new I8(n, 0); case "Uint8Array" -> new I8(n, 1); case "Uint8ClampedArray" -> new I8(n, 2);
			default -> throw new IllegalArgumentException(kind); };
	}
	static TArr from(String kind, Object x, Rt rt) {
		if (x instanceof TArr t) { TArr o = make(kind, t.n); if (o.getClass() == t.getClass()) o.copy(t, 0, 0, t.n); else for (int i = 0; i < t.n; i++) o.set(i, t.at(i)); return o; }
		if (x == U) return make(kind, 0);
		if (!(x instanceof Scriptable)) return make(kind, (int) Rt.n(x));
		Arr a = rt.list(x);
		TArr o = make(kind, a.n);
		for (int i = 0; i < a.n; i++) o.set(i, Rt.n(a.at(i)));
		return o;
	}
}
