package twostrangers.client.mixin;

import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twostrangers.client.View;

/** A map has no fog on it. */
@Mixin(FogRenderer.class)
abstract class FogRendererMixin {
	@Inject(method = "setupFog", at = @At("RETURN")) private void twostrangers$clear(CallbackInfoReturnable<FogData> ci) {
		if (!View.on) return; FogData f = ci.getReturnValue(); f.environmentalStart = f.renderDistanceStart = 1e6f; f.environmentalEnd = f.renderDistanceEnd = 2e6f; f.skyEnd = f.cloudEnd = 1e6f; f.color.set(.14f, .25f, .49f, 1);
	}
}
