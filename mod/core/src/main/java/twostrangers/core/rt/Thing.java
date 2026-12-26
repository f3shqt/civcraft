package twostrangers.core.rt;

import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Symbol;
import org.mozilla.javascript.SymbolScriptable;
import org.mozilla.javascript.Undefined;

/** Base of the runtime's own objects. They are ordinary Scriptables, so Rhino's built-ins accept them, but carry none of Rhino's bookkeeping. */
public abstract class Thing implements Scriptable, SymbolScriptable {
	public static final Object U = Undefined.instance;
	abstract Object own(Object key); // key is a canonical String or an Integer; NOT_FOUND when absent
	/** Which entry of the world's prototype table this inherits from: see Rt.protos. */
	abstract int family();

	@Override public Object get(String k, Scriptable start) { return own(k); }
	@Override public Object get(int i, Scriptable start) { return own(i); }
	@Override public Object get(Symbol k, Scriptable start) { return NOT_FOUND; }
	@Override public boolean has(String k, Scriptable start) { return own(k) != NOT_FOUND; }
	@Override public boolean has(int i, Scriptable start) { return own(i) != NOT_FOUND; }
	@Override public boolean has(Symbol k, Scriptable start) { return false; }
	@Override public void put(String k, Scriptable start, Object v) { }
	@Override public void put(int i, Scriptable start, Object v) { }
	@Override public void put(Symbol k, Scriptable start, Object v) { }
	@Override public void delete(String k) { }
	@Override public void delete(int i) { }
	@Override public void delete(Symbol k) { }
	@Override public Scriptable getPrototype() { Rt r = Rt.now(); return r == null ? null : r.protos[family()]; }
	@Override public void setPrototype(Scriptable p) { }
	@Override public Scriptable getParentScope() { Rt r = Rt.now(); return r == null ? null : r.scope; }
	@Override public void setParentScope(Scriptable s) { }
	@Override public Object[] getIds() { return new Object[0]; }
	@Override public boolean hasInstance(Scriptable x) { return false; }
	@Override public Object getDefaultValue(Class<?> hint) {
		Rt r = Rt.now();
		String[] order = hint == ScriptRuntime.StringClass ? new String[] { "toString", "valueOf" } : new String[] { "valueOf", "toString" };
		for (String m : order) if (org.mozilla.javascript.ScriptableObject.getProperty(this, m) instanceof org.mozilla.javascript.Callable f) { Object v = f.call(Context.getCurrentContext(), r.scope, this, new Object[0]); if (!(v instanceof Scriptable) || v == U) return v; }
		throw ScriptRuntime.typeErrorById("msg.default.value", "object");
	}
}
