package twostrangers.client;

import com.mojang.blaze3d.platform.NativeImage;
import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

/** Clothes painted here, pixel by pixel: the tunic is the clan's colour, the rest says what they do. No two neighbours are quite alike. */
final class Skins {
	private Skins() {}
	private static final int MAX_CACHED = 256;
	private static final Map<Long, Identifier> made = new LinkedHashMap<>(64, 0.75f, true) {
		@Override protected boolean removeEldestEntry(Map.Entry<Long, Identifier> eldest) {
			if (size() <= MAX_CACHED) return false;
			Minecraft.getInstance().getTextureManager().release(eldest.getValue());
			return true;
		}
	};
	private static final int[] SKIN = { 0xffe8b98f, 0xffd9a074, 0xffc58a5c, 0xffa56d43, 0xff7d4f30, 0xffefc9a4 }, HAIR = { 0xff2b1d14, 0xff4a2f1b, 0xff7a4a22, 0xffa9713a, 0xffc99b55, 0xff8c3b1e, 0xff1b1a1d, 0xffb9b3aa };

	static Identifier of(Folk.Person p) {
		int s = Math.floorMod(p.skin * 0x9E3779B1, 1 << 20), kind = jobKind(p.job), col = Drape.clanCol(p.clan); long key = (long) (col & 0xffffff) << 24 | kind << 16 | (s % SKIN.length) << 8 | s / 7 % HAIR.length << 4 | s / 61 % 4;
		Identifier id = made.get(key);
		if (id != null) return id;
		id = paint(key, col, kind, SKIN[s % SKIN.length], HAIR[s / 7 % HAIR.length], s / 61 % 4);
		made.put(key, id);
		return id;
	}
	static void forget() { for (Identifier i : made.values()) Minecraft.getInstance().getTextureManager().release(i); made.clear(); }
	private static int jobKind(String j) { j = j.toLowerCase(); return j.contains("smith") || j.contains("forge") ? 1 : j.contains("mine") || j.contains("quarr") ? 2 : j.contains("pries") || j.contains("keeper") ? 3 : j.contains("trad") || j.contains("merch") ? 4 : j.contains("build") || j.contains("carp") || j.contains("wood") ? 5 : j.contains("guard") || j.contains("watch") ? 6 : j.contains("lead") || j.contains("chief") || j.contains("king") || j.contains("queen") || j.contains("mayor") || j.contains("elder") ? 7 : j.isEmpty() || j.contains("farm") ? 0 : 8; }

	private static NativeImage im; private static int grain;
	private static void box(int x, int y, int w, int h, int c) { for (int j = 0; j < h; j++) for (int i = 0; i < w; i++) { int n = ((x + i) * 7349 ^ (y + j) * 9151 ^ grain) * 0x45d9f3b >>> 29; im.setPixel(x + i, y + j, (c >>> 24) == 0 ? 0 : Bits.lit(c, .93 + n * .02)); } }
	/** the four sides of a limb or body whose front is at (x, y), w wide and d deep */
	private static void wrap(int x, int y, int w, int d, int h, int c) { box(x - d, y, d + w + d + w, h, c); }

