package fmt.cerulean.mixin;

import org.spongepowered.asm.mixin.Intrinsic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fmt.cerulean.util.Aberrant;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.block.entity.LockableContainerBlockEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.RegistryWrapper;

@Mixin(LockableContainerBlockEntity.class)
public abstract class MixinLockableContainerBlockEntity implements Aberrant, Inventory {
	private Int2ObjectMap<ItemStack> locks = null;

	@Override
	public boolean cerulean$isWaxed() {
		return locks != null;
	}

	@Override
	public void cerulean$setWaxed(boolean waxed) {
		if (waxed) {
			if (locks == null) {
				locks = new Int2ObjectOpenHashMap<>();
			}
			for (int i = 0; i < size(); i++) {
				ItemStack stack = getStack(i);
				if (!stack.isEmpty()) {
					locks.put(i, stack.copyWithCount(1));
				}
			}
		} else {
			locks = null;
		}
	}

	@Override
	public ItemStack cerulean$getTemplate(int slot) {
		if (locks != null) {
			return locks.getOrDefault(slot, null);
		}
		return null;
	}
	
	@Intrinsic @Override
	public boolean isValid(int slot, ItemStack stack) {
		return Inventory.super.isValid(slot, stack);
	}

	@Inject(at = @At("HEAD"), method = "isValid", cancellable = true)
	public void cerulean$isValid(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> info) {
		if (locks != null && locks.containsKey(slot) && !stack.isEmpty() && !ItemStack.areItemsAndComponentsEqual(stack, locks.get(slot))) {
			info.setReturnValue(false);
		}
	}

	@Inject(at = @At("HEAD"), method = "readNbt")
	protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup, CallbackInfo info) {
		if (nbt.contains("cerulean:templates", NbtElement.LIST_TYPE)) {
			NbtList list = nbt.getList("cerulean:templates", NbtElement.COMPOUND_TYPE);
			locks = new Int2ObjectOpenHashMap<>();
			for (NbtElement el : list) {
				if (el instanceof NbtCompound comp) {
					locks.put(comp.getInt("Slot"), ItemStack.fromNbt(registryLookup, comp.getCompound("Stack")).get());
				}
			}
		}
	}

	@Inject(at = @At("HEAD"), method = "writeNbt")
	protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup, CallbackInfo info) {
		if (locks != null) {
			NbtList list = new NbtList();
			for (Int2ObjectMap.Entry<ItemStack> entry : locks.int2ObjectEntrySet()) {
				NbtCompound comp = new NbtCompound();
				comp.putInt("Slot", entry.getIntKey());
				comp.put("Stack", entry.getValue().encode(registryLookup));
				list.add(comp);
			}
			nbt.put("cerulean:templates", list);
		}
	}
}
