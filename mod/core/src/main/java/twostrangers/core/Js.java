package twostrangers.core;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ContextFactory;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.JSScript;
import org.mozilla.javascript.RhinoException;
import org.mozilla.javascript.Script;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.Undefined;
import twostrangers.core.rt.Rt;

/** One JavaScript world: the bundle running in Rhino, compiled to Java classes. Belongs to the thread that made it. */
final class Js implements AutoCloseable {
	private static final Object[] NONE = {};
	static boolean trace;
	private static final ContextFactory FACTORY = new ContextFactory() {
		@Override protected Context makeContext() {
			Context cx = super.makeContext();
			cx.setLanguageVersion(Context.VERSION_ES6);
			cx.setInterpretedMode(false);
			cx.setGeneratingDebug(false);
			cx.setGeneratingSource(false);
			return cx;
		}
		@Override protected org.mozilla.javascript.GeneratedClassLoader createClassLoader(ClassLoader parent) { return new Fast.Loader(); }
	};

	/** The bundle, compiled once and then shared by every world that runs it. */
	static final class Code {
		final List<Object> parts = new ArrayList<>(); // a Script, or the name of a file that is already Java
		final List<String> slow = new ArrayList<>(), rhino = new ArrayList<>();
		long compileNanos;
	}
	private static Code built;
	private static Path builtFrom;
	private static long builtStamp;

	static synchronized Code code(Path bundle) throws IOException {
		long stamp = bundle == null ? 0 : Files.getLastModifiedTime(bundle).toMillis();
		if (built != null && java.util.Objects.equals(bundle, builtFrom) && stamp == builtStamp) return built;
		String all = bundle == null ? resource("bundle.es5.js") : Files.readString(bundle);
		Code c = new Code();
		long t = System.nanoTime();
		List<String[]> parts = split(all);
		parts.add(new String[] { "bridge.js", resource("bridge.js") });
		Object[] done = new Object[parts.size()];
		RuntimeException[] bad = new RuntimeException[1];
		// Files are independent, so a few threads can compile them side by side.
		java.util.concurrent.atomic.AtomicInteger next = new java.util.concurrent.atomic.AtomicInteger();
		Runnable work = () -> {
			Context cx = FACTORY.enterContext();
			try {
				for (int k; (k = next.getAndIncrement()) < done.length; ) {
					String[] p = parts.get(k);
					if (AHEAD && hash(p[1]).equals(ahead(p[0]))) { done[k] = p[0]; continue; }
					if (p[0].startsWith("src/")) synchronized (c.slow) { c.rhino.add(p[0]); }
					done[k] = cx.compileString(p[1], p[0], 1, null);
					if (((JSScript) done[k]).getDescriptor().getCode().getClass().getName().contains("Interpreter")) synchronized (c.slow) { c.slow.add(p[0]); }
				}
			} catch (RuntimeException e) { synchronized (bad) { bad[0] = e; } next.set(done.length); }
			finally { Context.exit(); }
		};
		Thread[] help = new Thread[Math.max(1, Math.min(4, Runtime.getRuntime().availableProcessors() - 1))];
		for (int k = 0; k < help.length; k++) { help[k] = new Thread(null, work, "Two Strangers compiler " + (k + 1), 32 << 20); help[k].setDaemon(true); help[k].start(); }
		for (Thread h : help) try { h.join(); } catch (InterruptedException e) { Thread.currentThread().interrupt(); throw new IOException("stopped while starting", e); }
		if (bad[0] != null) throw fault("reading the rules", bad[0]);
		c.parts.addAll(java.util.Arrays.asList(done));
		c.compileNanos = System.nanoTime() - t;
		built = c; builtFrom = bundle; builtStamp = stamp;
		return c;
	}

	/** -Dtwostrangers.rhino=true runs everything through Rhino's own compiler, to compare. */
	private static final boolean AHEAD = !Boolean.getBoolean("twostrangers.rhino");
	private static String ahead(String file) { try { return twostrangers.core.gen.Index.hash(file); } catch (LinkageError e) { return null; } }
	static String hash(String s) { long a = 0; for (int i = 0, n = s.length(); i < n; i++) a = a * 1000003L + s.charAt(i); return Long.toHexString(a); }

	private static String resource(String name) throws IOException {
		try (InputStream in = Js.class.getResourceAsStream("/twostrangers/" + name)) {
			if (in == null) throw new IOException("The rules are missing from this build (twostrangers/" + name + "). Run node tools/build.js mod, then mod/core/sync.sh.");
			return new String(in.readAllBytes(), StandardCharsets.UTF_8);
		}
	}

	/** One script per source file: a Java class has room for only so many names, and past that Rhino quietly interprets everything, about ten times slower. */
	private static List<String[]> split(String all) {
		List<String[]> o = new ArrayList<>();
		java.util.regex.Matcher m = java.util.regex.Pattern.compile("(?m)^/\\* ([\\w./-]+\\.js) \\*/$").matcher(all);
		int from = 0;
		String name = "start.js";
		while (m.find()) { if (m.start() > from) o.add(new String[] { name, all.substring(from, m.start()) }); name = m.group(1); from = m.end(); }
		o.add(new String[] { name, all.substring(from) });
		return o;
	}

