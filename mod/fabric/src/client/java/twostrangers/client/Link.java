package twostrangers.client;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import twostrangers.net.Net;

/** Questions out, answers in. Everything arrives on the client thread. */
final class Link {
	private Link() {}
	private static int next = 1; private static final Map<Integer, Consumer<JsonObject>> waiting = new HashMap<>();
	static JsonObject hud = new JsonObject(); static boolean ready; // true once the server says this is one of our worlds
	private static double sentX = -1e9, sentZ, sentD; private static boolean sentOn; private static int sentFollow; private static long sentAt;

	static void ask(String kind, String arg, Consumer<JsonObject> then) { send("ask", kind + "\n" + arg, then); }
	static void act(String verb, String arg, Consumer<JsonObject> then) { send("act", verb + "\n" + arg, then); }
	private static void send(String what, String arg, Consumer<JsonObject> then) { if (!ClientPlayNetworking.canSend(Net.Up.TYPE)) return; int id = next++; if (then != null) waiting.put(id, then); ClientPlayNetworking.send(new Net.Up(id, what, arg)); }

	static void receive(Net.Down d) {
		switch (d.what()) {
			case "reply" -> { Consumer<JsonObject> c = waiting.remove(d.id()); if (c != null) c.accept(Bits.json(d.data())); }
			case "hud" -> { hud = Bits.json(d.data()); if (!ready) { ready = true; CivClient.arrived(); } }
			case "map" -> { Drape.read(Bits.json(d.data())); CivClient.mapped(); }
			case "folk" -> Folk.read(Bits.json(d.data()));
			case "far" -> FarMap.read(d.data());
			case "snap" -> FarMap.readSnaps(d.data());
			case "report" -> CivClient.report(Bits.json(d.data()));
			case "reset" -> CivClient.reset();
			default -> { }
		}
	}
	static void forget() { ready = false; hud = new JsonObject(); waiting.clear(); sentX = -1e9; sentOn = false; sentFollow = 0; }
	static void reset() { waiting.clear(); sentX = -1e9; sentFollow = 0; }

	/** Tells the server where we are looking, so the body can stand there and the right chunks load. Only when it matters. */
	static void where() {
		if (!ready || !ClientPlayNetworking.canSend(Net.Up.TYPE)) return; long now = System.nanoTime(); double d = Math.abs(View.fx - sentX) + Math.abs(View.fz - sentZ); boolean flip = View.on != sentOn || View.follow != sentFollow;
		if (!flip && (now - sentAt < 250_000_000L || (d < 12 + View.dist * .03 && Math.abs(Math.log(View.dist / Math.max(1, sentD))) < .2))) return;
		sentX = View.fx; sentZ = View.fz; sentD = View.dist; sentOn = View.on; sentFollow = View.follow; sentAt = now;
		ClientPlayNetworking.send(new Net.Up(0, "cam", (int) View.fx + " " + (int) View.fz + " " + (int) View.dist + " " + (View.on ? 1 : 0) + " " + View.follow));
	}
}
