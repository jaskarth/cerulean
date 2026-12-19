package fmt.cerulean.block.gate;

import net.minecraft.block.*;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import net.minecraft.world.tick.TickPriority;

public abstract class BaseGateBlock extends HorizontalFacingBlock {
	protected static final VoxelShape SHAPE = Block.createCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0);

	protected BaseGateBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		return SHAPE;
	}

	@Override
	protected boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
		BlockPos blockPos = pos.down();
		return this.canPlaceAbove(world, blockPos, world.getBlockState(blockPos));
	}

	protected boolean canPlaceAbove(WorldView world, BlockPos pos, BlockState state) {
		return state.isSideSolid(world, pos, Direction.UP, SideShapeType.RIGID);
	}

	@Override
	protected boolean emitsRedstonePower(BlockState state) {
		return true;
	}

	@Override
	public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
		world.scheduleBlockTick(pos, this, 1);
	}

	@Override
	protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
		if (!moved && !state.isOf(newState.getBlock())) {
			super.onStateReplaced(state, world, pos, newState, moved);
		}
	}

	@Override
	protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
		if (state.canPlaceAt(world, pos)) {
			this.updatePowered(world, pos, state);
		} else {
			dropStacks(state, world, pos);
			world.removeBlock(pos, false);

			for (Direction direction : Direction.values()) {
				world.updateNeighborsAlways(pos.offset(direction), this);
			}
		}
	}

	protected void updatePowered(World world, BlockPos pos, BlockState state) {
		if (!world.getBlockTickScheduler().isTicking(pos, this)) {
			TickPriority tickPriority = TickPriority.HIGH;
			if (this.isTargetNotAligned(world, pos, state)) {
				tickPriority = TickPriority.EXTREMELY_HIGH;
			}

			world.scheduleBlockTick(pos, this, 2, tickPriority);
		}
	}

	protected boolean isTargetNotAligned(BlockView world, BlockPos pos, BlockState state) {
		Direction direction = state.get(FACING).getOpposite();
		BlockState blockState = world.getBlockState(pos.offset(direction));
		return AbstractRedstoneGateBlock.isRedstoneGate(blockState) && blockState.get(FACING) != direction;
	}

	@Override
	protected int getStrongRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
		return state.getWeakRedstonePower(world, pos, direction);
	}
}
