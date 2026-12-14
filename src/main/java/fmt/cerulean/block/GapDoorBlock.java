package fmt.cerulean.block;

import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.registry.CeruleanFluids;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;

public class GapDoorBlock extends TrapdoorBlock implements Plasticloggable {
	public GapDoorBlock(BlockSetType type, Settings settings) {
		super(type, settings);

        this.setDefaultState(this.getDefaultState().with(PLASTICLOGGED, false));
	}

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(PLASTICLOGGED);
    }

    @Override
	protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		if (context instanceof EntityShapeContext ectx) {
			if (ectx.getEntity() instanceof PlayerEntity) {
				return VoxelShapes.empty();
			}
		}

		return super.getCollisionShape(state, world, pos, context);
	}

    @Override
    @SuppressWarnings("deprecation")
    public FluidState getFluidState(BlockState state) {
        return state.get(WATERLOGGED) ? Fluids.WATER.getStill(true) :
                state.get(PLASTICLOGGED) ? CeruleanFluids.POLYETHYLENE.getDefaultState() :
                        super.getFluidState(state);
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockState state = super.getPlacementState(ctx);
        FluidState fluid = ctx.getWorld().getFluidState(ctx.getBlockPos());
        if (state != null) {
            state = state.with(PLASTICLOGGED, fluid.isOf(CeruleanFluids.POLYETHYLENE));
        }
        return state;
    }
}
