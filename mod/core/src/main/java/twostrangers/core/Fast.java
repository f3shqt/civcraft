package twostrangers.core;

import org.mozilla.javascript.GeneratedClassLoader;

/** Defines the classes Rhino compiles. */
final class Fast {
	static final class Loader extends ClassLoader implements GeneratedClassLoader {
		Loader() { super(Fast.class.getClassLoader()); }
		@Override public Class<?> defineClass(String name, byte[] data) { String d = System.getProperty("twostrangers.dump"); if (d != null) try { java.nio.file.Files.write(java.nio.file.Path.of(d, name + ".class"), data); } catch (java.io.IOException e) { /* only for looking */ } return super.defineClass(name, data, 0, data.length, Fast.class.getProtectionDomain()); }
		@Override public void linkClass(Class<?> c) { resolveClass(c); }
	}
}
