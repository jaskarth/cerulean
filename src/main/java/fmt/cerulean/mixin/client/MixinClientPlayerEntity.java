package fmt.cerulean.mixin.client;

import com.mojang.authlib.GameProfile;
import fmt.cerulean.block.entity.MimicBlockEntity;
import fmt.cerulean.client.render.CeruleanVfx;
import fmt.cerulean.client.sound.CeruleanSfx;
import fmt.cerulean.client.ClientState;
import fmt.cerulean.client.render.item.Holdable;
import fmt.cerulean.client.render.item.Pressable;
import fmt.cerulean.entity.PlasticSwimming;
import fmt.cerulean.item.component.PhotoComponent;
import fmt.cerulean.net.packet.CloseBehindPacket;
import fmt.cerulean.net.packet.ReturnAgainPacket;
import fmt.cerulean.net.packet.StaringPacket;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.registry.CeruleanItemComponents;
import fmt.cerulean.registry.CeruleanItems;
import fmt.cerulean.world.CeruleanDimensions;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerEntity.class)
public abstract class MixinClientPlayerEntity extends AbstractClientPlayerEntity implements Pressable, Holdable {
	@Shadow public abstract float getYaw(float tickDelta);

	@Unique
	private int cerulean$replaceTimer = 0;

	@Unique
	private int cerulean$photoUsingTicks = 0;

	@Unique
	private boolean cerulean$photoLetGo = false;

	@Unique
	private boolean cerulean$isHoldingFreshAncientPhoto = false;

	@Unique
	private int cerulean$lastSelectedSlot = -1;

	public MixinClientPlayerEntity(ClientWorld world, GameProfile profile) {
		super(world, profile);
	}

    @Inject(method = "tick", at = @At("HEAD"))
    private void cerulean$tickEarly(CallbackInfo ci) {
        boolean plastic = this.isSubmergedIn(CeruleanFluids.POLYETHYLENE_TAG);
        CeruleanVfx.updateIsInPlastic(plastic && !this.getInventory().getArmorStack(3).isOf(CeruleanItems.SWIMMING_GOGGLES));
        CeruleanSfx.updateIsInPlastic(plastic);
        CeruleanSfx.updateIsInDreamscape(this.getWorld().getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.DREAMSCAPE));

        CeruleanVfx.updateWearingAnaglyphGlasses(this.getInventory().getArmorStack(3).isOf(CeruleanItems.ANAGLYPH_GLASSES));
    }

	@Inject(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/network/AbstractClientPlayerEntity;tick()V", shift = At.Shift.AFTER))
	private void cerulean$clientPlayerTick(CallbackInfo ci) {
		if (ClientState.virtigo > 0) {
			ClientState.virtigo--;
		}

		if (this.getWorld().getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.DREAMSCAPE)) {
			if (cerulean$replaceTimer == 0) {
				BlockPos pos = this.getLandingPos();

				BlockEntity be = this.getWorld().getBlockEntity(pos);
				if (be instanceof MimicBlockEntity mbe) {
					if (mbe.alone && mbe.dist > 2) {
						Direction dir = mbe.facing;

						if (dir == this.getHorizontalFacing()) {
							cerulean$replaceTimer = 10;
							ClientPlayNetworking.send(CloseBehindPacket.INST);
						}
					}
				}
			} else {
				cerulean$replaceTimer--;
			}
		} else {
			cerulean$replaceTimer = 0;
		}

		int slot = this.getInventory().selectedSlot;
		if (slot != cerulean$lastSelectedSlot) {
			cerulean$lastSelectedSlot = slot;
			if (getMainHandStack().isOf(CeruleanItems.ANCIENT_PHOTOGRAPH)) {
				cerulean$isHoldingFreshAncientPhoto = true;
			}
		}

		if (this.getOffHandStack().isEmpty() && (getActiveItem().isOf(CeruleanItems.PHOTOGRAPH) || getActiveItem().isOf(CeruleanItems.PHOTONEGATIVE) || getActiveItem().isOf(CeruleanItems.ANCIENT_PHOTOGRAPH))) {
			if (isUsingItem()) {
				cerulean$photoUsingTicks++;
				cerulean$photoLetGo = false;
			} else {
				cerulean$photoUsingTicks = Math.clamp(cerulean$photoUsingTicks, -1, 4);

				cerulean$photoUsingTicks--;
				cerulean$photoLetGo = true;
			}
		} else {
			cerulean$photoUsingTicks = Math.clamp(cerulean$photoUsingTicks, -1, 4);

			cerulean$photoUsingTicks--;
			cerulean$photoLetGo = true;
		}

		if (Math.clamp(cerulean$photoUsingTicks, -1, 4) == 4 && (this.getWorld().getTime() & 1) == 0) {
			ItemStack stack = getActiveItem();
			PhotoComponent photo = stack.get(CeruleanItemComponents.PHOTO);

			if (photo != null && stack.isOf(CeruleanItems.PHOTOGRAPH)) {
				ClientPlayNetworking.send(new StaringPacket(photo.id(), getYaw(), getPitch()));
			}
		}

		if (cerulean$photoUsingTicks == 100 && getActiveItem().isOf(CeruleanItems.ANCIENT_PHOTOGRAPH)) {
			ClientPlayNetworking.send(ReturnAgainPacket.INST);
		}

		if (ClientState.emergencyRender > -2) {
			ClientState.emergencyRender++;

			if (ClientState.emergencyRender > 60) {
				ClientState.emergencyRender = -2;
			}
		}

        if (MinecraftClient.getInstance().crosshairTarget instanceof BlockHitResult res && this.getWorld().getBlockState(res.getBlockPos()).isOf(CeruleanBlocks.FACADE)) {
            ClientState.frontage = Math.min(ClientState.frontage + 1, 15);
            ClientState.frontaged = true;
        } else {
            ClientState.frontage = Math.max(ClientState.frontage - 1, 0);
            ClientState.frontaged = false;
        }
	}

	@Inject(method = "dropSelectedItem", at = @At("HEAD"), cancellable = true)
	private void cerulean$noDrops(boolean entireStack, CallbackInfoReturnable<Boolean> cir) {
		if (this.getWorld().getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.DREAMSCAPE)) {
			cir.setReturnValue(false);
		}
	}

	@Override
	public int cerulean$photoHeldDownTicks() {
		return Math.clamp(cerulean$photoUsingTicks, -1, 4);
	}

	@Override
	public int cerulean$photoHeldDownTicksExtra() {
		return cerulean$photoUsingTicks;
	}

	@Override
	public boolean cerulean$lettingGo() {
		return cerulean$photoLetGo;
	}

	@Override
	public void cerulean$defreshHoldingPhoto() {
		cerulean$isHoldingFreshAncientPhoto = false;
	}

	@Override
	public boolean cerulean$isHoldingNewPhotographLike() {
		return cerulean$isHoldingFreshAncientPhoto;
	}
}
