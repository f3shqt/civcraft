package twostrangers.client;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelExtractionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;
import twostrangers.net.Net;

/** Joins the parts of the strategy view together. */
public final class CivClient {
	private CivClient() {}
	public static KeyMapping TOGGLE; static int lastSpeed = 1;
	private static StrategyScreen screen;
	private static boolean homed; private static long last, start = System.nanoTime(); private static int soon; private static long soonUntil;
	private static long touched = System.nanoTime(); private static JsonObject mark;
	/** Where the body stands: the middle of what is loaded. */
	public static Vec3 body = Vec3.ZERO;

	public static void init() {
		FarMap.init();
		TOGGLE = KeyMappingHelper.registerKeyMapping(new KeyMapping("key.twostrangers.toggle", InputConstants.KEY_V, KeyMapping.Category.MISC));
		ClientPlayNetworking.registerGlobalReceiver(Net.Down.TYPE, (d, c) -> c.client().execute(() -> Link.receive(d)));
		ClientPlayConnectionEvents.DISCONNECT.register((h, mc) -> mc.execute(() -> { View.on = false; View.reset(); screen = null; homed = false; mark = null; soon = 0; lastSpeed = 1; Link.forget(); FarMap.forget(); Clouds.forget(); Folk.forget(); Drape.forget(); Skins.forget(); StrategyScreen.resetStatics(); }));
		ClientTickEvents.END_CLIENT_TICK.register(CivClient::tick);
		LevelExtractionEvents.END_EXTRACTION.register(c -> { if (View.on) c.levelState().cloudColor = 0; });
		LevelRenderEvents.BEFORE_RENDER_PASS.register(c -> { if (View.on) timed(() -> FarMap.draw(light())); });
		LevelRenderEvents.COLLECT_SUBMITS.register(c -> { if (View.on || Link.ready) timed(() -> Folk.draw(c, (System.nanoTime() - start) / 1e9f)); });
		LevelRenderEvents.AFTER_RENDER_PASS.register(c -> { if (View.on) timed(() -> { Clouds.draw(light(), (System.nanoTime() - start) / 1e9f); Drape.draw(Math.max(.75f, light())); }); });
	}

	/** our own share of each frame on the processor, in milliseconds, smoothed */
	public static double ms; private static double part; 
	private static void timed(Runnable r) { long t = System.nanoTime(); r.run(); part += (System.nanoTime() - t) / 1e6; }

	/** 1 at noon, never quite dark: this is a map as well as a place. */
	private static float shade = 1;
	static float light() { return shade; }

	private static void tick(Minecraft mc) {
		if (mc.level == null || mc.player == null) return; body = mc.player.position();
		while (TOGGLE.consumeClick()) toggle();
		if (View.on && mc.gui.screen() == null && mc.gui.overlay() == null) { if (screen == null) screen = new StrategyScreen(); mc.gui.setScreen(screen); }
		if (View.on) { FarMap.tick(mc.level); mc.player.setDeltaMovement(Vec3.ZERO); double t = (mc.level.getOverworldClockTime() % 24000) / 24000.0 * Math.PI * 2; shade = (float) Math.max(.42, Math.min(1, .75 + Math.sin(t) * 1.4)); }
		if (soon != 0) { if (Folk.get(soon) != null && View.dist < 120) { View.follow = soon; soon = 0; } else if (System.nanoTime() > soonUntil) soon = 0; }
		Link.where(); JsonObject t = Bits.obj(Link.hud, "tally"); if (t != null && System.nanoTime() - touched > 20 * 60_000_000_000L && mark == null) mark = t;
	}

	/** Called by the camera at the start of each frame. */
	public static void frame() { ms += (part - ms) * .05; part = 0; long n = System.nanoTime(); double dt = last == 0 ? .016 : (n - last) / 1e9; last = n; Folk.frame(Math.min(dt, .25)); if (View.on) View.frame(dt); }

	static void toggle() { if (!Link.ready) return; Minecraft mc = Minecraft.getInstance(); View.on = !View.on; if (View.on) { if (screen == null) screen = new StrategyScreen(); mc.gui.setScreen(screen); View.jump(mc.player.getX(), mc.player.getZ(), 60, mc.player.getYRot(), 0); } else mc.gui.setScreen(null); mc.levelExtractor.allChanged(); Link.where(); }
	static void arrived() { if (View.on) return; View.on = true; Minecraft mc = Minecraft.getInstance(); View.jump(768, 768, 2600, 180, 0); if (screen == null) screen = new StrategyScreen(); mc.gui.setScreen(screen); }
	static void reset() { homed = false; mark = null; soon = 0; lastSpeed = 1; Link.reset(); FarMap.forget(); Clouds.forget(); Folk.forget(); Drape.forget(); Skins.forget(); View.reset(); StrategyScreen.resetStatics(); if (screen != null) screen.resetLocal(); View.jump(768, 768, 2600, 180, 0); }
	static void mapped() { if (!homed && !Drape.towns.isEmpty()) { homed = true; home(false); } }
	static void home(boolean gentle) { Drape.Town best = null; for (Drape.Town t : Drape.towns.values()) if (best == null || t.pop() > best.pop()) best = t; if (best != null) View.fly(best.x(), best.z(), gentle ? 200 : 240); }
	static void followSoon(int id) { soon = id; soonUntil = System.nanoTime() + 8_000_000_000L; }

	/** Any sign of the owner. After a long quiet spell it opens the morning report. */
	static void awake() { touched = System.nanoTime(); if (mark == null) return; JsonObject m = mark; mark = null; if (Bits.whole(Link.hud, "y") - Bits.whole(m, "y") >= 5) Link.ask("report", m.toString(), CivClient::report); }
	static void report(JsonObject page) { if (page.has("b") && Minecraft.getInstance().gui.screen() instanceof StrategyScreen s) s.book.give(page); }
}
