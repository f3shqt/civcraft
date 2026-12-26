package twostrangers.client.mixin;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twostrangers.client.CivClient;
import twostrangers.client.View;

/** The eye goes where View says, with View's narrow lens, and sees far enough to take in the whole island. */
@Mixin(Camera.class)
abstract class CameraMixin {
	@Shadow private float depthFar;
	@Shadow private boolean detached;
	@Shadow protected abstract void setRotation(float yRot, float xRot);
	@Shadow protected abstract void setPosition(double x, double y, double z);

	@Inject(method = "update", at = @At("HEAD")) private void twostrangers$frame(DeltaTracker d, CallbackInfo ci) { CivClient.frame(); }
	@Inject(method = "alignWithEntity", at = @At("HEAD"), cancellable = true) private void twostrangers$align(float partial, CallbackInfo ci) {
		if (!View.on) return; setRotation(View.yaw, View.pitch); setPosition(View.x, View.y, View.z); detached = false; depthFar = (float) Math.max(depthFar, View.dist * 2 + 2500); ci.cancel();
	}
	@Inject(method = "calculateFov", at = @At("HEAD"), cancellable = true) private void twostrangers$fov(float partial, CallbackInfoReturnable<Float> ci) { if (View.on) ci.setReturnValue(View.FOV); }
	@ModifyVariable(method = "createProjectionMatrixForCulling", at = @At("STORE"), ordinal = 0) private float twostrangers$cull(float f) { return View.on ? View.FOV + 2 : f; }
}
