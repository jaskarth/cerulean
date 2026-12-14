package fmt.cerulean.block.entity;

import fmt.cerulean.block.PipeDetectorBlock;
import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

public class PipeDetectorBlockEntity extends BlockEntity {
	public PipeDetectorBlockEntity(BlockPos pos, BlockState state) {
		super(CeruleanBlockEntities.PIPE_DETECTOR, pos, state);
	}

	public static void serverTick(World world, BlockPos pos, BlockState state, PipeDetectorBlockEntity ibe) {
		Direction facing = state.get(PipeDetectorBlock.FACING);
		BlockPos checkPos = pos.offset(facing);
		int currentPower = state.get(PipeDetectorBlock.POWER);
		int newPower = 0;
		if (world.getBlockEntity(checkPos) instanceof PipeBlockEntity pbe) {
			if (!pbe.getFlow().empty()) {
				if (pbe.isProcessingRecipe()) {
					newPower = 15;
				} else {
					newPower = 10;
				}
			}
		}

		if (currentPower != newPower) {
			world.setBlockState(pos, state.with(PipeDetectorBlock.POWERED, newPower != 0).with(PipeDetectorBlock.POWER, newPower));
			Block block = ibe.getCachedState().getBlock();
			BlockPos opposite = pos.offset(facing.getOpposite());
			world.updateNeighbor(opposite, block, pos);
			world.updateNeighborsExcept(opposite, block, facing);
		}
	}
}
