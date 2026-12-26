package twostrangers.client.mixin;

import net.minecraft.client.SectionUpdateTracker;
import net.minecraft.core.SectionPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twostrangers.client.CivClient;
import twostrangers.client.View;

/** The same for the list of what has to be built again. */
@Mixin(SectionUpdateTracker.class)
abstract class SectionUpdateTrackerMixin {
	@ModifyVariable(method = "repositionCamera", at = @At("HEAD"), argsOnly = true) private SectionPos twostrangers$centre(SectionPos p) { return View.on ? SectionPos.of(CivClient.body) : p; }
}
