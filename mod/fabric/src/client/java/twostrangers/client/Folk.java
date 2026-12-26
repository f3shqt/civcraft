package twostrangers.client;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/** The people near the camera: light figures drawn here, not mobs. The server says where they are a few times a second; between times they walk on smoothly. */
public final class Folk {
	private Folk() {}

	public static final class Person {
		public int id; public String name = "", job = "", pose = "stand", hold = "", say = "", act = ""; public int why; public int clan, skin; public boolean kid, indoors;
		public double x, y, z; float yaw, step, speed; double fx, fy, fz, gx, gy, gz; float fyaw, gyaw; double t = 1, span = .35; long seen; double sayAge;
		double height() { return (kid ? 1.15 : 1.85); }
	}
	private static final Map<Integer, Person> all = new HashMap<>();
	private static final List<Person> list = new ArrayList<>();
	private static long lastAt; private static double span = .35;

	public static Person get(int id) { return all.get(id); }
	static List<Person> near() { return list; }
	static void forget() { all.clear(); list.clear(); }

	/** {p: [[id, x, y, z, facing, pose, hold, kid, indoors, clan, skin seed, name, job, act, say, why]]} */
	static void read(JsonObject o) {
		long now = System.nanoTime(); if (lastAt != 0) span = Mth.clamp(span * .7 + (now - lastAt) / 1e9 * .3, .1, 1.5); lastAt = now;
		for (var e : Bits.list(o, "p")) {
			JsonArray a = e.getAsJsonArray(); int id = a.get(0).getAsInt(); Person p = all.get(id); double x = a.get(1).getAsDouble(), y = a.get(2).getAsDouble(), z = a.get(3).getAsDouble(); float yaw = (float) Math.toDegrees(a.get(4).getAsDouble()) - 90;
			boolean fresh = p == null || Math.abs(p.x - x) + Math.abs(p.z - z) > 24; if (p == null) { p = new Person(); p.id = id; all.put(id, p); }
			if (fresh) { p.x = p.gx = x; p.y = p.gy = y; p.z = p.gz = z; p.yaw = p.gyaw = yaw; }
			p.fx = p.x; p.fy = p.y; p.fz = p.z; p.fyaw = p.yaw; p.gx = x; p.gy = y; p.gz = z; p.gyaw = yaw; p.t = 0; p.span = span * 1.15; p.seen = now;
			p.pose = a.get(5).getAsString(); p.hold = a.get(6).getAsString(); p.kid = a.get(7).getAsInt() == 1; p.indoors = a.get(8).getAsInt() == 1; p.clan = a.get(9).getAsInt(); p.skin = a.get(10).getAsInt(); p.name = a.get(11).getAsString(); p.job = a.get(12).getAsString(); p.act = a.get(13).getAsString();
			String s = a.get(14).getAsString(); if (!s.equals(p.say)) { p.say = s; p.sayAge = 0; } p.why = a.get(15).getAsInt();
		}
		all.values().removeIf(p -> now - p.seen > 3e9); list.clear(); list.addAll(all.values());
	}

	static void frame(double dt) {
		for (Person p : list) {
			double ox = p.x, oz = p.z; p.t = Math.min(1, p.t + dt / p.span); p.x = p.fx + (p.gx - p.fx) * p.t; p.y = p.fy + (p.gy - p.fy) * p.t; p.z = p.fz + (p.gz - p.fz) * p.t; p.sayAge += dt;
			p.yaw = p.fyaw + Mth.wrapDegrees(p.gyaw - p.fyaw) * (float) Math.min(1, p.t * 2); double v = dt > 0 ? Math.hypot(p.x - ox, p.z - oz) / dt : 0; p.step += (float) (Math.min(v, 6) * dt * 3.2); p.speed += (float) (Math.min(1, v / 3.2) - p.speed) * (float) Math.min(1, dt * 10);
		}
	}

