package twostrangers.core.rt;

import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;
import org.mozilla.javascript.Callable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.EcmaError;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.JavaScriptException;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;

/** What generated code stands on: one per world and thread. The common cases are quick and written here; everything else is handed to Rhino's own runtime, so the meaning stays JavaScript's. */
public final class Rt {
	public static final Object U = Undefined.instance;
	static final Object NF = Scriptable.NOT_FOUND;
	static final int OBJECT = 0, ARRAY = 1, FUNCTION = 2, MAP = 3, SET = 4, TYPED = 5;
	/** Never constant in the eyes of the Java compiler. */
	public static boolean yes = true;
	/** What a cut-off piece of a long function answers: carry on, or leave the loop around it. Anything else is what the function returns. */
	public static final Object GO = new Object(), NEXT = new Object(), OUT = new Object();

	private static final ThreadLocal<Rt> NOW = new ThreadLocal<>();
	static Rt now() { return NOW.get(); }
	public static void clear() { NOW.remove(); }

	public final Context cx;
	public final ScriptableObject scope;
	final Scriptable[] protos = new Scriptable[6];

	public Rt(Context cx, ScriptableObject scope) {
		this.cx = cx; this.scope = scope;
		String[] names = { "Object", "Array", "Function", "Map", "Set", "Object" };
		for (int k = 0; k < names.length; k++) protos[k] = ScriptableObject.getClassPrototype(scope, names[k]);
		NOW.set(this);
		install();
	}
	/** The same objects for the scripts Rhino still runs itself. */
	private void install() {
		Ob json = new Ob();
		json.name("parse", Fn.java("parse", (f, n, a, b, c, r) -> Json.parse(str(a))));
		json.name("stringify", Fn.java("stringify", (f, n, a, b, c, r) -> Json.text(a)));
		ScriptableObject.putProperty(scope, "JSON", json);
		Ob typed = new Ob();
		for (String m : new String[] { "fill", "set", "slice", "indexOf", "forEach", "join" }) typed.name(m, new Typed(m));
		protos[TYPED] = typed;
		for (String t : new String[] { "Int8Array", "Uint8Array", "Uint8ClampedArray", "Int16Array", "Uint16Array", "Int32Array", "Uint32Array", "Float32Array", "Float64Array" }) ScriptableObject.putProperty(scope, t, new Maker(t, typed));
		if (ScriptableObject.getProperty(scope, "Math") instanceof Scriptable m) {
			maths(m, "hypot", v -> v.length == 2 ? Num.hypot(v[0], v[1]) : Num.hypot(v)); maths(m, "sin", v -> StrictMath.sin(v[0])); maths(m, "cos", v -> StrictMath.cos(v[0])); maths(m, "tan", v -> StrictMath.tan(v[0]));
			maths(m, "exp", v -> StrictMath.exp(v[0])); maths(m, "log", v -> StrictMath.log(v[0])); maths(m, "atan2", v -> StrictMath.atan2(v[0], v[1])); maths(m, "pow", v -> Num.pow(v[0], v[1]));
		}
	}
	private interface Maths { double of(double[] v); }
	private static void maths(Scriptable m, String name, Maths f) { ScriptableObject.putProperty(m, name, Fn.java(name, (e, n, a, b, c, r) -> { double[] v = new double[Math.max(n, 2)]; Arrays.fill(v, Double.NaN); for (int k = 0; k < n; k++) v[k] = n(r != null ? r[k] : k == 0 ? a : k == 1 ? b : c); return box(f.of(name.equals("hypot") ? Arrays.copyOf(v, n) : v)); })); }
	/** Constructor of one kind of typed array, for scripts Rhino runs. */
	private static final class Maker extends org.mozilla.javascript.BaseFunction {
		private final String kind;
		Maker(String kind, Ob proto) { this.kind = kind; setImmunePrototypeProperty(proto); defineProperty("BYTES_PER_ELEMENT", (double) TArr.make(kind, 0).bytes(), READONLY); }
		@Override public Object call(Context cx, Scriptable s, Scriptable t, Object[] a) { return construct(cx, s, a); }
		@Override public Scriptable construct(Context cx, Scriptable s, Object[] a) { return TArr.from(kind, a.length > 0 ? a[0] : U, now()); }
		@Override public String getFunctionName() { return kind; }
	}

	/** Methods of typed arrays, likewise. */
	private static final class Typed extends org.mozilla.javascript.BaseFunction {
		private final String m;
		Typed(String m) { this.m = m; }
		@Override public Object call(Context cx, Scriptable s, Scriptable self, Object[] r) {
			Rt rt = now(); Object a = arg(r, 0), b = arg(r, 1), c = arg(r, 2);
			return switch (m) { case "fill" -> rt.m_fill(self, a, b, c); case "set" -> rt.m_set(self, a, b == U ? 0.0 : b); case "slice" -> rt.m_slice(self, a, b); case "indexOf" -> box(rt.m_indexOf(self, a)); case "forEach" -> rt.m_forEach(self, a); default -> rt.m_join(self, a); };
		}
	}

	// ---------- names and numbers ----------
	private static final ConcurrentHashMap<String, String> CANON = new ConcurrentHashMap<>();
	static String canon(String k) { String s = CANON.get(k); if (s != null) return s; s = k.intern(); if (CANON.size() < 12000) CANON.put(s, s); return s; }

	private static final Double[] BOX = new Double[2048];
	static { for (int k = 0; k < BOX.length; k++) BOX[k] = (double) (k - 512); }
	public static Object box(double d) { int i = (int) d; return i == d && i >= -512 && i < 1536 && (i != 0 || 1 / d > 0) ? BOX[i + 512] : (Object) d; }
	public static Object box(int i) { return i >= -512 && i < 1536 ? BOX[i + 512] : (Object) (double) i; }
	public static Object box(boolean b) { return b ? Boolean.TRUE : Boolean.FALSE; }
	public static Object box(Object o) { return o; }

