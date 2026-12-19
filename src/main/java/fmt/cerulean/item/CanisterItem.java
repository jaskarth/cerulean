package fmt.cerulean.item;

import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.fluid.CanisterFluidType;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.registry.CeruleanItemComponents;
import fmt.cerulean.world.CeruleanDimensions;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.block.*;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.Util;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;

import java.util.List;

public class CanisterItem extends Item {
    public static final int FLUID_MAX = 8_000;

    public CanisterItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {
        return stack.getOrDefault(CeruleanItemComponents.FLUID_TYPE, CanisterFluidType.EMPTY) != CanisterFluidType.EMPTY;
    }

    public int getAmount(ItemStack stack) {
        return MathHelper.clamp(stack.getOrDefault(CeruleanItemComponents.FLUID_AMOUNT, 0), 0, 10_000);
    }

    @Override
    public int getItemBarStep(ItemStack stack) {
        return MathHelper.clamp(Math.round((((float) getAmount(stack) * 13.0F) / FLUID_MAX)), 0, 13);
    }

    @Override
    public int getItemBarColor(ItemStack stack) {
        return MathHelper.packRgb(0.9F, 0.9F, 0.9F);
    }

    @Override
    public Text getName(ItemStack stack) {
        if (stack.getOrDefault(CeruleanItemComponents.FLUID_TYPE, null) != null) {
            CanisterFluidType fluidType = stack.get(CeruleanItemComponents.FLUID_TYPE);
            if (fluidType.placementFluidType() != null) {
                String key = Util.createTranslationKey("block", Registries.FLUID.getId(fluidType.placementFluidType().getFluid()));

                return Text.translatable(key).append(Text.literal(" ")).append(super.getName(stack));

            }
        }
        return Text.literal("Empty ").append(super.getName(stack));
    }

