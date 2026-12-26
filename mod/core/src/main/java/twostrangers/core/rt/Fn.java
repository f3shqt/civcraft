package twostrangers.core.rt;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

/** A function written in JavaScript and compiled ahead of time, or a small one written here. There is no `this` in our sources, so none is passed. */
public final class Fn extends Thing implements Function {
	/** n = how many arguments; a, b, c the first three (undefined when missing); r = all of them, only there when n > 3. */
	public interface Body { Object run(Frame f, int n, Object a, Object b, Object c, Object[] r); }
	final Frame env;
	final Body body;
	final String name;
	final int length;
	private Ob extra;
	public Fn(Frame env, String name, int length, Body body) { this.env = env; this.name = name; this.length = length; this.body = body; }
	static Fn java(String name, Body b) { return new Fn(null, name, 0, b); }

	Object apply(Object[] r) { int n = r.length; return body.run(env, n, n > 0 ? r[0] : U, n > 1 ? r[1] : U, n > 2 ? r[2] : U, r); }
	@Override public Object call(Context cx, Scriptable scope, Scriptable self, Object[] r) { return apply(r); }
	@Override public Scriptable construct(Context cx, Scriptable scope, Object[] r) { throw org.mozilla.javascript.ScriptRuntime.typeErrorById("msg.not.ctor", name); }
	int family() { return Rt.FUNCTION; }
	@Override public String getClassName() { return "Function"; }
	@Override Object own(Object k) { if ("name".equals(k)) return name; if ("length".equals(k)) return Rt.box(length); return extra == null ? NOT_FOUND : extra.own(k); }
	@Override public void put(String k, Scriptable s, Object v) { if (extra == null) extra = new Ob(); extra.dyn(k, v); }
	@Override public Object[] getIds() { return extra == null ? new Object[0] : extra.getIds(); }
}