	public static double n(Object v) {
		if (v instanceof Double d) return d;
		if (v == U) return Double.NaN;
		if (v == null) return 0;
		if (v instanceof Boolean b) return b ? 1 : 0;
		if (v instanceof String s) { int i = Ob.index(s); if (i >= 0) return i; }
		return v instanceof Number q ? q.doubleValue() : ScriptRuntime.toNumber(v);
	}
	public static double n(double d) { return d; }
	/** n(a || b) for a plain number b. */
	public static double nOr(Object v, double or) { return truthy(v) ? n(v) : or; }
	public static int i32(double d) { int i = (int) d; return i == d ? i : ScriptRuntime.toInt32(d); }
	public static int i32(Object v) { return i32(n(v)); }
	public static int i32(int i) { return i; }
	public static double u32(int i) { return i & 0xffffffffL; }
	public static boolean truthy(Object v) {
		if (v instanceof Boolean b) return b;
		if (v == U || v == null || v == NF) return false;
		if (v instanceof Double d) return d != 0 && d == d;
		if (v instanceof String s) return !s.isEmpty();
		if (v instanceof Thing) return true;
		return ScriptRuntime.toBoolean(v);
	}
	public static boolean truthy(double d) { return d != 0 && d == d; }

	static String num(int i) { return Num.text(i); }
	public static String str(double d) { return Num.text(d); }
	public static String str(boolean b) { return b ? "true" : "false"; }
	public static String str(Object v) {
		if (v instanceof String s) return s;
		if (v instanceof Number d) return Num.text(d.doubleValue());
		if (v == U) return "undefined";
		if (v == null) return "null";
		if (v instanceof Arr a) return join(a, ",");
		if (v instanceof Ob o && o.named("toString") == NF) return "[object Object]";
		return v instanceof Boolean ? v.toString() : ScriptRuntime.toString(v);
	}
	public static String cat(Object a, Object b) { return str(a).concat(str(b)); }
	public static String cat(Object... v) { StringBuilder s = new StringBuilder(); for (Object o : v) s.append(str(o)); return s.toString(); }
	public static Object add(Object a, Object b) {
		if (a instanceof Double x && b instanceof Double y) return box(x + y);
		if (a instanceof String || b instanceof String) return str(prim(a)).concat(str(prim(b)));
		a = prim(a); b = prim(b);
		return a instanceof CharSequence || b instanceof CharSequence ? str(a).concat(str(b)) : box(n(a) + n(b));
	}
	private static Object prim(Object v) { return v instanceof Arr || v instanceof Ob ? str(v) : v instanceof Scriptable s && v != U ? s.getDefaultValue(null) : v; }

	// ---------- comparing ----------
	public static boolean same(Object a, Object b) {
		if (a == b) return !(a instanceof Double d) || d.doubleValue() == d.doubleValue();
		if (a instanceof Number x) return b instanceof Number y && x.doubleValue() == y.doubleValue();
		if (a instanceof CharSequence) return b instanceof CharSequence && a.toString().equals(b.toString());
		if (a instanceof Boolean) return a.equals(b);
		return Undefined.isUndefined(a) && Undefined.isUndefined(b);
	}
	public static boolean same(Object a, double b) { return a instanceof Double d ? d == b : a instanceof Number q && q.doubleValue() == b; }
	public static boolean same(double a, Object b) { return same(b, a); }
	public static boolean same(Object a, boolean b) { return a instanceof Boolean x && x == b; }
	public static boolean same(boolean a, Object b) { return same(b, a); }
	/** Against a literal, which is interned and so usually the very same string. */
	public static boolean is(Object a, String lit) { return a == lit || a instanceof String s && s.equals(lit) || a instanceof CharSequence c && !(a instanceof String) && lit.contentEquals(c); }
	public static boolean loose(Object a, Object b) { return none(a) ? none(b) : !none(b) && (a instanceof Double x && b instanceof Double y ? x.doubleValue() == y.doubleValue() : a instanceof Arr || b instanceof Arr || a instanceof Ob || b instanceof Ob ? same(a, b) || a instanceof Scriptable != b instanceof Scriptable && ScriptRuntime.eq(prim(a), prim(b)) : ScriptRuntime.eq(a, b)); }
	public static boolean none(Object a) { return a == null || a == U || Undefined.isUndefined(a); }
	private static final int LT = 0, LE = 1, GT = 2, GE = 3;
	public static boolean lt(Object a, Object b) { return a instanceof Double x && b instanceof Double y ? x < y : order(a, b, LT); }
	public static boolean le(Object a, Object b) { return a instanceof Double x && b instanceof Double y ? x <= y : order(a, b, LE); }
	public static boolean gt(Object a, Object b) { return a instanceof Double x && b instanceof Double y ? x > y : order(a, b, GT); }
	public static boolean ge(Object a, Object b) { return a instanceof Double x && b instanceof Double y ? x >= y : order(a, b, GE); }
	private static boolean order(Object a, Object b, int how) {
		a = prim(a); b = prim(b);
		if (a instanceof CharSequence && b instanceof CharSequence) { int c = a.toString().compareTo(b.toString()); return how == LT ? c < 0 : how == LE ? c <= 0 : how == GT ? c > 0 : c >= 0; }
		double x = n(a), y = n(b);
		return how == LT ? x < y : how == LE ? x <= y : how == GT ? x > y : x >= y;
	}
	public static String typeof(Object v) { return v instanceof String ? "string" : v instanceof Double ? "number" : v == null ? "object" : v == U ? "undefined" : v instanceof Callable ? "function" : v instanceof Thing ? "object" : ScriptRuntime.typeof(v); }

	// ---------- in expressions ----------
	public static Object last(Object a, Object b) { return b; }
	public static double last(Object a, double b) { return b; }
	public static int last(Object a, int b) { return b; }
	public static boolean last(Object a, boolean b) { return b; }
	public static void drop(Object a) {}
	public static void drop(double a) {}
	public static void drop(int a) {}
	public static void drop(boolean a) {}

