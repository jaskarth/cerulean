package fmt.cerulean.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.google.common.collect.Maps;

import fmt.cerulean.net.packet.AberrantInsightPacket;
import fmt.cerulean.util.Aberrant;
import fmt.cerulean.util.SyncHandlerDuck;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.ScreenHandlerSyncHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.util.collection.DefaultedList;

@Mixin(ScreenHandler.class)
public class MixinScreenHandler {
	@Shadow @Final
	private DefaultedList<Slot> slots;
	@Shadow
	private int syncId;
	@Shadow
	private ScreenHandlerSyncHandler syncHandler;

	@Unique
	private boolean sentTemplates = false;

	@Inject(at = @At("HEAD"), method = "syncState")
	public void cerulean$syncState(CallbackInfo info) {
		sendTemplates();
	}

	@Inject(at = @At("HEAD"), method = "sendContentUpdates")	
	public void cerulean$sendContentUpdates(CallbackInfo info) {
		if (!sentTemplates) {
			sendTemplates();
		}
	}

	@Unique
	private void sendTemplates() {
		if (syncHandler instanceof SyncHandlerDuck syncDuck) {
			sentTemplates = true;
			Map<Integer, ItemStack> templates = Maps.newHashMap();
			for (int i = 0; i < slots.size(); i++) {
				Slot slot = slots.get(i);
				if (slot.inventory instanceof Aberrant aberrant) {
					ItemStack template = aberrant.cerulean$getTemplate(slot.getIndex());
					if (template != null) {
						templates.put(i, template);
					}
				}
			}
			if (!templates.isEmpty()) {
				ServerPlayNetworking.send(syncDuck.cerulean$getPlayer(), new AberrantInsightPacket(syncId, templates));
			}
		}
	}
}
