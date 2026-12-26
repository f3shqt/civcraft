package twostrangers.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twostrangers.TwoStrangers;

/** Every change to a block that is not ours (a pickaxe, a flood, a creeper with ideas) is noticed here, and put back a little later. */
@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
	@Shadow @Final private Level level;

	@Inject(method = "setBlockState", at = @At("RETURN"))
	private void twostrangers$noticed(BlockPos pos, BlockState state, int flags, CallbackInfoReturnable<BlockState> done) {
		if (done.getReturnValue() != null && level instanceof ServerLevel server) TwoStrangers.touched(server, (LevelChunk) (Object) this);
	}
}
