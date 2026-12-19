package fmt.cerulean.mixin;

import fmt.cerulean.registry.CeruleanBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.block.RepeaterBlock;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(RedstoneWireBlock.class)
public class MixinRedstoneWireBlock {
	@Inject(method = "connectsTo(Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/Direction;)Z", at = @At("HEAD"), cancellable = true)
	private static void cerulean$redstoneGates(BlockState state, Direction dir, CallbackInfoReturnable<Boolean> cir) {
		if (state.isOf(CeruleanBlocks.FUCHSIA_REPEATER) || state.isOf(CeruleanBlocks.INVERT_GATE) || state.isOf(CeruleanBlocks.REVERSE_GATE) || state.isOf(CeruleanBlocks.PULSE_GATE)) {
			Direction direction = state.get(RepeaterBlock.FACING);
			cir.setReturnValue(direction == dir || direction.getOpposite() == dir);
		}
	}
}
