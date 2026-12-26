package twostrangers.client.mixin;

import net.minecraft.client.renderer.SectionOcclusionGraph;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twostrangers.client.View;

/** Minecraft only asks again what is in view when the head turns. Our camera also slides and zooms. */
@Mixin(SectionOcclusionGraph.class)
abstract class SectionOcclusionGraphMixin {
	@Inject(method = "consumeFrustumUpdate", at = @At("RETURN"), cancellable = true) private void twostrangers$moved(CallbackInfoReturnable<Boolean> ci) { if (View.on && View.moved) ci.setReturnValue(true); }
}
