package fmt.cerulean.net.packet;

import java.util.HashMap;
import java.util.Map;

import fmt.cerulean.net.CeruleanNetworking;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record AberrantInsightPacket(int syncId, Map<Integer, ItemStack> templates) implements CustomPayload {
	public static final Id<AberrantInsightPacket> ID = new Id<>(CeruleanNetworking.ABERRANT_INSIGHT);
	public static final PacketCodec<RegistryByteBuf, AberrantInsightPacket> CODEC = PacketCodec.tuple(
			PacketCodecs.INTEGER, p -> p.syncId,
			PacketCodecs.map(HashMap::new, PacketCodecs.INTEGER, ItemStack.PACKET_CODEC), p -> p.templates,
			AberrantInsightPacket::new
	);

	@Override
	public Id<? extends CustomPayload> getId() {
		return ID;
	}
}
