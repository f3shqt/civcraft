package twostrangers.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;

/** An open book on the right of the screen. The world stays in view beside it and can still be moved. */
final class Book {
	private static final Identifier PAPER = Identifier.withDefaultNamespace("textures/gui/book.png");
	private static final int INK = 0xff2b2018, FADED = 0xff7d6a52, LINK = 0xff1d5a8a, RED = 0xff9c2f22, RULE = 0x40715a3c;

	private record Place(String kind, String arg) {}
	private record Word(String t, int w, String link) {}
	private record Spot(int x0, int y0, int x1, int y1, Runnable go) {}
	private final Deque<Place> trail = new ArrayDeque<>();
	private Place now; private JsonObject page; private double scroll, aim; private int tall; private long asked;
	private final List<Spot> spots = new ArrayList<>();
	private final StrategyScreen screen; private final Font font = Minecraft.getInstance().font;
	int x, y, w, h; boolean typing; private String find = "";

	Book(StrategyScreen s) { screen = s; }
	boolean open() { return now != null; }
	String kind() { return now == null ? "" : now.kind; }
	void show(String kind, String arg) { if (now != null && !(now.kind.equals(kind) && now.arg.equals(arg))) { if (now.kind.equals(kind) && (kind.equals("story") || kind.equals("people"))) { /* same chapter, other page: no need to walk back through it */ } else trail.push(now); if (trail.size() > 30) trail.removeLast(); } go(new Place(kind, arg)); }
	/** a chapter from the shelf: starts a fresh trail, or closes the book if it is already open there */
	void chapter(String kind) { if (now != null && now.kind.equals(kind)) { close(); return; } trail.clear(); find = ""; go(new Place(kind, "")); }
	private void go(Place p) { boolean same = p.equals(now); now = p; typing = typing && p.kind.equals("people"); if (!same) { scroll = aim = 0; if (p.kind.equals("without")) page = null; } ask(); }
	void give(JsonObject ready) { trail.clear(); now = new Place("given", ""); page = ready; scroll = aim = 0; }
	void close() { now = null; page = null; trail.clear(); typing = false; spots.clear(); }
	void clearSpots() { spots.clear(); }
	void back() { if (trail.isEmpty()) close(); else go(trail.pop()); }
	private void ask() { Place p = now; asked = System.nanoTime(); if (p.kind.equals("given")) return; Link.ask(p.kind, p.arg, o -> { if (p.equals(now) && o.has("b")) page = o; }); }

	void draw(GuiGraphicsExtractor g, int mx, int my, double dt) {
		if (now == null) return; w = Math.min(232, g.guiWidth() - 20); h = g.guiHeight() - 16; spots.clear();
		if (w < 60 || h < 60) return;
		x = g.guiWidth() - w - 6; y = 8;
		boolean live = Bits.whole(Link.hud, "sp") > 0 || Bits.whole(Link.hud, "skip") == 1;
		if (live && System.nanoTime() - asked > 3_000_000_000L && !now.kind.equals("info") && !now.kind.equals("without") && !now.kind.equals("given")) ask();
		aim = Math.max(0, Math.min(aim, Math.max(0, tall - (h - 58)))); scroll += (aim - scroll) * (1 - Math.exp(-dt * 18)); if (Math.abs(aim - scroll) < .3) scroll = aim;
		cover(g, x, y, w, h); int left = x + 19, right = x + w - 17, wide = right - left;
		if (wide < 24) return;
		if (page == null) { g.text(font, now.kind.equals("without") ? "Working out what might have been..." : "Turning pages", left, y + 18, FADED, false); return; }
		String title = Bits.str(page, "title"); int tw = Math.max(1, font.width(title)); g.pose().pushMatrix(); float k = tw * 1.5f > wide - 14 ? Math.max(0.5f, Math.min(1.5f, (wide - 14f) / tw)) : 1.5f; g.pose().translate(left, y + 14); g.pose().scale(k, k); g.text(font, title, 0, 0, INK, false); g.pose().popMatrix();
		g.text(font, Bits.str(page, "sub"), left, y + 29, FADED, false); g.fill(left, y + 40, right, y + 41, RULE);
		boolean hot = in(mx, my, right - 10, y + 12, right + 2, y + 24); g.text(font, "x", right - 6, y + 14, hot ? RED : FADED, false); spots.add(new Spot(right - 10, y + 12, right + 4, y + 25, this::close));
		if (!trail.isEmpty()) link(g, "Back", right - font.width("Back"), y + 29, mx, my, this::back);
		int top = y + 44, bot = y + h - 14; g.enableScissor(left - 3, top, right + 3, bot); int cy = top + 3 - (int) Math.round(scroll), start = cy; int seen = spots.size();
		for (var e : Bits.list(page, "b")) { JsonObject b = e.getAsJsonObject(); cy = block(g, b, left, cy, wide, mx, my, top, bot); }
		g.disableScissor(); tall = cy - start + 6; spots.subList(seen, spots.size()).removeIf(s -> s.y1 < top || s.y0 > bot);
		if (tall > bot - top) { int len = Math.max(12, (bot - top) * (bot - top) / tall), at = top + (int) ((bot - top - len) * scroll / Math.max(1, tall - (bot - top) + 0.0)); g.fill(right + 4, at, right + 6, Math.min(bot, at + len), 0x60715a3c); }
	}

