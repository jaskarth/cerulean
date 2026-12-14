package fmt.cerulean.block.entity;

import fmt.cerulean.entity.ImpulseControlEntity;
import fmt.cerulean.registry.CeruleanBlockEntities;
import fmt.cerulean.world.CeruleanDimensions;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

import java.util.Random;

public class DecorativePlaqueBlockEntity extends AddressPlaqueBlockEntity {
    public DecorativePlaqueBlockEntity(BlockPos pos, BlockState state) {
        super(CeruleanBlockEntities.DECORATIVE_PLAQUE, pos, state);
    }

    @Override
    protected String initialAddress() {
        if (this.world.getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES)) {
            return ImpulseControlEntity.corrected(new Random(this.world.random.nextLong()));
        }
        return ImpulseControlEntity.uncorrected(new Random(this.world.random.nextLong()));
    }
}
