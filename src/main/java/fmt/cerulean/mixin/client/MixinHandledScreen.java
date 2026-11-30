package fmt.cerulean.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import fmt.cerulean.util.SlotDuck;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;

@Mixin(HandledScreen.class)
public class MixinHandledScreen {
	
	@Inject(method = "drawSlot", at = @At(value = "INVOKE",
		target = "net/minecraft/client/gui/DrawContext.drawItemInSlot(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V"))
	public void cerulean$drawSlot(DrawContext context, Slot slot, CallbackInfo info) {
		if (slot.getStack().isEmpty() && slot instanceof SlotDuck duck) {
			ItemStack template = duck.cerulean$getTemplate();
			if (template != null) {
				context.drawItemWithoutEntity(template, slot.x, slot.y);
				int color = 0x998b8b8b;
				context.fillGradient(RenderLayer.getGuiOverlay(), slot.x, slot.y, slot.x + 16, slot.y + 16, color, color, 0);
			}
		}
	}
}
