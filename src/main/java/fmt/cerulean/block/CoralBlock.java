package fmt.cerulean.block;

import fmt.cerulean.block.entity.CoralBlockEntity;
import fmt.cerulean.block.entity.ItemDetectorBlockEntity;
import fmt.cerulean.block.entity.ItemExpellerBlockEntity;
import fmt.cerulean.entity.CoralEnsnared;
import fmt.cerulean.util.SixSideOffsetter;
import fmt.cerulean.util.Util;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class CoralBlock extends CeruleanPlantBlock implements BlockEntityProvider {
    public static final BooleanProperty POWERED = Properties.POWERED;

    public CoralBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.getDefaultState().with(POWERED, false));
    }

    @Override
    protected BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (world.getBlockEntity(pos) instanceof CoralBlockEntity cbe && !cbe.stack.isEmpty()) {
            ItemEntity itemEntity = Util.buildDroppedStack(world, pos, cbe.stack.copy());
            if (itemEntity != null) {
                ((CoralEnsnared) itemEntity).cerulean$ejectFromOutOfCoral();
                itemEntity.setToDefaultPickupDelay();

                world.spawnEntity(itemEntity);
                cbe.stack = ItemStack.EMPTY;
                cbe.markDirty();
            }
            float f = MathHelper.nextBetween(world.random, 0.8F, 1.2F);
            world.playSound(null, pos, SoundEvents.BLOCK_CAVE_VINES_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, f);
            return ActionResult.success(world.isClient);
        } else {
            return ActionResult.PASS;
        }
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        boolean powered = world.isReceivingRedstonePower(pos);
        if (powered != state.get(POWERED)) {
            if (powered && !world.isClient() && world.getBlockEntity(pos) instanceof CoralBlockEntity cbe && !cbe.stack.isEmpty()) {
                Vec3d offset = Vec3d.ofCenter(pos);
                offset.add(SixSideOffsetter.INSTANCE.evaluate(state, world, pos));

                ItemEntity item = ItemExpellerBlockEntity.expelItem(world, cbe.stack, 0.1, state.get(CoralBlock.FACING), offset, 0.1, state.get(CoralBlock.PLASTICLOGGED));
                ((CoralEnsnared)item).cerulean$ejectFromOutOfCoral();
                world.spawnEntity(item);
                cbe.stack = ItemStack.EMPTY;
                cbe.markDirty();
            }

            world.setBlockState(pos, state.with(POWERED, powered), Block.NOTIFY_ALL);
        }
    }

    @Override
    protected void onStateReplaced(BlockState state, World world, BlockPos pos, BlockState newState, boolean moved) {
        if (state.hasBlockEntity() && !state.isOf(newState.getBlock())) {
            if (world.getBlockEntity(pos) instanceof CoralBlockEntity cbe && !cbe.stack.isEmpty()) {
                Block.dropStack(world, pos, cbe.stack.copy());
            }

            world.removeBlockEntity(pos);
        }
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new CoralBlockEntity(pos, state);
    }

    @Override
    protected void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (!world.isClient() && world.getBlockEntity(pos) instanceof CoralBlockEntity cbe && cbe.stack.isEmpty() && entity instanceof ItemEntity item && ((CoralEnsnared)item).cerulean$coralDelay() == 0) {
            ItemStack stack = item.getStack();
            cbe.stack = stack.copyWithCount(1);
            stack.decrement(1);
            cbe.markDirty();

            if (stack.getCount() > 0) {
                item.setStack(stack);
            } else {
                item.discard();
            }
        }
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);
        builder.add(POWERED);
    }

    @Override
    protected boolean hasComparatorOutput(BlockState state) {
        return true;
    }

    @Override
    protected int getComparatorOutput(BlockState state, World world, BlockPos pos) {
        if (world.getBlockEntity(pos) instanceof CoralBlockEntity cbe) {
            return cbe.stack.isEmpty() ? 0 : 15;
        }

        return 0;
    }
}
