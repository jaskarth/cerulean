package fmt.cerulean.world.gen.feature;

import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.util.IntRange;
import fmt.cerulean.world.gen.CeruleanBiomes;
import fmt.cerulean.world.gen.carver.CaveCarver;
import fmt.cerulean.world.gen.carver.SkyCarver;
import fmt.cerulean.world.gen.carver.TendrilCarver;
import fmt.cerulean.world.gen.feature.decoration.*;
import fmt.cerulean.world.gen.feature.decorator.*;
import net.minecraft.registry.RegistryKey;
import net.minecraft.world.biome.Biome;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BiomeDecorator {
	public static final Map<RegistryKey<Biome>, List<ConfiguredDecoration>> DECORATIONS = new HashMap<>();
	public static final Map<RegistryKey<Biome>, List<ConfiguredDecoration>> LIVE_DECORATIONS = new HashMap<>();

	public static final List<SkyCarver> CARVERS = List.of(
			new CaveCarver(),
			new TendrilCarver()
	);

	public static void init() {
		register(CeruleanBiomes.SKIES,
				new NoOpDecorator(),
				new WellDecoration()
		);

//		register(CeruleanBiomes.SKIES,
//				new TempleDecorator(),
//				new TempleDecoration()
//		);

        register(CeruleanBiomes.SKIES,
				new IslandDecorator(),
				new IslandDecoration()
		);

		register(CeruleanBiomes.SKIES,
				new NoOpDecorator(),
				new IslandAugmentDecoration()
		);

        register(CeruleanBiomes.SKIES,
				new NoOpDecorator(),
				new VinesDecoration()
		);

		registerLive(CeruleanBiomes.SKIES,
				new NoOpDecorator(),
				new CavityDecoration()
		);

		register(CeruleanBiomes.SKIES,
				new RegionDecorator(4, 2, new ChanceRangeDecorator(1, new IntRange(0, 256)), 158139),
				new NeodeDecoration()
		);

		register(CeruleanBiomes.SKIES,
				new NoOpDecorator(),
				new KaleDecoration()
		);

		register(CeruleanBiomes.SKIES,
				new ChanceHeightmapDecorator(4),
				new ReedsDecoration()
		);

		registerLive(CeruleanBiomes.SKIES,
				new CountRangeDecorator(30, new IntRange(40, 150)),
				new CoralDecoration(4, 4, 32, CeruleanBlocks.CORAL, false)
		);

		registerLive(CeruleanBiomes.SKIES,
				new CountRangeDecorator(6, new IntRange(40, 150)),
				new CeruleanPlantDecoration(6, 6, 32, CeruleanBlocks.LUNARIUM)
		);

		registerLive(CeruleanBiomes.SKIES,
				new CountRangeDecorator(22, new IntRange(40, 150)),
				new CeruleanPlantDecoration(4, 4, 28, CeruleanBlocks.SPARKBLOSSOM)
		);

		registerLive(CeruleanBiomes.SKIES,
				new CountRangeDecorator(75, new IntRange(40, 150)),
				new CeruleanPlantDecoration(8, 8, 128, CeruleanBlocks.SKYGRASS)
		);
	}

	private static void registerLive(RegistryKey<Biome> biome, Decorator decor, Decoration deco) {
		DECORATIONS.computeIfAbsent(biome, k -> new ArrayList<>()).add(new ConfiguredDecoration(decor, deco));
		LIVE_DECORATIONS.computeIfAbsent(biome, k -> new ArrayList<>()).add(new ConfiguredDecoration(decor, deco));
	}

	private static void register(RegistryKey<Biome> biome, Decorator decor, Decoration deco) {
		DECORATIONS.computeIfAbsent(biome, k -> new ArrayList<>()).add(new ConfiguredDecoration(decor, deco));
	}
}
