package fmt.cerulean.block.entity;

import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.util.math.BlockPos;

public class FacadeBlockEntity extends BlockEntity {
    public FacadeBlockEntity(BlockPos pos, BlockState state) {
        super(CeruleanBlockEntities.FACADE, pos, state);
    }
}
