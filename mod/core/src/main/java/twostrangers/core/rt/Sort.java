package twostrangers.core.rt;

/** Sorting as V8 does it (the listsort of Python by Tim Peters: runs, binary insertion, merging with galloping), so that even a comparison that contradicts itself gives the same order as in the browser. */
final class Sort {
	private final Rt rt;
	private final Object f;
	private final Object[] a;
	private final int n;
	private int gallop = 7, pending;
	private final int[] base = new int[85], size = new int[85];
	private Object[] tmp = new Object[0];
	Sort(Rt rt, Object f, Object[] a, int n) { this.rt = rt; this.f = f; this.a = a; this.n = n; }
	private double c(Object x, Object y) { double d = Rt.n(rt.call(f, x, y)); return d != d ? 0 : d; }

	void run() {
		int low = 0, left = n, min = left, r = 0;
		while (min >= 64) { r |= min & 1; min >>= 1; }
		min += r;
		while (left != 0) {
			int len = count(low, low + left);
			if (len < min) { int forced = Math.min(min, left); insert(low, low + len, low + forced); len = forced; }
			base[pending] = low; size[pending++] = len;
			collapse();
			low += len; left -= len;
		}
		while (pending > 1) { int k = pending - 2; if (k > 0 && size[k - 1] < size[k + 1]) k--; merge(k); }
	}
	private int count(int low, int high) {
		if (low + 1 == high) return 1;
		int len = 2;
		Object prev = a[low + 1];
		double o = c(prev, a[low]);
		boolean down = o < 0;
		for (int i = low + 2; i < high; i++, len++) { Object x = a[i]; o = c(x, prev); if (down ? o >= 0 : o < 0) break; prev = x; }
		if (down) for (int i = low, j = low + len - 1; i < j; i++, j--) { Object t = a[i]; a[i] = a[j]; a[j] = t; }
		return len;
	}
	private void insert(int low, int start, int high) {
		if (start == low) start++;
		for (; start < high; start++) {
			int l = low, r = start;
			Object p = a[start];
			while (l < r) { int m = l + (r - l >> 1); if (c(p, a[m]) < 0) r = m; else l = m + 1; }
			System.arraycopy(a, l, a, l + 1, start - l);
			a[l] = p;
		}
	}
	private boolean ok(int k) { return k < 2 || size[k - 2] > size[k - 1] + size[k]; }
	private void collapse() {
		while (pending > 1) {
			int k = pending - 2;
			if (!ok(k + 1) || !ok(k)) { if (size[k - 1] < size[k + 1]) k--; merge(k); }
			else if (size[k] <= size[k + 1]) merge(k);
			else break;
		}
	}
	private void merge(int i) {
		int ba = base[i], la = size[i], bb = base[i + 1], lb = size[i + 1];
		size[i] = la + lb;
		if (i == pending - 3) { base[i + 1] = base[i + 2]; size[i + 1] = size[i + 2]; }
		pending--;
		int k = right(a, a[bb], ba, la, 0);
		ba += k; la -= k;
		if (la == 0) return;
		lb = left(a, a[ba + la - 1], bb, lb, lb - 1);
		if (lb == 0) return;
		if (la <= lb) low(ba, la, bb, lb); else high(ba, la, bb, lb);
	}
	private int left(Object[] w, Object key, int b, int len, int hint) {
		int last = 0, off = 1;
		if (c(w[b + hint], key) < 0) {
			int max = len - hint;
			while (off < max) { if (c(w[b + hint + off], key) >= 0) break; last = off; off = (off << 1) + 1; if (off <= 0) off = max; }
			if (off > max) off = max;
			last += hint; off += hint;
		} else {
			int max = hint + 1;
			while (off < max) { if (c(w[b + hint - off], key) < 0) break; last = off; off = (off << 1) + 1; if (off <= 0) off = max; }
			if (off > max) off = max;
			int t = last; last = hint - off; off = hint - t;
		}
		last++;
		while (last < off) { int m = last + (off - last >> 1); if (c(w[b + m], key) < 0) last = m + 1; else off = m; }
		return off;
	}
	private int right(Object[] w, Object key, int b, int len, int hint) {
		int last = 0, off = 1;
		if (c(key, w[b + hint]) < 0) {
			int max = hint + 1;
			while (off < max) { if (c(key, w[b + hint - off]) >= 0) break; last = off; off = (off << 1) + 1; if (off <= 0) off = max; }
			if (off > max) off = max;
			int t = last; last = hint - off; off = hint - t;
		} else {
			int max = len - hint;
			while (off < max) { if (c(key, w[b + hint + off]) < 0) break; last = off; off = (off << 1) + 1; if (off <= 0) off = max; }
			if (off > max) off = max;
			last += hint; off += hint;
		}
		last++;
		while (last < off) { int m = last + (off - last >> 1); if (c(key, w[b + m]) < 0) off = m; else last = m + 1; }
		return off;
	}
	private Object[] room(int k) { if (tmp.length < k) tmp = new Object[k]; return tmp; }
	private void low(int ba, int la, int bb, int lb) {
		Object[] t = room(la);
		System.arraycopy(a, ba, t, 0, la);
		int d = ba, ct = 0, cb = bb;
		a[d++] = a[cb++];
		done: {
			if (--lb == 0) break done;
			if (la == 1) { System.arraycopy(a, cb, a, d, lb); a[d + lb] = t[ct]; return; }
			int g = gallop;
			for (;;) {
				int na = 0, nb = 0;
				for (;;) {
					if (c(a[cb], t[ct]) < 0) { a[d++] = a[cb++]; nb++; lb--; na = 0; if (lb == 0) break done; if (nb >= g) break; }
					else { a[d++] = t[ct++]; na++; la--; nb = 0; if (la == 1) { System.arraycopy(a, cb, a, d, lb); a[d + lb] = t[ct]; return; } if (na >= g) break; }
				}
				g++;
				boolean first = true;
				while (na >= 7 || nb >= 7 || first) {
					first = false;
					g = Math.max(1, g - 1); gallop = g;
					na = right(t, a[cb], ct, la, 0);
					if (na > 0) { System.arraycopy(t, ct, a, d, na); d += na; ct += na; la -= na; if (la == 1) { System.arraycopy(a, cb, a, d, lb); a[d + lb] = t[ct]; return; } if (la == 0) break done; }
					a[d++] = a[cb++];
					if (--lb == 0) break done;
					nb = left(a, t[ct], cb, lb, 0);
					if (nb > 0) { System.arraycopy(a, cb, a, d, nb); d += nb; cb += nb; lb -= nb; if (lb == 0) break done; }
					a[d++] = t[ct++];
					if (--la == 1) { System.arraycopy(a, cb, a, d, lb); a[d + lb] = t[ct]; return; }
				}
				g++; gallop = g;
			}
		}
		if (la > 0) System.arraycopy(t, ct, a, d, la);
	}
	private void high(int ba, int la, int bb, int lb) {
		Object[] t = room(lb);
		System.arraycopy(a, bb, t, 0, lb);
		int d = bb + lb - 1, ct = lb - 1, ca = ba + la - 1;
		a[d--] = a[ca--];
		done: {
			if (--la == 0) break done;
			if (lb == 1) { d -= la; ca -= la; System.arraycopy(a, ca + 1, a, d + 1, la); a[d] = t[ct]; return; }
			int g = gallop;
			for (;;) {
				int na = 0, nb = 0;
				for (;;) {
					if (c(t[ct], a[ca]) < 0) { a[d--] = a[ca--]; na++; la--; nb = 0; if (la == 0) break done; if (na >= g) break; }
					else { a[d--] = t[ct--]; nb++; lb--; na = 0; if (lb == 1) { d -= la; ca -= la; System.arraycopy(a, ca + 1, a, d + 1, la); a[d] = t[ct]; return; } if (nb >= g) break; }
				}
				g++;
				boolean first = true;
				while (na >= 7 || nb >= 7 || first) {
					first = false;
					g = Math.max(1, g - 1); gallop = g;
					int k = right(a, t[ct], ba, la, la - 1);
					na = la - k;
					if (na > 0) { d -= na; ca -= na; System.arraycopy(a, ca + 1, a, d + 1, na); la -= na; if (la == 0) break done; }
					a[d--] = t[ct--];
					if (--lb == 1) { d -= la; ca -= la; System.arraycopy(a, ca + 1, a, d + 1, la); a[d] = t[ct]; return; }
					k = left(t, a[ca], 0, lb, lb - 1);
					nb = lb - k;
					if (nb > 0) { d -= nb; ct -= nb; System.arraycopy(t, ct + 1, a, d + 1, nb); lb -= nb; if (lb == 1) { d -= la; ca -= la; System.arraycopy(a, ca + 1, a, d + 1, la); a[d] = t[ct]; return; } if (lb == 0) break done; }
					a[d--] = a[ca--];
					if (--la == 0) break done;
				}
				g++; gallop = g;
			}
		}
		if (lb > 0) System.arraycopy(t, 0, a, d - (lb - 1), lb);
	}
}
