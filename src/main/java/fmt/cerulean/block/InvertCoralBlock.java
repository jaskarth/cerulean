package fmt.cerulean.block;

import fmt.cerulean.block.entity.ItemExpellerBlockEntity;
import fmt.cerulean.entity.CoralEnsnared;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class InvertCoralBlock extends CeruleanPlantBlock {
    public static final BooleanProperty POWERED = Properties.POWERED;

    public InvertCoralBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.getDefaultState().with(POWERED, false));
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (state.get(POWERED)) {
            return;
        }

        if (world instanceof ServerWorld && entity instanceof ItemEntity item && ((CoralEnsnared)item).cerulean$coralDelay() == 0) {
			item.setToDefaultPickupDelay();
			((CoralEnsnared)item).cerulean$setCoralDelay(8);
            boolean plastic = state.get(CoralBlock.PLASTICLOGGED);

			item.setPosition(pos.toCenterPos());

            ItemExpellerBlockEntity.setItemEntityVelocity(world, 0.3, plastic ? 0.0172275 : 0.6891, state.get(CoralBlock.FACING), 0.1, plastic, item);
        }
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        boolean powered = world.isReceivingRedstonePower(pos);
        if (powered != state.get(POWERED)) {
            world.setBlockState(pos, state.with(POWERED, powered), Block.NOTIFY_ALL);
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(POWERED);
    }
}
