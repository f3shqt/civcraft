package twostrangers.client.mixin;

import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twostrangers.client.View;

/** No hearts, no hotbar, no crosshair, no hand. */
@Mixin(Hud.class)
abstract class HudMixin {
	@Inject(method = "extractRenderState", at = @At("HEAD"), cancellable = true) private void twostrangers$none(GuiGraphicsExtractor g, DeltaTracker d, CallbackInfo ci) {
		if (View.on) { Minecraft.getInstance().gameRenderer.gameRenderState().guiRenderState.isHudHidden = true; ci.cancel(); }
	}
}
