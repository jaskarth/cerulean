package fmt.cerulean.block;

import com.mojang.serialization.MapCodec;
import fmt.cerulean.block.entity.DecorativePlaqueBlockEntity;
import fmt.cerulean.block.entity.LostAndFoundPlaqueBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class DecorativePlaqueBlock extends PlaqueBlock.Mundane {
    public static final MapCodec<DecorativePlaqueBlock> CODEC = createCodec(DecorativePlaqueBlock::new);

    public DecorativePlaqueBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new DecorativePlaqueBlockEntity(pos, state);
    }
}