	// ---------- properties ----------
	public Object get(Object o, String k) { // k is a literal and not a number
		if (o instanceof Ob b) { Object v = b.named(k); return v != NF ? v : b.traps == null && !k.equals("toString") && !k.equals("hasOwnProperty") ? U : inherited(b, k); }
		if (o instanceof Arr a) { if (k == "length") return box(a.n); Object v = a.named(k); return v == NF ? inherited(a, k) : v; }
		return slow(o, k);
	}
	private static Object inherited(Scriptable o, String k) { Object v = ScriptableObject.getProperty(o, k); return v == NF ? U : v; }
	private Object slow(Object o, String k) {
		if (o instanceof CharSequence s) { if (k.equals("length")) return box(s.length()); }
		else if (o == null || o == U) throw ScriptRuntime.undefReadError(o, k);
		else if (o instanceof Thing t) { Object v = t.own(k); return v == NF ? inherited(t, k) : v; }
		return ours(ScriptRuntime.getObjectProp(o, k, cx, scope));
	}
	public Object len(Object o) { return o instanceof Arr a ? box(a.n) : get(o, "length"); }
	/** o.length where a number is wanted. */
	public double nlen(Object o) { return o instanceof Arr a ? a.n : o instanceof String s ? s.length() : o instanceof TArr t ? t.n : n(get(o, "length")); }
	public Object at(Object o, int i) {
		if (o instanceof Arr a) { if (i >= 0 && i < a.n) { Object v = a.a[i]; return v == NF ? U : v; } return i < 0 ? get(a, canon(Integer.toString(i))) : U; }
		if (o instanceof Ob b) { Object v = i >= 0 ? b.at(i) : b.dyn(Integer.toString(i)); return v == NF ? U : v; }
		if (o instanceof TArr t) return i >= 0 && i < t.n ? box(t.at(i)) : U;
		if (o instanceof String s) return i >= 0 && i < s.length() ? letter(s.charAt(i)) : U;
		if (o == null || o == U) throw ScriptRuntime.undefReadError(o, i);
		return ours(ScriptRuntime.getObjectIndex(o, i, cx, scope));
	}
	public Object at(Object o, double d) {
		int i = (int) d;
		if (i == d) return at(o, i);
		String s = str(d);
		if (o instanceof Ob b) { Object v = b.dyn(s); return v != NF ? v : inherited(b, s); }
		return get(o, canon(s));
	}
	public Object at(Object o, Object k) {
		if (k instanceof Double d) return at(o, d.doubleValue());
		String s = str(k);
		if (o instanceof Ob b) { Object v = b.dyn(s); return v != NF ? v : inherited(b, s); }
		int i = Ob.index(s);
		return i >= 0 ? at(o, i) : get(o, canon(s));
	}
	/** o[i] where a number is wanted. */
	public double nat(Object o, int i) { if (o instanceof TArr t) return i >= 0 && i < t.n ? t.at(i) : Double.NaN; return n(at(o, i)); }
	public double nat(Object o, double d) { int i = (int) d; if (i == d) return nat(o, i); return n(at(o, d)); }
	public double nat(Object o, Object k) { return k instanceof Double d ? nat(o, d.doubleValue()) : n(at(o, k)); }
	private static final String[] LETTERS = new String[256];
	static { for (int k = 0; k < 256; k++) LETTERS[k] = String.valueOf((char) k).intern(); }
	static String letter(char c) { return c < 256 ? LETTERS[c] : String.valueOf(c); }

	public Object set(Object o, String k, Object v) {
		if (o instanceof Ob b) b.name(k, v);
		else if (o instanceof Arr a) a.name(k, v);
		else if (o == null || o == U) throw ScriptRuntime.undefReadError(o, k);
		else if (o instanceof Scriptable s) ScriptableObject.putProperty(s, k, v);
		return v;
	}
	public Object put(Object o, int i, Object v) {
		if (o instanceof Arr a && i >= 0) a.set(i, v);
		else if (o instanceof TArr t) { if (i >= 0 && i < t.n) t.set(i, n(v)); }
		else if (o instanceof Ob b) { if (i >= 0) b.put(i, v); else b.dyn(Integer.toString(i), v); }
		else set(o, canon(Integer.toString(i)), v);
		return v;
	}
	public Object put(Object o, double d, Object v) {
		int i = (int) d;
		if (i == d) return put(o, i, v);
		String s = str(d);
		if (o instanceof Ob b) { b.dyn(s, v); return v; }
		return set(o, canon(s), v);
	}
	public Object put(Object o, Object k, Object v) {
		if (k instanceof Double d) return put(o, d.doubleValue(), v);
		String s = str(k);
		if (o instanceof Ob b) { b.dyn(s, v); return v; }
		int i = Ob.index(s);
		return i >= 0 ? put(o, i, v) : set(o, canon(s), v);
	}
	public double nput(Object o, int i, double v) { if (o instanceof TArr t) { if (i >= 0 && i < t.n) t.set(i, v); } else put(o, i, box(v)); return v; }
	public double nput(Object o, double d, double v) { int i = (int) d; if (i == d) return nput(o, i, v); put(o, d, box(v)); return v; }
	public double nput(Object o, Object k, double v) { if (k instanceof Double d) return nput(o, d.doubleValue(), v); put(o, k, box(v)); return v; }
	public boolean del(Object o, Object k) {
		String s = str(k);
		if (o instanceof Ob b) return b.drop(s);
		if (o instanceof Scriptable q && o != U) { int i = Ob.index(s); if (i >= 0) q.delete(i); else q.delete(s); return true; }
		throw ScriptRuntime.undefReadError(o, s);
	}
	public boolean in(Object k, Object o) {
		String s = str(k);
		if (o instanceof Ob b && b.dyn(s) != NF) return true;
		if (!(o instanceof Scriptable q) || o == U) throw ScriptRuntime.typeErrorById("msg.in.not.object");
		int i = Ob.index(s);
		return i >= 0 ? ScriptableObject.hasProperty(q, i) : ScriptableObject.hasProperty(q, s);
	}

