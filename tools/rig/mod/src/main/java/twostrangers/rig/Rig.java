package twostrangers.rig;

import com.mojang.blaze3d.platform.InputConstants;
import java.io.File;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.CreateWorldScreen;
import net.minecraft.client.gui.screens.worldselection.WorldCreationUiState;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.levelgen.Heightmap;

/** Test only: reads a list of commands (tools/rig/README.md) and drives the real client with them. */
public class Rig implements ClientModInitializer {
   private final List<String> script = new ArrayList<>();
   private int pc = -1;
   private int inStep;
   private long stepStart;
   private int calm;
   private int fails;
   private boolean over;
   private Path shots;
   private volatile int pendingShots;
   private double camX, camY, camZ;
   private float yaw, pitch;
   private volatile String asyncResult;
   private static final int DEFAULT_TIMEOUT = 150;
   private int lastFrames = -1, framesInStep;           // ticks bunch up when a frame takes a second: count real frames
   private java.lang.reflect.Field framesField;
   private void countFrame(Minecraft mc) throws Exception {
      if (framesField == null) { framesField = Minecraft.class.getDeclaredField("frames"); framesField.setAccessible(true); }
      int f = framesField.getInt(mc);
      if (f != lastFrames) { lastFrames = f; framesInStep++; }
   }

   static void say(String s) { System.out.println("[rig] " + s); System.out.flush(); }

