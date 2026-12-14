package fmt.cerulean.block;

import fmt.cerulean.block.base.PipeConnectable;
import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.block.entity.PipeBlockEntity;
import fmt.cerulean.block.entity.WellBlockEntity;
import fmt.cerulean.client.particle.StarParticleType;
import fmt.cerulean.flow.FlowState;
import fmt.cerulean.flow.FlowUser;
import fmt.cerulean.registry.CeruleanBlockEntities;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.util.Util;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockState;
import net.minecraft.block.ConnectingBlock;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.Waterloggable;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.state.StateManager.Builder;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;

public class PipeBlock extends Block implements BlockEntityProvider, Waterloggable, Plasticloggable {
	public static final BooleanProperty UP = Properties.UP;
	public static final BooleanProperty DOWN = Properties.DOWN;
	public static final BooleanProperty NORTH = Properties.NORTH;
	public static final BooleanProperty EAST = Properties.EAST;
	public static final BooleanProperty SOUTH = Properties.SOUTH;
	public static final BooleanProperty WEST = Properties.WEST;
	public static final BooleanProperty WATERLOGGED = Properties.WATERLOGGED;
	public static final BooleanProperty ABERRANT_WAXED = BooleanProperty.of("aberrant_waxed");
	private final VoxelShape[] SHAPE_CACHE = bakeShapes();

	public PipeBlock(Settings settings) {
		super(settings);
		this.setDefaultState(stateManager.getDefaultState()
			.with(UP, false)
			.with(DOWN, false)
			.with(NORTH, false)
			.with(EAST, false)
			.with(SOUTH, false)
			.with(WEST, false)
			.with(WATERLOGGED, false)
			.with(PLASTICLOGGED, false)
			.with(ABERRANT_WAXED, false)
		);
	}



