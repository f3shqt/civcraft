package twostrangers.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Vector4f;

/** Who holds the land, laid over it like coloured cloth: a line along every border, and a wash of colour that fades in with height. Also the towns themselves, for the labels. */
final class Drape {
	private Drape() {}
	record Town(int id, String name, double x, double z, int pop, int clan, boolean seat, int faith, int loyal, int hungry) {}
	record Group(int id, String name, int col) {}
	record Route(int a, int b, int size, boolean banned, boolean sea) {}

	static final int[] own = new int[96 * 96];
	static final Map<Integer, Town> towns = new HashMap<>();
	static final Map<Integer, Group> clans = new HashMap<>(), faiths = new HashMap<>();
	static final List<Route> routes = new ArrayList<>();
	static final String[] LENS = { "Off", "Clans", "Loyalty", "Beliefs", "Trade", "Needs" };
	static final String[] TELL = { "Map overlays off. Only town names are shown.", "Colours show which clan holds the land.", "Teal towns are happy in their clan. Red ones may leave it.", "Each colour is a belief. Grey towns have not made up their minds.", "Lines are trade: wider is busier, red means it has stopped.", "Teal towns have what they need. Red ones are hungry." };
	static int lens = 1; static boolean dirty = true;
	private static GpuBuffer line, wash; private static int lines, washes;

	static void forget() {
		if (line != null) { line.close(); line = null; }
		if (wash != null) { wash.close(); wash = null; }
		if (mark != null) { mark.close(); mark = null; }
		if (scratch != null) { scratch.close(); scratch = null; }
		lines = washes = 0; marked = -2; lens = 1; was = 0; dirty = true;
		java.util.Arrays.fill(own, 0);
		towns.clear(); clans.clear(); faiths.clear(); routes.clear();
	}

	static void read(JsonObject o) {
		JsonArray r = Bits.list(o, "own"); int i = 0; for (int k = 0; k + 1 < r.size(); k += 2) for (int n = r.get(k + 1).getAsInt(), v = r.get(k).getAsInt(); n > 0 && i < own.length; n--) own[i++] = v;
		towns.clear(); clans.clear(); faiths.clear(); routes.clear();
		for (var e : Bits.list(o, "towns")) { JsonArray a = e.getAsJsonArray(); Town t = new Town(a.get(0).getAsInt(), a.get(1).getAsString(), a.get(2).getAsInt() * 16 + 8, a.get(3).getAsInt() * 16 + 8, a.get(4).getAsInt(), a.get(5).getAsInt(), a.get(6).getAsInt() == 1, a.get(7).getAsInt(), a.get(8).getAsInt(), a.get(9).getAsInt()); towns.put(t.id, t); }
		for (var e : Bits.list(o, "clans")) { JsonArray a = e.getAsJsonArray(); clans.put(a.get(0).getAsInt(), new Group(a.get(0).getAsInt(), a.get(1).getAsString(), Bits.colour(a.get(2).getAsString()))); }
		for (var e : Bits.list(o, "faiths")) { JsonArray a = e.getAsJsonArray(); faiths.put(a.get(0).getAsInt(), new Group(a.get(0).getAsInt(), a.get(1).getAsString(), Bits.colour(a.get(2).getAsString()))); }
		for (var e : Bits.list(o, "routes")) { JsonArray a = e.getAsJsonArray(); routes.add(new Route(a.get(0).getAsInt(), a.get(1).getAsInt(), a.get(2).getAsInt(), a.get(3).getAsInt() == 1, a.get(4).getAsInt() == 1)); }
		Clouds.update(Bits.list(o, "vis"), own, towns.values());
		int k = java.util.Arrays.hashCode(own) * 31 + routes.hashCode(); for (Town t : towns.values()) k += t.id * 7919 ^ colour(t); if (k != was) { was = k; dirty = true; }
	}
	private static int was;
	static int partners(int id) { int n = 0; for (Route r : routes) if (!r.banned && (r.a == id || r.b == id)) n++; return n; }
	static int clanCol(int clan) { Group g = clans.get(clan); return g == null ? 0xff8b9499 : g.col; }
	static final int GOOD = 0xff18a598, FINE = 0xff4a90d9, WARN = 0xfff2b632, BAD = 0xffe0483e, NONE = 0xff8b9499;
	static int colour(Town t) { return switch (lens) { case 2 -> t.loyal > 75 || t.seat ? GOOD : t.loyal > 50 ? FINE : t.loyal > 30 ? WARN : BAD; case 3 -> faiths.containsKey(t.faith) ? faiths.get(t.faith).col : NONE; case 4 -> { int n = partners(t.id); yield n > 5 ? GOOD : n > 2 ? FINE : n > 0 ? WARN : BAD; } case 5 -> t.hungry > 1 ? BAD : t.hungry > 0 ? WARN : GOOD; default -> clanCol(t.clan); }; }
	static String word(Town t) { return switch (lens) { case 2 -> t.seat ? "in charge" : t.loyal > 75 ? "happy" : t.loyal > 50 ? "fine" : t.loyal > 30 ? "restless" : "may leave"; case 3 -> faiths.containsKey(t.faith) ? faiths.get(t.faith).name : "undecided"; case 4 -> { int n = partners(t.id); yield n == 0 ? "alone" : n + (n == 1 ? " partner" : " partners"); } case 5 -> t.hungry > 1 ? "hungry" : t.hungry > 0 ? "short of food" : "fine"; default -> ""; }; }