	// ---------- making things ----------
	public static Shape shape(String... names) { return Shape.of(names); }
	public static Ob ob(Shape s, Object... v) { return new Ob(s, v); }
	public static Ob ob() { return new Ob(); }
	/** One more name for an object being written out. */
	public Ob plus(Ob o, String k, Object v) { o.dyn(k, v); return o; }
	public Ob plus(Ob o, Object k, Object v) { o.dyn(str(k), v); return o; }
	public Ob spread(Ob o, Object from) {
		if (from instanceof Ob b && b.traps == null) o.putAll(b);
		else if (from instanceof Scriptable s && from != U) for (Object id : s.getIds()) o.dyn(id.toString(), id instanceof Integer i ? s.get(i, s) : s.get(id.toString(), s));
		else if (from instanceof CharSequence c) for (int i = 0; i < c.length(); i++) o.put(i, letter(c.charAt(i)));
		return o;
	}
	public Ob trap(Ob o, String k, Object get, Object set) { if (o.traps == null) o.traps = new java.util.HashMap<>(); Object[] t = o.traps.computeIfAbsent(canon(k), q -> new Object[2]); if (get != null) t[0] = get; if (set != null) t[1] = set; return o; }
	public static Arr arr(Object... v) { return new Arr(v, v.length); }
	public static Arr arr() { return new Arr(); }
	public Arr plus(Arr a, Object v) { a.add(v); return a; }
	public Arr more(Arr a, Object from) { if (from instanceof Arr b) { int n = b.n; for (int i = 0; i < n; i++) a.add(b.at(i)); } else for (It it = iter(from); it.next(); ) a.add(it.v); return a; }
	/** The arguments from the k-th on, as an array of their own. */
	public static Arr rest(int k, int n, Object a, Object b, Object c, Object[] r) {
		if (r != null) return k >= n ? new Arr() : arr(Arrays.copyOfRange(r, k, n));
		Arr o = new Arr();
		if (k < 1 && n > 0) o.add(a); if (k < 2 && n > 1) o.add(b); if (k < 3 && n > 2) o.add(c);
		return o;
	}
	public static Object arg(Object[] r, int k) { return r == null || k >= r.length ? U : r[k]; }
	public static Object[] args(Arr a) { Object[] o = Arrays.copyOf(a.a, a.n); for (int k = 0; k < o.length; k++) if (o[k] == NF) o[k] = U; return o; }
	/** Written without "new Object[]" at every call. */
	public static Object[] many(Object... v) { return v; }

	public It iter(Object o) {
		if (o instanceof Arr a) return new It(a);
		if (o instanceof Bag b) return new It(b, b.set ? 0 : 2);
		if (o instanceof It i) return i;
		if (o instanceof TArr t) return new It(t);
		if (o instanceof CharSequence s) return new It(s.toString());
		return new It(list(o));
	}
	Arr list(Object o) {
		if (o instanceof Arr a) return a;
		if (o instanceof Thing || o instanceof CharSequence) { if (o instanceof Ob || o instanceof Fn) throw ScriptRuntime.typeErrorById("msg.not.iterable", str(o)); Arr a = new Arr(); for (It it = iter(o); it.next(); ) a.add(it.v); return a; }
		if (o instanceof NativeArray a) { int n = (int) a.getLength(); Arr c = new Arr(n); for (int i = 0; i < n; i++) c.add(ours(a.get(i, a))); return c; }
		if (o instanceof Scriptable s && o != U && s.get("length", s) instanceof Number q) { Arr c = new Arr(); for (int i = 0; i < q.intValue(); i++) { Object v = s.get(i, s); c.add(v == NF ? U : v); } return c; }
		throw ScriptRuntime.typeErrorById("msg.not.iterable", str(o));
	}
	/** Fresh arrays that Rhino's own functions hand back are turned into ours. */
	Object ours(Object v) {
		if (v instanceof NativeArray a) {
			Arr c = list(a);
			for (Object id : a.getIds()) if (id instanceof String k && !k.equals("length")) c.name(canon(k), a.get(k, a));
			return c;
		}
		if (v == NF || Undefined.isUndefined(v)) return U;
		if (v instanceof Number d && !(v instanceof Double)) return box(d.doubleValue());
		return v instanceof CharSequence ? v.toString() : v;
	}
	public String[] keysIn(Object o) {
		if (o instanceof Ob b) return b.keys();
		if (none(o)) return new String[0];
		if (!(o instanceof Scriptable s)) { String t = str(o); String[] q = new String[o instanceof CharSequence ? t.length() : 0]; for (int i = 0; i < q.length; i++) q[i] = num(i); return q; }
		Object[] ids = s.getIds(); String[] k = new String[ids.length]; for (int i = 0; i < k.length; i++) k[i] = ids[i].toString(); return k;
	}
	/** Still there? A for-in loop passes over what was deleted on the way. */
	public boolean still(Object o, String k) { return o instanceof Ob b ? b.dyn(k) != NF || b.traps != null : !(o instanceof Arr a) || a.own(k) != NF; }

