package twostrangers.client.mixin;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import twostrangers.client.CivClient;
import twostrangers.client.View;

@Mixin(LevelRenderer.class)
abstract class LevelRendererMixin {
	@Unique private final CameraRenderState twostrangers$stand = new CameraRenderState();

	/** Which terrain could be seen is worked out from a spot in the air over the body, looking everywhere, instead of from an eye outside the loaded land. */
	@ModifyArg(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/SectionOcclusionGraph;update(Lnet/minecraft/client/renderer/state/level/CameraRenderState;ILnet/minecraft/client/renderer/state/level/ChunkLoadingRenderState;)V"), index = 0)
	private CameraRenderState twostrangers$from(CameraRenderState c) {
		if (!View.on) return c; CameraRenderState s = twostrangers$stand; s.pos = new Vec3(CivClient.body.x, 136, CivClient.body.z); s.blockPos = BlockPos.containing(s.pos); s.smartCull = false; s.cullFrustum.set(c.cullFrustum); s.isFrustumCaptured = c.isFrustumCaptured; s.initialized = c.initialized; return s;
	}
	/** No sky: past the edge of the island there is only sea. */
	@ModifyVariable(method = "render", at = @At("HEAD"), argsOnly = true, ordinal = 1) private boolean twostrangers$sky(boolean sky) { return sky && !View.on; }
}