	/** The written book's own picture, stretched to a taller page without stretching its edges. */
	static void cover(GuiGraphicsExtractor g, int x, int y, int w, int h) {
		int L = 14, R = 14, T = 12, B = 14, sx = 20, sy = 1, sw = 146, sh = 180; int[] dx = { 0, L, w - R, w }, dy = { 0, T, h - B, h }, ux = { 0, L, sw - R, sw }, uy = { 0, T, sh - B, sh };
		for (int j = 0; j < 3; j++) for (int i = 0; i < 3; i++) { int step = j == 1 && i != 1 ? uy[2] - uy[1] : 9999; for (int o = dy[j]; o < dy[j + 1]; o += step) { int hh = Math.min(step, dy[j + 1] - o), uh = j == 1 && i != 1 ? hh : uy[j + 1] - uy[j]; g.blit(RenderPipelines.GUI_TEXTURED, PAPER, x + dx[i], y + o, sx + ux[i], sy + uy[j], dx[i + 1] - dx[i], hh, ux[i + 1] - ux[i], uh, 256, 256); } }
	}
	private static boolean in(int mx, int my, int x0, int y0, int x1, int y1) { return mx >= x0 && mx < x1 && my >= y0 && my < y1; }
	private void link(GuiGraphicsExtractor g, String t, int lx, int ly, int mx, int my, Runnable go) { int lw = font.width(t); boolean hot = in(mx, my, lx - 1, ly - 1, lx + lw + 1, ly + 10); g.text(font, t, lx, ly, hot ? RED : LINK, false); g.fill(lx, ly + 9, lx + lw, ly + 10, hot ? 0xa09c2f22 : 0x501d5a8a); spots.add(new Spot(lx - 1, ly - 2, lx + lw + 1, ly + 11, go)); }

