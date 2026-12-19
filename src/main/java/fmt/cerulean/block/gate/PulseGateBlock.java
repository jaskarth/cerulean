package fmt.cerulean.block.gate;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.tick.TickPriority;

public class PulseGateBlock extends AbstractRedstoneGateBlock {
	public static final MapCodec<PulseGateBlock> CODEC = createCodec(PulseGateBlock::new);
	public static final BooleanProperty OUTPUT = BooleanProperty.of("output");

	public PulseGateBlock(Settings settings) {
		super(settings);
		this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH).with(POWERED, false).with(OUTPUT, false));
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		builder.add(FACING, POWERED, OUTPUT);
	}

	@Override
	protected MapCodec<? extends AbstractRedstoneGateBlock> getCodec() {
		return CODEC;
	}

	@Override
	protected void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
		if (!this.isLocked(world, pos, state)) {
			boolean poweredState = state.get(POWERED);
			boolean outputState = state.get(OUTPUT);

			boolean hasPower = this.hasPower(world, pos, state);
			if (poweredState && !hasPower) {
				world.setBlockState(pos, state.with(POWERED, false).with(OUTPUT, false), Block.NOTIFY_LISTENERS);
			} else if (poweredState && !outputState) {
				world.setBlockState(pos, state.with(OUTPUT, true), Block.NOTIFY_LISTENERS);
			} else if (!poweredState) {
				world.setBlockState(pos, state.with(POWERED, true).with(OUTPUT, false), Block.NOTIFY_LISTENERS);

				world.scheduleBlockTick(pos, this, this.getUpdateDelayInternal(state), TickPriority.VERY_HIGH);
			}
		}
	}

	protected void updatePowered(World world, BlockPos pos, BlockState state) {
		if (!this.isLocked(world, pos, state)) {
			boolean poweredState = state.get(POWERED);
			boolean outputState = state.get(OUTPUT);

			boolean hasPower = this.hasPower(world, pos, state);
			if ((poweredState != hasPower || (poweredState && !outputState)) && !world.getBlockTickScheduler().isTicking(pos, this)) {
				TickPriority tickPriority = TickPriority.HIGH;
				if (this.isTargetNotAligned(world, pos, state)) {
					tickPriority = TickPriority.EXTREMELY_HIGH;
				} else if (poweredState) {
					tickPriority = TickPriority.VERY_HIGH;
				}

				world.scheduleBlockTick(pos, this, this.getUpdateDelayInternal(state), tickPriority);
			}
		}
	}

	@Override
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
		if (state.get(POWERED) && !state.get(OUTPUT)) {
			return state.get(FACING) == direction ? 15 : 0;
		}

		return 0;
	}

	@Override
	protected int getUpdateDelayInternal(BlockState state) {
		return 2;
	}
}
