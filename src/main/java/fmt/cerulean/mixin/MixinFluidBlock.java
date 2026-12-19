package fmt.cerulean.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FluidBlock.class)
public class MixinFluidBlock {
	@Inject(method = "receiveNeighborFluids", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/World;setBlockState(Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;)Z"), cancellable = true)
	private void cerulean$ignoreLavaBehaviorPolyethylene(World world, BlockPos pos, BlockState state, CallbackInfoReturnable<Boolean> cir, @Local Direction direction) {
		BlockPos blockPos = pos.offset(direction.getOpposite());
		if (world.getBlockState(blockPos).isOf(CeruleanBlocks.POLYETHYLENE)) {
			cir.setReturnValue(true);
		}
	}
}
