package fmt.cerulean.block;

import com.mojang.serialization.MapCodec;
import fmt.cerulean.block.entity.LostAndFoundPlaqueBlockEntity;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;

public class LostAndFoundPlaqueBlock extends PlaqueBlock.Mundane {
    public static final MapCodec<LostAndFoundPlaqueBlock> CODEC = createCodec(LostAndFoundPlaqueBlock::new);

    public LostAndFoundPlaqueBlock(Settings settings) {
        super(settings);
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new LostAndFoundPlaqueBlockEntity(pos, state);
    }
}
