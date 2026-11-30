package fmt.cerulean.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fmt.cerulean.util.Aberrant;
import fmt.cerulean.util.SlotDuck;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

@Mixin(Slot.class)
public class MixinSlot implements SlotDuck {
	@Shadow
	private Inventory inventory;
	@Shadow
	private int index;

	@Unique
	private ItemStack template;

	@Override
	public ItemStack cerulean$getTemplate() {
		if (template != null) {
			return template;
		}
		if (inventory instanceof Aberrant aberrant) {
			return aberrant.cerulean$getTemplate(index);
		}
		return null;
	}

	@Override
	public void cerulean$setTemplate(ItemStack stack) {
		template = stack;
	}

	@Inject(at = @At("HEAD"), method = "canInsert", cancellable = true)
	public void canInsert(ItemStack stack, CallbackInfoReturnable<Boolean> info) {
		ItemStack template = cerulean$getTemplate();
		if (template != null) {
			if (!stack.isEmpty() && !ItemStack.areItemsAndComponentsEqual(stack, template)) {
				info.setReturnValue(false);
			}
		}
	}
}