	private static int key(int i) { Town t = i < 0 ? null : towns.get(own[i]); return t == null ? 0 : lens <= 1 ? t.clan + 1 : t.id + 1; }

	private static void build(ByteBufferBuilder bytes) {
		dirty = false; if (line != null) line.close(); if (wash != null) wash.close(); line = wash = null; lines = washes = 0;
		BufferBuilder b = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
		for (int i = 0; i < own.length; i++) { Town t = towns.get(own[i]); if (t == null) continue; int c = Bits.alpha(colour(t), 1); float x = i % 96 * 16, z = i / 96 * 16; int k = key(i);
			for (int s = 0; s < 4; s++) { int j = s == 0 ? i % 96 < 95 ? i + 1 : -1 : s == 1 ? i / 96 < 95 ? i + 96 : -1 : s == 2 ? i % 96 > 0 ? i - 1 : -1 : i / 96 > 0 ? i - 96 : -1; if (key(j) == k) continue;
				for (int q = 0; q < 4; q++) { // follows the ground in steps of four blocks, just inside our side of the line
					float a = q * 4, e = a + 4, in = 1.4f; float x0, z0, x1, z1; if (s == 0) { x0 = x + 16 - in; x1 = x + 16; z0 = z + a; z1 = z + e; } else if (s == 2) { x0 = x; x1 = x + in; z0 = z + a; z1 = z + e; } else if (s == 1) { z0 = z + 16 - in; z1 = z + 16; x0 = x + a; x1 = x + e; } else { z0 = z; z1 = z + in; x0 = x + a; x1 = x + e; }
					FarMap.quad(b, x0, h(x0, z0), z0, x0, h(x0, z1), z1, x1, h(x1, z1), z1, x1, h(x1, z0), z0, c); lines++; } } }
		if (lens == 4) for (Route r : routes) { Town t = towns.get(r.a), u = towns.get(r.b); if (t == null || u == null) continue; double L = Math.hypot(u.x - t.x, u.z - t.z); if (L < 1) continue; int n = Math.max(2, (int) (L / 24)); float w = 1.5f + Math.min(5, r.size / 8f), ox = (float) (-(u.z - t.z) / L * w), oz = (float) ((u.x - t.x) / L * w); int c = r.banned ? 0xffff6a5e : r.sea ? 0xff8fe0f0 : 0xffffe9a6;
			for (int q = 0; q < n; q++) { if (r.banned && q % 2 == 1) continue; float a = (float) (t.x + (u.x - t.x) * q / n), e = (float) (t.x + (u.x - t.x) * (q + 1) / n), f = (float) (t.z + (u.z - t.z) * q / n), g = (float) (t.z + (u.z - t.z) * (q + 1) / n), y0 = 6 + h(a, f) + arch(q, n, L), y1 = 6 + h(e, g) + arch(q + 1, n, L); FarMap.quad(b, a - ox, y0, f - oz, a + ox, y0, f + oz, e + ox, y1, g + oz, e - ox, y1, g - oz, c); lines++; } }
		if (lines > 0) try (MeshData m = b.buildOrThrow()) { line = RenderSystem.getDevice().createBuffer(() -> "Borders", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
		b = new BufferBuilder(bytes, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR);
		for (int i = 0; i < own.length; i++) { Town t = towns.get(own[i]); if (t == null) continue; float x = i % 96 * 16, z = i / 96 * 16, y = h(x + 8, z + 8); FarMap.quad(b, x, y, z, x, y, z + 16, x + 16, y, z + 16, x + 16, y, z, Bits.alpha(colour(t), 1)); washes++; }
		if (washes > 0) try (MeshData m = b.buildOrThrow()) { wash = RenderSystem.getDevice().createBuffer(() -> "Land held", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); }
	}
	private static float arch(int q, int n, double L) { return (float) (Math.sin(Math.PI * q / n) * L * 0.12); }
	private static float h(double x, double z) { return (float) FarMap.height(x, z) + 0.7f; }
	private static ByteBufferBuilder scratch;

	private static GpuBuffer mark; private static int marked = -2;
	/** A thin pale frame round the plot under the cursor. */
	private static void hover() {
		int i = StrategyScreen.hoverTile; if (i != marked) { marked = i; if (mark != null) { mark.close(); mark = null; } if (i >= 0) { BufferBuilder b = new BufferBuilder(scratch, PrimitiveTopology.QUADS, DefaultVertexFormat.POSITION_COLOR); float x = i % 96 * 16, z = i / 96 * 16, w = .35f; int c = 0xfffff3c4;
			for (int q = 0; q < 8; q++) { float a = q * 2, e = a + 2; strip(b, x + a, z, x + e, z + w, c); strip(b, x + a, z + 16 - w, x + e, z + 16, c); strip(b, x, z + a, x + w, z + e, c); strip(b, x + 16 - w, z + a, x + 16, z + e, c); } try (MeshData m = b.buildOrThrow()) { mark = RenderSystem.getDevice().createBuffer(() -> "Hover", GpuBuffer.USAGE_VERTEX, m.vertexBuffer()); } } }
		if (mark != null) FarMap.pass("Hover", FarMap.OVER, new Vector4f(1, 1, 1, .55f), p -> FarMap.bind(p, mark, 32));
	}
	private static void strip(BufferBuilder b, float x0, float z0, float x1, float z1, int c) { FarMap.quad(b, x0, h(x0, z0) - .5f, z0, x0, h(x0, z1) - .5f, z1, x1, h(x1, z1) - .5f, z1, x1, h(x1, z0) - .5f, z0, c); }

	static void draw(float light) {
		if (scratch == null) scratch = new ByteBufferBuilder(1 << 18); hover(); if (towns.isEmpty() || lens == 0) return; if (dirty) { if (scratch == null) scratch = new ByteBufferBuilder(1 << 18); build(scratch); }
		double d = View.dist; float w = (float) Math.max(0, Math.min(lens == 1 ? 0.3 : 0.5, (Math.log(d) - Math.log(lens == 1 ? 360 : 90)) * 0.25)), l = (float) Math.max(0, Math.min(0.9, (Math.log(d) - Math.log(lens == 1 ? 240 : 80)) * 0.7));
		if (w > 0.01) FarMap.pass("Land held", FarMap.OVER, new Vector4f(light, light, light, w), washes, p -> FarMap.bind(p, wash, washes));
		if (l > 0.01) FarMap.pass("Borders", d > 700 || lens == 4 ? FarMap.OVER : FarMap.DRAPE, new Vector4f(light, light, light, l), lines, p -> FarMap.bind(p, line, lines));
	}
}
