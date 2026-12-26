package twostrangers.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.InputConstants;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/** The world seen from above, with a free cursor. Almost nothing is written on it until you ask. */
public final class StrategyScreen extends Screen {
	private static final Identifier PLANKS = Identifier.withDefaultNamespace("textures/block/oak_planks.png"), LOG = Identifier.withDefaultNamespace("textures/block/stripped_oak_log.png");
	private record Shelf(String kind, String tip, ItemStack icon) {}
	private record Plate(int x0, int y0, int x1, int y1, Runnable go) {}
	private static final List<Shelf> SHELF = new ArrayList<>();
	private static final String[] SPEEDS = { "Paused", "A year a minute", "A year in ten seconds", "A year a second" };

	final Book book = new Book(this);
	private final List<Plate> plates = new ArrayList<>();
	private double pressX, pressY; private int button; private boolean dragging, overUi; private long lastFrame;
	private static String said = ""; private static double saidFor; private static int newsId; private static double newsFor;
	private static String god = ""; private static String godTell = ""; private boolean godOpen;
	private View.Hit under; private Folk.Person who; static int hoverTile = -1;
	private int lastPickX = Integer.MIN_VALUE, lastPickY = Integer.MIN_VALUE; private long lastPickAt;
	private static boolean plain; // F1: nothing at all on screen

	static void resetStatics() { said = ""; saidFor = 0; newsId = 0; newsFor = 0; god = ""; godTell = ""; hoverTile = -1; plain = false; }
	void resetLocal() { godOpen = false; dragging = false; button = -1; under = null; who = null; lastPickX = Integer.MIN_VALUE; book.close(); }

	public StrategyScreen() { super(Component.literal("Two Strangers")); }
	@Override protected void init() { if (SHELF.isEmpty()) { shelf("story", "The story so far (J)", Items.WRITTEN_BOOK); shelf("towns", "Towns (T)", Items.BELL); shelf("people", "People (P)", Items.PLAYER_HEAD); shelf("clans", "Clans (C)", Items.NAME_TAG); shelf("faith", "Beliefs (B)", Items.CANDLE); shelf("world", "The world (O)", Items.COMPASS); shelf("lens", "Map colours (M)", Items.FILLED_MAP); shelf("nudge", "Nudge them (G)", Items.FEATHER); } }
	private static void shelf(String k, String t, Item i) { SHELF.add(new Shelf(k, t, new ItemStack(i))); }
	@Override public boolean isPauseScreen() { return false; }
	@Override public boolean isInGameUi() { return true; }
	@Override public boolean shouldCloseOnEsc() { return false; }
	@Override public void removed() { if (dragging) { View.letGo(); dragging = false; } button = -1; godOpen = false; super.removed(); }
	@Override public void extractBackground(GuiGraphicsExtractor g, int mx, int my, float a) { /* the world is the background */ }

	/* ---------- places on screen, -1..1 with y up ---------- */
	private double nx(double mx) { return width <= 0 ? 0 : mx / width * 2 - 1; }
	private double ny(double my) { return height <= 0 ? 0 : 1 - my / height * 2; }

