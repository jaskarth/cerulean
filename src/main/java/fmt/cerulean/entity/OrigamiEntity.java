package fmt.cerulean.entity;

import fmt.cerulean.block.base.Plasticloggable;
import fmt.cerulean.block.entity.CoralBlockEntity;
import fmt.cerulean.registry.CeruleanBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ai.FuzzyPositions;
import net.minecraft.entity.ai.goal.EscapeDangerGoal;
import net.minecraft.entity.ai.goal.FleeEntityGoal;
import net.minecraft.entity.ai.goal.FollowGroupLeaderGoal;
import net.minecraft.entity.ai.goal.SwimAroundGoal;
import net.minecraft.entity.ai.pathing.NavigationType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.entity.passive.SchoolingFishEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.predicate.entity.EntityPredicates;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraft.world.WorldView;
import org.jetbrains.annotations.Nullable;

import java.util.function.Supplier;
import java.util.function.ToDoubleFunction;

public class OrigamiEntity extends SchoolingFishEntity {

    public OrigamiEntity(EntityType<? extends SchoolingFishEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new EscapeDangerGoal(this, 1.25));
        this.goalSelector.add(2, new FleeEntityGoal<>(this, PlayerEntity.class, 8.0F, 1.6, 1.4, EntityPredicates.EXCEPT_SPECTATOR::test));
        this.goalSelector.add(4, new SwimToRandomPlaceGoal(this));
        this.goalSelector.add(5, new FollowGroupLeaderGoal(this));
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
    }

    public static DefaultAttributeContainer.Builder createOrigamiAttributes() {
        return MobEntity.createMobAttributes().add(EntityAttributes.GENERIC_MAX_HEALTH, 3.0);
    }

    @Override
    public float getPathfindingFavor(BlockPos pos, WorldView world) {
        if (world.getBlockEntity(pos) instanceof CoralBlockEntity cbe && cbe.stack.isEmpty()) {
            return 10.0F;
        }
        if (world.getBlockState(pos).isOf(CeruleanBlocks.KALE_PLANT)) {
            return 1.f;
        }

        return 0.F;
    }

    @Override
    public int getMaxGroupSize() {
        return 5;
    }

    @Override
    public ItemStack getBucketItem() {
        return new ItemStack(Items.SALMON_BUCKET);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.ENTITY_SALMON_AMBIENT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENTITY_SALMON_DEATH;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.ENTITY_SALMON_HURT;
    }

    @Override
    protected SoundEvent getFlopSound() {
        return SoundEvents.ENTITY_SALMON_FLOP;
    }


    // TODO: split coral behavior into move to target goal
    private static class SwimToRandomPlaceGoal extends SwimAroundGoal {
        private final OrigamiEntity fish;
        private int delay = 0;

        private SwimToRandomPlaceGoal(OrigamiEntity fish) {
            super(fish, 1.0, 40);
            this.fish = fish;
        }

        @Override
        public boolean canStart() {
            if (delay > 0) {
                delay--;
                return false;
            }

            return this.fish.hasSelfControl()
                    && super.canStart();
        }

        @Override
        public void stop() {
            super.stop();

            if (this.fish.getPathfindingFavor(this.fish.getBlockPos(), this.fish.getWorld()) > 9) {
                delay = this.fish.random.nextInt(200) + 100;
            }
        }

        @Nullable
        @Override
        protected Vec3d getWanderTarget() {
            return find(this.mob, 10, 10);
        }

        private static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange) {
            Vec3d vec3d = find(entity, horizontalRange, verticalRange, entity::getPathfindingFavor);
            int i = 0;

            while (vec3d != null && !entity.getWorld().getBlockState(BlockPos.ofFloored(vec3d)).canPathfindThrough(NavigationType.WATER) && i++ < 10) {
                vec3d = find(entity, horizontalRange, verticalRange, entity::getPathfindingFavor);
            }

            return vec3d;
        }

        @Nullable
        private static Vec3d guessBest(Supplier<BlockPos> factory, ToDoubleFunction<BlockPos> scorer) {
            double d = Double.NEGATIVE_INFINITY;
            BlockPos blockPos = null;

            for (int i = 0; i < 50; i++) {
                BlockPos blockPos2 = factory.get();
                if (blockPos2 != null) {
                    double e = scorer.applyAsDouble(blockPos2);
                    if (e > d) {
                        d = e;
                        blockPos = blockPos2;
                    }
                }
            }

            return blockPos != null ? Vec3d.ofCenter(blockPos) : null;
        }

        private static Vec3d find(PathAwareEntity entity, int horizontalRange, int verticalRange, ToDoubleFunction<BlockPos> scorer) {
            return guessBest(() -> {
                BlockPos blockPos = FuzzyPositions.localFuzz(entity.getRandom(), horizontalRange, verticalRange);

                return towardTarget(entity, horizontalRange, blockPos);
            }, scorer);
        }

        private static BlockPos towardTarget(PathAwareEntity entity, int horizontalRange, BlockPos relativeInRangePos) {
            BlockPos blockPos = FuzzyPositions.towardTarget(entity, horizontalRange, entity.getRandom(), relativeInRangePos);

            BlockState state = entity.getWorld().getBlockState(blockPos);

            return state.isOf(CeruleanBlocks.POLYETHYLENE) || (state.contains(Plasticloggable.PLASTICLOGGED) && state.get(Plasticloggable.PLASTICLOGGED)) ? blockPos : null;
        }
    }
}
