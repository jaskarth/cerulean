package fmt.cerulean.block;

import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.registry.CeruleanItems;
import it.unimi.dsi.fastutil.HashCommon;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.VineBlock;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

public class SkyvineBlock extends VineBlock implements Plasticloggable {
    public static final BooleanProperty FRUIT = BooleanProperty.of("fruit");

    public SkyvineBlock(Settings settings) {
        super(settings);

        this.setDefaultState(this.getDefaultState().with(FRUIT, false).with(PLASTICLOGGED, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        super.appendProperties(builder);

        builder.add(FRUIT);
        builder.add(PLASTICLOGGED);
    }

    @Override
    protected void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        super.randomTick(state, world, pos, random);

        long l = HashCommon.mix(MathHelper.hashCode(pos.getX(), pos.getY(), pos.getZ()));
        if ((l & 3) != 0) {
            return;
        }

        if (random.nextInt(5) == 0) {
            world.setBlockState(pos, state.with(FRUIT, true), Block.NOTIFY_LISTENERS);
        }
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        if (state.get(FRUIT)) {
            Block.dropStack(world, pos, new ItemStack(CeruleanItems.CITRON, 1));
            float f = MathHelper.nextBetween(world.random, 0.8F, 1.2F);
            world.playSound(null, pos, SoundEvents.BLOCK_CAVE_VINES_PICK_BERRIES, SoundCategory.BLOCKS, 1.0F, f);
            BlockState blockState = state.with(FRUIT, false);
            world.setBlockState(pos, blockState, Block.NOTIFY_LISTENERS);
            world.emitGameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Emitter.of(player, blockState));
            return ActionResult.success(world.isClient);
        } else {
            return ActionResult.PASS;
        }
    }

    @Override
    public @Nullable BlockState getPlacementState(ItemPlacementContext ctx) {
        FluidState fluid = ctx.getWorld().getFluidState(ctx.getBlockPos());
        BlockState state = super.getPlacementState(ctx);
        if (state == null) {
            return null;
        }

        return state.with(PLASTICLOGGED, fluid.isOf(CeruleanFluids.POLYETHYLENE));
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.get(PLASTICLOGGED) ? CeruleanFluids.POLYETHYLENE.getDefaultState() :
                super.getFluidState(state);
    }
}
