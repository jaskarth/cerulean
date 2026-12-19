package fmt.cerulean.mixin;

import fmt.cerulean.entity.CoralEnsnared;
import fmt.cerulean.entity.PlasticSwimming;
import fmt.cerulean.world.CeruleanDimensions;
import fmt.cerulean.world.data.GlobalMailState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ItemEntity.class)
public abstract class MixinItemEntity extends Entity implements CoralEnsnared {
    @Shadow
    public abstract ItemStack getStack();

    private int cerulean$coralEnsnared = 0;

	public MixinItemEntity(EntityType<?> type, World world) {
		super(type, world);
	}

	@Inject(method = "applyWaterBuoyancy", at = @At("HEAD"), cancellable = true)
	public void cerulean$plasticBuoyancy(CallbackInfo ci) {
		if (((PlasticSwimming)this).cerulean$isInPlastic()) {
			Vec3d vec3d = this.getVelocity();
			this.setVelocity(vec3d.x * 0.999F, vec3d.y * 0.999F, vec3d.z * 0.999F);
			ci.cancel();
		}
	}

    @Inject(method = "getGravity", at = @At("HEAD"), cancellable = true)
    public void cerulean$plasticGravity(CallbackInfoReturnable<Double> cir) {
        if (((PlasticSwimming)this).cerulean$isInPlastic()) {
            cir.setReturnValue(0.0);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    public void cerulean$tick(CallbackInfo ci) {
        if (cerulean$coralEnsnared > 0) {
            cerulean$coralEnsnared--;
        }
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    public void cerulean$writeNbt(NbtCompound nbt, CallbackInfo ci) {
        if (cerulean$coralEnsnared > 0) {
            nbt.putInt("CeruleanCoralDelay", cerulean$coralEnsnared);
        }
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    public void cerulean$readNbt(NbtCompound nbt, CallbackInfo ci) {
        cerulean$coralEnsnared = nbt.getInt("CeruleanCoralDelay");
    }

    @Override
    public void cerulean$setCoralDelay(int delay) {
        cerulean$coralEnsnared = delay;
    }

    @Override
    public int cerulean$coralDelay() {
        return cerulean$coralEnsnared;
    }

    @Override
    protected void tickInVoid() {
        World world = this.getWorld();
        if (world instanceof ServerWorld serverWorld && world.getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES)) {
            GlobalMailState.get(serverWorld).addToLostAndFound(this.getStack());
        }

        super.tickInVoid();
    }
}