    @Override
    public void appendTooltip(ItemStack stack, Item.TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (stack.getOrDefault(CeruleanItemComponents.FLUID_TYPE, null) != null) {

            int val = stack.getOrDefault(CeruleanItemComponents.FLUID_AMOUNT, 0);
            tooltip.add(Text.literal(val + " / " + FLUID_MAX).formatted(Formatting.GRAY));
        }
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        CanisterFluidType type = stack.get(CeruleanItemComponents.FLUID_TYPE);
        int fluidAmt = stack.getOrDefault(CeruleanItemComponents.FLUID_AMOUNT, 0);

        if (type == null) {
            type = CanisterFluidType.EMPTY;
            stack.set(CeruleanItemComponents.FLUID_TYPE, type);
        }

        boolean placing = user.isSneaking();

        if (placing) {
            if (type == CanisterFluidType.EMPTY) {
                return TypedActionResult.pass(stack);
            }

            BlockHitResult res = raycastPlacement(world, user, RaycastContext.FluidHandling.NONE);
            if (res.getType() == HitResult.Type.MISS) {
                return TypedActionResult.pass(stack);
            } else if (res.getType() != HitResult.Type.BLOCK) {
                return TypedActionResult.pass(stack);
            }

            BlockPos targetPos = res.getBlockPos();
            Direction dir = res.getSide();
            BlockPos offsetPos = targetPos.offset(dir);
            if (!world.canPlayerModifyAt(user, targetPos) || !user.canPlaceOn(offsetPos, dir, stack)) {
                return TypedActionResult.fail(stack);
            }

            BlockState targetState = world.getBlockState(targetPos);
            if (type == CanisterFluidType.POLYETHYLENE) {
                if (world.getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES) && fluidAmt >= 250) {
                    return placeDreamPolyethylene(world, targetState, targetPos, fluidAmt, stack, offsetPos);
                }
            }

            if (fluidAmt >= 1000) {
                return placeFluid(user, world, targetState, targetPos, fluidAmt, stack, offsetPos, type.placementFluidType());
            }

            return TypedActionResult.pass(stack);
        } else {
            BlockHitResult blockHitResult = raycast(world, user, RaycastContext.FluidHandling.SOURCE_ONLY);
            if (blockHitResult.getType() == HitResult.Type.MISS) {
                return TypedActionResult.pass(stack);
            } else if (blockHitResult.getType() != HitResult.Type.BLOCK) {
                return TypedActionResult.pass(stack);
            }

            BlockPos blockPos = blockHitResult.getBlockPos();
            Direction direction = blockHitResult.getSide();
            BlockPos blockPos2 = blockPos.offset(direction);
            if (!world.canPlayerModifyAt(user, blockPos) || !user.canPlaceOn(blockPos2, direction, stack)) {
                return TypedActionResult.fail(stack);
            }

            BlockState state = world.getBlockState(blockPos);
            FluidState fluid = state.getFluidState();
            if (!type.isCompatible(fluid.getFluid())) {
                return TypedActionResult.pass(stack);
            }
            type = CanisterFluidType.getFluidType(fluid.getFluid());
            if (type == null) {
                return TypedActionResult.pass(stack);
            }

            // Special handling for waterloggable-likes
            if (type == CanisterFluidType.POLYETHYLENE) {
                if (state.getBlock() instanceof Plasticloggable plastic && fluidAmt <= (FLUID_MAX - 250)) {
                    if (plastic.tryDrainPlastic(user, world, blockPos, state)) {
                        stack.set(CeruleanItemComponents.FLUID_TYPE, CanisterFluidType.POLYETHYLENE);
                        stack.set(CeruleanItemComponents.FLUID_AMOUNT, fluidAmt + 250);
                        return TypedActionResult.success(stack);
                    }
                }
            } else if (type == CanisterFluidType.WATER) {
                if (state.getBlock() instanceof Waterloggable water && fluidAmt <= (FLUID_MAX - 1_000)) {
                    if (!water.tryDrainFluid(user, world, blockPos, state).isEmpty()) {
                        stack.set(CeruleanItemComponents.FLUID_TYPE, CanisterFluidType.WATER);
                        stack.set(CeruleanItemComponents.FLUID_AMOUNT, fluidAmt + 1_000);
                        return TypedActionResult.success(stack);
                    }
                }
            }

            if (state.isOf(fluid.getBlockState().getBlock()) && fluid.isStill() && fluidAmt <= (FLUID_MAX - 1_000)) {
                if (state.getBlock() instanceof FluidDrainable drainable) {
                    drainable.getBucketFillSound().ifPresent(sound -> user.playSound(sound, 1.0F, 1.0F));
                }
                world.setBlockState(blockPos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL_AND_REDRAW);

                stack.set(CeruleanItemComponents.FLUID_TYPE, type);
                stack.set(CeruleanItemComponents.FLUID_AMOUNT, fluidAmt + 1_000);
                return TypedActionResult.success(stack);
            }

            return TypedActionResult.pass(stack);
        }
    }

    private static TypedActionResult<ItemStack> placeDreamPolyethylene(World world, BlockState targetState, BlockPos targetPos, int fluidAmt, ItemStack itemStack, BlockPos offsetPos) {
        if (targetState.getBlock() instanceof Plasticloggable plastic) {
            if (plastic.tryFillWithPlastic(world, targetPos, targetState, CeruleanFluids.POLYETHYLENE.getDefaultState())) {
                decrementAmount(fluidAmt, itemStack, 250);
                return TypedActionResult.success(itemStack);
            }
        }

        BlockState offsetState = world.getBlockState(offsetPos);

        if (!offsetState.isAir() && offsetState.getBlock() instanceof Plasticloggable plastic) {
            if (plastic.tryFillWithPlastic(world, offsetPos, offsetState, CeruleanFluids.POLYETHYLENE.getDefaultState())) {
                decrementAmount(fluidAmt, itemStack, 250);
                return TypedActionResult.success(itemStack);
            }
        }

        if (offsetState.isAir() || (offsetState.isReplaceable() && !offsetState.isOf(CeruleanBlocks.POLYETHYLENE))) {
            boolean canBucketPlace = targetState.canBucketPlace(CeruleanFluids.POLYETHYLENE);

            if (offsetState.getBlock() instanceof Plasticloggable plastic) {
                if (plastic.tryFillWithPlastic(world, offsetPos, offsetState, CeruleanFluids.POLYETHYLENE.getDefaultState())) {
                    decrementAmount(fluidAmt, itemStack, 250);
                    return TypedActionResult.success(itemStack);
                }
            } else {
                if (!world.isClient && canBucketPlace && !targetState.isLiquid()) {
                    world.breakBlock(offsetPos, true);
                }

                world.setBlockState(offsetPos, CeruleanFluids.POLYETHYLENE.getDefaultState().getBlockState(), Block.NOTIFY_ALL_AND_REDRAW);

                decrementAmount(fluidAmt, itemStack, 250);
                return TypedActionResult.success(itemStack);
            }
        }

        return TypedActionResult.pass(itemStack);
    }

    private static TypedActionResult<ItemStack> placeFluid(PlayerEntity user, World world, BlockState targetState, BlockPos targetPos, int fluidAmt, ItemStack itemStack, BlockPos offsetPos, FluidState fluid) {
        BlockState offsetState = world.getBlockState(offsetPos);

        if (offsetState.isAir() || (offsetState.isReplaceable() && offsetState.getFluidState().getFluid() != fluid.getFluid())) {
            boolean canBucketPlace = targetState.canBucketPlace(fluid.getFluid());
            if (!world.isClient && canBucketPlace && !targetState.isLiquid()) {
                world.breakBlock(offsetPos, true);
            }

            // the nether
            if (world.getDimension().ultrawarm() && fluid.isIn(FluidTags.WATER) && !fluid.isOf(CeruleanFluids.REALIZED_POLYETHYLENE)) {
                int i = offsetPos.getX();
                int j = offsetPos.getY();
                int k = offsetPos.getZ();
                world.playSound(
                        user, offsetPos, SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 0.5F, 2.6F + (world.random.nextFloat() - world.random.nextFloat()) * 0.8F
                );

                for (int l = 0; l < 8; l++) {
                    world.addParticle(ParticleTypes.LARGE_SMOKE, i + Math.random(), j + Math.random(), k + Math.random(), 0.0, 0.0, 0.0);
                }
            } else {
                if (user instanceof ServerPlayerEntity spe) {
                    Criteria.PLACED_BLOCK.trigger(spe, offsetPos, itemStack);
                }

                // sound
                SoundEvent soundEvent = fluid.isIn(FluidTags.LAVA) ? SoundEvents.ITEM_BUCKET_EMPTY_LAVA : SoundEvents.ITEM_BUCKET_EMPTY;
                world.playSound(user, offsetPos, soundEvent, SoundCategory.BLOCKS, 1.0F, 1.0F);
                world.emitGameEvent(user, GameEvent.FLUID_PLACE, offsetPos);

                world.setBlockState(offsetPos, fluid.getBlockState(), Block.NOTIFY_ALL_AND_REDRAW);
            }

            decrementAmount(fluidAmt, itemStack, 1000);
            return TypedActionResult.success(itemStack);
        }

        return TypedActionResult.pass(itemStack);
    }

    private static void decrementAmount(int fluidAmt, ItemStack itemStack, int amt) {
        int newAmt = fluidAmt - amt;
        itemStack.set(CeruleanItemComponents.FLUID_AMOUNT, newAmt);
        if (newAmt <= 0) {
            itemStack.set(CeruleanItemComponents.FLUID_TYPE, CanisterFluidType.EMPTY);
        }
    }

    protected static BlockHitResult raycastPlacement(World world, PlayerEntity player, RaycastContext.FluidHandling fluidHandling) {
        Vec3d vec3d = player.getEyePos();
        Vec3d vec3d2 = vec3d.add(player.getRotationVector(player.getPitch(), player.getYaw()).multiply(player.getBlockInteractionRange()));

        ShapeContext ctx = ShapeContext.of(player);

        return world.raycast(new RaycastContext(vec3d, vec3d2, RaycastContext.ShapeType.OUTLINE, fluidHandling, ctx) {
            @Override
            public VoxelShape getBlockShape(BlockState state, BlockView world, BlockPos pos) {
                if (state.isOf(CeruleanBlocks.POLYETHYLENE)) {
                    return VoxelShapes.fullCube();
                }
                return RaycastContext.ShapeType.OUTLINE.get(state, world, pos, ctx);
            }
        });
    }
}
