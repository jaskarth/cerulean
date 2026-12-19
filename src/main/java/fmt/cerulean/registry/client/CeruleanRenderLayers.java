package fmt.cerulean.registry.client;

import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderPhase;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;

import java.util.OptionalDouble;

public class CeruleanRenderLayers {

	public static void init() {
		BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(),
				CeruleanBlocks.PIPE,
				CeruleanBlocks.EXPOSED_PIPE,
				CeruleanBlocks.WEATHERED_PIPE,
				CeruleanBlocks.OXIDIZED_PIPE,
				CeruleanBlocks.WAXED_PIPE,
				CeruleanBlocks.WAXED_EXPOSED_PIPE,
				CeruleanBlocks.WAXED_WEATHERED_PIPE,
				CeruleanBlocks.WAXED_OXIDIZED_PIPE,
				CeruleanBlocks.FUCHSIA_PIPE,
				CeruleanBlocks.LUSTROUS_PIPE,
				CeruleanBlocks.DUCTILE_PIPE,
				CeruleanBlocks.CHIMERIC_PIPE,
				CeruleanBlocks.IRON_VALVE,
				CeruleanBlocks.CHIMERIC_VALVE,
				CeruleanBlocks.CORAL,
				CeruleanBlocks.INVERT_CORAL,
				CeruleanBlocks.SKYGRASS,
				CeruleanBlocks.SPARKBLOSSOM,
				CeruleanBlocks.GLITTERING_SPARKBLOSSOM,
				CeruleanBlocks.SPARKLESSBLOSSOM,
				CeruleanBlocks.STICKBLOSSOM,
				CeruleanBlocks.GLITTERING_STICKBLOSSOM,
				CeruleanBlocks.STICKBLOSSOMLESS,
				CeruleanBlocks.LUNARIUM,
				CeruleanBlocks.REEDS,
				CeruleanBlocks.REEDS_PLANT,
				CeruleanBlocks.STRONGBOX,
				CeruleanBlocks.KALE,
				CeruleanBlocks.KALE_PLANT,
				CeruleanBlocks.OAK_GAPDOOR,
				CeruleanBlocks.FUCHSIA_GAPDOOR,
				CeruleanBlocks.HALITE_OUTCROPPING,
				CeruleanBlocks.HALITE_OUTCROPPING_LARGE,
				CeruleanBlocks.HALITE_OUTCROPPING_MEDIUM,
				CeruleanBlocks.HALITE_OUTCROPPING_SMALL,
				CeruleanBlocks.FLAG,
				CeruleanBlocks.ITEM_INDUCTOR,
				CeruleanBlocks.ITEM_EXPELLER,
				CeruleanBlocks.STARBLOOM,
				CeruleanBlocks.BLUESHADE,
				CeruleanBlocks.PLANTED_STICK,
				CeruleanBlocks.ROCK_CANDY,
				CeruleanBlocks.ROCK_CANDY_SPIRE,
				CeruleanBlocks.DUCTILE_MESH,
				CeruleanBlocks.SKYVINE,
				CeruleanBlocks.FUCHSIA_REPEATER,
				CeruleanBlocks.INVERT_GATE,
				CeruleanBlocks.REVERSE_GATE,
				CeruleanBlocks.PULSE_GATE,
				CeruleanBlocks.BOTH_GATE,
				CeruleanBlocks.EITHER_GATE,
				CeruleanBlocks.SELECTOR_GATE
		);

		BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getTranslucent(),
				CeruleanBlocks.POLYETHYLENE,
				CeruleanBlocks.REALIZED_POLYETHYLENE
		);

		BlockRenderLayerMap.INSTANCE.putFluids(RenderLayer.getTranslucent(),
				CeruleanFluids.POLYETHYLENE,
				CeruleanFluids.REALIZED_POLYETHYLENE,
				CeruleanFluids.REALIZED_POLYETHYLENE_FLOWING
		);
	}
}