	private static Identifier paint(long key, int clan, int kind, int skin, int hair, int cut) {
		im = new NativeImage(64, 64, true);
		try {
			grain = (int) (key * 31); int cloth = Bits.mix(clan, 0xff6b5a48, .18), dark = Bits.lit(cloth, .72), legs = kind == 3 ? dark : kind == 7 ? 0xff3a2f3f : new int[] { 0xff5a4632, 0xff4a4f57, 0xff6d5b3d, 0xff3f4a3b }[cut], boot = 0xff3b2a1d;
			// head: skin, then hair on top, back and sides, then a face
			box(8, 0, 8, 8, hair); box(16, 0, 8, 8, skin); wrap(8, 8, 8, 8, 8, skin); box(24, 8, 8, cut == 0 ? 5 : 8, hair); box(0, 8, 8, cut == 2 ? 3 : 5, hair); box(16, 8, 8, cut == 2 ? 3 : 5, hair); box(8, 8, 8, cut == 1 ? 3 : 2, hair); if (cut == 3) { box(8, 8, 2, 4, hair); box(14, 8, 2, 4, hair); }
			im.setPixel(9, 12, 0xfff4f1ea); im.setPixel(10, 12, 0xff33291f); im.setPixel(13, 12, 0xff33291f); im.setPixel(14, 12, 0xfff4f1ea); box(11, 13, 2, 1, Bits.lit(skin, .86)); box(10, 14, 4, 1, Bits.lit(skin, .7)); if (cut == 2 && kind != 0) box(9, 14, 6, 2, hair);
			// tunic, belt, sleeves, legs, boots
			box(20, 16, 16, 4, cloth); wrap(20, 20, 8, 4, 12, cloth); box(16, 29, 24, 1, 0xff3f2c1c); im.setPixel(23, 29, 0xffd8b24a); im.setPixel(24, 29, 0xffd8b24a); box(22, 20, 4, 2, Bits.lit(skin, .95)); box(16, 30, 24, 2, dark);
			for (int[] a : new int[][] { { 44, 20 }, { 36, 52 } }) { box(a[0], a[1] - 4, 8, 4, cloth); wrap(a[0], a[1], 4, 4, 12, skin); wrap(a[0], a[1], 4, 4, kind == 1 ? 3 : 7, cloth); wrap(a[0], a[1] + (kind == 1 ? 3 : 7), 4, 4, 1, dark); }
			for (int[] a : new int[][] { { 4, 20 }, { 20, 52 } }) { box(a[0], a[1] - 4, 8, 4, boot); wrap(a[0], a[1], 4, 4, 9, legs); wrap(a[0], a[1] + 9, 4, 4, 3, boot); }
			switch (kind) { // what they do, on the outer layer
				case 1 -> { box(20, 38, 8, 9, 0xff4b3a2e); box(21, 36, 1, 2, 0xff4b3a2e); box(26, 36, 1, 2, 0xff4b3a2e); }
				case 2 -> { box(40, 0, 8, 8, 0xffd9a531); wrap(40, 8, 8, 8, 2, 0xffd9a531); im.setPixel(43, 9, 0xfffff6c8); im.setPixel(44, 9, 0xfffff6c8); }
				case 3 -> { wrap(20, 36, 8, 4, 12, 0xffe9e4d4); box(23, 36, 2, 12, cloth); }
				case 4 -> { box(40, 0, 8, 8, dark); wrap(40, 8, 8, 8, 2, dark); box(20, 36, 2, 10, 0xffd8b24a); }
				case 5 -> { box(20, 41, 8, 6, 0xff8a6238); box(22, 42, 1, 3, 0xffc9ccce); }
				case 6 -> { box(40, 0, 8, 8, 0xff8f9499); wrap(40, 8, 8, 8, 3, 0xff8f9499); wrap(20, 36, 8, 4, 7, 0xff8f9499); }
				case 7 -> { wrap(40, 8, 8, 8, 2, 0xffe3b93c); for (int i = 32; i < 64; i += 2) im.setPixel(i, 8, 0); box(28 + 4, 36, 8, 12, 0xff8e2f2b); }
				case 0 -> { box(40, 0, 8, 8, 0xffd9b96a); wrap(40, 8, 8, 8, 1, 0xffc7a453); }
				default -> { } }
			NativeImage done = im; im = null;
			Identifier id = Identifier.fromNamespaceAndPath("twostrangers", "folk/" + Long.toHexString(key));
			Minecraft.getInstance().getTextureManager().register(id, new DynamicTexture(() -> "Folk", done));
			return id;
		} catch (RuntimeException e) {
			if (im != null) { im.close(); im = null; }
			throw e;
		}
	}
}
