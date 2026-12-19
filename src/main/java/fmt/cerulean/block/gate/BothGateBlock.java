package fmt.cerulean.block.gate;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.HorizontalFacingBlock;

public class BothGateBlock extends LogicGateBlock {
	public static final MapCodec<BothGateBlock> CODEC = createCodec(BothGateBlock::new);
	public BothGateBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected boolean isPowered(PowerState state) {
		return state == PowerState.BOTH;
	}

	@Override
	protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
		return CODEC;
	}
}
