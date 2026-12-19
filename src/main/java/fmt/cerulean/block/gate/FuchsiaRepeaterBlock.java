package fmt.cerulean.block.gate;

import net.minecraft.block.BlockState;
import net.minecraft.block.RepeaterBlock;

public class FuchsiaRepeaterBlock extends RepeaterBlock {
	public FuchsiaRepeaterBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected int getUpdateDelayInternal(BlockState state) {
		return super.getUpdateDelayInternal(state) * 5;
	}
}