	final Context cx;
	final ScriptableObject scope;
	final Rt rt;
	private Scriptable sim, city, bridge;

	Js(Code code) {
		cx = FACTORY.enterContext();
		scope = cx.initStandardObjects(null, false);
		scope.defineProperty("console", console(), ScriptableObject.DONTENUM);
		rt = new Rt(cx, scope);
		try {
			for (Object p : code.parts) {
				long t = System.nanoTime();
				if (p instanceof Script s) s.exec(cx, scope, scope); else twostrangers.core.gen.Index.run((String) p, rt);
				if (trace) System.out.println("  " + (p instanceof String s ? s : "script") + " " + (System.nanoTime() - t) / 1000000 + " ms");
			}
		}
		catch (RuntimeException | LinkageError e) { Rt.clear(); Context.exit(); throw fault("starting the rules", e); }
		sim = object(scope, "Sim"); city = object(scope, "City"); bridge = object(scope, "Bridge");
	}
	@Override public void close() { Rt.clear(); Context.exit(); }

	private Scriptable console() {
		Scriptable c = cx.newObject(scope);
		BaseFunction quiet = new BaseFunction() { @Override public Object call(Context cx, Scriptable s, Scriptable t, Object[] a) { return Undefined.instance; } };
		for (String n : new String[] { "log", "warn", "error", "info" }) ScriptableObject.putProperty(c, n, quiet);
		return c;
	}
	private static Scriptable object(Scriptable s, String n) { return ScriptableObject.getProperty(s, n) instanceof Scriptable o ? o : null; }

	boolean hasCity() { return city != null; }
	Object sim(String f, Object... a) { return on(sim, f, a); }
	Object city(String f, Object... a) { return on(city, f, a); }
	Object bridge(String f, Object... a) { return on(bridge, f, a); }
	Function simFunction(String f) { return (Function) ScriptableObject.getProperty(sim, f); }
	Function cityFunction(String f) { return (Function) ScriptableObject.getProperty(city, f); }
	Function bridgeFunction(String f) { return (Function) ScriptableObject.getProperty(bridge, f); }
	Object run(Function f, Object... a) { try { return f.call(cx, scope, scope, a); } catch (RuntimeException | StackOverflowError e) { throw fault(null, e); } }

	private Object on(Scriptable o, String f, Object... a) {
		if (o == null) throw new ScriptFault("That part of the rules is not in this build (" + f + ").", "", null);
		if (!(ScriptableObject.getProperty(o, f) instanceof Function g)) throw new ScriptFault("The rules have no " + f + " here.", "", null);
		try { return g.call(cx, scope, o, a == null ? NONE : a); }
		catch (RuntimeException | StackOverflowError e) { throw fault(null, e); }
	}

	static ScriptFault fault(String during, Throwable e) {
		if (e instanceof ScriptFault f) return f;
		String m = e instanceof StackOverflowError ? "the rules went round in circles until the stack was full" : e instanceof RhinoException r ? r.details() + (r.lineNumber() > 0 ? " (" + r.sourceName() + " line " + r.lineNumber() + ")" : "") : e.toString();
		return new ScriptFault((during == null ? "" : "While " + during + ": ") + m, Rt.where(e), e);
	}

	// ---------- reading what JavaScript hands back ----------
	static Object get(Scriptable o, String k) { return o.get(k, o); }
	static Object get(Scriptable o, int k) { return o.get(k, o); }
	static Scriptable obj(Object v) { return v instanceof Scriptable s && !Undefined.isUndefined(v) ? s : null; }
	static Scriptable obj(Scriptable o, String k) { return o == null ? null : obj(o.get(k, o)); }
	static double num(Scriptable o, String k, double or) { return num(o.get(k, o), or); }
	static double num(Object v, double or) { return v instanceof Number n ? n.doubleValue() : v instanceof Boolean b ? b ? 1 : 0 : or; }
	static int whole(Scriptable o, String k, int or) { return (int) num(o, k, or); }
	static String str(Scriptable o, String k) { return str(o.get(k, o)); }
	static String str(Object v) { return v instanceof CharSequence ? v.toString() : v instanceof Number ? Context.toString(v) : null; }
	static int length(Scriptable a) { return a == null ? 0 : (int) num(a.get("length", a), 0); }
	static boolean yes(Scriptable o, String k) { Object v = o.get(k, o); return v != Scriptable.NOT_FOUND && Context.toBoolean(v); }
	static int[] ints(Scriptable a) { int n = length(a); int[] o = new int[n]; for (int k = 0; k < n; k++) o[k] = (int) num(a.get(k, a), 0); return o; }
	static int rgb(String s, int or) { if (s != null && s.length() == 7 && s.charAt(0) == '#') try { return Integer.parseInt(s, 1, 7, 16); } catch (NumberFormatException e) { /* or */ } return or; }
}
