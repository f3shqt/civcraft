package twostrangers.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonParser;

/** Small helpers for reading what the world says without falling over when a word is missing. */
final class Bits {
	private Bits() {}
	static JsonObject json(byte[] b) { try { JsonElement e = JsonParser.parseString(new String(b, StandardCharsets.UTF_8)); return e.isJsonObject() ? e.getAsJsonObject() : new JsonObject(); } catch (RuntimeException e) { return new JsonObject(); } }
	static String str(JsonObject o, String k) { JsonElement e = o.get(k); return e == null || !e.isJsonPrimitive() ? "" : e.getAsString(); }
	static double num(JsonObject o, String k, double or) { JsonElement e = o.get(k); try { return e == null || !e.isJsonPrimitive() ? or : e.getAsDouble(); } catch (NumberFormatException x) { return or; } }
	static int whole(JsonObject o, String k) { return (int) num(o, k, 0); }
	static JsonArray list(JsonObject o, String k) { JsonElement e = o.get(k); return e != null && e.isJsonArray() ? e.getAsJsonArray() : new JsonArray(); }
	static JsonObject obj(JsonObject o, String k) { JsonElement e = o.get(k); return e != null && e.isJsonObject() ? e.getAsJsonObject() : null; }
	/** '#rrggbb' to 0xffrrggbb */
	static int colour(String s) { try { return 0xff000000 | Integer.parseInt(s.substring(1, 7), 16); } catch (RuntimeException e) { return 0xff8b9499; } }
	static int mix(int a, int b, double k) { int r = 0; for (int i = 0; i < 32; i += 8) r |= (int) Math.round((a >>> i & 255) * (1 - k) + (b >>> i & 255) * k) << i; return r; }
	static int alpha(int c, double a) { return c & 0xffffff | (int) Math.max(0, Math.min(255, a * 255)) << 24; }
	static int lit(int c, double k) { int r = c & 0xff000000; for (int i = 0; i < 24; i += 8) r |= (int) Math.max(0, Math.min(255, (c >>> i & 255) * k)) << i; return r; }
}