	// ---------- calling ----------
	public Object call(Object f) { return f instanceof Fn g ? g.body.run(g.env, 0, U, U, U, null) : rhino(f); }
	public Object call(Object f, Object a) { return f instanceof Fn g ? g.body.run(g.env, 1, a, U, U, null) : rhino(f, a); }
	public Object call(Object f, Object a, Object b) { return f instanceof Fn g ? g.body.run(g.env, 2, a, b, U, null) : rhino(f, a, b); }
	public Object call(Object f, Object a, Object b, Object c) { return f instanceof Fn g ? g.body.run(g.env, 3, a, b, c, null) : rhino(f, a, b, c); }
	public Object callN(Object f, Object[] r) { return f instanceof Fn g ? g.apply(r) : rhino(f, r); }
	private Object rhino(Object f, Object... r) {
		if (!(f instanceof Callable c)) throw ScriptRuntime.typeErrorById("msg.isnt.function", str(f instanceof Scriptable && f != U ? "an object" : f), typeof(f));
		return ours(c.call(cx, scope, scope, r));
	}
	private Object method(Ob b, String m) { Object f = b.named(m); return f != NF ? f : inherited(b, m); }
	public Object callM(Object o, String m) { return o instanceof Ob b ? method(b, m) instanceof Fn g ? g.body.run(g.env, 0, U, U, U, null) : odd(o, m) : odd(o, m); }
	public Object callM(Object o, String m, Object a) { return o instanceof Ob b && method(b, m) instanceof Fn g ? g.body.run(g.env, 1, a, U, U, null) : odd(o, m, a); }
	public Object callM(Object o, String m, Object x, Object y) { return o instanceof Ob b && method(b, m) instanceof Fn g ? g.body.run(g.env, 2, x, y, U, null) : odd(o, m, x, y); }
	public Object callM(Object o, String m, Object x, Object y, Object z) { return o instanceof Ob b && method(b, m) instanceof Fn g ? g.body.run(g.env, 3, x, y, z, null) : odd(o, m, x, y, z); }
	public Object callMN(Object o, String m, Object[] r) { return o instanceof Ob b && method(b, m) instanceof Fn g ? g.apply(r) : odd(o, m, r); }
	/** o[k](...) */
	public Object callE(Object o, Object k, Object[] r) { Object f = at(o, k); if (f instanceof Fn g) return g.apply(r); return odd(o, str(k), r); }
	/** Everything that is not a function of ours kept in an object of ours. */
	Object odd(Object o, String m, Object... r) {
		if (o == null || o == U) throw ScriptRuntime.undefCallError(o, m);
		if (o instanceof It i && m.equals("next")) return i.step();
		if (o instanceof Fn f && (m.equals("call") || m.equals("apply"))) return m.equals("call") ? f.apply(r.length > 1 ? Arrays.copyOfRange(r, 1, r.length) : new Object[0]) : f.apply(r.length > 1 && !none(r[1]) ? args(list(r[1])) : new Object[0]);
		Scriptable self = o instanceof Scriptable s ? s : ScriptRuntime.toObject(cx, scope, o);
		Object f = ScriptableObject.getProperty(self, m);
		if (!(f instanceof Callable c)) throw ScriptRuntime.typeErrorById("msg.isnt.function", m, f == NF ? "undefined" : typeof(f));
		return ours(c.call(cx, scope, self, r));
	}
	public Object glob(String name) { Object v = ScriptableObject.getProperty(scope, name); if (v == NF) throw ScriptRuntime.constructError("ReferenceError", "\"" + name + "\" is not defined."); return v; }
	public String typeofGlob(String name) { Object v = ScriptableObject.getProperty(scope, name); return v == NF ? "undefined" : typeof(v); }
	public Object make(String kind, Object... r) {
		switch (kind) {
			case "Map": case "Set": { Bag b = new Bag(kind.equals("Set")); if (r.length > 0 && !none(r[0])) for (It it = iter(r[0]); it.next(); ) if (b.set) b.put(it.v, it.v); else b.put(at(it.v, 0), at(it.v, 1)); return b; }
			case "Array": { if (r.length == 1 && r[0] instanceof Number q) { Arr a = new Arr(); a.size(q.intValue()); return a; } return arr(r); }
			default: if (kind.endsWith("Array")) return TArr.from(kind, r.length > 0 ? r[0] : U, this);
		}
		Object f = glob(kind);
		if (!(f instanceof Function c)) throw ScriptRuntime.typeErrorById("msg.not.ctor", kind);
		return c.construct(cx, scope, r);
	}
	public Object regex(String source, String flags) { return ((Function) glob("RegExp")).construct(cx, scope, flags.isEmpty() ? new Object[] { source } : new Object[] { source, flags }); }
	private static final java.util.concurrent.atomic.AtomicInteger SLOTS = new java.util.concurrent.atomic.AtomicInteger();
	public static int slot() { return SLOTS.getAndIncrement(); }
	private Object[] patterns = new Object[256];
	/** A pattern without g or y keeps nothing between uses, so one is enough. */
	public Object pattern(int slot, String source, String flags) {
		if (slot >= patterns.length) patterns = Arrays.copyOf(patterns, slot * 2);
		Object p = patterns[slot];
		return p != null ? p : (patterns[slot] = regex(source, flags));
	}
	/** Something about to be taken apart by position. */
	public Object row(Object o) { return o instanceof Arr ? o : list(o); }
	public double[] numbers(Arr a) { double[] d = new double[a.n]; for (int i = 0; i < d.length; i++) d[i] = n(a.at(i)); return d; }

	public RuntimeException raise(Object v) { return new JavaScriptException(v, "the rules", 0); }
	public Object caught(Throwable e) {
		if (e instanceof JavaScriptException j) return j.getValue();
		Ob o = new Ob();
		o.name("name", e instanceof EcmaError q ? q.getName() : e instanceof StackOverflowError ? "RangeError" : "TypeError");
		o.name("message", e instanceof EcmaError q ? q.getErrorMessage() : e instanceof StackOverflowError ? "Maximum call stack size exceeded" : String.valueOf(e));
		o.name("stack", where(e));
		return o;
	}
	/** Where in the JavaScript something went wrong: generated methods carry the name and line of what they came from. */
	public static String where(Throwable e) {
		StringBuilder b = new StringBuilder(e instanceof RhinoException r ? r.getScriptStackTrace() : "");
		int n = 0;
		for (StackTraceElement s : e.getStackTrace()) if (s.getClassName().contains(".core.gen.") && !s.getMethodName().startsWith("lambda") && n++ < 12) { String m = s.getMethodName(); int u = m.lastIndexOf('_'); b.append("\tat ").append(u > 0 ? m.substring(0, u) : m).append(" (").append(s.getClassName().replaceAll(".*\\.", "").replaceAll("\\$.*", "")).append(" line ").append(u > 0 ? m.substring(u + 1) : "?").append(")\n"); }
		return b.toString();
	}