	@Override
	public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState,
			WorldAccess world, BlockPos pos, BlockPos neighborPos) {
		if (state.get(WATERLOGGED)) {
			world.scheduleFluidTick(pos, Fluids.WATER, Fluids.WATER.getTickRate(world));
		}
		if (state.get(ABERRANT_WAXED)) {
			return state;
		}
		return getState(world, pos);
	}

	@Override
	public BlockState getPlacementState(ItemPlacementContext ctx) {
		return getState(ctx.getWorld(), ctx.getBlockPos());
	}

	private BlockState getState(WorldAccess world, BlockPos pos) {
		BlockState state = getDefaultStateFromWorld(world, pos);

		Direction lastDir = null;
		int connections = 0;
		for (Direction dir : Util.DIRECTIONS) {
			if (canConnect(state, world.getBlockState(pos.offset(dir)), dir.getOpposite())) {
				connections++;
				lastDir = dir;
				state = state.with(ConnectingBlock.FACING_PROPERTIES.get(dir), true);
			}
		}
		if (connections == 1) {
			state = state.with(ConnectingBlock.FACING_PROPERTIES.get(lastDir.getOpposite()), true);
		}
		return state;
	}

	protected BlockState getDefaultStateFromWorld(WorldAccess world, BlockPos pos) {
		FluidState fluid = world.getFluidState(pos);
		return this.getDefaultState()
				.with(WATERLOGGED, fluid.isOf(Fluids.WATER))
				.with(PLASTICLOGGED, fluid.isOf(CeruleanFluids.POLYETHYLENE));
	}

	public static boolean canConnect(BlockState ownState, BlockState state, Direction dir) {
		if (ownState.getBlock() instanceof ValveBlock && ownState.get(ValveBlock.POWERED)) {
			return false;
		}

		if (state.getBlock() instanceof ValveBlock && state.get(ValveBlock.POWERED)) {
			return false;
		}

		// Always connect to that of same type
		if (ownState.isOf(state.getBlock())) {
			if (state.get(ABERRANT_WAXED) && !state.get(ConnectingBlock.FACING_PROPERTIES.get(dir))) {
				return false;
			}
			return true;
		}

		if (exclusiveType(state) && exclusiveType(ownState)) {
			return false;
		}

		return isPipe(state) || (state.getBlock() instanceof PipeConnectable pc && pc.doesPipeConnect(state, dir));
	}

	public static boolean isPipe(BlockState state) {
		return state.getBlock() instanceof PipeBlock;
	}

	public static boolean exclusiveType(BlockState state) {
		// TODO: should be blocktag

		return state.isOf(CeruleanBlocks.FUCHSIA_PIPE)
				|| state.isOf(CeruleanBlocks.LUSTROUS_PIPE)
				|| state.isOf(CeruleanBlocks.DUCTILE_PIPE);
	}

	public static boolean isEfficient(BlockState state) {
		return exclusiveType(state) || state.isOf(CeruleanBlocks.CHIMERIC_PIPE) || state.isOf(CeruleanBlocks.CHIMERIC_VALVE);
	}

	@Override
	public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
		return new PipeBlockEntity(pos, state);
	}

	@Override
	public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state, BlockEntityType<T> type) {
		if (type == CeruleanBlockEntities.PIPE) {
			if (world.isClient) {
				return (w, p, s, be) -> ((PipeBlockEntity) be).clientTick(w, p, s);
			} else {
				return (w, p, s, be) -> ((PipeBlockEntity) be).tick(w, p, s);
			}
		}
		return null;
	}

	@Override
	protected void appendProperties(Builder<Block, BlockState> builder) {
		builder.add(UP, DOWN, NORTH, EAST, SOUTH, WEST, WATERLOGGED, PLASTICLOGGED, ABERRANT_WAXED);
	}

	@Override
	@SuppressWarnings("deprecation")
	public FluidState getFluidState(BlockState state) {
		return state.get(WATERLOGGED) ? Fluids.WATER.getStill(true) :
			   state.get(PLASTICLOGGED) ? CeruleanFluids.POLYETHYLENE.getDefaultState() :
			   super.getFluidState(state);
	}
	
	@Override
	public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
		return SHAPE_CACHE[(state.get(UP) ? 1 : 0)
			| (state.get(DOWN) ? 2 : 0)
			| (state.get(NORTH) ? 4 : 0)
			| (state.get(EAST) ? 8 : 0)
			| (state.get(SOUTH) ? 16 : 0)
			| (state.get(WEST) ? 32 : 0)
		];
	}

	@Override
	public void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
		if (newState.getBlock() instanceof PipeBlock) {
			if (world.getBlockEntity(pos) instanceof PipeBlockEntity pbe) {
				pbe.updateSip(newState);
				pbe.markDirty();
			}
			return;
		}

		super.onStateReplaced(state, world, pos, newState, moved);
	}

	@Override
	public BlockState onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
		BlockHelper.emitStars(world, pos, 100);

		return super.onBreak(world, pos, state, player);
	}

	private VoxelShape[] bakeShapes() {
		VoxelShape[] shapes = new VoxelShape[64];
		float px0 = 0 / 16f;
		float px2 = 2 / 16f;
		float px4 = 4 / 16f;
		float px12 = 12 / 16f;
		float px14 = 14 / 16f;
		float px16 = 16 / 16f;
		float riml = 3 / 16f;
		float rimh = 13 / 16f;
		for (int i = 0; i < shapes.length; i++) {
			BlockState state = getDefaultState()
				.with(UP, (i & 1) != 0)
				.with(DOWN, (i & 2) != 0)
				.with(NORTH, (i & 4) != 0)
				.with(EAST, (i & 8) != 0)
				.with(SOUTH, (i & 16) != 0)
				.with(WEST, (i & 32) != 0);
			VoxelShape shape = VoxelShapes.cuboid(px4, px4, px4, px12, px12, px12);
			if (state.get(UP)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px4, px12, px4, px12, px14, px12),
					VoxelShapes.cuboid(riml, px14, riml, rimh, px16, rimh)
				);
			}
			if (state.get(DOWN)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px4, px2, px4, px12, px4, px12),
					VoxelShapes.cuboid(riml, px0, riml, rimh, px2, rimh)
				);
			}
			if (state.get(NORTH)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px4, px4, px2, px12, px12, px4),
					VoxelShapes.cuboid(riml, riml, px0, rimh, rimh, px2)
				);
			}
			if (state.get(SOUTH)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px4, px4, px12, px12, px12, px14),
					VoxelShapes.cuboid(riml, riml, px14, rimh, rimh, px16)
				);
			}
			if (state.get(WEST)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px2, px4, px4, px4, px12, px12),
					VoxelShapes.cuboid(px0, riml, riml, px2, rimh, rimh)
				);
			}
			if (state.get(EAST)) {
				shape = VoxelShapes.union(shape,
					VoxelShapes.cuboid(px12, px4, px4, px14, px12, px12),
					VoxelShapes.cuboid(px14, riml, riml, px16, rimh, rimh)
				);
			}
			shapes[i] = shape;
		}
		return shapes;
	}
}