   @Override public void onInitializeClient() {
      String f = System.getProperty("ts.rig.script");
      if (f == null) return;
      shots = Path.of(System.getProperty("ts.rig.shots", "shots"));
      try {
         Files.createDirectories(shots);
         for (String l : Files.readAllLines(Path.of(f))) {
            int h = l.indexOf(" #");
            if (h >= 0) l = l.substring(0, h);
            l = l.trim();
            if (!l.isEmpty() && !l.startsWith("#")) script.add(l);
         }
      } catch (Exception e) { throw new RuntimeException(e); }
      say("script of " + script.size() + " steps");
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   private void tick(Minecraft mc) {
      if (over) return;
      try {
         countFrame(mc);
         if (pc < 0) {                                  // wait for the title screen
            if (mc.gui.overlay() != null || mc.gui.screen() == null) return;
            say("client is up, " + upSeconds() + " s after start, screen " + mc.gui.screen().getClass().getSimpleName());
            next();
         }
         while (!over && pc < script.size()) {
            String line = script.get(pc);
            if (inStep == 0) say("step " + (pc + 1) + "/" + script.size() + ": " + line);
            boolean done = step(mc, line.split("\\s+"), line);
            inStep++;
            if (!done) {
               if (System.currentTimeMillis() - stepStart > limit(line) * 1000L) {
                  fail("step timed out: " + line + " (screen " + name(mc.gui.screen()) + ")");
                  if (line.startsWith("world")) { finish(mc); return; }
                  grab(mc, "timeout-" + (pc + 1));
                  next();
               }
               return;
            }
            next();
            return;                                     // at most one step a tick
         }
         if (pendingShots == 0) finish(mc);
      } catch (Throwable t) {
         t.printStackTrace();
         fail("exception in step " + (pc + 1) + ": " + t);
         next();
      }
   }

   private static int limit(String line) {
      if (line.startsWith("world")) return Integer.getInteger("ts.rig.worldTimeout", 240);
      if (line.startsWith("wait ")) return 100000;
      if (line.startsWith("settle ")) return 100000;
      return DEFAULT_TIMEOUT;
   }
   private void next() { pc++; inStep = 0; framesInStep = 0; calm = 0; stepStart = System.currentTimeMillis(); asyncResult = null; }
   private void fail(String s) { fails++; say("FAIL " + s); }
   private void finish(Minecraft mc) {
      over = true;
      say(fails == 0 ? "PASS" : "FAILED " + fails);
      mc.stop();
   }
   private static String name(Object o) { return o == null ? "none" : o.getClass().getName(); }
   private static long upSeconds() { return ManagementFactory.getRuntimeMXBean().getUptime() / 1000; }
   private static double tx = 768, tz = 768;             // the town that "find" picked: write tx+10 or tz-4 anywhere a number goes
   private static double num(String[] a, int i) {
      String v = a[i];
      double o = v.startsWith("tx") ? tx : v.startsWith("tz") ? tz : 0;
      if (o == 0 && !v.startsWith("t")) return Double.parseDouble(v);
      return o + (v.length() > 2 ? Double.parseDouble(v.substring(2)) : 0);
   }
   private static Object get(String cls, String field) throws Exception {   // the mod's own classes, without compiling against them
      var f = Class.forName(cls).getDeclaredField(field); f.setAccessible(true); return f.get(null);
   }
   private static double part(Object rec, String name) throws Exception {
      var m = rec.getClass().getDeclaredMethod(name); m.setAccessible(true); return ((Number) m.invoke(rec)).doubleValue();
   }
   private static void jump(double x, double z, double d, double yaw, double pitch) throws Exception {
      for (var m : Class.forName("twostrangers.client.View").getDeclaredMethods()) if (m.getName().equals("jump") && m.getParameterCount() == 5) {
         m.setAccessible(true); m.invoke(null, x, z, d, (float) yaw, (float) pitch); return;
      }
      throw new NoSuchMethodException("View.jump(x, z, d, yaw, pitch)");
   }

   private boolean step(Minecraft mc, String[] a, String line) throws Exception {
      switch (a[0].toLowerCase(Locale.ROOT)) {
         case "world": return world(mc, a);
         case "wait": return System.currentTimeMillis() - stepStart >= num(a, 1) * 1000;
         case "ticks": return inStep >= num(a, 1);
         case "settle": {                               // until the chunk builder has been idle for a while
            int need = 25;
            boolean idle = mc.level != null && mc.player != null && mc.levelRenderer.hasRenderedAllSections()
               && mc.levelExtractor.countRenderedSections() > 0;
            calm = idle ? calm + 1 : 0;
            double max = a.length > 1 ? num(a, 1) : 60;
            double t = (System.currentTimeMillis() - stepStart) / 1000.0;
            if (t > max) { say("note: still building chunks after " + max + " s"); return true; }
            return calm >= need && t > 2 && framesInStep > 2;
         }
         case "cam": moveTo(mc, num(a, 1), num(a, 2), num(a, 3), (float) num(a, 4), (float) num(a, 5)); return true;
         case "above": {                                // above x z height yaw pitch : height over the real ground
            if (inStep == 0) {
               onServer(mc, p -> {
                  int x = (int) num(a, 1), z = (int) num(a, 2);
                  p.level().getChunk(x >> 4, z >> 4);
                  int y = p.level().getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
                  return "" + y;
               });
               return false;
            }
            if (asyncResult == null) return false;
            say("ground there is y " + asyncResult);
            moveTo(mc, num(a, 1), Double.parseDouble(asyncResult) + num(a, 3), num(a, 2), (float) num(a, 4), (float) num(a, 5));
            return true;
         }
         case "look": {                                 // look x y z tx ty tz
            double dx = num(a, 4) - num(a, 1), dy = num(a, 5) - num(a, 2), dz = num(a, 6) - num(a, 3);
            moveTo(mc, num(a, 1), num(a, 2), num(a, 3), (float) Math.toDegrees(Math.atan2(-dx, dz)),
               (float) -Math.toDegrees(Math.atan2(dy, Math.hypot(dx, dz))));
            return true;
         }
         case "shot":
            if (framesInStep < 2) return false;         // let a whole frame go by
            grab(mc, a[1]); return true;
         case "hud": if (mc.gui.hud.isHidden() == a[1].equals("on")) mc.gui.hud.toggle(); return true;
         case "cmd": {
            if (inStep == 0) {
               onServer(mc, p -> {
                  MinecraftServer s = p.level().getServer();
                  s.getCommands().performPrefixedCommand(s.createCommandSourceStack(), line.substring(4).trim());
                  return "ok";
               });
               return false;
            }
            return asyncResult != null;
         }
         case "chat": {                                 // as the player, like typing /something
            String t = line.substring(5).trim();
            if (t.startsWith("/")) mc.getConnection().sendCommand(t.substring(1)); else mc.getConnection().sendChat(t);
            return true;
         }
         case "key": return key(mc, a);
         case "type": mc.keyboardHandler.textInput(mc.getWindow().handle(), line.substring(5)); return true;
         case "move": mouseTo(mc, num(a, 1), num(a, 2)); return true;
         case "click": case "down": case "up": {        // in gui pixels
            int b = a.length > 3 ? switch (a[3]) { case "right" -> InputConstants.MOUSE_BUTTON_RIGHT; case "middle" -> InputConstants.MOUSE_BUTTON_MIDDLE; default -> InputConstants.MOUSE_BUTTON_LEFT; } : InputConstants.MOUSE_BUTTON_LEFT;
            if (inStep == 0) { mouseTo(mc, num(a, 1), num(a, 2)); return false; }
            long w = mc.getWindow().handle();
            if (inStep == 1 && !a[0].equals("up")) mc.mouseHandler.onButton(w, new MouseButtonInfo(b, 0), 1);
            if (a[0].equals("down")) return true;
            if (framesInStep < 1 && !a[0].equals("up")) return false;
            mc.mouseHandler.onButton(w, new MouseButtonInfo(b, 0), 0);
            return true;
         }
         case "scroll": mc.mouseHandler.onScroll(mc.getWindow().handle(), 0, num(a, 1)); return true;
         case "press": return press(mc, line.substring(6).trim());
         case "close": mc.gui.setScreen(null); return true;
         case "widgets": widgets(mc); return true;
         case "option": option(mc, a[1], a[2]); return true;
         case "status": status(mc); return true;
         case "find": {                                 // find [name] : biggest town, or the named one
            Object best = null;
            for (Object t : ((java.util.Map<?, ?>) get("twostrangers.client.Drape", "towns")).values()) {
               if (a.length > 1 && t.toString().contains("name=" + a[1])) { best = t; break; }
               if (best == null || part(t, "pop") > part(best, "pop")) best = t;
            }
            if (best == null) { if (inStep < 200) return false; fail("no towns known to the client"); return true; }
            tx = part(best, "x"); tz = part(best, "z"); say("town " + best); return true;
         }
         case "view": jump(num(a, 1), num(a, 2), num(a, 3), num(a, 4), num(a, 5)); return true;   // strategy camera: x z distance yaw pitch
         case "get": { Object v = get(a[1], a[2]); say("get " + a[1] + "." + a[2] + " = " + v); return true; }
         case "block": {                                // block x y z [id] : client's view of it
            BlockPos p = new BlockPos((int) num(a, 1), (int) num(a, 2), (int) num(a, 3));
            var st = mc.level.getBlockState(p);
            String id = BuiltInRegistries.BLOCK.getKey(st.getBlock()).toString();
            say("block " + p.toShortString() + " = " + st);
            if (a.length > 4 && !id.equals(a[4])) fail("expected " + a[4] + " at " + p.toShortString() + ", found " + id);
            return true;
         }
         case "column": {                               // column x z : client's top 12 blocks
            int x = (int) num(a, 1), z = (int) num(a, 2);
            int y = mc.level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
            StringBuilder b = new StringBuilder("column " + x + " " + z + " top y " + (y - 1) + ":");
            for (int k = 0; k < 12; k++) b.append(' ').append(BuiltInRegistries.BLOCK.getKey(mc.level.getBlockState(new BlockPos(x, y - 1 - k, z)).getBlock()).getPath());
            say(b.toString());
            return true;
         }
         case "screen":                                 // screen none | screen part-of-class-name : check what is open
            if (a.length > 1) {
               String n = name(mc.gui.screen());
               if (!n.toLowerCase(Locale.ROOT).contains(a[1].toLowerCase(Locale.ROOT))) {
                  if (inStep < 40) return false;
                  fail("expected screen " + a[1] + ", open: " + n);
               }
            }
            say("screen " + name(mc.gui.screen()));
            return true;
         default: fail("unknown command " + line); return true;
      }
   }

   private interface Job { String run(ServerPlayer p) throws Exception; }
   private void onServer(Minecraft mc, Job j) {
      MinecraftServer s = mc.getSingleplayerServer();
      if (s == null) { fail("no world is open"); asyncResult = "0"; return; }
      s.execute(() -> {
         try { asyncResult = j.run(s.getPlayerList().getPlayers().getFirst()); }
         catch (Throwable t) { t.printStackTrace(); fail("server job: " + t); asyncResult = "0"; }
      });
   }

   private void moveTo(Minecraft mc, double x, double y, double z, float yw, float pt) {
      camX = x; camY = y; camZ = z; yaw = yw; pitch = pt;
      onServer(mc, p -> {
         if (!p.isSpectator()) p.setGameMode(net.minecraft.world.level.GameType.SPECTATOR);
         p.teleportTo(p.level(), x, y - p.getEyeHeight(), z, Set.of(), yw, pt, true);
         return "ok";
      });
   }

   private boolean world(Minecraft mc, String[] a) {    // world new preset seed | world open folder
      if (inStep == 0) {
         if (a[1].equals("open")) {
            mc.createWorldOpenFlows().openWorld(a[2], () -> fail("the world would not open"));
            return false;
         }
         CreateWorldScreen.openFresh(mc, () -> mc.gui.setScreen(null));
         if (!(mc.gui.screen() instanceof CreateWorldScreen cs)) { fail("no create world screen"); return true; }
         WorldCreationUiState ui = cs.getUiState();
         ui.setName("rig");
         ui.setGameMode(WorldCreationUiState.SelectedGameMode.CREATIVE);
         ui.setAllowCommands(true);
         if (a.length > 3) ui.setSeed(a[3]);
         if (a.length > 2 && !a[2].equals("-")) {
            List<WorldCreationUiState.WorldTypeEntry> all = new ArrayList<>(ui.getNormalPresetList());
            all.addAll(ui.getAltPresetList());
            WorldCreationUiState.WorldTypeEntry hit = null;
            for (var e : all) if (e.preset() != null && e.preset().unwrapKey().map(k -> k.identifier().toString().contains(a[2])).orElse(false)) hit = e;
            for (var e : all) if (e.preset() != null && e.preset().unwrapKey().map(k -> k.identifier().toString().equals(a[2])).orElse(false)) hit = e;
            StringBuilder b = new StringBuilder("world types offered to the player:");
            for (var e : ui.getNormalPresetList()) b.append(' ').append(e.preset() == null ? "?" : e.preset().unwrapKey().map(k -> k.identifier().toString()).orElse("?"));
            say(b.toString());
            if (hit == null) { fail("world type " + a[2] + " is not on the list"); }
            else ui.setWorldType(hit);
         }
         say("world type " + ui.getWorldType().describePreset().getString() + ", seed " + ui.getSeed());
         cs.keyPressed(new KeyEvent(InputConstants.KEY_RETURN, InputConstants.KEY_RETURN, 0));
         return false;
      }
      if (inStep % 100 == 0) say("... " + name(mc.gui.screen()) + " " + (System.currentTimeMillis() - stepStart) / 1000 + " s");
      Screen s = mc.gui.screen();
      if (s != null && mc.level == null && inStep > 5 && s.getClass().getSimpleName().matches(".*(Confirm|Backup|Warning|Notice).*")) {
         if (inStep % 40 == 0) { say("asked: " + s.getTitle().getString()); widgets(mc); pressFirst(mc, "Proceed", "I Know", "Yes", "Skip"); }
      }
      if (mc.level != null && mc.player != null && (s == null || s.getClass().getName().startsWith("twostrangers.")) && mc.gui.overlay() == null) {
         say("in the world after " + (System.currentTimeMillis() - stepStart) / 1000 + " s");
         status(mc);
         return true;
      }
      return false;
   }

   private void grab(Minecraft mc, String file) {
      pendingShots++;
      File out = shots.resolve(file + ".png").toFile();
      Screenshot.takeScreenshot(mc.gameRenderer.mainRenderTarget(), img -> {
         try (img) { img.writeToFile(out); say("shot " + out + " " + img.getWidth() + "x" + img.getHeight()); }
         catch (Exception e) { fail("shot " + file + ": " + e); }
         pendingShots--;
      });
   }

   private boolean key(Minecraft mc, String[] a) throws Exception {   // key NAME [down|up|seconds]
      int k = InputConstants.class.getField("KEY_" + a[1].toUpperCase(Locale.ROOT)).getInt(null);
      long w = mc.getWindow().handle();
      String how = a.length > 2 ? a[2] : "tap";
      if (inStep == 0 && !how.equals("up")) mc.keyboardHandler.keyPress(w, 1, new KeyEvent(k, k, 0));
      if (how.equals("down")) return true;
      double hold = how.matches("[0-9.]+") ? Double.parseDouble(how) * 1000 : 0;
      if (!how.equals("up") && (framesInStep < 1 || System.currentTimeMillis() - stepStart < hold)) return false;
      mc.keyboardHandler.keyPress(w, 0, new KeyEvent(k, k, 0));
      return true;
   }

   private void mouseTo(Minecraft mc, double gx, double gy) {
      var w = mc.getWindow();
      double x = gx * w.getScreenWidth() / w.getGuiScaledWidth(), y = gy * w.getScreenHeight() / w.getGuiScaledHeight();
      mc.mouseHandler.onMove(w.handle(), x, y, x - mc.mouseHandler.xpos(), y - mc.mouseHandler.ypos());
   }

   private boolean press(Minecraft mc, String label) {  // press a button by its words
      if (inStep == 0) {
         if (!pressFirst(mc, label)) { fail("no button says " + label); widgets(mc); }
         return false;
      }
      return framesInStep > 0;
   }
   private boolean pressFirst(Minecraft mc, String... labels) {
      Screen s = mc.gui.screen();
      if (s == null) return false;
      List<AbstractWidget> l = new ArrayList<>(); collect(s, l);
      for (String want : labels) for (AbstractWidget w : l)
         if (w.visible && w.active && w.getMessage().getString().toLowerCase(Locale.ROOT).contains(want.toLowerCase(Locale.ROOT))) {
            var e = new net.minecraft.client.input.MouseButtonEvent(w.getX() + w.getWidth() / 2.0, w.getY() + w.getHeight() / 2.0, new MouseButtonInfo(InputConstants.MOUSE_BUTTON_LEFT, 0));
            s.mouseClicked(e, false); s.mouseReleased(e);
            say("pressed " + w.getMessage().getString());
            return true;
         }
      return false;
   }
   private static void collect(ContainerEventHandler c, List<AbstractWidget> out) {
      for (GuiEventListener g : c.children()) {
         if (g instanceof AbstractWidget w) out.add(w);
         if (g instanceof ContainerEventHandler k) collect(k, out);
      }
   }
   private void widgets(Minecraft mc) {
      Screen s = mc.gui.screen();
      say("screen " + name(s) + (s == null ? "" : " '" + s.getTitle().getString() + "' " + s.width + "x" + s.height));
      if (s == null) return;
      List<AbstractWidget> l = new ArrayList<>(); collect(s, l);
      for (AbstractWidget w : l) say("  " + w.getClass().getSimpleName() + " [" + w.getX() + "," + w.getY() + " " + w.getWidth() + "x" + w.getHeight() + "] '" + w.getMessage().getString() + "'" + (w.active ? "" : " (off)") + (w.visible ? "" : " (hidden)"));
   }

   private void option(Minecraft mc, String k, String v) {
      switch (k) {
         case "distance" -> { mc.options.renderDistance().set(Integer.parseInt(v)); }
         case "fov" -> mc.options.fov().set(Integer.parseInt(v));
         case "guiscale" -> { mc.options.guiScale().set(Integer.parseInt(v)); mc.resizeGui(); }
         default -> fail("unknown option " + k);
      }
   }

   private void status(Minecraft mc) {
      Runtime r = Runtime.getRuntime();
      String s = "status fps " + mc.getFps() + ", heap " + ((r.totalMemory() - r.freeMemory()) >> 20) + "/" + (r.maxMemory() >> 20) + " MB, up " + upSeconds() + " s";
      if (mc.player != null) {
         var c = mc.gameRenderer.mainCamera().position();
         s += String.format(Locale.ROOT, ", camera %.1f %.1f %.1f, sections %d, entities %d", c.x, c.y, c.z, mc.levelExtractor.countRenderedSections(), mc.level.getEntityCount());
      }
      MinecraftServer sv = mc.getSingleplayerServer();
      if (sv != null) s += String.format(Locale.ROOT, ", server tick %.1f ms", sv.getAverageTickTimeNanos() / 1e6);
      say(s);
   }
}
