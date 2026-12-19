package fmt.cerulean.block.gate;

import net.minecraft.block.*;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.util.StringIdentifiable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.tick.TickPriority;

public abstract class LogicGateBlock extends BaseGateBlock {
	public static final EnumProperty<PowerState> POWERED = EnumProperty.of("powered", PowerState.class);

	public LogicGateBlock(Settings settings) {
		super(settings);
		this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH).with(POWERED, PowerState.NONE));
	}

	@Override
	public BlockState getPlacementState(ItemPlacementContext ctx) {
		return this.getDefaultState().with(FACING, ctx.getHorizontalPlayerFacing().getOpposite());
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		builder.add(FACING, POWERED);
	}

	@Override
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
		Direction direction = state.get(FACING);
		Direction cw = direction.rotateYClockwise();
		Direction ccw = direction.rotateYCounterclockwise();

		PowerState oldPowered = state.get(POWERED);
		PowerState newPowered = PowerState.get(world.isEmittingRedstonePower(pos.offset(cw), cw), world.isEmittingRedstonePower(pos.offset(ccw), ccw));

		if (oldPowered != newPowered) {
			world.setBlockState(pos, state.with(POWERED, newPowered));
			world.scheduleBlockTick(pos, this, 2, TickPriority.VERY_HIGH);
		}
	}

	@Override
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
		if (!isPowered(state.get(POWERED))) {
			return 0;
		} else {
			Direction facing = state.get(FACING);
			return facing == direction || facing.getOpposite() == direction ? 15 : 0;
		}
	}

	protected abstract boolean isPowered(PowerState state);

	public enum PowerState implements StringIdentifiable {
		NONE("none"),
		CW("cw"),
		CCW("ccw"),
		BOTH("both");

		private final String name;

		PowerState(String name) {
			this.name = name;
		}

		@Override
		public String asString() {
			return name;
		}

		public static PowerState get(boolean cw, boolean ccw) {
			if (cw && ccw) {
				return BOTH;
			} else if (cw) {
				return CW;
			} else if (ccw) {
				return CCW;
			} else {
				return NONE;
			}
		}
	}
}
