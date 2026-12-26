package twostrangers.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * The strategy camera. It looks at a point on the ground (fx, fy, fz) from a distance, turned and tilted.
 * It belongs to nobody: the player's body stands elsewhere, invisible, so that the right chunks are loaded.
 * All angles are Minecraft's (yaw 0 looks south, pitch 90 looks down). Times are in seconds.
 */
public final class View {
	private View() {}

	public static final float FOV = 30f;
	public static final double NEAREST = 14, FARTHEST = 3400, SIZE = 1536;

	/** true while the world is seen from above. */
	public static boolean on;

	// where the camera is now
	public static double fx = 768, fy = 66, fz = 768, dist = 260;
	public static float yaw = 35, pitch = 48;
	public static double x, y, z; // the eye itself
	// where it wants to be
	private static double tx = 768, tz = 768, tdist = 260;
	private static float tyaw = 35, tilt = 0; // tilt: how much the owner leans the camera away from the usual angle for this height
	private static double vx, vz; // glide after a drag

	// zooming keeps one spot of ground under the cursor
	private static boolean held; private static double hx, hy, hz, hsx, hsy;
	// dragging keeps the grabbed spot under the cursor
	private static boolean grab;
	private static double lastX, lastZ;

	// flying somewhere
	private static double flyT = 1, flyLen, ax, az, ad, bx, bz, bd; private static float ayaw;

	/** person being followed, or 0 */
	public static int follow;

	private static double seenX, seenY, seenZ, seenD; private static float seenYaw, seenPitch;
	public static boolean moved = true;

	/** The usual angle for a height: a good lean in the street, almost straight down over the whole map. */
	private static float usual(double d) {
		double k = Mth.clamp((Math.log(d) - Math.log(24)) / (Math.log(2200) - Math.log(24)), 0, 1);
		return (float) (32 + 46 * k * k * (3 - 2 * k));
	}

	public static double groundAt(double wx, double wz) { return FarMap.height(wx, wz); }

	/** Called once at the start of every frame, before anything is culled or drawn. */
	public static void frame(double dt) {
		dt = Math.min(dt, 0.1);
		Minecraft mc = Minecraft.getInstance();
		Folk.Person followed = follow != 0 ? Folk.get(follow) : null;
		if (followed != null) { flyT = 1; tx = followed.x; tz = followed.z; }
		if (flyT < 1) {
			flyT = Math.min(1, flyT + dt / flyLen);
			double e = flyT * flyT * (3 - 2 * flyT), far = Math.hypot(bx - ax, bz - az);
			// rise on the way, as a bird would
			double hump = Math.sin(Math.PI * flyT) * Math.max(0, Math.log(Math.max(1, far * 1.1) / Math.max(ad, bd)));
			tx = fx = ax + (bx - ax) * e; tz = fz = az + (bz - az) * e;
			dist = tdist = Math.exp(Math.log(ad) + (Math.log(bd) - Math.log(ad)) * e + Math.max(0, hump));
			held = false;
		}
		double k = 1 - Math.exp(-dt * 13), kr = 1 - Math.exp(-dt * 18);
		dist = Math.exp(Math.log(dist) + (Math.log(tdist) - Math.log(dist)) * k);
		if (Math.abs(dist / tdist - 1) < 0.0005) dist = tdist;
		float dy = Mth.wrapDegrees(tyaw - yaw); yaw += dy * (float) kr; if (Math.abs(dy) < 0.01f) yaw = tyaw;
		float want = Mth.clamp(usual(dist) + tilt, 12, 89.5f); pitch += (want - pitch) * (float) kr; if (Math.abs(want - pitch) < 0.01f) pitch = want;
		if (held) {
			anchor(hx, hy, hz, hsx, hsy);
			if (dist == tdist && !grab) held = false;
		} else if (grab) {
			anchor(hx, hy, hz, hsx, hsy);
			vx = vx * 0.7 + (fx - lastX) / Math.max(dt, 0.001) * 0.3; vz = vz * 0.7 + (fz - lastZ) / Math.max(dt, 0.001) * 0.3;
		} else {
			if (vx != 0 || vz != 0) { tx += vx * dt; tz += vz * dt; double f = Math.exp(-dt * 6); vx *= f; vz *= f; if (Math.hypot(vx, vz) < dist * 0.01) vx = vz = 0; fx += vx * dt; fz += vz * dt; }
			double fk = followed != null ? 1 - Math.exp(-dt * 7) : k;
			fx += (tx - fx) * fk; fz += (tz - fz) * fk;
			if (Math.abs(tx - fx) + Math.abs(tz - fz) < dist * 0.0002) { fx = tx; fz = tz; }
		}
		lastX = fx; lastZ = fz;
		if (!Double.isFinite(fx)) fx = 768; if (!Double.isFinite(fz)) fz = 768; if (!Double.isFinite(tx)) tx = fx; if (!Double.isFinite(tz)) tz = fz; if (!Double.isFinite(dist)) dist = 260; if (!Double.isFinite(tdist)) tdist = dist;
		fx = Mth.clamp(fx, 0, SIZE); fz = Mth.clamp(fz, 0, SIZE); tx = Mth.clamp(tx, 0, SIZE); tz = Mth.clamp(tz, 0, SIZE);
		if (!held && !grab) { double g = followed != null ? followed.y + 1 : groundAt(fx, fz); double d = g - fy; fy += d * (1 - Math.exp(-dt * 5)); if (Math.abs(d) < 0.02) fy = g; }
		place();
		// never inside a hill
		double floor = groundAt(x, z) + 3; if (y < floor) y = floor;
		moved = x != seenX || y != seenY || z != seenZ || yaw != seenYaw || pitch != seenPitch || dist != seenD;
		seenX = x; seenY = y; seenZ = z; seenYaw = yaw; seenPitch = pitch; seenD = dist;
	}