	/* ---------- every frame ---------- */
	@Override public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float a) {
		if (width <= 0 || height <= 0) return;
		long now = System.nanoTime(); double dt = lastFrame == 0 ? .016 : Math.min(.1, (now - lastFrame) / 1e9); lastFrame = now; plates.clear();
		keys(dt); overUi = book.over(mx, my);
		if (plain) { book.clearSpots(); hoverTile = -1; under = null; who = null; return; }
		if (!dragging && !overUi) {
			if (mx != lastPickX || my != lastPickY || View.moved || now - lastPickAt > 100_000_000L) {
				lastPickX = mx; lastPickY = my; lastPickAt = now;
				under = View.pick(nx(mx), ny(my));
				double far = under == null ? 9000 : Math.sqrt(sq(under.x() - View.x) + sq(under.y() - View.y) + sq(under.z() - View.z));
				who = View.dist < 300 ? Folk.pick(new net.minecraft.world.phys.Vec3(View.x, View.y, View.z), View.ray(nx(mx), ny(my)), far) : null;
			}
		} else if (overUi) { under = null; who = null; }
		hoverTile = under != null && who == null && View.dist < 900 ? under.tile() : -1;
		names(g, mx, my); talk(g, mx, my); g.nextStratum(); plaque(g, mx, my, dt); shelfRow(g, mx, my); news(g, mx, my, dt); if (godOpen) nudges(g, mx, my);
		book.draw(g, mx, my, dt);
		if (who != null && !overUi && !onPlate(mx, my)) g.setTooltipForNextFrame(font, List.of(Component.literal(who.name), Component.literal(who.act.isEmpty() ? who.job : who.act).withColor(0xffb9b0a0)), java.util.Optional.empty(), mx, my);
		else if (!god.isEmpty() && !overUi) g.setTooltipForNextFrame(font, Component.literal(godTell), mx, my);
	}
	private static double sq(double v) { return v * v; }
	private boolean onPlate(double mx, double my) { for (Plate p : plates) if (mx >= p.x0 && mx < p.x1 && my >= p.y0 && my < p.y1) return true; return false; }

	private void keys(double dt) {
		if (book.typing) return; double r = 0, f = 0, q = 0, t = 0; boolean fast = down(InputConstants.KEY_LSHIFT);
		if (down(InputConstants.KEY_W) || down(InputConstants.KEY_UP)) f++; if (down(InputConstants.KEY_S) || down(InputConstants.KEY_DOWN)) f--; if (down(InputConstants.KEY_D) || down(InputConstants.KEY_RIGHT)) r++; if (down(InputConstants.KEY_A) || down(InputConstants.KEY_LEFT)) r--;
		if (down(InputConstants.KEY_Q)) q--; if (down(InputConstants.KEY_E)) q++; if (down(InputConstants.KEY_R)) t++; if (down(InputConstants.KEY_F)) t--;
		if (r != 0 || f != 0) { double k = (fast ? 2.4 : 1) / Math.hypot(r, f); View.push(r * k, f * k, dt); CivClient.awake(); } if (q != 0 || t != 0) { View.turn(q * 110 * dt, t * 60 * dt); CivClient.awake(); }
	}
	private static boolean down(int key) { return InputConstants.isKeyDown(key); }

	/* ---------- town names, standing in the world like signs ---------- */
	private void names(GuiGraphicsExtractor g, int mx, int my) {
		if (View.dist < 60) return; List<Drape.Town> L = new ArrayList<>(Drape.towns.values()); L.sort((a, b) -> b.pop() - a.pop()); List<int[]> taken = new ArrayList<>(); float fade = (float) Mth.clamp((View.dist - 60) / 60, 0, 1);
		for (Drape.Town t : L) {
			double[] s = View.project(t.x(), View.groundAt(t.x(), t.z()) + 9 + Math.min(26, View.dist * .02), t.z()); if (s == null || Math.abs(s[0]) > 1.1 || Math.abs(s[1]) > 1.1) continue;
			String sub = Drape.word(t); float k = t.pop() > 90 ? 1.3f : t.pop() > 35 ? 1.1f : .9f; if (View.dist > 1300) k *= .85f; int nw = Math.max(font.width(t.name()), sub.isEmpty() ? 0 : (int) (font.width(sub) * .8)) + 12, nh = sub.isEmpty() ? 13 : 22; float x = (float) ((s[0] + 1) / 2 * width), y = (float) ((1 - s[1]) / 2 * height); int hw = (int) (nw * k / 2) + 1, hh = (int) (nh * k) + 1;
			boolean hit = false; for (int[] q : taken) if (x - hw < q[2] && x + hw > q[0] && y - hh < q[3] && y > q[1]) { hit = true; break; } if (hit) continue; taken.add(new int[] { (int) x - hw, (int) y - hh, (int) x + hw, (int) y });
			boolean hot = !overUi && mx >= x - hw && mx < x + hw && my >= y - hh && my < y; int col = Drape.colour(t); g.pose().pushMatrix(); g.pose().translate(x, y); g.pose().scale(k, k); int x0 = -nw / 2, x1 = nw / 2;
			g.fill(-1, 0, 1, 4, Bits.alpha(0xff3b2a1d, fade)); g.fill(x0 - 1, -nh - 1, x1 + 1, 1, Bits.alpha(0xff2a1c10, fade)); g.fill(x0, -nh, x1, 0, Bits.alpha(hot ? 0xfff7e6b8 : 0xffe8d3a0, fade)); g.fill(x0, -nh, x0 + 4, 0, Bits.alpha(col, fade)); g.fill(x0, -1, x1, 0, Bits.alpha(0xffb89a62, fade));
			g.text(font, t.name(), x0 + 7, -nh + 3, Bits.alpha(0xff2b2018, fade), false); if (!sub.isEmpty()) { g.pose().translate(x0 + 7, -nh + 13); g.pose().scale(.8f, .8f); g.text(font, sub, 0, 0, Bits.alpha(0xff6d5a42, fade), false); } g.pose().popMatrix();
			int id = t.id(); plates.add(new Plate((int) x - hw, (int) y - hh, (int) x + hw, (int) y, () -> { book.show("t", String.valueOf(id)); goTown(id); }));
		}
	}

	/* ---------- what people are saying ---------- */
	private void talk(GuiGraphicsExtractor g, int mx, int my) {
		if (View.dist > 150) return; List<Folk.Person> L = new ArrayList<>(); for (Folk.Person p : Folk.near()) if (!p.say.isEmpty() && !p.indoors) L.add(p); double cx = View.fx, cz = View.fz; L.sort((a, b) -> Double.compare(a.id == View.follow ? -1 : sq(a.x - cx) + sq(a.z - cz), b.id == View.follow ? -1 : sq(b.x - cx) + sq(b.z - cz))); List<int[]> taken = new ArrayList<>(); int n = 0;
		for (Folk.Person p : L) {
			if (n >= 6) break; double[] s = View.project(p.x, p.y + p.height() + .35, p.z); if (s == null || Math.abs(s[0]) > 1 || Math.abs(s[1]) > 1) continue; var lines = font.split(Component.literal(p.say), 118); int w = 0; for (var q : lines) w = Math.max(w, font.width(q)); w += 8; int h = lines.size() * 9 + 5; float x = (float) ((s[0] + 1) / 2 * width), y = (float) ((1 - s[1]) / 2 * height) - 4; int hw = w / 2 + 1;
			boolean hit = false; for (int[] q : taken) if (x - hw < q[2] && x + hw > q[0] && y - h < q[3] && y > q[1]) { hit = true; break; } if (hit) continue; taken.add(new int[] { (int) x - hw, (int) y - h, (int) x + hw, (int) y }); n++;
			float f = (float) Math.min(1, p.sayAge * 5); g.pose().pushMatrix(); g.pose().translate(x, y + (1 - f) * 4); int x0 = -w / 2, x1 = x0 + w; int edge = Bits.alpha(0xff3b2a1d, f), in = Bits.alpha(0xfffbf4de, f); g.fill(x0 + 1, -h - 1, x1 - 1, 1, edge); g.fill(x0, -h, x1, 0, edge); g.fill(x0 + 1, -h, x1 - 1, 0, in); g.fill(-2, 0, 2, 1, in); g.fill(-3, 1, 3, 2, edge); g.fill(-1, 1, 1, 2, in); g.fill(-1, 2, 1, 3, edge);
			int ty = -h + 3; for (var q : lines) { g.text(font, q, x0 + 4, ty, Bits.alpha(0xff2b2018, f), false); ty += 9; } g.pose().popMatrix(); int id = p.id, why = p.why; plates.add(new Plate((int) x - hw, (int) y - h, (int) x + hw, (int) y, () -> { if (why > 0) book.show("why", String.valueOf(why)); else book.show("p", String.valueOf(id)); }));
		}
	}

	/* ---------- the date on a wooden sign ---------- */
	private static void wood(GuiGraphicsExtractor g, int x, int y, int w, int h) { g.fill(x - 1, y - 1, x + w + 1, y + h + 1, 0xff2a1c10); for (int j = 0; j < h; j += 16) for (int i = 0; i < w; i += 16) { int a = Math.min(16, w - i), b = Math.min(16, h - j); g.blit(RenderPipelines.GUI_TEXTURED, PLANKS, x + i, y + j, 0, 0, a, b, 16, 16); } g.fill(x, y, x + w, y + 1, 0x40fff0c0); g.fill(x, y + h - 1, x + w, y + h, 0x50000000); }
	private void plaque(GuiGraphicsExtractor g, int mx, int my, double dt) {
		if (!Link.ready) return; boolean skipping = Bits.whole(Link.hud, "skip") == 1; String year = "Year " + Bits.whole(Link.hud, "y"), rest = (skipping ? "Skipping, " : Bits.str(Link.hud, "mo") + ", ") + Bits.whole(Link.hud, "pop") + " people"; int sp = Bits.whole(Link.hud, "sp"), w = Math.max(96, Math.max((int) (font.width(year) * 1.5f), font.width(rest)) + 16), x = 8, y = 8; wood(g, x, y, w, 46); g.fill(x + 3, y + 3, x + w - 3, y + 29, 0xff8c6a3c); g.fill(x + 4, y + 4, x + w - 4, y + 28, 0xffeeddb0);
		g.pose().pushMatrix(); g.pose().translate(x + 7, y + 5); g.pose().scale(1.5f, 1.5f); g.text(font, year, 0, 0, 0xff24160a, false); g.pose().popMatrix(); g.text(font, rest, x + 7, y + 18, 0xff5a4429, false);
		for (int i = 0; i < 4; i++) { int bx = x + 7 + i * 20, by = y + 31, s = i; boolean lit = sp == i, hot = !overUi && mx >= bx && mx < bx + 18 && my >= by && my < by + 11; Book.button(g, bx, by, 18, 11, lit, hot); int c = lit ? 0xfffff3d0 : 0xff2b2018; if (i == 0) { g.fill(bx + 6, by + 3, bx + 8, by + 8, c); g.fill(bx + 10, by + 3, bx + 12, by + 8, c); } else for (int k = 0; k < i; k++) { int ax = bx + 9 - i * 2 + k * 4; for (int j = 0; j < 3; j++) g.fill(ax + j, by + 3 + j, ax + j + 1, by + 8 - j, c); }
			plates.add(new Plate(bx, by, bx + 18, by + 11, () -> speed(s))); if (hot) g.setTooltipForNextFrame(font, Component.literal(SPEEDS[i]), mx, my); }
		if (saidFor > 0) {
			saidFor -= dt;
			int plaqueRight = x + w + 10, rightEdge = book.open() ? width - book.w - 14 : width - 12;
			int avail = rightEdge - plaqueRight - 14;
			int tyBase = avail < 100 ? y + 52 : 10;
			int leftMin = avail < 100 ? 8 : plaqueRight;
			int maxW = Math.max(80, (avail < 100 ? rightEdge - 8 : rightEdge - plaqueRight) - 14);
			int sw = Math.min(maxW, Math.max(1, font.width(said)));
			var lines = font.split(Component.literal(said), sw); int bw = 0; for (var l : lines) bw = Math.max(bw, font.width(l));
			int bx = Math.max(leftMin, leftMin + ((rightEdge - leftMin) - (bw + 12)) / 2), h = lines.size() * 10 + 6;
			float f = (float) Math.min(1, saidFor * 2);
			g.fill(bx - 1, tyBase - 1, bx + bw + 13, tyBase + 1 + h, Bits.alpha(0xff2a1c10, f)); g.fill(bx, tyBase, bx + bw + 12, tyBase + h, Bits.alpha(0xfff3e6c4, f));
			int ty = tyBase + 4; for (var l : lines) { g.text(font, l, bx + 6, ty, Bits.alpha(0xff2b2018, f), false); ty += 10; }
		}
	}
	void say(String t) { said = t; saidFor = 5.5; }
	private void speed(int s) { Link.act("speed", String.valueOf(s), null); Link.hud.addProperty("sp", s); if (s == 0) Link.hud.addProperty("skip", 0); say(SPEEDS[s] + "."); }

	/* ---------- the shelf of books ---------- */
	private void shelfRow(GuiGraphicsExtractor g, int mx, int my) {
		int n = SHELF.size(), x = 8, y = height - 28, asking = Bits.whole(Link.hud, "pr"); wood(g, x, y, n * 21 + 3, 20);
		for (int i = 0; i < n; i++) { Shelf s = SHELF.get(i); int bx = x + 2 + i * 21; boolean hot = !overUi && mx >= bx && mx < bx + 20 && my >= y && my < y + 20, lit = book.kind().equals(s.kind) || s.kind.equals("nudge") && (godOpen || !god.isEmpty()) || s.kind.equals("lens") && Drape.lens > 0; if (lit) g.fill(bx, y + 1, bx + 20, y + 19, 0x70fff0c0); else if (hot) g.fill(bx, y + 1, bx + 20, y + 19, 0x40fff0c0);
			g.item(s.icon, bx + 2, y + 2); if (s.kind.equals("story") && asking > 0) { g.nextStratum(); g.fill(bx + 12, y - 2, bx + 21, y + 8, 0xff9c2f22); g.centeredText(font, String.valueOf(asking), bx + 17, y - 1, 0xffffffff); } plates.add(new Plate(bx, y, bx + 21, y + 20, () -> shelfPress(s.kind))); if (hot) g.setTooltipForNextFrame(font, Component.literal(s.kind.equals("lens") ? "Map: " + Drape.LENS[Drape.lens] + " (M, Shift+M off)" : s.tip), mx, my); }
	}
	private void shelfPress(String k) { switch (k) { case "lens" -> lens(down(InputConstants.KEY_LSHIFT) || down(InputConstants.KEY_RSHIFT)); case "nudge" -> { if (!god.isEmpty()) god = ""; else godOpen = !godOpen; } default -> book.chapter(k); } }
	private void lens(boolean clear) { Drape.lens = clear ? 0 : (Drape.lens + 1) % Drape.LENS.length; Drape.dirty = true; FarMap.markAllDirty(); say(Drape.LENS[Drape.lens] + ". " + Drape.TELL[Drape.lens]); }

	/* ---------- one line of news, along the bottom ---------- */
	private void news(GuiGraphicsExtractor g, int mx, int my, double dt) {
		JsonObject n = Bits.obj(Link.hud, "news"); if (n == null) return; int id = Bits.whole(Link.hud, "eid"); if (id != newsId) { newsId = id; newsFor = 14; } newsFor -= dt; if (newsFor <= 0) return;
		String t = Bits.str(n, "t"); int x = 8 + SHELF.size() * 21 + 12, max = width - x - (book.open() ? book.w + 14 : 10); if (max < 80) return; if (font.width(t) > max - 14) t = font.plainSubstrByWidth(t, max - 24) + "..."; int w = font.width(t) + 14, y = height - 25; float f = (float) Math.min(1, newsFor); boolean hot = !overUi && mx >= x && mx < x + w && my >= y && my < y + 14;
		g.fill(x - 1, y - 1, x + w + 1, y + 15, Bits.alpha(0xff2a1c10, f)); g.fill(x, y, x + w, y + 14, Bits.alpha(hot ? 0xfffbf0cf : 0xfff3e6c4, f)); g.text(font, t, x + 7, y + 3, Bits.alpha(0xff2b2018, f), false);
		int why = Bits.whole(n, "why"), ex = Bits.whole(n, "x"), ez = Bits.whole(n, "z"); plates.add(new Plate(x, y, x + w, y + 14, () -> { if (why > 0) book.show("why", String.valueOf(why)); if (ex >= 0 && ez >= 0) View.fly(ex * 16 + 8, ez * 16 + 8, Math.min(View.dist, 260)); }));
	}

	/* ---------- nudges ---------- */
	private static final Item[] GODS = { Items.TRIDENT, Items.WHEAT, Items.CAMPFIRE, Items.OAK_DOOR, Items.NETHER_STAR };
	private void nudges(GuiGraphicsExtractor g, int mx, int my) {
		JsonArray L = Bits.list(Link.hud, "gods"); int w = 118, h = L.size() * 21 + 4, x = 8 + 7 * 21, y = height - 32 - h; wood(g, x, y, w, h); int i = 0;
		for (var e : L) { JsonArray a = e.getAsJsonArray(); String k = a.get(0).getAsString(), tell = a.get(2).getAsString(); int by = y + 2 + i * 21; boolean hot = !overUi && mx >= x && mx < x + w && my >= by && my < by + 20; if (hot) g.fill(x + 1, by, x + w - 1, by + 20, 0x50fff0c0); g.item(new ItemStack(GODS[Math.min(i, 4)]), x + 4, by + 2); g.text(font, a.get(1).getAsString(), x + 25, by + 6, 0xff24160a, false); plates.add(new Plate(x, by, x + w, by + 21, () -> { god = k; godTell = tell; godOpen = false; })); i++; }
	}
	void nudge(String k) { for (var e : Bits.list(Link.hud, "gods")) { JsonArray a = e.getAsJsonArray(); if (a.get(0).getAsString().equals(k)) { god = k; godTell = a.get(2).getAsString(); say(godTell); } } }

	/* ---------- going places ---------- */
	void goTown(int id) { Drape.Town t = Drape.towns.get(id); if (t != null) View.fly(t.x(), t.z(), Mth.clamp(View.dist, 120, 320)); }
	void goPerson(int id) { Folk.Person p = Folk.get(id); if (p != null) View.fly(p.x, p.z, Math.min(View.dist, 70)); else Link.ask("where", String.valueOf(id), o -> { if (o.has("x")) View.fly(Bits.num(o, "x", 768), Bits.num(o, "z", 768), Math.min(View.dist, 90)); }); }
	void follow(int id) { goPerson(id); CivClient.followSoon(id); }

	private void tap(double mx, double my) {
		if (!god.isEmpty()) { View.Hit h = View.pick(nx(mx), ny(my)); if (h == null || !h.onMap()) { say("That is past the edge of the world."); return; } String k = god; god = ""; Link.act("nudge", k + " " + h.tile(), o -> say(Bits.str(o, "say"))); return; }
		if (who != null) { book.show("p", String.valueOf(who.id)); return; } View.Hit h = View.pick(nx(mx), ny(my)); if (h == null || !h.onMap()) { book.close(); return; }
		if (View.dist > 700) { Drape.Town t = Drape.towns.get(Drape.own[h.tile()]); if (t != null) book.show("t", String.valueOf(t.id())); else book.close(); return; } book.show("info", h.bx() + " " + h.by() + " " + h.bz());
	}

	/* ---------- hands ---------- */
	@Override public boolean mouseClicked(MouseButtonEvent e, boolean twice) {
		CivClient.awake(); button = e.button(); pressX = e.x(); pressY = e.y(); dragging = false;
		if (book.over(e.x(), e.y())) {
			if (button == InputConstants.MOUSE_BUTTON_LEFT) book.click(e.x(), e.y());
			else if (button == InputConstants.MOUSE_BUTTON_RIGHT) book.back();
			button = -1; return true;
		}
		if (button == InputConstants.MOUSE_BUTTON_LEFT) {
			book.typing = false;
			for (int i = plates.size() - 1; i >= 0; i--) { Plate p = plates.get(i); if (e.x() >= p.x0 && e.x() < p.x1 && e.y() >= p.y0 && e.y() < p.y1) { button = -1; p.go.run(); return true; } }
			if (godOpen) { godOpen = false; button = -1; return true; }
			if (twice) { View.Hit h = View.pick(nx(e.x()), ny(e.y())); if (h != null) View.fly(h.x(), h.z(), View.dist * .45); button = -1; return true; }
		} else if (button == InputConstants.MOUSE_BUTTON_RIGHT && godOpen) { godOpen = false; }
		return true;
	}
	@Override public boolean mouseDragged(MouseButtonEvent e, double dx, double dy) {
		if (button < 0) return true; if (!dragging && Math.hypot(e.x() - pressX, e.y() - pressY) < 3) return true;
		if (button == InputConstants.MOUSE_BUTTON_MIDDLE || button == InputConstants.MOUSE_BUTTON_RIGHT) { dragging = true; View.turn(dx * .45, dy * .32); return true; }
		if (!dragging) { dragging = true; View.grab(nx(pressX), ny(pressY)); } View.drag(nx(e.x()), ny(e.y())); return true;
	}
	@Override public boolean mouseReleased(MouseButtonEvent e) { if (button < 0) return true; if (dragging) { View.letGo(); dragging = false; } else if (e.button() == InputConstants.MOUSE_BUTTON_LEFT) tap(e.x(), e.y()); else if (e.button() == InputConstants.MOUSE_BUTTON_RIGHT) { if (!god.isEmpty()) god = ""; else if (godOpen) godOpen = false; else if (book.open()) book.back(); } button = -1; return true; }
	@Override public boolean mouseScrolled(double mx, double my, double sx, double sy) { CivClient.awake(); if (book.over(mx, my)) book.wheel(sy); else View.zoom(sy, nx(mx), ny(my)); return true; }
	@Override public boolean charTyped(CharacterEvent e) { if (book.typing && e.isAllowedChatCharacter()) { book.type(e.codepointAsString()); return true; } return false; }
	@Override public boolean keyPressed(KeyEvent e) {
		CivClient.awake(); int k = e.key(); if (book.typing) { if (k == InputConstants.KEY_ESCAPE || k == InputConstants.KEY_RETURN) book.typing = false; else if (k == InputConstants.KEY_BACKSPACE) book.rub(); return true; }
		if (CivClient.TOGGLE.matches(e)) { CivClient.toggle(); return true; }
		switch (k) {
			case InputConstants.KEY_ESCAPE -> { if (!god.isEmpty()) god = ""; else if (godOpen) godOpen = false; else if (book.open()) book.close(); else minecraft.gui.setScreen(new PauseScreen(true)); }
			case InputConstants.KEY_SPACE -> speed((Bits.whole(Link.hud, "sp") == 0 && Bits.whole(Link.hud, "skip") == 0) ? CivClient.lastSpeed : 0);
			case InputConstants.KEY_1 -> speed(1); case InputConstants.KEY_2 -> speed(2); case InputConstants.KEY_3 -> speed(3); case InputConstants.KEY_0 -> speed(0);
			case InputConstants.KEY_J -> book.chapter("story"); case InputConstants.KEY_T -> book.chapter("towns"); case InputConstants.KEY_P -> book.chapter("people"); case InputConstants.KEY_C -> book.chapter("clans"); case InputConstants.KEY_B -> book.chapter("faith"); case InputConstants.KEY_O -> book.chapter("world"); case InputConstants.KEY_M -> lens(down(InputConstants.KEY_LSHIFT) || down(InputConstants.KEY_RSHIFT)); case InputConstants.KEY_G -> shelfPress("nudge");
			case InputConstants.KEY_N -> View.north(); case InputConstants.KEY_H -> CivClient.home(true); case InputConstants.KEY_K -> { Clouds.on = !Clouds.on; FarMap.markAllDirty(); say(Clouds.on ? "Fog of war clouds on." : "Fog of war clouds off."); } case InputConstants.KEY_F1 -> plain = !plain; case InputConstants.KEY_BACKSPACE -> book.back(); default -> { return false; } }
		if (Bits.whole(Link.hud, "sp") > 0) CivClient.lastSpeed = Bits.whole(Link.hud, "sp"); return true;
	}
}