	private int block(GuiGraphicsExtractor g, JsonObject b, int X, int Y, int W, int mx, int my, int top, int bot) {
		boolean show = Y < bot && Y > top - 400; int m = my >= top && my < bot ? my : -9999;
		switch (Bits.str(b, "k")) {
			case "p": return text(g, Bits.str(b, "t"), X, Y, W, Bits.whole(b, "dim") == 1 ? FADED : INK, mx, m, show) + 4;
			case "h": { Y += 6; g.text(font, Bits.str(b, "t"), X, Y, 0xff6b3a1e, false); g.fill(X, Y + 10, X + W, Y + 11, RULE); return Y + 14; }
			case "arrow": g.text(font, Bits.str(b, "t"), X + 8, Y, FADED, false); return Y + 12;
			case "dl": { int lw = Math.min(74, W / 3); for (var e : Bits.list(b, "r")) { JsonArray a = e.getAsJsonArray(); int y0 = text(g, a.get(0).getAsString(), X, Y, lw - 4, FADED, mx, m, show), y1 = text(g, a.get(1).getAsString(), X + lw, Y, W - lw, INK, mx, m, show); Y = Math.max(y0, y1) + 2; } return Y + 3; }
			case "ev": { String yr = String.valueOf(Bits.whole(b, "y")); int why = Bits.whole(b, "why"), ex = Bits.whole(b, "x"), ez = Bits.whole(b, "z"), in = 26, right = why > 0 ? 22 : 0; g.text(font, yr, X, Y, 0xff9a7b4f, false); boolean big = Bits.whole(b, "big") == 1; int end = text(g, Bits.str(b, "t"), X + in, Y, W - in - right, big ? 0xff5a1d12 : INK, mx, m, show);
				if (ex >= 0 && show) { boolean hot = in(mx, m, X, Y - 1, X + W - right, end); if (hot) g.fill(X - 2, Y - 2, X + W - right, end, 0x18000000); int fx = ex * 16 + 8, fz = ez * 16 + 8; spots.add(new Spot(X, Y - 1, X + W - right, end, () -> View.fly(fx, fz, Math.min(View.dist, 220)))); }
				if (why > 0 && show) link(g, "Why?", X + W - font.width("Why?"), Y, mx, m, () -> show("why", String.valueOf(why))); return end + 4; }
			case "row": { int id = Bits.whole(b, "id"); String o = Bits.str(b, "o"), n = Bits.str(b, "n"), s = Bits.str(b, "s"); int nw = n.isEmpty() ? 0 : font.width(n) + 5, end = text(g, Bits.str(b, "t"), X + 11, Y, W - 11 - nw, INK, -1, -1, show); if (!s.isEmpty()) end = text(g, s, X + 11, end, W - 11 - nw, FADED, -1, -1, show);
				g.fill(X, Y, X + 7, Y + 8, 0xff3b2a1d); g.fill(X + 1, Y + 1, X + 6, Y + 7, Bits.colour(Bits.str(b, "col"))); if (nw > 0) g.text(font, n, X + W - nw + 5, Y, FADED, false); if (in(mx, m, X - 2, Y - 2, X + W, end)) g.fill(X - 2, Y - 2, X + W + 1, end, 0x18000000); if (show) spots.add(new Spot(X - 2, Y - 2, X + W, end, () -> { show(o, String.valueOf(id)); if (o.equals("t")) screen.goTown(id); if (o.equals("p")) screen.goPerson(id); })); return end + 5; }
			case "mt": { int end = text(g, Bits.str(b, "l"), X, Y, W, FADED, mx, m, show); String v = Bits.str(b, "w"); g.text(font, v, X, end, INK, false); int p = Bits.whole(b, "v"), by = end + 10; g.fill(X, by, X + W, by + 5, 0xff6b5138); g.fill(X + 1, by + 1, X + W - 1, by + 4, 0xffcdb98f); g.fill(X + 1, by + 1, X + 1 + (W - 2) * p / 100, by + 4, p < 30 ? 0xffb5402f : 0xff5f8a3a); return by + 10; }
			case "bar": { int bx = X; for (var e : Bits.list(b, "b")) { JsonObject q = e.getAsJsonObject(); String t = Bits.str(q, "t"), a = Bits.str(q, "a"), arg = Bits.str(q, "arg"); int bw = font.width(t) + 9; if (bx > X && bx + bw > X + W) { bx = X; Y += 17; } boolean lit = Bits.whole(q, "on") == 1 || a.equals("follow") && View.follow != 0 && arg.equals(String.valueOf(View.follow)), hot = in(mx, m, bx, Y, bx + bw, Y + 14); button(g, bx, Y, bw, 14, lit, hot); g.text(font, a.equals("follow") && lit ? "Following" : t, bx + 5, Y + 3, lit ? 0xfffff3d0 : INK, false); if (show) spots.add(new Spot(bx, Y, bx + bw, Y + 14, () -> press(a, arg))); bx += bw + 3; } return Y + 20; }
			case "find": { g.fill(X, Y, X + W, Y + 14, 0xff6b5138); g.fill(X + 1, Y + 1, X + W - 1, Y + 13, typing ? 0xfffffbe9 : 0xfff3e6c4); g.text(font, find.isEmpty() && !typing ? "Find someone by name" : find + (typing && System.currentTimeMillis() / 500 % 2 == 0 ? "_" : ""), X + 4, Y + 3, find.isEmpty() ? FADED : INK, false); spots.add(new Spot(X, Y, X + W, Y + 14, () -> typing = true)); return Y + 20; }
			default: return Y;
		}
	}
	static void button(GuiGraphicsExtractor g, int x, int y, int w, int h, boolean lit, boolean hot) { g.fill(x, y, x + w, y + h, 0xff4b3520); g.fill(x + 1, y + 1, x + w - 1, y + h - 1, lit ? 0xff7a4f2a : hot ? 0xfff6e2ad : 0xffe3cc98); g.fill(x + 1, y + h - 2, x + w - 1, y + h - 1, lit ? 0xff5e3b1e : 0xffc4a970); }

