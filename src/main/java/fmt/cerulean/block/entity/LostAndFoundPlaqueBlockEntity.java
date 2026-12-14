package fmt.cerulean.block.entity;

import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;

public class LostAndFoundPlaqueBlockEntity extends AddressPlaqueBlockEntity {
    public LostAndFoundPlaqueBlockEntity(BlockPos pos, BlockState state) {
        super(CeruleanBlockEntities.LOST_AND_FOUND_PLAQUE, pos, state);
    }

    @Override
    protected String initialAddress() {
        return "Lost & Found";
    }
}
