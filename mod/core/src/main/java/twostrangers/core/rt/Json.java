package twostrangers.core.rt;

import java.util.HashMap;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

/** JSON.parse and JSON.stringify for the runtime's own objects. */
final class Json {
	private final String s;
	private int i;
	private final HashMap<String, String> names = new HashMap<>();
	private Json(String s) { this.s = s; }

	static Object parse(String s) {
		Json j = new Json(s);
		Object v = j.value(0);
		j.space();
		if (j.i < s.length()) throw j.bad();
		return v;
	}
	private RuntimeException bad() { return ScriptRuntime.constructError("SyntaxError", i >= s.length() ? "Unexpected end of JSON input" : "Unexpected token " + s.charAt(i) + " in JSON at position " + i); }
	private void space() { while (i < s.length()) { char c = s.charAt(i); if (c != ' ' && c != '\n' && c != '\t' && c != '\r') return; i++; } }
	private Object value(int deep) {
		space();
		if (i >= s.length() || deep > 2000) throw bad();
		char c = s.charAt(i);
		switch (c) {
			case '{': {
				i++; Ob o = new Ob(); space();
				if (i < s.length() && s.charAt(i) == '}') { i++; return o; }
				for (;;) {
					space();
					if (i >= s.length() || s.charAt(i) != '"') throw bad();
					String k = string();
					space();
					if (i >= s.length() || s.charAt(i++) != ':') { i--; throw bad(); }
					Object v = value(deep + 1);
					int n = Ob.index(k);
					if (n >= 0) o.put(n, v); else o.dyn(k, v);
					space();
					if (i >= s.length()) throw bad();
					char d = s.charAt(i);
					if (d == ',') i++; else if (d == '}') { i++; return o; } else throw bad();
				}
			}
			case '[': {
				i++; Arr a = new Arr(4); space();
				if (i < s.length() && s.charAt(i) == ']') { i++; return a; }
				for (;;) {
					a.add(value(deep + 1)); space();
					if (i >= s.length()) throw bad();
					char d = s.charAt(i);
					if (d == ',') i++; else if (d == ']') { i++; return a; } else throw bad();
				}
			}
			case '"': return string();
			case 't': word("true"); return true;
			case 'f': word("false"); return false;
			case 'n': word("null"); return null;
			default: return number();
		}
	}
	private void word(String w) { if (!s.startsWith(w, i)) throw bad(); i += w.length(); }
	private Object number() {
		int a = i, n = s.length();
		boolean whole = true;
		if (i < n && s.charAt(i) == '-') i++;
		int first = i;
		while (i < n) { char c = s.charAt(i); if (c >= '0' && c <= '9') i++; else if (c == '.' || c == 'e' || c == 'E' || c == '+' || c == '-') { whole = false; i++; } else break; }
		if (i == first) throw bad();
		if (whole && i - first < 10) { int v = Integer.parseInt(s, first, i, 10); return first == a ? Rt.box(v) : Rt.box(-(double) v); }
		try { return Double.valueOf(s.substring(a, i)); } catch (NumberFormatException e) { throw bad(); }
	}
	private String string() {
		int a = ++i, n = s.length();
		for (; i < n; i++) { char c = s.charAt(i); if (c == '"') return s.substring(a, i++); if (c == '\\') break; }
		StringBuilder b = new StringBuilder().append(s, a, i);
		for (; i < n; i++) {
			char c = s.charAt(i);
			if (c == '"') { i++; return b.toString(); }
			if (c != '\\') { b.append(c); continue; }
			if (++i >= n) break;
			c = s.charAt(i);
			switch (c) {
				case 'n': b.append('\n'); break; case 't': b.append('\t'); break; case 'r': b.append('\r'); break; case 'b': b.append('\b'); break; case 'f': b.append('\f'); break;
				case 'u': if (i + 4 >= n) throw bad(); try { b.append((char) Integer.parseInt(s, i + 1, i + 5, 16)); } catch (NumberFormatException e) { throw bad(); } i += 4; break;
				case '"': case '\\': case '/': b.append(c); break;
				default: throw bad();
			}
		}
		throw bad();
	}

	static Object text(Object v) { StringBuilder b = new StringBuilder(1024); return write(b, v, 0) ? b.toString() : Thing.U; }
	private static boolean write(StringBuilder b, Object v, int deep) {
		if (v == null) { b.append("null"); return true; }
		if (v instanceof CharSequence s) { quote(b, s.toString()); return true; }
		if (v instanceof Number n) { double d = n.doubleValue(); int i = (int) d; if (i == d) b.append(i); else if (d != d || Double.isInfinite(d)) b.append("null"); else b.append(Num.text(d)); return true; }
		if (v instanceof Boolean q) { b.append(q.booleanValue()); return true; }
		if (v == Thing.U || v == Scriptable.NOT_FOUND || v instanceof org.mozilla.javascript.Callable || org.mozilla.javascript.Undefined.isUndefined(v)) return false;
		if (deep > 2000) throw ScriptRuntime.typeErrorById("msg.cyclic.value");
		if (v instanceof Arr a) {
			b.append('[');
			for (int k = 0; k < a.n; k++) { if (k > 0) b.append(','); if (!write(b, a.a[k], deep + 1)) b.append("null"); }
			b.append(']');
			return true;
		}
		if (v instanceof Bag) { b.append("{}"); return true; }
		b.append('{');
		boolean some = false;
		if (v instanceof Ob o) {
			String[] keys = o.keys(); Object[] vals = o.values();
			for (int k = 0; k < keys.length; k++) { int back = b.length(); if (some) b.append(','); quote(b, keys[k]); b.append(':'); if (write(b, vals[k], deep + 1)) some = true; else b.setLength(back); }
		} else {
			Scriptable o = (Scriptable) v;
			if ("Array".equals(o.getClassName())) { b.setLength(b.length() - 1); return write(b, Rt.now().list(o), deep); }
			for (Object id : o.getIds()) { int back = b.length(); if (some) b.append(','); quote(b, id.toString()); b.append(':'); if (write(b, id instanceof Integer i ? o.get(i, o) : o.get(id.toString(), o), deep + 1)) some = true; else b.setLength(back); }
		}
		b.append('}');
		return true;
	}
	private static final char[] HEX = "0123456789abcdef".toCharArray();
	private static void quote(StringBuilder b, String s) {
		b.append('"');
		int from = 0, n = s.length();
		for (int k = 0; k < n; k++) {
			char c = s.charAt(k);
			if (c >= ' ' && c != '"' && c != '\\' && !Character.isSurrogate(c)) continue;
			if (Character.isHighSurrogate(c) && k + 1 < n && Character.isLowSurrogate(s.charAt(k + 1))) { k++; continue; }
			b.append(s, from, k); from = k + 1;
			switch (c) {
				case '"': b.append("\\\""); break; case '\\': b.append("\\\\"); break; case '\n': b.append("\\n"); break; case '\r': b.append("\\r"); break; case '\t': b.append("\\t"); break; case '\b': b.append("\\b"); break; case '\f': b.append("\\f"); break;
				default: b.append("\\u").append(HEX[c >> 12]).append(HEX[c >> 8 & 15]).append(HEX[c >> 4 & 15]).append(HEX[c & 15]);
			}
		}
		b.append(s, from, n).append('"');
	}
}
