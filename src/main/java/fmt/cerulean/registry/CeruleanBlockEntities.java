package fmt.cerulean.registry;

import fmt.cerulean.Cerulean;
import fmt.cerulean.block.entity.*;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class CeruleanBlockEntities {
	public static final BlockEntityType<WellBlockEntity> WELL = register("well", WellBlockEntity::new, CeruleanBlocks.STAR_WELL);
	public static final BlockEntityType<PipeBlockEntity> PIPE = register("pipe", PipeBlockEntity::new,
			CeruleanBlocks.PIPE, CeruleanBlocks.EXPOSED_PIPE, CeruleanBlocks.WEATHERED_PIPE, CeruleanBlocks.OXIDIZED_PIPE,
			CeruleanBlocks.WAXED_PIPE, CeruleanBlocks.WAXED_EXPOSED_PIPE, CeruleanBlocks.WAXED_WEATHERED_PIPE, CeruleanBlocks.WAXED_OXIDIZED_PIPE,
			CeruleanBlocks.FUCHSIA_PIPE, CeruleanBlocks.LUSTROUS_PIPE, CeruleanBlocks.DUCTILE_PIPE, CeruleanBlocks.CHIMERIC_PIPE,
			CeruleanBlocks.IRON_VALVE, CeruleanBlocks.CHIMERIC_VALVE);
	public static final BlockEntityType<MimicBlockEntity> MIMIC = register("mimic", MimicBlockEntity::new, CeruleanBlocks.MIMIC);
	public static final BlockEntityType<FauxBlockEntity> FAUX = register("faux", FauxBlockEntity::new, CeruleanBlocks.FAUX);
	public static final BlockEntityType<StrongboxBlockEntity> STRONGBOX = register("strongbox", StrongboxBlockEntity::new, CeruleanBlocks.STRONGBOX);
	public static final BlockEntityType<SelfCollapsingCubeEntity> SELF_COLLAPSING_CUBE = register("self_collapsing_cube", SelfCollapsingCubeEntity::new, CeruleanBlocks.SELF_COLLAPSING_CUBE);
	public static final BlockEntityType<AddressPlaqueBlockEntity> ADDRESS_PLAQUE = register("address_plaque", AddressPlaqueBlockEntity::new, CeruleanBlocks.ADDRESS_PLAQUE);
	public static final BlockEntityType<DecorativePlaqueBlockEntity> DECORATIVE_PLAQUE = register("decorative_plaque", DecorativePlaqueBlockEntity::new, CeruleanBlocks.DECORATIVE_PLAQUE);
	public static final BlockEntityType<LostAndFoundPlaqueBlockEntity> LOST_AND_FOUND_PLAQUE = register("lost_and_found_plaque", LostAndFoundPlaqueBlockEntity::new, CeruleanBlocks.LOST_AND_FOUND_PLAQUE);
	public static final BlockEntityType<FlagBlockEntity> FLAG = register("flag", FlagBlockEntity::new, CeruleanBlocks.FLAG);
	public static final BlockEntityType<ItemDetectorBlockEntity> ITEM_DETECTOR = register("item_detector", ItemDetectorBlockEntity::new, CeruleanBlocks.ITEM_DETECTOR);
	public static final BlockEntityType<PipeDetectorBlockEntity> PIPE_DETECTOR = register("pipe_detector", PipeDetectorBlockEntity::new, CeruleanBlocks.PIPE_DETECTOR);
	public static final BlockEntityType<MirageBlockEntity> MIRAGE = register("mirage", MirageBlockEntity::new, CeruleanBlocks.MIRAGE);
	public static final BlockEntityType<ProjectorBlockEntity> PROJECTOR = register("projector", ProjectorBlockEntity::new, CeruleanBlocks.PROJECTOR);
	public static final BlockEntityType<RealityAnchorBlockEntity> REALITY_ANCHOR = register("reality_anchor", RealityAnchorBlockEntity::new, CeruleanBlocks.REALITY_ANCHOR);
	public static final BlockEntityType<ItemInductorBlockEntity> ITEM_INDUCTOR = register("item_inductor", ItemInductorBlockEntity::new, CeruleanBlocks.ITEM_INDUCTOR);
	public static final BlockEntityType<ItemExpellerBlockEntity> ITEM_EXPELLER = register("item_expeller", ItemExpellerBlockEntity::new, CeruleanBlocks.ITEM_EXPELLER);
	public static final BlockEntityType<RedstoneParallaxBlockEntity> REDSTONE_PARALLAX = register("redstone_parallax", RedstoneParallaxBlockEntity::new, CeruleanBlocks.REDSTONE_PARALLAX);
	public static final BlockEntityType<IslandSeedBlockEntity> ISLAND_SEED = register("island_seed", IslandSeedBlockEntity::new, CeruleanBlocks.ISLAND_SEED);
	public static final BlockEntityType<FacadeBlockEntity> FACADE = register("facade", FacadeBlockEntity::new, CeruleanBlocks.FACADE);
	public static final BlockEntityType<CoralBlockEntity> CORAL = register("coral", CoralBlockEntity::new, CeruleanBlocks.CORAL);
	public static final BlockEntityType<OneshelfBlockEntity> ONESHELF = register("oneshelf", OneshelfBlockEntity::new, CeruleanBlocks.ONESHELF);

	public static void init() {
	}

	private static <T extends BlockEntity> BlockEntityType<T> register(String path, FabricBlockEntityTypeBuilder.Factory<T> function, Block... blocks) {
		return Registry.register(Registries.BLOCK_ENTITY_TYPE, Cerulean.id(path), FabricBlockEntityTypeBuilder.create(function, blocks).build());
	}
}
