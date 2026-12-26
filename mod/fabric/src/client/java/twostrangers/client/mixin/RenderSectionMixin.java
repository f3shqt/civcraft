package twostrangers.client.mixin;

import net.minecraft.client.renderer.chunk.SectionRenderDispatcher;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twostrangers.client.View;

/** Disables Minecraft 26.3's sky-blue chunk fade-in wash in strategy view so FarMap can transition cleanly instead. */
@Mixin(SectionRenderDispatcher.RenderSection.class)
abstract class RenderSectionMixin {
	@Inject(method = "getVisibility", at = @At("HEAD"), cancellable = true)
	private void twostrangers$noBlueFade(long now, long fadeInMs, CallbackInfoReturnable<Float> ci) {
		if (View.on) ci.setReturnValue(1f);
	}
}
