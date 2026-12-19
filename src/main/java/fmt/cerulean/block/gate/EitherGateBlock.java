package fmt.cerulean.block.gate;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.HorizontalFacingBlock;

public class EitherGateBlock extends LogicGateBlock {
	public static final MapCodec<EitherGateBlock> CODEC = createCodec(EitherGateBlock::new);
	public EitherGateBlock(Settings settings) {
		super(settings);
	}

	@Override
	protected boolean isPowered(PowerState state) {
		return state != PowerState.NONE;
	}

	@Override
	protected MapCodec<? extends HorizontalFacingBlock> getCodec() {
		return CODEC;
	}
}
