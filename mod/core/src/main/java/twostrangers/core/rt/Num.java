package twostrangers.core.rt;

/** Arithmetic to the last bit as V8 does it, so that a seed gives the same history here and in the browser. Checked against Node in the tests. */
public final class Num {
	private Num() {}
	public static double hypot(double a, double b) {
		a = Math.abs(a); b = Math.abs(b);
		if (a == Double.POSITIVE_INFINITY || b == Double.POSITIVE_INFINITY) return Double.POSITIVE_INFINITY;
		if (a != a || b != b) return Double.NaN;
		double max = Math.max(a, b);
		if (max == 0) return 0;
		double n = a / max, sum = n * n, c = 0, q;
		c = sum - 0 - n * n; // zero, kept for the shape of the sum
		n = b / max; q = n * n - c;
		return Math.sqrt(sum + q) * max;
	}
	public static double hypot(double... v) {
		double max = 0, sum = 0, c = 0;
		boolean nan = false;
		for (double x : v) { if (x != x) nan = true; else max = Math.max(max, Math.abs(x)); }
		if (max == Double.POSITIVE_INFINITY) return max;
		if (nan) return Double.NaN;
		if (max == 0) return 0;
		for (double x : v) { double n = Math.abs(x) / max, s = n * n - c, p = sum + s; c = p - sum - s; sum = p; }
		return Math.sqrt(sum) * max;
	}
	public static double round(double x) { if (!(Math.abs(x) < 4503599627370496.0)) return x; double f = Math.floor(x); double r = x - f >= .5 ? f + 1 : f; return r == 0 ? x < 0 || 1 / x < 0 ? -0.0 : 0 : r; }
	public static double sign(double x) { return x > 0 ? 1 : x < 0 ? -1 : x; }
	public static double pow(double x, double y) { if (y != y || (x == 1 || x == -1) && Double.isInfinite(y)) return Double.NaN; return Math.pow(x, y); }
	public static double max(double... v) { double m = Double.NEGATIVE_INFINITY; for (double x : v) m = Math.max(m, x); return m; }
	public static double min(double... v) { double m = Double.POSITIVE_INFINITY; for (double x : v) m = Math.min(m, x); return m; }

	private static final String[] SMALL = new String[16384];
	public static String text(int i) { if (i >= 0 && i < SMALL.length) { String s = SMALL[i]; return s != null ? s : (SMALL[i] = Integer.toString(i)); } return Integer.toString(i); }
	/** A number as JavaScript writes it. */
	public static String text(double d) {
		int i = (int) d;
		if (i == d) return text(i);
		if (d != d) return "NaN";
		if (Double.isInfinite(d)) return d > 0 ? "Infinity" : "-Infinity";
		String s = Double.toString(Math.abs(d)); // shortest digits that read back the same, since Java 19
		int e = s.indexOf('E'), exp = e < 0 ? 0 : Integer.parseInt(s, e + 1, s.length(), 10);
		if (e >= 0) s = s.substring(0, e);
		int dot = s.indexOf('.');
		StringBuilder g = new StringBuilder(24).append(s, 0, dot).append(s, dot + 1, s.length());
		int point = dot + exp, lead = 0;
		while (lead < g.length() - 1 && g.charAt(lead) == '0') lead++;
		g.delete(0, lead); point -= lead;
		int end = g.length();
		while (end > 1 && g.charAt(end - 1) == '0') end--;
		g.setLength(end);
		int k = end;
		StringBuilder o = new StringBuilder(28);
		if (d < 0) o.append('-');
		if (k <= point && point <= 21) { o.append(g); for (int q = k; q < point; q++) o.append('0'); }
		else if (0 < point && point <= 21) o.append(g, 0, point).append('.').append(g, point, k);
		else if (-6 < point && point <= 0) { o.append("0."); for (int q = point; q < 0; q++) o.append('0'); o.append(g); }
		else { o.append(g.charAt(0)); if (k > 1) o.append('.').append(g, 1, k); o.append('e').append(point - 1 < 0 ? '-' : '+').append(Math.abs(point - 1)); }
		return o.toString();
	}
}
