package twostrangers.core;

import java.util.Map;
import java.util.TreeMap;

/** How long things take on the world's thread. Times in milliseconds. */
public final class Timings {
	public record Line(long count, double average, double worst, double recent) {}
	private static final class Sum { long n; double all, worst, recent; }
	private final Map<String, Sum> sums = new TreeMap<>();

	synchronized void add(String what, long nanos) {
		Sum s = sums.computeIfAbsent(what, k -> new Sum());
		double ms = nanos / 1e6;
		s.recent = s.n == 0 ? ms : s.recent * .9 + ms * .1;
		s.n++; s.all += ms; s.worst = Math.max(s.worst, ms);
	}
	public synchronized Map<String, Line> lines() {
		Map<String, Line> o = new TreeMap<>();
		sums.forEach((k, s) -> o.put(k, new Line(s.n, s.all / s.n, s.worst, s.recent)));
		return o;
	}
	@Override public String toString() {
		StringBuilder b = new StringBuilder();
		lines().forEach((k, l) -> b.append(String.format(java.util.Locale.ROOT, "%-10s %8d times, average %8.3f ms, recent %8.3f ms, worst %8.1f ms%n", k, l.count(), l.average(), l.recent(), l.worst())));
		return b.toString();
	}
}
