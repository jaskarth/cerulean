package fmt.cerulean.net;

import java.util.Map;

import fmt.cerulean.client.ClientState;
import fmt.cerulean.net.packet.AberrantInsightPacket;
import fmt.cerulean.net.packet.CeruleanStateSyncPacket;
import fmt.cerulean.net.packet.SupplyMemoryPacket;
import fmt.cerulean.net.packet.WinsPacket;
import fmt.cerulean.util.Counterful;
import fmt.cerulean.util.SlotDuck;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class CeruleanClientNetworking {
	public static void init() {
		ClientPlayNetworking.registerGlobalReceiver(CeruleanStateSyncPacket.ID, (payload, ctx) -> {
			MinecraftClient client = ctx.client();
			if (client.player != null) {
				Counterful.get(client.player).read(payload.nbt());
			}
		});

		ClientPlayNetworking.registerGlobalReceiver(SupplyMemoryPacket.ID, (payload, ctx) -> {
			int id = payload.id();
			int meta = payload.meta();
			byte[] data = payload.data();

			ctx.client().execute(() -> {
				if (meta == 0) {
					ClientState.PHOTOS.add(id, data);
				} else {
					ClientState.PHOTOS.addMeta(id, meta, data);
				}
			});
		});

		ClientPlayNetworking.registerGlobalReceiver(WinsPacket.ID, (payload, ctx) -> {
			MinecraftClient client = ctx.client();
			if (client.player != null) {
				ClientState.wins = payload.wins();
				ClientState.seed = payload.seed();
			}
		});

		ClientPlayNetworking.registerGlobalReceiver(AberrantInsightPacket.ID, (payload, ctx) -> {
			MinecraftClient client = ctx.client();
			PlayerEntity player = client.player;
			if (player != null) {
				client.execute(() -> {
					if (player.currentScreenHandler != null && player.currentScreenHandler.syncId == payload.syncId()) {
						for (Map.Entry<Integer, ItemStack> entry : payload.templates().entrySet()) {
							if (player.currentScreenHandler.getSlot(entry.getKey()) instanceof SlotDuck duck) {
								duck.cerulean$setTemplate(entry.getValue());
							}
						}
					}
				});
			}
		});
	}
}