	private static void place() {
		double p = Math.toRadians(pitch), a = Math.toRadians(yaw), c = Math.cos(p);
		x = fx + Math.sin(a) * c * dist; y = fy + Math.sin(p) * dist; z = fz - Math.cos(a) * c * dist;
	}

	/** Slides the focus so that the world point stays under the given place on screen (-1..1, y up). */
	private static void anchor(double wx, double wy, double wz, double sx, double sy) {
		if (!Double.isFinite(sx) || !Double.isFinite(sy)) return;
		place();
		Vec3 d = ray(sx, sy); if (d.y > -0.02) return;
		double t = (wy - y) / d.y; if (t <= 0 || t > 20000) return;
		double ox = wx - (x + d.x * t), oz = wz - (z + d.z * t);
		fx += ox; fz += oz; tx = fx; tz = fz;
	}

	/* ---------- from the screen to the world and back ---------- */
	private static double aspect() { var w = Minecraft.getInstance().getWindow(); return (double) w.getWidth() / Math.max(1, w.getHeight()); }

	/** Direction through a place on screen; sx, sy run -1..1 with y up. */
	public static Vec3 ray(double sx, double sy) {
		double p = Math.toRadians(pitch), a = Math.toRadians(yaw), t = Math.tan(Math.toRadians(FOV / 2)), cp = Math.cos(p), sp = Math.sin(p), ca = Math.cos(a), sa = Math.sin(a);
		double f0 = -sa * cp, f1 = -sp, f2 = ca * cp, r0 = -ca, r2 = -sa, u0 = -sa * sp, u1 = cp, u2 = ca * sp, X = sx * t * aspect(), Y = sy * t;
		return new Vec3(f0 + r0 * X + u0 * Y, f1 + u1 * Y, f2 + r2 * X + u2 * Y).normalize();
	}

	/** World to screen: {sx, sy, depth}, -1..1 with y up, or null if behind the eye. */
	public static double[] project(double wx, double wy, double wz) {
		double p = Math.toRadians(pitch), a = Math.toRadians(yaw), t = Math.tan(Math.toRadians(FOV / 2)), cp = Math.cos(p), sp = Math.sin(p), ca = Math.cos(a), sa = Math.sin(a);
		double dx = wx - x, dy = wy - y, dz = wz - z, depth = -sa * cp * dx - sp * dy + ca * cp * dz; if (depth < 0.1) return null;
		double rx = -ca * dx - sa * dz, uy = -sa * sp * dx + cp * dy + ca * sp * dz;
		return new double[] { rx / (depth * t * aspect()), uy / (depth * t), depth };
	}

	/** The first solid thing under a place on screen: real blocks where they are loaded, the far map elsewhere. */
	public static Hit pick(double sx, double sy) {
		if (!Double.isFinite(sx) || !Double.isFinite(sy)) return null;
		Vec3 d = ray(sx, sy); ClientLevel level = Minecraft.getInstance().level;
		double top = 260, t = y > top ? (d.y < -1e-4 ? (top - y) / d.y : -1) : 0; if (t < 0) return null;
		BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
		int bx = 0, by = 0, bz = 0;
		for (int n = 0; n < 6000; n++) {
			double px = x + d.x * t, py = y + d.y * t, pz = z + d.z * t; if (py < 40 || t > 9000) break;
			bx = Mth.floor(px); by = Mth.floor(py); bz = Mth.floor(pz);
			boolean near = level != null && level.getChunkSource().hasChunk(bx >> 4, bz >> 4);
			if (near && by < 320) {
				BlockState s = level.getBlockState(pos.set(bx, by, bz));
				if (!s.isAir() && (!s.getCollisionShape(level, pos).isEmpty() || !s.getFluidState().isEmpty())) return new Hit(px, py, pz, bx, by, bz);
			} else if (py <= groundAt(px, pz)) return new Hit(px, py, pz, bx, by, bz);
			t += near ? stepOut(px, py, pz, d) : Math.max(0.5, (py - groundAt(px, pz)) * 0.4);
		}
		if (d.y > -1e-3) return null; t = (62 - y) / d.y;
		return new Hit(x + d.x * t, 62, z + d.z * t, Mth.floor(x + d.x * t), 62, Mth.floor(z + d.z * t));
	}