	// ---------- the functions of the language that our sources use ----------
	public Object keys(Object o) { String[] k = keysOwn(o); return arr((Object[]) k); }
	private String[] keysOwn(Object o) { if (none(o)) throw ScriptRuntime.typeErrorById("msg.undef.to.object"); return keysIn(o); }
	public Object values(Object o) { if (o instanceof Ob b && b.traps == null) return arr(b.values()); String[] k = keysOwn(o); Object[] v = new Object[k.length]; for (int i = 0; i < v.length; i++) v[i] = at(o, (Object) k[i]); return arr(v); }
	public Object entries(Object o) { String[] k = keysOwn(o); Object[] v = new Object[k.length]; for (int i = 0; i < v.length; i++) v[i] = arr(k[i], at(o, (Object) k[i])); return arr(v); }
	public Object fromEntries(Object o) { Ob b = new Ob(); for (It it = iter(o); it.next(); ) b.dyn(str(at(it.v, 0)), at(it.v, 1)); return b; }
	public Object assign(Object to, Object... from) { for (Object f : from) if (to instanceof Ob b) spread(b, f); else if (!none(f)) for (String k : keysIn(f)) put(to, (Object) k, at(f, (Object) k)); return to; }
	public static boolean isArray(Object o) { return o instanceof Arr || o instanceof NativeArray; }
	public Object from(Object o, Object f) {
		Arr a;
		if (o instanceof Ob b) { int n = (int) nOr(get(b, "length"), 0); a = new Arr(n); for (int i = 0; i < n; i++) a.add(f == U ? at(b, i) : call(f, at(b, i), box(i))); return a; }
		a = new Arr();
		if (f == U) return more(a, o);
		int i = 0;
		for (It it = iter(o); it.next(); ) a.add(call(f, it.v, box(i++)));
		return a;
	}
	public Object from(Object o) { return from(o, U); }
	public static boolean isInteger(Object v) { return v instanceof Number q && Math.rint(q.doubleValue()) == q.doubleValue() && !Double.isInfinite(q.doubleValue()); }
	public static boolean isFinite(Object v) { return v instanceof Number q && Math.abs(q.doubleValue()) <= Double.MAX_VALUE; }
	public Object parse(Object s) { return Json.parse(str(s)); }
	public Object stringify(Object v) { return Json.text(v); }

	// ---------- methods of arrays, strings, maps and sets, by name ----------
	// each: ours first, then an object that happens to have a function of that name, then Rhino.
	private static int clip(double d, int n) { return d != d ? 0 : d < 0 ? (int) Math.max(0, n + Math.ceil(d)) : (int) Math.min(n, d); }
	private static int clip(Object v, int n, int or) { return v == U ? or : clip(n(v), n); }

