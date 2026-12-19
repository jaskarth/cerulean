package fmt.cerulean.block.gate;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractRedstoneGateBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;

public class InvertGateBlock extends AbstractRedstoneGateBlock {
	public static final MapCodec<InvertGateBlock> CODEC = createCodec(InvertGateBlock::new);
	public InvertGateBlock(Settings settings) {
		super(settings);
		this.setDefaultState(this.stateManager.getDefaultState().with(FACING, Direction.NORTH).with(POWERED, false));
	}

	@Override
	protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
		builder.add(FACING, POWERED);
	}

	@Override
	protected MapCodec<? extends AbstractRedstoneGateBlock> getCodec() {
		return CODEC;
	}

	@Override
	protected int getWeakRedstonePower(BlockState state, BlockView world, BlockPos pos, Direction direction) {
		if (state.get(POWERED)) {
			return 0;
		} else {
			return state.get(FACING) == direction ? this.getOutputLevel(world, pos, state) : 0;
		}
	}

	@Override
	protected int getUpdateDelayInternal(BlockState state) {
		return 2;
	}
}
