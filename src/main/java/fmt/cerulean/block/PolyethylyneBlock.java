package fmt.cerulean.block;

import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.util.Util;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldEvents;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public class PolyethylyneBlock extends Block implements Plasticloggable {
	private final Fluid fluid;

	public PolyethylyneBlock(Fluid fluid, Settings settings) {
		super(settings);
		this.fluid = fluid;
	}

	@Override
	protected BlockRenderType getRenderType(BlockState state) {
		return BlockRenderType.INVISIBLE;
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return fluid.getDefaultState();
	}

	@Override
	protected boolean isSideInvisible(BlockState state, BlockState stateFrom, Direction direction) {
		return stateFrom.getFluidState().getFluid().matchesType(this.fluid);
	}

	@Override
	protected List<ItemStack> getDroppedStacks(BlockState state, LootContextParameterSet.Builder builder) {
		return Collections.emptyList();
	}

	@Override
	protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		return VoxelShapes.empty();
	}

    @Override
    protected void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        if (!oldState.isOf(state.getBlock())) {
            if (extendPolyethylene(world, pos) || tryMergeLava(world, pos)) {
				world.scheduleFluidTick(pos, state.getFluidState().getFluid(), this.fluid.getTickRate(world));
			}
        }
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (extendPolyethylene(world, pos) || tryMergeLava(world, pos)) {
			world.scheduleFluidTick(pos, state.getFluidState().getFluid(), this.fluid.getTickRate(world));
		}
    }

    private static boolean extendPolyethylene(World world, BlockPos pos) {
		boolean changed = false;

        for (Direction dir : Util.DIRECTIONS) {
            BlockState sideState = world.getBlockState(pos.offset(dir));
            if (sideState.isAir() || (sideState.getBlock() instanceof Plasticloggable && !sideState.getFluidState().isOf(CeruleanFluids.POLYETHYLENE))) {
				changed |= tryFillWithPolyethylene(world, pos.offset(dir), sideState);
            }
        }

		return changed;
    }

    private static boolean tryFillWithPolyethylene(World world, BlockPos pos, BlockState state) {
        int polyethylene = 0;
        int solid = 0;
        for (Direction dir : Util.DIRECTIONS) {
            BlockPos local = pos.offset(dir);
            BlockState localState = world.getBlockState(local);
            if (localState.getFluidState().isOf(CeruleanFluids.POLYETHYLENE)) {
                polyethylene++;
            } else if (localState.isSideSolidFullSquare(world, local, dir.getOpposite())) {
                solid++;
            }
        }

        if ((polyethylene + solid) >= 5 && polyethylene > 1) {
            if (state.isAir()) {
                world.setBlockState(pos, CeruleanBlocks.POLYETHYLENE.getDefaultState());
				return true;
            } else if (state.getBlock() instanceof Plasticloggable plastic) {
                plastic.tryFillWithPlastic(world, pos, state, CeruleanFluids.POLYETHYLENE.getDefaultState());
				return true;
            }
        }

		return false;
    }

	private static boolean tryMergeLava(World world, BlockPos pos) {
		for (Direction dir : Util.DIRECTIONS) {
			BlockPos local = pos.offset(dir);
			BlockState localState = world.getBlockState(local);

			if (localState.getFluidState().isOf(Fluids.LAVA) || localState.getFluidState().isOf(Fluids.FLOWING_LAVA)) {
				world.setBlockState(pos, CeruleanBlocks.SPACEROCK.getDefaultState());
				world.syncWorldEvent(WorldEvents.LAVA_EXTINGUISHED, pos, 0);
			}
		}

		return false;
	}

    public boolean tryDrainPlastic(@Nullable PlayerEntity player, WorldAccess world, BlockPos pos, BlockState state) {
		world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL_AND_REDRAW);

		return true;
	}

	@Override
	public boolean tryFillWithPlastic(WorldAccess world, BlockPos pos, BlockState state, FluidState fluidState) {
		return false;
	}
}
