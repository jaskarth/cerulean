package fmt.cerulean.block.gate;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.HorizontalFacingBlock;

public class SelectorGateBlock extends LogicGateBlock {
	public static final MapCodec<SelectorGateBlock> CODEC = createCodec(SelectorGateBlock::new);
	public SelectorGateBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected boolean isPowered(PowerState state) {
		return state == PowerState.CW || state == PowerState.CCW;
	}

	@Override
	protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
		return CODEC;
	}
}