	private void press(String a, String arg) {
		String[] q = arg.split(" "); switch (a) {
			case "open" -> show(q[0], q.length > 1 ? q[1] : "");
			case "go" -> View.fly(Integer.parseInt(q[0]) * 16 + 8, Integer.parseInt(q[1]) * 16 + 8, Math.min(View.dist, 260));
			case "follow" -> { int id = Integer.parseInt(q[0]); if (View.follow == id) View.follow = 0; else screen.follow(id); }
			case "nudge" -> { View.fly(Integer.parseInt(q[1]) * 16 + 8, Integer.parseInt(q[2]) * 16 + 8, 260); screen.nudge(q[0]); }
			case "act" -> { Link.act(q[0], q.length > 1 ? q[1] : "", o -> { String t = Bits.str(o, "say"); if (!t.isEmpty()) screen.say(t); if (now != null) ask(); }); if (q[0].equals("skip")) screen.say("Living through " + q[1] + " years."); }
			case "close" -> close();
			default -> { } }
	}

	/** Wraps text and makes {p:12|Name} into links. Returns the y below it. */
	private int text(GuiGraphicsExtractor g, String s, int X, int Y, int W, int col, int mx, int my, boolean show) {
		int cx = X; for (String par : s.split("\n", -1)) { cx = X; for (Word q : words(par)) { if (cx + q.w > X + W && cx > X) { cx = X; Y += 10; if (q.t.equals(" ")) continue; }
				if (show && !q.t.equals(" ")) { boolean hot = q.link != null && in(mx, my, cx, Y - 1, cx + q.w, Y + 10); g.text(font, q.t, cx, Y, q.link == null ? col : hot ? RED : LINK, false); if (q.link != null) { String[] l = q.link.split(":", 2); if (l.length == 2) spots.add(new Spot(cx, Y - 1, cx + q.w, Y + 10, () -> { show(l[0], l[1]); try { if (l[0].equals("t")) screen.goTown(Integer.parseInt(l[1])); if (l[0].equals("p")) screen.goPerson(Integer.parseInt(l[1])); } catch (NumberFormatException ignored) {} })); } }
				cx += q.w; } Y += 10; } return Y;
	}
	private List<Word> words(String s) {
		List<Word> out = new ArrayList<>(); int i = 0; while (i < s.length()) { int a = s.indexOf('{', i), b = a < 0 ? -1 : s.indexOf('|', a), c = b < 0 ? -1 : s.indexOf('}', b); if (c < 0) { split(out, s.substring(i), null); break; } split(out, s.substring(i, a), null); split(out, s.substring(b + 1, c), s.substring(a + 1, b)); i = c + 1; } return out;
	}
	private void split(List<Word> out, String s, String link) { int i = 0; while (i < s.length()) { int j = s.charAt(i) == ' ' ? i + 1 : s.indexOf(' ', i); if (j < 0) j = s.length(); String t = s.substring(i, j); out.add(new Word(t, font.width(t), link)); i = j; } }

	boolean over(double mx, double my) { return now != null && mx >= x && my >= y && mx < x + w && my < y + h; }
	void click(double mx, double my) { typing = false; for (int i = spots.size() - 1; i >= 0; i--) { Spot s = spots.get(i); if (mx >= s.x0 && mx < s.x1 && my >= s.y0 && my < s.y1) { s.go.run(); return; } } }
	void wheel(double n) { aim -= n * 36; }
	void type(String s) { if (find.length() < 24) { find += s; go(new Place("people", find)); } }
	void rub() { if (!find.isEmpty()) { find = find.substring(0, find.length() - 1); go(new Place("people", find)); } }
}