	private static double stepOut(double px, double py, double pz, Vec3 d) {
		double a = d.x > 0 ? (Math.floor(px) + 1 - px) / d.x : d.x < 0 ? (Math.floor(px) - px) / d.x : 9, b = d.y > 0 ? (Math.floor(py) + 1 - py) / d.y : d.y < 0 ? (Math.floor(py) - py) / d.y : 9, c = d.z > 0 ? (Math.floor(pz) + 1 - pz) / d.z : d.z < 0 ? (Math.floor(pz) - pz) / d.z : 9;
		return Math.max(0.001, Math.min(a, Math.min(b, c)) + 0.0005);
	}

	public record Hit(double x, double y, double z, int bx, int by, int bz) {
		public boolean onMap() { return bx >= 0 && bz >= 0 && bx < SIZE && bz < SIZE; }
		public int tile() { return onMap() ? (bx >> 4) + (bz >> 4) * 96 : -1; }
	}

	/* ---------- what the hands ask for ---------- */
	public static void grab(double sx, double sy) { Hit h = pick(sx, sy); stop(); if (h == null) return; grab = true; held = false; hx = h.x; hy = h.y; hz = h.z; hsx = sx; hsy = sy; lastX = fx; lastZ = fz; }
	public static void drag(double sx, double sy) { hsx = sx; hsy = sy; }
	public static void letGo() { if (grab) { grab = false; tx = fx; tz = fz; double m = dist * 3, v = Math.hypot(vx, vz); if (v > m) { vx *= m / v; vz *= m / v; } } }
	public static void stop() { vx = vz = 0; flyT = 1; follow = 0; }
	public static void reset() { stop(); held = grab = false; tilt = 0; moved = true; }

	/** amount > 0 comes closer. The ground under the cursor stays where it is. */
	public static void zoom(double amount, double sx, double sy) {
		flyT = 1; vx = vz = 0;
		tdist = Mth.clamp(tdist * Math.pow(0.8, amount), NEAREST, FARTHEST);
		if (follow != 0) return;
		if (!held || Math.abs(sx - hsx) + Math.abs(sy - hsy) > 0.004) { Hit h = pick(sx, sy); if (h == null) return; hx = h.x; hy = h.y; hz = h.z; hsx = sx; hsy = sy; }
		held = true;
	}

	/** Slide along the ground; right and forward in screens per second. */
	public static void push(double right, double forward, double dt) {
		if (right == 0 && forward == 0) return; stop(); held = false;
		double a = Math.toRadians(yaw), s = dist * 0.85 * dt, r0 = -Math.cos(a), r2 = -Math.sin(a), f0 = -Math.sin(a), f2 = Math.cos(a);
		tx += (r0 * right + f0 * forward) * s; tz += (r2 * right + f2 * forward) * s;
	}
	public static void turn(double dyaw, double dpitch) { held = false; tyaw += (float) dyaw; tilt = Mth.clamp(tilt + (float) dpitch, -45, 50); }
	public static void turnNow(double dyaw, double dpitch) { turn(dyaw, dpitch); yaw += (float) dyaw; }

	/** Fly to a place. d = distance to look from, or 0 to keep it (but not further than 500). */
	public static void fly(double wx, double wz, double d) {
		stop(); held = grab = false; ax = fx; az = fz; ad = dist; bx = Mth.clamp(wx, 0, SIZE); bz = Mth.clamp(wz, 0, SIZE); bd = Mth.clamp(d > 0 ? d : Math.min(dist, 500), NEAREST, FARTHEST); tdist = bd;
		flyLen = Mth.clamp(0.45 + Math.log1p(Math.hypot(bx - ax, bz - az) / 60) * 0.35 + Math.abs(Math.log(bd / ad)) * 0.2, 0.4, 2.4); flyT = 0;
	}
	public static void jump(double wx, double wz, double d, float yw, float tl) { stop(); held = grab = false; tx = fx = wx; tz = fz = wz; tdist = dist = d; tyaw = yaw = yw; tilt = tl; pitch = Mth.clamp(usual(d) + tl, 12, 89.5f); fy = groundAt(fx, fz); moved = true; }
	public static void north() { tyaw = yaw + Mth.wrapDegrees(180 - yaw); tilt = 0; }
	public static double wanted() { return tdist; }
}
