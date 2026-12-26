package twostrangers.client.mixin;

import net.minecraft.client.renderer.ViewArea;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twostrangers.client.CivClient;
import twostrangers.client.View;

/** The terrain kept ready to draw surrounds the body, where the chunks are, not the eye, which may be half a mile up. */
@Mixin(ViewArea.class)
abstract class ViewAreaMixin {
	@ModifyVariable(method = "repositionCamera", at = @At("HEAD"), argsOnly = true) private SectionPos twostrangers$centre(SectionPos p) { return View.on ? SectionPos.of(CivClient.body) : p; }
}
