package fmt.cerulean.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalBooleanRef;
import fmt.cerulean.entity.PlasticSwimming;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.world.CeruleanDimensions;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public abstract class MixinEntityInvariant implements PlasticSwimming {
	private boolean cerulean$inPlastic = false;
	private boolean cerulean$inFakePlastic = false;

	@Shadow public abstract double getX();

	@Shadow public abstract double getZ();

	@Shadow public abstract World getWorld();

	@Inject(method = "onSwimmingStart", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/MathHelper;floor(D)I"), cancellable = true)
	public void cerulean(CallbackInfo ci) {
		if (!this.getWorld().getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES)) {
			return;
		}

		if (cerulean$inPlastic || cerulean$inFakePlastic) {
			ci.cancel();
		}
	}

	@Inject(method = "updateMovementInFluid(Lnet/minecraft/registry/tag/TagKey;D)Z", at = @At("HEAD"))
	public void cerulean$resetPlasticState(TagKey<Fluid> tag, double speed, CallbackInfoReturnable<Boolean> cir, @Share("water") LocalBooleanRef cerulean$inWater) {
		if (FluidTags.WATER.equals(tag)) {
			cerulean$inPlastic = false;
			cerulean$inFakePlastic = false;
            cerulean$inWater.set(true);
		}
	}

    @WrapOperation(method = "updateMovementInFluid(Lnet/minecraft/registry/tag/TagKey;D)Z", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(DD)D"))
    public double cerulean$plasticState(double a, double b, Operation<Double> original, @Local FluidState fluidState, @Share("water") LocalBooleanRef cerulean$water) {
        if (cerulean$water.get()) {
            Fluid fluid = fluidState.getFluid();
            if (fluid == CeruleanFluids.POLYETHYLENE) {
                cerulean$inPlastic = true;
            }

            if (fluid == CeruleanFluids.REALIZED_POLYETHYLENE || fluid == CeruleanFluids.REALIZED_POLYETHYLENE_FLOWING) {
                cerulean$inFakePlastic = true;
            }
        }

        return a;
    }

	@Inject(method = "isOnGround", at = @At("HEAD"), cancellable = true)
	public void cerulean$itemMovement(CallbackInfoReturnable<Boolean> cir) {
		if ((Object)this instanceof ItemEntity && cerulean$inPlastic) {
			cir.setReturnValue(false);
		}
	}

	@Override
	public boolean cerulean$isInPlastic() {
		return cerulean$inPlastic;
	}
}