	/** The nearest person a ray touches, generous when they are small on screen. */
	static Person pick(Vec3 eye, Vec3 dir, double limit) {
		Person best = null; double bd = limit + 3; for (Person p : list) { if (p.indoors) continue; double g = Math.max(.35, View.dist * .006); var hit = new AABB(p.x - g, p.y, p.z - g, p.x + g, p.y + p.height() + g, p.z + g).clip(eye, eye.add(dir.scale(limit + 3))); if (hit.isPresent()) { double d = hit.get().distanceTo(eye); if (d < bd) { bd = d; best = p; } } } return best;
	}

	/* ---------- drawing ---------- */
	private static final class State extends AvatarRenderState { String act = "stand", hold = ""; float time; boolean kid; }
	private static final class Figure extends PlayerModel {
		Figure(ModelPart root) { super(root, false); }
		@Override public void setupAnim(AvatarRenderState s) {
			super.setupAnim(s); if (!(s instanceof State q)) return; float t = q.time, sw = Mth.sin(t * 7);
			switch (q.act) {
				case "sit", "read" -> { rightLeg.xRot = leftLeg.xRot = -1.45f; rightLeg.yRot = .2f; leftLeg.yRot = -.2f; if (q.act.equals("read")) { rightArm.xRot = leftArm.xRot = -.95f; rightArm.yRot = -.3f; leftArm.yRot = .3f; head.xRot = .45f; } }
				case "work", "chop", "hammer", "dig" -> { rightArm.xRot = -1.25f + sw * .75f; body.yRot = sw * .06f; head.xRot = .3f; if (q.act.equals("dig")) { leftArm.xRot = -1.05f + sw * .6f; body.xRot = .18f; } }
				case "sow" -> { rightArm.xRot = -.75f; rightArm.zRot = .5f + sw * .5f; head.xRot = .4f; }
				case "carry" -> { rightArm.xRot = leftArm.xRot = -1.0f; rightArm.yRot = -.15f; leftArm.yRot = .15f; }
				case "pray" -> { rightArm.xRot = leftArm.xRot = -1.35f; rightArm.yRot = -.45f; leftArm.yRot = .45f; head.xRot = .5f; }
				case "talk" -> { rightArm.xRot = -.55f + Mth.sin(t * 3.1f) * .35f; head.xRot = Mth.sin(t * 4.3f) * .08f; }
				case "listen" -> head.zRot = .1f;
				case "wave" -> { rightArm.xRot = -2.9f; rightArm.zRot = Mth.sin(t * 9) * .35f; }
				case "argue" -> { rightArm.xRot = -1.4f + Mth.sin(t * 11) * .4f; leftArm.xRot = -.6f; head.xRot = -.1f; }
				case "cry" -> { rightArm.xRot = leftArm.xRot = -2.1f; rightArm.yRot = -.6f; leftArm.yRot = .6f; head.xRot = .6f; }
				case "dance", "play" -> { rightArm.xRot = leftArm.xRot = -2.6f + Mth.sin(t * 8) * .4f; body.zRot = Mth.sin(t * 8) * .07f; rightLeg.xRot = Mth.sin(t * 8) * .5f; leftLeg.xRot = -rightLeg.xRot; }
				case "fish" -> { rightArm.xRot = -1.0f; head.xRot = .2f; }
				default -> { if (!q.hold.isEmpty()) rightArm.xRot = rightArm.xRot * .5f - .3f; } }
			jacket.visible = true;
		}
	}
	private static Figure model; private static ModelPart root;
	private static final Map<String, ItemStackRenderState> items = new HashMap<>();
	private static final List<State> states = new ArrayList<>();

