package twostrangers.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twostrangers.client.View;

/** The map does not nod in time with somebody's footsteps. */
@Mixin(GameRenderer.class)
abstract class GameRendererMixin {
	@Inject(method = { "bobView", "bobHurt" }, at = @At("HEAD"), cancellable = true) private void twostrangers$still(CameraRenderState c, PoseStack p, CallbackInfo ci) { if (View.on) ci.cancel(); }
}
