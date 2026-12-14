package fmt.cerulean.block;

import fmt.cerulean.block.base.Addressable;
import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.registry.CeruleanFluids;
import net.minecraft.block.*;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.text.Text;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.ItemActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

import java.util.List;

public abstract class PlaqueBlock extends BlockWithEntity implements Plasticloggable {
    protected static final List<VoxelShape> SHAPES = List.of(
            Block.createCuboidShape(0.0, 5.0, 0.0, 16.0, 11.0, 1.0),
            Block.createCuboidShape(15.0, 5.0, 0.0, 16.0, 11.0, 16.0),
            Block.createCuboidShape(0.0, 5.0, 15.0, 16.0, 11.0, 16.0),
            Block.createCuboidShape(0.0, 5.0, 0.0, 1.0, 11.0, 16.0),
            Block.createCuboidShape(0.0, 0.0, 5.0, 16.0, 1.0, 11.0),
            Block.createCuboidShape(0.0, 15.0, 5.0, 16.0, 16.0, 11.0)
    );

    public static final DirectionProperty FACING = Properties.FACING;

    protected PlaqueBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.stateManager.getDefaultState()
                .with(FACING, Direction.NORTH)
                .with(PLASTICLOGGED, false));
    }

    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return this.getDefaultState()
                .with(FACING, ctx.getSide().getOpposite())
                .with(PLASTICLOGGED, ctx.getWorld().getFluidState(ctx.getBlockPos()).isOf(CeruleanFluids.POLYETHYLENE));
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return switch(state.get(FACING)) {
            case NORTH -> SHAPES.get(0);
            case EAST -> SHAPES.get(1);
            case SOUTH -> SHAPES.get(2);
            case WEST -> SHAPES.get(3);
            case DOWN -> SHAPES.get(4);
            case UP -> SHAPES.get(5);
        };
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.get(PLASTICLOGGED) ? CeruleanFluids.POLYETHYLENE.getDefaultState() : super.getFluidState(state);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING, PLASTICLOGGED);
    }

    public static abstract class Mundane extends PlaqueBlock {
        protected Mundane(Settings settings) {
            super(settings);
        }

        @Override
        protected ItemActionResult onUseWithItem(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
            ItemActionResult res = address(stack, state, world, pos, player, hand, hit);
            if (res != null) {
                return res;
            }
            return super.onUseWithItem(stack, state, world, pos, player, hand, hit);
        }

        private static ItemActionResult address(ItemStack stack, BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hit) {
            if (stack.getItem() == Items.NAME_TAG) {
                Text t = stack.get(DataComponentTypes.CUSTOM_NAME);
                if (t != null && world.getBlockEntity(pos) instanceof Addressable addr) {
                    String address = t.getString();
                    if (address != null && !address.equals("null") && !address.isEmpty()) {
                        addr.setAddress(address);
                        return ItemActionResult.SUCCESS;
                    }
                }
            }
            return null;
        }
    }
}
