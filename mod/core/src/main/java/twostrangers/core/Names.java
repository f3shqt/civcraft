package twostrangers.core;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Every block state or material name ever used, by number. Only grows, so a number once seen always means the same thing. Shared by all worlds. */
public final class Names {
	private volatile String[] list = new String[1024];
	private volatile int size;
	private final Map<String, Short> ids = new HashMap<>();

	Names() { id(""); }

	public String get(int id) { return list[id & 0xffff]; }
	public int size() { return size; }

	synchronized short id(String name) {
		Short had = ids.get(name);
		if (had != null) return had;
		if (size >= 65535) throw new IllegalStateException("more than 65535 different block states");
		if (size == list.length) list = Arrays.copyOf(list, size * 2);
		list[size] = name;
		ids.put(name, (short) size);
		return (short) size++;
	}
}