	public Object m_push(Object o, Object v) { if (o instanceof Arr a) { a.add(v); return box(a.n); } return callM(o, "push", v); }
	public Object m_push(Object o, Object... v) { if (o instanceof Arr a) { for (Object x : v) a.add(x); return box(a.n); } return callMN(o, "push", v); }
	public Object m_pop(Object o) { if (o instanceof Arr a) { if (a.n == 0) return U; Object v = a.at(a.n - 1); a.a[--a.n] = null; return v; } return callM(o, "pop"); }
	public Object m_shift(Object o) { if (o instanceof Arr a) { if (a.n == 0) return U; Object v = a.at(0); System.arraycopy(a.a, 1, a.a, 0, --a.n); a.a[a.n] = null; return v; } return callM(o, "shift"); }
	public Object m_unshift(Object o, Object... v) { if (o instanceof Arr a) { int n = a.n, k = v.length; if (k == 0) return box(n); a.size(n + k); System.arraycopy(a.a, 0, a.a, k, n); System.arraycopy(v, 0, a.a, 0, k); return box(a.n); } return callMN(o, "unshift", v); }
	public Object m_filter(Object o, Object f) { if (o instanceof Arr a) { Arr r = new Arr(); int n = a.n; for (int i = 0; i < n && i < a.n; i++) { Object v = a.a[i]; if (v != NF && truthy(call(f, v, box(i), a))) r.add(v); } return r; } return callM(o, "filter", f); }
	public Object m_map(Object o, Object f) { if (o instanceof Arr a) { int n = a.n; Object[] r = new Object[n]; Arrays.fill(r, NF); for (int i = 0; i < n && i < a.n; i++) { Object v = a.a[i]; if (v != NF) r[i] = call(f, v, box(i), a); } return new Arr(r, n); } return callM(o, "map", f); }
	public Object m_forEach(Object o, Object f) {
		if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n && i < a.n; i++) { Object v = a.a[i]; if (v != NF) call(f, v, box(i), a); } return U; }
		if (o instanceof Bag b) { for (Bag.Node q = b.head; (q = Bag.after(q)) != null; ) call(f, q.v, q.k, b); return U; }
		if (o instanceof TArr t) { for (int i = 0; i < t.n; i++) call(f, box(t.at(i)), box(i), t); return U; }
		return callM(o, "forEach", f);
	}
	public boolean m_some(Object o, Object f) { if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n && i < a.n; i++) { Object v = a.a[i]; if (v != NF && truthy(call(f, v, box(i), a))) return true; } return false; } return truthy(callM(o, "some", f)); }
	public boolean m_every(Object o, Object f) { if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n && i < a.n; i++) { Object v = a.a[i]; if (v != NF && !truthy(call(f, v, box(i), a))) return false; } return true; } return truthy(callM(o, "every", f)); }
	public Object m_find(Object o, Object f) { if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n; i++) { Object v = a.at(i); if (truthy(call(f, v, box(i), a))) return v; } return U; } return callM(o, "find", f); }
	public double m_findIndex(Object o, Object f) { if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n; i++) if (truthy(call(f, a.at(i), box(i), a))) return i; return -1; } return n(callM(o, "findIndex", f)); }
	public Object m_reduce(Object o, Object f, Object v) { if (o instanceof Arr a) { int n = a.n; for (int i = 0; i < n && i < a.n; i++) { Object x = a.a[i]; if (x != NF) v = callN(f, new Object[] { v, x, box(i), a }); } return v; } return callM(o, "reduce", f, v); }
	public Object m_flatMap(Object o, Object f) { if (o instanceof Arr a) { Arr r = new Arr(); int n = a.n; for (int i = 0; i < n && i < a.n; i++) { if (a.a[i] == NF) continue; Object v = call(f, a.a[i], box(i), a); if (v instanceof Arr b) for (int k = 0; k < b.n; k++) { if (b.a[k] != NF) r.add(b.a[k]); } else r.add(v); } return r; } return callM(o, "flatMap", f); }
	public double m_indexOf(Object o, Object v) {
		if (o instanceof Arr a) { for (int i = 0; i < a.n; i++) if (a.a[i] == v && !(v instanceof Double) || same(a.a[i], v)) return i; return -1; }
		if (o instanceof CharSequence s) return s.toString().indexOf(str(v));
		if (o instanceof TArr t) { for (int i = 0; i < t.n; i++) if (same(v, t.at(i))) return i; return -1; }
		return n(callM(o, "indexOf", v));
	}
	public double m_indexOf(Object o, Object v, Object from) { if (o instanceof CharSequence s) return s.toString().indexOf(str(v), (int) Math.max(0, nOr(from, 0))); if (o instanceof Arr a) { for (int i = clip(from, a.n, 0); i < a.n; i++) if (same(a.a[i], v)) return i; return -1; } return n(callM(o, "indexOf", v, from)); }
	public double m_lastIndexOf(Object o, Object v) { if (o instanceof Arr a) { for (int i = a.n - 1; i >= 0; i--) if (same(a.a[i], v)) return i; return -1; } if (o instanceof CharSequence s) return s.toString().lastIndexOf(str(v)); return n(callM(o, "lastIndexOf", v)); }
	public boolean m_includes(Object o, Object v) {
		if (o instanceof Arr a) { boolean nan = v instanceof Double d && d != d.doubleValue(); if (v instanceof Double q && q.isNaN()) nan = true; for (int i = 0; i < a.n; i++) { Object x = a.at(i); if (same(x, v) || nan && x instanceof Double e && e.isNaN()) return true; } return false; }
		if (o instanceof CharSequence s) return s.toString().contains(str(v));
		return truthy(callM(o, "includes", v));
	}
	public Object m_slice(Object o) { return m_slice(o, U, U); }
	public Object m_slice(Object o, Object x) { return m_slice(o, x, U); }
	public Object m_slice(Object o, Object x, Object y) {
		if (o instanceof Arr a) { int i = clip(x, a.n, 0), j = clip(y, a.n, a.n); return j <= i ? new Arr() : new Arr(Arrays.copyOfRange(a.a, i, j), j - i); }
		if (o instanceof CharSequence q) { String s = q.toString(); int i = clip(x, s.length(), 0), j = clip(y, s.length(), s.length()); return j <= i ? "" : s.substring(i, j); }
		if (o instanceof TArr t) { int i = clip(x, t.n, 0), j = Math.max(i, clip(y, t.n, t.n)); TArr r = t.same(j - i); r.copy(t, 0, i, j - i); return r; }
		return callM(o, "slice", x, y);
	}
	public Object m_splice(Object o, Object... r) {
		if (!(o instanceof Arr a)) return callMN(o, "splice", r);
		if (r.length == 0) return new Arr();
		int n = a.n, i = clip(r[0], n, 0), cut = r.length == 1 ? n - i : (int) Math.max(0, Math.min(n - i, nOr(r[1], 0))), add = Math.max(0, r.length - 2);
		Arr out = new Arr(Arrays.copyOfRange(a.a, i, i + cut), cut);
		int m = n - cut + add;
		if (m > a.a.length) a.a = Arrays.copyOf(a.a, m + (m >> 1));
		System.arraycopy(a.a, i + cut, a.a, i + add, n - i - cut);
		if (m < n) Arrays.fill(a.a, m, n, null);
		if (add > 0) System.arraycopy(r, 2, a.a, i, add);
		a.n = m;
		return out;
	}
	public Object m_concat(Object o, Object... r) {
		if (o instanceof Arr a) { Arr c = new Arr(Arrays.copyOf(a.a, Math.max(a.n, 4)), a.n); for (Object x : r) if (x instanceof Arr b) { for (int i = 0; i < b.n; i++) c.add(b.a[i]); } else if (x instanceof NativeArray) more(c, x); else c.add(x); return c; }
		if (o instanceof CharSequence) { StringBuilder b = new StringBuilder(o.toString()); for (Object x : r) b.append(str(x)); return b.toString(); }
		return callMN(o, "concat", r);
	}
	public Object m_reverse(Object o) { if (o instanceof Arr a) { for (int i = 0, j = a.n - 1; i < j; i++, j--) { Object v = a.a[i]; a.a[i] = a.a[j]; a.a[j] = v; } return a; } return callM(o, "reverse"); }
	static String join(Arr a, String by) { StringBuilder b = new StringBuilder(); for (int i = 0; i < a.n; i++) { if (i > 0) b.append(by); Object v = a.a[i]; if (v != NF && !none(v)) b.append(str(v)); } return b.toString(); }
	public Object m_join(Object o) { return m_join(o, ","); }
	public Object m_join(Object o, Object by) { if (o instanceof Arr a) return join(a, by == U ? "," : str(by)); if (o instanceof TArr) return join(list(o), by == U ? "," : str(by)); return callM(o, "join", by); }
	public Object m_fill(Object o, Object v) { return m_fill(o, v, U, U); }
	public Object m_fill(Object o, Object v, Object x) { return m_fill(o, v, x, U); }
	public Object m_fill(Object o, Object v, Object x, Object y) {
		if (o instanceof TArr t) { int i = clip(x, t.n, 0), j = clip(y, t.n, t.n); if (j > i) t.fill(n(v), i, j); return t; }
		if (o instanceof Arr a) { int i = clip(x, a.n, 0), j = clip(y, a.n, a.n); if (j > i) Arrays.fill(a.a, i, j, v); return a; }
		return callM(o, "fill", v, x, y);
	}
	public Object m_at(Object o, Object v) { if (o instanceof Arr a) { double d = n(v); int i = d != d ? 0 : (int) d; return a.at(i < 0 ? i + a.n : i); } return callM(o, "at", v); }
	public Object m_at(Object o, Object x, Object y) { return callM(o, "at", x, y); }
	public Object m_at(Object o, Object x, Object y, Object z) { return callM(o, "at", x, y, z); }

	public Object m_sort(Object o) { return m_sort(o, U); }
	public Object m_sort(Object o, Object f) {
		if (!(o instanceof Arr a)) return callM(o, "sort", f);
		int n = a.n, m = 0, un = 0;
		Object[] v = new Object[n];
		for (int i = 0; i < n; i++) { Object x = a.a[i]; if (x == U) un++; else if (x != NF) v[m++] = x; }
		if (m > 1) {
			if (none(f)) { String[] s = new String[m]; Integer[] at = new Integer[m]; for (int i = 0; i < m; i++) { s[i] = str(v[i]); at[i] = i; } Arrays.sort(at, (x, y) -> s[x].compareTo(s[y])); Object[] w = new Object[m]; for (int i = 0; i < m; i++) w[i] = v[at[i]]; v = w; }
			else new Sort(this, f, v, m).run();
		}
		System.arraycopy(v, 0, a.a, 0, m);
		Arrays.fill(a.a, m, m + un, U);
		Arrays.fill(a.a, m + un, n, NF);
		return a;
	}

	public Object m_get(Object o, Object k) { return o instanceof Bag b && !b.set ? b.get(k) : callM(o, "get", k); }
	public Object m_get(Object o, Object k, Object x) { return callM(o, "get", k, x); }
	public Object m_has(Object o, Object k) { return o instanceof Bag b ? b.hasKey(k) : callM(o, "has", k); }
	public Object m_has(Object o, Object k, Object x) { return callM(o, "has", k, x); }
	public Object m_add(Object o, Object k) { if (o instanceof Bag b && b.set) { b.put(k, k); return b; } return callM(o, "add", k); }
	public Object m_set(Object o, Object k) { if (o instanceof TArr t) { typed(t, k, 0); return U; } return callM(o, "set", k); }
	public Object m_set(Object o, Object k, Object v) { if (o instanceof Bag b && !b.set) { b.put(k, v); return b; } if (o instanceof TArr t) { typed(t, k, (int) n(v)); return U; } return callM(o, "set", k, v); }
	private void typed(TArr t, Object from, int at) {
		if (from instanceof TArr f && f.getClass() == t.getClass()) { t.copy(f, at, 0, f.n); return; }
		if (from instanceof TArr f) { for (int i = 0; i < f.n; i++) t.set(at + i, f.at(i)); return; }
		Arr a = list(from);
		for (int i = 0; i < a.n; i++) t.set(at + i, n(a.at(i)));
	}
	public Object m_delete(Object o, Object k) { return o instanceof Bag b ? b.remove(k) : callM(o, "delete", k); }
	public Object m_clear(Object o) { if (o instanceof Bag b) { b.clear(); return U; } return callM(o, "clear"); }
	public Object m_keys(Object o) { return o instanceof Bag b ? new It(b, 0) : callM(o, "keys"); }
	public Object m_values(Object o) { return o instanceof Bag b ? new It(b, b.set ? 0 : 1) : callM(o, "values"); }
	public Object m_entries(Object o) { return o instanceof Bag b ? new It(b, 2) : callM(o, "entries"); }

	public double m_charCodeAt(Object o, Object i) { if (o instanceof CharSequence s) { double d = n(i); int k = d != d ? 0 : (int) d; return k >= 0 && k < s.length() ? s.charAt(k) : Double.NaN; } return n(callM(o, "charCodeAt", i)); }
	public Object m_charAt(Object o, Object i) { if (o instanceof CharSequence s) { double d = n(i); int k = d != d ? 0 : (int) d; return k >= 0 && k < s.length() ? letter(s.charAt(k)) : ""; } return callM(o, "charAt", i); }
	public Object m_split(Object o, Object by) {
		if (o instanceof CharSequence q && by instanceof CharSequence p) {
			String s = q.toString(), d = p.toString();
			Arr a = new Arr();
			if (d.isEmpty()) { for (int i = 0; i < s.length(); i++) a.add(letter(s.charAt(i))); return a; }
			int i = 0;
			for (int j; (j = s.indexOf(d, i)) >= 0; i = j + d.length()) a.add(s.substring(i, j));
			a.add(s.substring(i));
			return a;
		}
		return callM(o, "split", by);
	}
	public Object m_replace(Object o, Object what, Object with) {
		if (o instanceof String s && what instanceof String w && with instanceof String x && x.indexOf('$') < 0) { int i = s.indexOf(w); return i < 0 ? s : s.substring(0, i) + x + s.substring(i + w.length()); }
		return callM(o, "replace", what, with);
	}
	public Object m_trim(Object o) { return o instanceof String s ? s.strip() : callM(o, "trim"); }
	public Object m_toLowerCase(Object o) { return o instanceof String s ? s.toLowerCase(java.util.Locale.ROOT) : callM(o, "toLowerCase"); }
	public Object m_toUpperCase(Object o) { return o instanceof String s ? s.toUpperCase(java.util.Locale.ROOT) : callM(o, "toUpperCase"); }
	public Object m_startsWith(Object o, Object w) { return o instanceof String s && w instanceof String x ? s.startsWith(x) : callM(o, "startsWith", w); }
	public Object m_endsWith(Object o, Object w) { return o instanceof String s && w instanceof String x ? s.endsWith(x) : callM(o, "endsWith", w); }
	public Object m_repeat(Object o, Object k) { return o instanceof String s ? s.repeat(Math.max(0, (int) n(k))) : callM(o, "repeat", k); }
}