	private static Item item(String h) { return switch (h) { case "pick" -> Items.IRON_PICKAXE; case "axe" -> Items.IRON_AXE; case "hoe" -> Items.IRON_HOE; case "hammer" -> Items.MACE; case "bread" -> Items.BREAD; case "basket" -> Items.BUNDLE; case "book" -> Items.BOOK; case "flower" -> Items.POPPY; case "lantern" -> Items.LANTERN; case "broom" -> Items.BRUSH; case "rod" -> Items.FISHING_ROD; case "shield" -> Items.IRON_SWORD; case "bucket" -> Items.WATER_BUCKET; case "plank" -> Items.OAK_PLANKS; case "stone" -> Items.COBBLESTONE; case "soup" -> Items.MUSHROOM_STEW; case "hat" -> Items.LEATHER_HELMET; default -> null; }; }

	static int drawn;
	static void draw(LevelRenderContext ctx, float seconds) {
		drawn = 0; if ((View.on && View.dist > 420) || list.isEmpty()) return; Minecraft mc = Minecraft.getInstance(); ClientLevel level = mc.level; if (level == null) return;
		if (model == null) { root = mc.getEntityModels().bakeLayer(ModelLayers.PLAYER); model = new Figure(root); }
		var cam = mc.gameRenderer.mainCamera(); Vec3 eye = cam.position(); var frustum = cam.getCullFrustum(); SubmitNodeCollector out = ctx.submitNodeCollector(); PoseStack ps = new PoseStack(); BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(); boolean detail = !View.on || View.dist < 110;
		for (Person p : list) {
			if (drawn >= 150) break; if (!frustum.isVisible(new AABB(p.x - .6, p.y - .2, p.z - .6, p.x + .6, p.y + 2.1, p.z + .6))) continue;
			while (states.size() <= drawn) states.add(new State()); State s = states.get(drawn++); s.act = p.pose; s.hold = p.hold; s.time = seconds + p.id * 1.7f; s.ageInTicks = seconds * 20 + p.id * 13; s.walkAnimationPos = p.step; s.walkAnimationSpeed = p.speed; s.yRot = 0; s.xRot = 0; s.kid = p.kid;
			s.showCape = false; s.showHat = true; int light = LightCoordsUtil.getLightCoords(level, pos.set(Mth.floor(p.x), Mth.floor(p.y + 1), Mth.floor(p.z)));
			ps.pushPose(); ps.translate(p.x - eye.x, p.y - eye.y, p.z - eye.z); boolean lie = p.pose.equals("sleep"); float size = .9375f * (p.kid ? .62f : .96f + (p.id * 37 % 9) * .01f);
			ps.rotateDegrees(Axis.YP, 180 - p.yaw); if (lie) { ps.translate(0, .15, 1); ps.rotateDegrees(Axis.XP, -90); } if (p.pose.equals("sit") || p.pose.equals("read")) ps.translate(0, -.6 * size, 0);
			ps.scale(-size, -size, size); ps.translate(0, -1.501, 0);
			out.submitModel(model, s, ps, RenderTypes.entityCutout(Skins.of(p)), light, OverlayTexture.NO_OVERLAY, 0);
			if (detail && !lie) { ItemStackRenderState it = held(mc, level, p.hold); if (it != null) { model.setupAnim(s); ps.pushPose(); model.translateToHand(s, HumanoidArm.RIGHT, ps); ps.rotateDegrees(Axis.XP, -90); ps.rotateDegrees(Axis.YP, 180); ps.translate(1 / 16f, 2 / 16f, -10 / 16f); it.submit(ps, out, light, OverlayTexture.NO_OVERLAY, 0); ps.popPose(); } }
			ps.popPose();
		}
	}
	private static ItemStackRenderState held(Minecraft mc, ClientLevel level, String h) {
		if (h.isEmpty() || h.equals("null")) return null; ItemStackRenderState r = items.get(h); if (r != null) return r.isEmpty() ? null : r; r = new ItemStackRenderState(); Item i = item(h);
		if (i != null) mc.getItemModelResolver().updateForTopItem(r, new ItemStack(i), ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, level, null, 0); items.put(h, r); return r.isEmpty() ? null : r;
	}
}
