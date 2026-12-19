package fmt.cerulean.flow.recipe;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;

import fmt.cerulean.Cerulean;
import fmt.cerulean.compat.pastel.PastelBrushRecipes;
import fmt.cerulean.compat.spectrum.SpectrumBrushRecipes;
import fmt.cerulean.flow.FlowResource.Brightness;
import fmt.cerulean.flow.FlowResource.Color;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanItems;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Blocks;
import net.minecraft.block.CropBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.Identifier;

public class BrushRecipes {
	public static final Map<Identifier, BrushRecipe> BY_ID = Maps.newHashMap();
	public static final Map<BrushRecipe, Identifier> GET_ID = Maps.newHashMap();
	public static final Set<Color> ALL_COLORS = Stream.of(Color.values()).collect(Collectors.toSet());
	public static final Set<Color> ALL_COLORS_EXCEPT_ASH = Stream.of(Color.values()).filter(c -> c != Color.ASH).collect(Collectors.toSet());
	public static final Set<Brightness> ALL_BRIGHTNESSES = Stream.of(Brightness.values()).collect(Collectors.toSet());
	public static final Set<Brightness> ALL_BRIGHTNESSES_EXCEPT_DIM = Stream.of(Brightness.values()).filter(b -> b != Brightness.DIM).collect(Collectors.toSet());
	public static final Set<Brightness> ALL_BRIGHTNESSES_EXCEPT_BRILLIANT = Stream.of(Brightness.values()).filter(b -> b != Brightness.BRILLIANT).collect(Collectors.toSet());
	public static final Set<Brightness> BRILLIANT_AND_CANDESCENT = Set.of(Brightness.BRILLIANT, Brightness.CANDESCENT);
	public static final List<BrushRecipe> SOLO_RECIPES = Lists.newArrayList();
	public static final List<BrushRecipe> DUAL_RECIPES = Lists.newArrayList();

	public static void init() {
		addRecipe("kelp_agoraphobia", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.KELP, Blocks.KELP_PLANT), Set.of(Color.LILAC), ALL_BRIGHTNESSES),
			Blocks.KELP,
			Color.ASH,
			0.03f
		));
		addRecipe("bamboo_agoraphobia", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Blocks.BAMBOO, Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES),
			Blocks.BAMBOO,
			Color.TURQUOISE,
			0.05f
		));
		addRecipe("wheat_unblight", new UnblightBrushRecipe(
			CanvasRequirements.of(
				Blocks.WHEAT, Set.of(Color.ROSE), ALL_BRIGHTNESSES
			), (CropBlock) Blocks.WHEAT, Color.CHARTREUSE));

		addRecipe("carrots_unblight", new UnblightBrushRecipe(
			CanvasRequirements.of(
				Blocks.CARROTS, Set.of(Color.CERULEAN), ALL_BRIGHTNESSES
			), (CropBlock) Blocks.CARROTS, Color.VIRIDIAN));

		addRecipe("beetroots_unblight", new UnblightBrushRecipe(
				CanvasRequirements.of(
				Blocks.BEETROOTS, Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
			), (CropBlock) Blocks.BEETROOTS, Color.ROSE));

		addRecipe("potatoes_unblight", new UnblightBrushRecipe(
			CanvasRequirements.of(
				Blocks.POTATOES, Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
			), (CropBlock) Blocks.POTATOES, Color.LILAC));

		addRecipe("nether_wart_unblight", new UnblightBrushRecipe(
			CanvasRequirements.of(
				Blocks.NETHER_WART, Set.of(Color.ASH), ALL_BRIGHTNESSES
			), Blocks.NETHER_WART, Color.CERULEAN));

		addRecipe("glimmercrumb", new ParadigmBrushRecipe(Color.ROSE, CeruleanBlocks.SPARKBLOSSOM, CeruleanBlocks.SPARKLESSBLOSSOM, new ItemStack(CeruleanItems.GLIMMERCRUMB)));
		addRecipe("glittercrumb", new ParadigmBrushRecipe(Color.ROSE, CeruleanBlocks.GLITTERING_SPARKBLOSSOM, CeruleanBlocks.SPARKLESSBLOSSOM, new ItemStack(CeruleanItems.GLITTERCRUMB)));
		addRecipe("stick_glimmercrumb", new ParadigmBrushRecipe(Color.ROSE, CeruleanBlocks.STICKBLOSSOM, CeruleanBlocks.STICKBLOSSOMLESS, new ItemStack(CeruleanItems.GLIMMERCRUMB)));
		addRecipe("stick_glittercrumb", new ParadigmBrushRecipe(Color.ROSE, CeruleanBlocks.GLITTERING_STICKBLOSSOM, CeruleanBlocks.STICKBLOSSOMLESS, new ItemStack(CeruleanItems.GLITTERCRUMB)));
		addRecipe("glimmercrumb_brushon", new ParadigmBrushRecipe(Color.VIRIDIAN, CeruleanBlocks.SPARKLESSBLOSSOM, CeruleanBlocks.SPARKBLOSSOM, new ItemStack(CeruleanItems.GLIMMERCRUMB), ItemStack.EMPTY));
		addRecipe("glittercrumb_brushon", new ParadigmBrushRecipe(Color.VIRIDIAN, CeruleanBlocks.SPARKLESSBLOSSOM, CeruleanBlocks.GLITTERING_SPARKBLOSSOM, new ItemStack(CeruleanItems.GLITTERCRUMB), ItemStack.EMPTY));
		addRecipe("sorted_bookshelf", new ParadigmBrushRecipe(Color.TURQUOISE, Blocks.BOOKSHELF, CeruleanBlocks.SORTED_BOOKSHELF, ItemStack.EMPTY));
		addRecipe("oneshelf", new ParadigmBrushRecipe(Color.ASH, Blocks.BOOKSHELF, CeruleanBlocks.ONESHELF, ItemStack.EMPTY));
		addRecipe("glass_to_ice", new ParadigmBrushRecipe(Color.TURQUOISE, Blocks.GLASS, Blocks.ICE, ItemStack.EMPTY));
		addRecipe("glass_to_snow", new ParadigmBrushRecipe(Color.CERULEAN, Blocks.GLASS, Blocks.SNOW_BLOCK, ItemStack.EMPTY));
		addRecipe("packed_ice", new ParadigmBrushRecipe(Color.ASH, Blocks.ICE, Blocks.PACKED_ICE, ItemStack.EMPTY));
		addRecipe("blue_ice", new ParadigmBrushRecipe(Color.CERULEAN, Blocks.PACKED_ICE, Blocks.BLUE_ICE, ItemStack.EMPTY));
		addRecipe("crying_obsidian", new ParadigmBrushRecipe(Color.CERULEAN, Blocks.OBSIDIAN, Blocks.CRYING_OBSIDIAN, ItemStack.EMPTY));
		addRecipe("decrying_obsidian", new ParadigmBrushRecipe(Color.ASH, Blocks.CRYING_OBSIDIAN, Blocks.OBSIDIAN, ItemStack.EMPTY));
		addRecipe("gravel", new ParadigmBrushRecipe(Color.CERULEAN, Blocks.COBBLESTONE, Blocks.GRAVEL, ItemStack.EMPTY));
		addRecipe("sand", new ParadigmBrushRecipe(Color.CHARTREUSE, Blocks.GRAVEL, Blocks.SAND, new ItemStack(Items.FLINT)));
		addRecipe("soul_sand", new ParadigmBrushRecipe(Color.TURQUOISE, Blocks.SAND, Blocks.SOUL_SAND, ItemStack.EMPTY));
		addRecipe("glass", new ParadigmBrushRecipe(Color.VIRIDIAN, Blocks.SAND, Blocks.GLASS, ItemStack.EMPTY));
		addRecipe("deepslate", new ParadigmBrushRecipe(Color.ASH, Blocks.STONE, Blocks.DEEPSLATE, ItemStack.EMPTY));
		addRecipe("blackstone", new ParadigmBrushRecipe(Color.TURQUOISE, Blocks.DEEPSLATE, Blocks.BLACKSTONE, ItemStack.EMPTY));
        addRecipe("dripstone", new ParadigmBrushRecipe(Color.CHARTREUSE, Blocks.STONE, Blocks.DRIPSTONE_BLOCK, ItemStack.EMPTY));
        addRecipe("andesite", new ParadigmBrushRecipe(Color.VIRIDIAN, Blocks.DIORITE, Blocks.ANDESITE, ItemStack.EMPTY));
        addRecipe("granite", new ParadigmBrushRecipe(Color.CERULEAN, Blocks.ANDESITE, Blocks.GRANITE, ItemStack.EMPTY));
        addRecipe("diorite", new ParadigmBrushRecipe(Color.ROSE, Blocks.GRANITE, Blocks.DIORITE, ItemStack.EMPTY));
        addRecipe("rock_candy_brushoff", new ParadigmBrushRecipe(Color.CERULEAN, CeruleanBlocks.ROCK_CANDY, CeruleanBlocks.PLANTED_STICK, new ItemStack(CeruleanItems.ROCK_CANDY, 2)));
        addRecipe("rock_candy_brushon", new ParadigmBrushRecipe(Color.VIRIDIAN, CeruleanBlocks.PLANTED_STICK, CeruleanBlocks.ROCK_CANDY, new ItemStack(CeruleanItems.GRANULATED_ROCK_CANDY), ItemStack.EMPTY));
		addRecipe("exposed_copper_ingot", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(Items.COPPER_INGOT), new ItemStack(CeruleanItems.EXPOSED_COPPER_INGOT)));
		addRecipe("weathered_copper_ingot", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.EXPOSED_COPPER_INGOT), new ItemStack(CeruleanItems.WEATHERED_COPPER_INGOT)));
		addRecipe("oxidized_copper_ingot", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.WEATHERED_COPPER_INGOT), new ItemStack(CeruleanItems.OXIDIZED_COPPER_INGOT)));
		addRecipe("oxidized_carrot", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(Items.CARROT), new ItemStack(CeruleanItems.OXIDIZED_CARROT)));
		addRecipe("orb", new InspirationBrushRecipe(CanvasRequirements.of(Set.of(Color.ROSE), ALL_BRIGHTNESSES, Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES),
			40, List.of(Ingredient.ofItems(CeruleanItems.OXIDIZED_COPPER_INGOT), Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB), Ingredient.ofItems(Items.REDSTONE)), new ItemStack(CeruleanItems.ORB, 8)));
		addRecipe("movrb", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.ASH), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.ORB), new ItemStack(CeruleanItems.MOVRB)));
		addRecipe("jorb", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.CERULEAN), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.ORB), new ItemStack(CeruleanItems.JORB)));
		addRecipe("korb", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.LILAC), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.ORB), new ItemStack(CeruleanItems.KORB)));
		addRecipe("lorb", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES),
			40, Ingredient.ofItems(CeruleanItems.ORB), new ItemStack(CeruleanItems.LORB)));

		addRecipe("white_dye_darkening", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.ASH), ALL_BRIGHTNESSES),
				40, Ingredient.ofItems(Items.WHITE_DYE), new ItemStack(Items.LIGHT_GRAY_DYE)));

		addRecipe("light_gray_dye_darkening", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.ASH), ALL_BRIGHTNESSES),
				40, Ingredient.ofItems(Items.LIGHT_GRAY_DYE), new ItemStack(Items.GRAY_DYE)));

		addRecipe("gray_dye_darkening", new InspirationBrushRecipe.Uninspired(CanvasRequirements.of(Set.of(Color.ASH), ALL_BRIGHTNESSES),
				40, Ingredient.ofItems(Items.GRAY_DYE), new ItemStack(Items.BLACK_DYE)));

        addRecipe("glimmerlight_basic", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), ALL_BRIGHTNESSES
                ), 20, List.of(
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB)
        ), new ItemStack(CeruleanBlocks.GLIMMERLIGHT, 1)
        ));

        addRecipe("glimmerlight_fancy", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), BRILLIANT_AND_CANDESCENT
                ), 20, List.of(
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB),
                Ingredient.ofItems(CeruleanItems.ROCK_CANDY)
        ), new ItemStack(CeruleanBlocks.GLIMMERLIGHT, 1)
        ));

        addRecipe("glitterlight_basic", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), ALL_BRIGHTNESSES
                ), 20, List.of(
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB)
        ), new ItemStack(CeruleanBlocks.GLITTERLIGHT, 1)
        ));

        addRecipe("glitterlight_fancy", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), BRILLIANT_AND_CANDESCENT
                ), 20, List.of(
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.ROCK_CANDY)
        ), new ItemStack(CeruleanBlocks.GLITTERLIGHT, 1)
        ));

        addRecipe("redstone_parallax", new InspirationBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), BRILLIANT_AND_CANDESCENT,
                        Set.of(Color.VIRIDIAN), BRILLIANT_AND_CANDESCENT
                ), 40, List.of(
                Ingredient.ofItems(CeruleanBlocks.DUCTILE_BLOCK),
                Ingredient.ofItems(CeruleanItems.REFLECTIVE_LENS),
                Ingredient.ofItems(Items.REDSTONE),
                Ingredient.ofItems(Items.REDSTONE),
                Ingredient.ofItems(Items.REDSTONE),
                Ingredient.ofItems(Items.REDSTONE)
        ), new ItemStack(CeruleanBlocks.REDSTONE_PARALLAX, 1)
        ));

		addRecipe("coal", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Items.CHARCOAL),
				Ingredient.ofItems(CeruleanItems.GLITTER)
		), new ItemStack(Items.COAL)
		));

		addRecipe("spider_eye", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Items.STRING),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS)
		), new ItemStack(Items.SPIDER_EYE)
		));

		addRecipe("rotten_flesh", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Items.STRING),
				Ingredient.ofItems(Items.WHEAT),
				Ingredient.ofItems(Items.WHEAT),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.ROTTEN_FLESH)
		));

		addRecipe("iron_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.IRON_INGOT, 8)
		));

		addRecipe("gold_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.GOLD_INGOT, 8)
		));

		addRecipe("copper_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.ROSE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.COPPER_INGOT, 8)
		));

		addRecipe("coke_iron_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(Items.RAW_IRON),
				Ingredient.ofItems(CeruleanItems.GLITTERING_COAL)
			), new ItemStack(Items.IRON_INGOT, 4)
		));

		addRecipe("coke_gold_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(Items.RAW_GOLD),
				Ingredient.ofItems(CeruleanItems.GLITTERING_COAL)
			), new ItemStack(Items.GOLD_INGOT, 4)
		));

		addRecipe("coke_copper_ingot", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.ASH), ALL_BRIGHTNESSES,
				Set.of(Color.ROSE), ALL_BRIGHTNESSES
			), 56, List.of(
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(Items.RAW_COPPER),
				Ingredient.ofItems(CeruleanItems.GLITTERING_COAL)
			), new ItemStack(Items.COPPER_INGOT, 4)
		));

		addRecipe("book", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES,
				Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
			), 30, List.of(
				Ingredient.ofItems(Items.BROWN_DYE),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER)
			), new ItemStack(Items.BOOK)
		));

		addRecipe("blaze_powder", new InspirationBrushRecipe.Uninspired(
			CanvasRequirements.of(
				Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
			), 20, List.of(
				Ingredient.ofItems(Items.FIRE_CHARGE)
			), new ItemStack(Items.BLAZE_POWDER, 3)
		));

		addRecipe("slime_ball", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES,
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 30, List.of(
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
		), new ItemStack(Items.SLIME_BALL, 2)
		));

		addRecipe("gunpowder", new InspirationBrushRecipe(
			CanvasRequirements.of(
					Set.of(Color.ASH), ALL_BRIGHTNESSES,
					Set.of(Color.ASH), ALL_BRIGHTNESSES
			), 30, List.of(
				Ingredient.ofItems(Items.SUGAR),
				Ingredient.ofItems(Items.SUGAR),
				Ingredient.ofItems(Items.CHARCOAL)
			), new ItemStack(Items.GUNPOWDER, 3)
		));

		addRecipe("quartz", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES,
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.AMETHYST_SHARD)
		), new ItemStack(Items.QUARTZ)
		));

		addRecipe("rail", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES,
						Set.of(Color.LILAC), ALL_BRIGHTNESSES
				), 10, List.of(
				Ingredient.ofItems(Items.IRON_NUGGET),
				Ingredient.ofItems(Items.IRON_NUGGET),
				Ingredient.ofItems(Items.STICK)
		), new ItemStack(Items.RAIL, 2)
		));

		addRecipe("ochre_froglight", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM,
				Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
			), 36, List.of(
				Ingredient.ofItems(Items.PUMPKIN),
				Ingredient.ofItems(Items.PUMPKIN),
				Ingredient.ofItems(Items.PUMPKIN),
				Ingredient.ofItems(Items.PUMPKIN),
				Ingredient.ofItems(Items.PUMPKIN),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.OCHRE_FROGLIGHT, 6)
		));

		addRecipe("verdant_froglight", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM,
				Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
			), 36, List.of(
				Ingredient.ofItems(Items.MELON),
				Ingredient.ofItems(Items.MELON),
				Ingredient.ofItems(Items.MELON),
				Ingredient.ofItems(Items.MELON),
				Ingredient.ofItems(Items.MELON),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.VERDANT_FROGLIGHT, 6)
		));

		addRecipe("pearlescent_froglight", new InspirationBrushRecipe(
			CanvasRequirements.of(
				Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM,
				Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
			), 36, List.of(
				Ingredient.ofItems(Items.CHORUS_FLOWER),
				Ingredient.ofItems(Items.CHORUS_FLOWER),
				Ingredient.ofItems(Items.CHORUS_FLOWER),
				Ingredient.ofItems(Items.CHORUS_FLOWER),
				Ingredient.ofItems(Items.CHORUS_FLOWER),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(Items.PEARLESCENT_FROGLIGHT, 6)
		));

		addRecipe("glittering_coal", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES,
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.GOLD_NUGGET),
				Ingredient.ofItems(Items.GOLD_NUGGET),
				Ingredient.ofItems(Items.COAL)
		), new ItemStack(CeruleanItems.GLITTERING_COAL)
		));

		addRecipe("glistering_melon", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES,
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.GOLD_NUGGET),
				Ingredient.ofItems(Items.GOLD_NUGGET),
				Ingredient.ofItems(Items.MELON_SLICE)
		), new ItemStack(Items.GLISTERING_MELON_SLICE)
		));

		addRecipe("fuchsia_ingot", new InspirationBrushRecipe.Uninspired(
			CanvasRequirements.of(
				Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
			), 60, List.of(
				Ingredient.ofItems(Items.IRON_INGOT),
				Ingredient.ofItems(Items.REDSTONE),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
			), new ItemStack(CeruleanItems.FUCHSIA_INGOT, 2)
		));

		addRecipe("lustrous_ingot", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(Items.GOLD_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.HALITE)
		), new ItemStack(CeruleanItems.LUSTROUS_INGOT, 2)
		));

        addRecipe("ductile_ingot", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), Set.of(Brightness.BRILLIANT)
                ), 60, List.of(
                Ingredient.ofItems(CeruleanBlocks.LUSTROUS_BLOCK),
                Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT)
        ), new ItemStack(CeruleanItems.DUCTILE_INGOT, 4)
        ));

        addRecipe("pointed_dripstone", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(Items.DRIPSTONE_BLOCK)
        ), new ItemStack(Items.POINTED_DRIPSTONE, 2)
        ));

        addRecipe("crushed_halite", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						ALL_COLORS, BRILLIANT_AND_CANDESCENT
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.HALITE)
		), new ItemStack(CeruleanItems.CRUSHED_HALITE, 2)
		));

        addRecipe("granulated_rock_candy", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), BRILLIANT_AND_CANDESCENT
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.ROCK_CANDY)
        ), new ItemStack(CeruleanItems.GRANULATED_ROCK_CANDY, 2)
        ));

		addRecipe("candy_apple", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.APPLE),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
		), new ItemStack(CeruleanItems.CANDY_APPLE)
		));

		addRecipe("clementine", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
				Ingredient.ofItems(Items.APPLE),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
		), new ItemStack(CeruleanItems.CLEMENTINE)
		));

        addRecipe("ball_bearing", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT),
                Ingredient.ofItems(Items.APPLE),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
        ), new ItemStack(CeruleanItems.BALL_BEARING)
        ));

        addRecipe("redstone", new DecayBrushRecipe.UmbralBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
        ), new ItemStack(Items.REDSTONE, 1)
        ));

        addRecipe("prismarine_shard", new DecayBrushRecipe.FadingBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
        ), new ItemStack(Items.PRISMARINE_SHARD, 1)
        ));

        addRecipe("prismarine_crystals", new DecayBrushRecipe.FadingBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(Items.PRISMARINE_SHARD),
                Ingredient.ofItems(CeruleanItems.GRANULATED_ROCK_CANDY)
        ), new ItemStack(Items.PRISMARINE_CRYSTALS, 2)
        ));

        addRecipe("wind_charge", new DecayBrushRecipe.FadingBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.GRANULATED_ROCK_CANDY),
                Ingredient.ofItems(CeruleanItems.ORB)
        ), new ItemStack(Items.WIND_CHARGE, 1)
        ));

        addRecipe("big_dripleaf", new DecayBrushRecipe.UmbralBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.GRANULATED_ROCK_CANDY),
                Ingredient.fromTag(ItemTags.LEAVES)
        ), new ItemStack(Items.BIG_DRIPLEAF, 4)
        ));

        addRecipe("honey", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.ROCK_CANDY),
                Ingredient.ofItems(Items.GLASS_BOTTLE),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
        ), new ItemStack(Items.HONEY_BOTTLE)
        ));

        addRecipe("ghast_tear", new DecayBrushRecipe.FadingBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), Set.of(Brightness.BRILLIANT)
                ), 60, List.of(
                Ingredient.ofItems(CeruleanBlocks.CRUSHED_HALITE_BLOCK),
                Ingredient.ofItems(Items.HONEY_BOTTLE),
                Ingredient.ofItems(CeruleanItems.SPARKLING_WATER),
                Ingredient.ofItems(CeruleanItems.PETRICHOR)
        ), new ItemStack(Items.GHAST_TEAR)
        ));

        addRecipe("blaze_rod", new DecayBrushRecipe.UmbralBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), Set.of(Brightness.BRILLIANT)
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.ROCK_CANDY),
                Ingredient.ofItems(Items.BLAZE_POWDER),
                Ingredient.ofItems(Items.BLAZE_POWDER)
        ), new ItemStack(Items.BLAZE_ROD)
        ));

        addRecipe("nether_wart", new DecayBrushRecipe.UmbralBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), Set.of(Brightness.BRILLIANT)
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.GRANULATED_ROCK_CANDY),
                Ingredient.ofItems(Blocks.RED_NETHER_BRICKS)
        ), new ItemStack(Items.NETHER_WART, 4)
        ));

        addRecipe("dissolution_regular", new DissolutionBrushRecipe(Color.CHARTREUSE, CeruleanBlocks.SPACEROCK, false));
        addRecipe("dissolution_advanced", new DissolutionBrushRecipe(Color.CHARTREUSE, CeruleanBlocks.COBBLED_ROCK_CANDY, true));

        petrichorRecipes();
        citronFlowerRecipes();
		saplingRecipes();
		toolRecipes();
        armorRecipes();
		inkyBricks();

		addRecipe("charcoal_2", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.fromTag(ItemTags.LOGS)
		), new ItemStack(Items.CHARCOAL, 2)
		));

		addRecipe("strongbox", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanBlocks.SMOOTH_SPACEROCK),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS)
		), new ItemStack(CeruleanBlocks.STRONGBOX)
		));

		addRecipe("wait", new InspirationBrushRecipe.Uninspired(
			CanvasRequirements.of(
				Set.of(Color.LILAC), ALL_BRIGHTNESSES
			), 5000, List.of(
				Ingredient.ofItems(Items.MUSIC_DISC_STAL)
			), new ItemStack(Items.MUSIC_DISC_WAIT)
		));

		addRecipe("disc_5", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 555, List.of(
				Ingredient.ofItems(Items.DISC_FRAGMENT_5),
				Ingredient.ofItems(Items.DISC_FRAGMENT_5),
				Ingredient.ofItems(Items.DISC_FRAGMENT_5),
				Ingredient.ofItems(Items.DISC_FRAGMENT_5),
				Ingredient.ofItems(Items.DISC_FRAGMENT_5)
		), new ItemStack(Items.MUSIC_DISC_5)
		));

        addRecipe("ender_pearl", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT)
                ), 60, List.of(
                Ingredient.ofItems(CeruleanItems.GLASS_LENS),
                Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB),
                Ingredient.ofItems(CeruleanItems.HALITE),
                Ingredient.ofItems(CeruleanItems.SPARKLING_WATER)
        ), new ItemStack(Items.ENDER_PEARL)
        ));

		addRecipe("eye_of_vendor", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT)
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.REFLECTIVE_LENS),
				Ingredient.ofItems(Items.ENDER_EYE)
		), new ItemStack(CeruleanItems.EYE_OF_VENDOR)
		));

		addRecipe("eye_of_mender", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(Items.EXPERIENCE_BOTTLE),
				Ingredient.ofItems(Items.ENDER_EYE)
		), new ItemStack(CeruleanItems.EYE_OF_MENDER, 4)
		));

		addRecipe("eye_of_return_to_sender", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.STAMP),
				Ingredient.ofItems(Items.ENDER_EYE)
		), new ItemStack(CeruleanItems.EYE_OF_RETURN_TO_SENDER)
		));

		addRecipe("address_plaque", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.STAMP),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT)
		), new ItemStack(CeruleanBlocks.ADDRESS_PLAQUE)
		));

        addRecipe("decorative_plaque", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.STAMP),
                Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT)
        ), new ItemStack(CeruleanBlocks.DECORATIVE_PLAQUE)
        ));

        addRecipe("lost_and_found_plaque", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.STAMP),
                Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT)
        ), new ItemStack(CeruleanBlocks.LOST_AND_FOUND_PLAQUE)
        ));

		addRecipe("flag", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.STAMP),
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(Items.REDSTONE)
		), new ItemStack(CeruleanBlocks.FLAG)
		));

		addRecipe("self_collapsing_cube", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
				Ingredient.ofItems(CeruleanItems.GLITTER),
				Ingredient.ofItems(Items.STRING),
				Ingredient.ofItems(Items.REDSTONE)
		), new ItemStack(CeruleanBlocks.SELF_COLLAPSING_CUBE)
		));

		addRecipe("camera", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), Set.of(Brightness.BRILLIANT),
						Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT)
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.REFLECTIVE_LENS),
				Ingredient.ofItems(CeruleanItems.EYE_OF_VENDOR),
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
				Ingredient.ofItems(CeruleanItems.HALITE)
		), new ItemStack(CeruleanItems.CAMERA)
		));

		addRecipe("film", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM,
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
				Ingredient.ofItems(CeruleanItems.HALITE),
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT)
		), new ItemStack(CeruleanItems.FILM, 2)
		));

		addRecipe("cards", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.LILAC), Set.of(Brightness.BRILLIANT),
						Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT)
				), 42, List.of(
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
				Ingredient.ofItems(CeruleanItems.GLITTER)
		), new ItemStack(CeruleanItems.CARDS, 1)
		));

		addRecipe("photonegative_coloring", new TriviaStainingRecipe(
				CanvasRequirements.of(Blocks.AIR, ALL_COLORS, ALL_BRIGHTNESSES),
				CeruleanItems.PHOTONEGATIVE, CeruleanItems.PHOTONEGATIVE, false
		));

		addRecipe("glitter_0", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(CeruleanItems.UNINITIATED_GLITTER, 1)
		));

		addRecipe("glitter_1", new TriviaStainingRecipe(
				CanvasRequirements.of(ALL_COLORS_EXCEPT_ASH, BRILLIANT_AND_CANDESCENT),
				CeruleanItems.UNINITIATED_GLITTER, CeruleanItems.IMBIBED_GLITTER, true
		));

		addRecipe("glitter_2", new TriviaStainingRecipe(
				CanvasRequirements.of(ALL_COLORS_EXCEPT_ASH, BRILLIANT_AND_CANDESCENT),
				CeruleanItems.IMBIBED_GLITTER, CeruleanItems.AWAKENED_GLITTER, true
		));

		addRecipe("glitter_3", new TriviaStainingRecipe(
				CanvasRequirements.of(ALL_COLORS_EXCEPT_ASH, BRILLIANT_AND_CANDESCENT),
				CeruleanItems.AWAKENED_GLITTER, CeruleanItems.GLITTER, true
		));

		addRecipe("photo_imprinting", new ImprintingRecipe(
				CanvasRequirements.of(CeruleanBlocks.POLYETHYLENE, ALL_COLORS, ALL_BRIGHTNESSES)
		));

		addRecipe("straining", new StrainingBrushRecipe(
				CanvasRequirements.of(Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT),
                CeruleanItems.CORAL_STRAINER
		));

        addRecipe("straining_invert", new StrainingBrushRecipe(
                CanvasRequirements.of(Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT),
                CeruleanItems.INVERT_CORAL_STRAINER
        ));

		addRecipe("stamp", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(CeruleanItems.STAMP, 8)
		));

        addRecipe("selfishness", new SelfishnessBrushRecipe(
				CanvasRequirements.of(
					CeruleanBlocks.LOST_AND_FOUND_PLAQUE,
						ALL_COLORS, BRILLIANT_AND_CANDESCENT
				)
		));

		addRecipe("glass_lens", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						ALL_COLORS, BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Items.GLASS_PANE),
				Ingredient.ofItems(Items.GLASS_PANE),
				Ingredient.ofItems(Items.GLASS_PANE),
				Ingredient.ofItems(Items.GLASS_PANE)
		), new ItemStack(CeruleanItems.GLASS_LENS, 1)
		));

        addRecipe("swimming_goggles", new InspirationBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM,
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(Items.PAPER),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS)
        ), new ItemStack(CeruleanItems.SWIMMING_GOGGLES, 1)
        ));

        addRecipe("anaglyph_glasses", new InspirationBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM,
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(Items.PAPER),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS)
        ), new ItemStack(CeruleanItems.ANAGLYPH_GLASSES, 1)
        ));

		addRecipe("item_detector", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Blocks.OBSERVER),
				Ingredient.ofItems(CeruleanItems.ANAGLYPH_GLASSES)
		), new ItemStack(CeruleanBlocks.ITEM_DETECTOR, 1)
		));

		addRecipe("pipe_detector", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT,
						Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Blocks.OBSERVER),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS)
		), new ItemStack(CeruleanBlocks.PIPE_DETECTOR, 1)
		));

		addRecipe("reality_anchor", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT),
						Set.of(Color.TURQUOISE), Set.of(Brightness.BRILLIANT)
				), 40, List.of(
				Ingredient.ofItems(Blocks.OBSERVER),
				Ingredient.ofItems(CeruleanBlocks.LUSTROUS_BLOCK),
				Ingredient.ofItems(CeruleanItems.EYE_OF_VENDOR),
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB),
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB)
		), new ItemStack(CeruleanBlocks.REALITY_ANCHOR, 1)
		));

        addRecipe("projector", new InspirationBrushRecipe(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), BRILLIANT_AND_CANDESCENT,
                        Set.of(Color.TURQUOISE), BRILLIANT_AND_CANDESCENT
                ), 40, List.of(
                Ingredient.ofItems(Blocks.OBSERVER),
                Ingredient.ofItems(CeruleanBlocks.LUSTROUS_BLOCK),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS),
                Ingredient.ofItems(CeruleanItems.GLASS_LENS)
        ), new ItemStack(CeruleanBlocks.PROJECTOR, 1)
        ));

		addRecipe("make_glittercrumb", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.LILAC), BRILLIANT_AND_CANDESCENT,
						Set.of(Color.ROSE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanItems.GLITTER),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB, CeruleanItems.GLITTERCRUMB)
		), new ItemStack(CeruleanItems.GLITTERCRUMB, 2)
		));

		addRecipe("breadcrumbs", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(Items.BREAD)
		), new ItemStack(CeruleanItems.BREADCRUMBS, 2)
		));

		addRecipe("pumpkin_pie", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(Items.SUGAR),
				Ingredient.ofItems(Items.EGG),
				Ingredient.ofItems(Blocks.PUMPKIN)
		), new ItemStack(Items.PUMPKIN_PIE, 4)
		));

		addRecipe("key_lime_pie", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanItems.CITRON),
				Ingredient.ofItems(Items.TRIAL_KEY)
		), new ItemStack(CeruleanItems.KEY_LIME_PIE, 2)
		));

		addRecipe("key_lime_pie_2", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanItems.CITRON),
				Ingredient.ofItems(Items.OMINOUS_TRIAL_KEY)
		), new ItemStack(CeruleanItems.KEY_LIME_PIE, 8)
		));

		addRecipe("ductile_rod", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT)
		), new ItemStack(CeruleanItems.DUCTILE_ROD, 2)
		));

		addRecipe("stickblossom", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB)
		), new ItemStack(CeruleanBlocks.STICKBLOSSOM, 1)
		));

		addRecipe("glittering_stickblossom", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB)
		), new ItemStack(CeruleanBlocks.GLITTERING_STICKBLOSSOM, 1)
		));

		addRecipe("sparkling_water", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Blocks.WATER,
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.GLASS_BOTTLE),
				Ingredient.ofItems(CeruleanItems.GLITTER)
		), new ItemStack(CeruleanItems.SPARKLING_WATER, 1)
		));

		addRecipe("patina", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT),
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT),
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT),
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT)
		), new ItemStack(CeruleanItems.PATINA, 1)
		));

        addRecipe("patina_copper", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.OXIDIZED_COPPER_INGOT)
        ), new ItemStack(CeruleanItems.PATINA, 2)
        ));

		addRecipe("oxidation_potion", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.GLASS_BOTTLE),
				Ingredient.ofItems(CeruleanItems.PATINA)
		), new ItemStack(CeruleanItems.OXIDATION_POTION, 1)
		));

		addRecipe("splash_oxidation_potion", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.OXIDATION_POTION),
				Ingredient.ofItems(Items.GUNPOWDER)
		), new ItemStack(CeruleanItems.SPLASH_OXIDATION_POTION, 1)
		));

		addRecipe("canister", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_INGOT)
		), new ItemStack(CeruleanItems.CANISTER, 1)
		));

		addRecipe("light_core", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.HEAVY_CORE),
				Ingredient.ofItems(CeruleanItems.GLIMMERCRUMB)
		), new ItemStack(CeruleanBlocks.LIGHT_CORE, 16)
		));

		addRecipe("destiny_detector", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(CeruleanBlocks.SMOOTH_SPACEROCK),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS),
				Ingredient.ofItems(Items.REDSTONE)
		), new ItemStack(CeruleanBlocks.DESTINY_DETECTOR, 1)
		));

		addRecipe("oak_gapdoor", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.OAK_TRAPDOOR)
		), new ItemStack(CeruleanBlocks.OAK_GAPDOOR, 1)
		));

        addRecipe("fuchsia_gapdoor", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(CeruleanBlocks.OAK_GAPDOOR),
                Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
                Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
                Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
                Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT)
        ), new ItemStack(CeruleanBlocks.FUCHSIA_GAPDOOR, 1)
        ));

		addRecipe("amethyst_shard", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.AMETHYST_BLOCK),
				Ingredient.ofItems(CeruleanItems.GLITTERCRUMB)
		), new ItemStack(Items.AMETHYST_SHARD, 3)
		));

		addRecipe("amethyst_block_from_halite", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES,
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.AMETHYST_SHARD),
				Ingredient.ofItems(CeruleanItems.HALITE),
				Ingredient.ofItems(CeruleanItems.HALITE),
				Ingredient.ofItems(CeruleanItems.HALITE),
				Ingredient.ofItems(CeruleanItems.HALITE)
		), new ItemStack(Blocks.AMETHYST_BLOCK, 1)
		));

		addRecipe("mossy_cobblestone", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.COBBLESTONE)
		), new ItemStack(Blocks.MOSSY_COBBLESTONE, 1)
		));

		addRecipe("mossy_stone_bricks", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.STONE_BRICKS)
		), new ItemStack(Blocks.MOSSY_STONE_BRICKS, 1)
		));

        addRecipe("petrichorated_bricks", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(Blocks.BRICKS),
                Ingredient.ofItems(Blocks.BRICKS),
                Ingredient.ofItems(Blocks.BRICKS),
                Ingredient.ofItems(Blocks.BRICKS),
                Ingredient.ofItems(CeruleanItems.PETRICHOR)
        ), new ItemStack(CeruleanBlocks.PETRICHORATED_BRICKS, 4)
        ));

		addRecipe("sugar", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.SUGAR_CANE)
		), new ItemStack(Items.SUGAR, 3)
		));

		addRecipe("paper", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.SUGAR)
		), new ItemStack(Items.PAPER)
		));

		addRecipe("string", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.PAPER)
		), new ItemStack(Items.STRING, 3)
		));

		addRecipe("feather", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES,
						Set.of(Color.LILAC), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.STRING)
		), new ItemStack(Items.FEATHER, 1)
		));

		addRecipe("leather", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES,
						Set.of(Color.LILAC), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.ROTTEN_FLESH),
				Ingredient.ofItems(Items.ROTTEN_FLESH),
				Ingredient.ofItems(Items.ROTTEN_FLESH),
				Ingredient.ofItems(Items.ROTTEN_FLESH)
		), new ItemStack(Items.LEATHER, 1)
		));

		addRecipe("leather_2", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES,
						Set.of(Color.LILAC), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.WHEAT),
				Ingredient.ofItems(Items.STRING),
				Ingredient.ofItems(Items.RABBIT_HIDE)
		), new ItemStack(Items.LEATHER, 1)
		));

		addRecipe("rabbit_hide", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES,
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.LEATHER)
		), new ItemStack(Items.RABBIT_HIDE, 2)
		));

		addRecipe("rabbit_foot", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), BRILLIANT_AND_CANDESCENT,
						Set.of(Color.TURQUOISE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Items.LEATHER),
				Ingredient.ofItems(Items.RABBIT_HIDE),
				Ingredient.ofItems(CeruleanItems.OXIDATION_POTION),
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT),
				Ingredient.ofItems(CeruleanItems.OXIDIZED_CARROT),
				Ingredient.ofItems(CeruleanItems.GLITTER)
		), new ItemStack(Items.RABBIT_FOOT, 1)
		));

		addRecipe("ink_sac", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES,
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.BLACK_DYE),
				Ingredient.ofItems(Items.LEATHER)
		), new ItemStack(Items.INK_SAC, 2)
		));

		addRecipe("bonemeal_extra", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT,
						Set.of(Color.ROSE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Items.BONE)
		), new ItemStack(Items.BONE_MEAL, 6)
		));

		addRecipe("bonemeal", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.BONE)
		), new ItemStack(Items.BONE_MEAL, 4)
		));

        addRecipe("bone", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(Items.BONE_MEAL),
                Ingredient.ofItems(Items.BONE_MEAL),
                Ingredient.ofItems(Items.BONE_MEAL),
                Ingredient.ofItems(CeruleanItems.PATINA)
        ), new ItemStack(Items.BONE, 1)
        ));

        addRecipe("turtle_scute", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES
                ), 40, List.of(
                Ingredient.ofItems(Items.LIME_DYE),
                Ingredient.ofItems(Items.LIME_DYE),
                Ingredient.ofItems(Items.WHEAT_SEEDS),
                Ingredient.ofItems(Items.PAPER)
        ), new ItemStack(Items.TURTLE_SCUTE, 1)
        ));

        addRecipe("glowstone_dust", new InspirationBrushRecipe.Enlightened(
                CanvasRequirements.of(
                        Set.of(Color.ASH), BRILLIANT_AND_CANDESCENT
                ), 40, List.of(
                Ingredient.ofItems(Items.GUNPOWDER),
                Ingredient.ofItems(Items.GLOWSTONE)
        ), new ItemStack(Items.GLOWSTONE_DUST, 4), false, 14
        ));

        addRecipe("glowstone", new InspirationBrushRecipe.Enlightened(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT
                ), 40, List.of(
                Ingredient.ofItems(Items.GUNPOWDER),
                Ingredient.ofItems(Items.GLOWSTONE_DUST),
                Ingredient.ofItems(Items.GLOWSTONE_DUST)
        ), new ItemStack(Items.GLOWSTONE, 1), false, 14
        ));

        addRecipe("sea_lantern", new InspirationBrushRecipe.Enlightened(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), BRILLIANT_AND_CANDESCENT
                ), 40, List.of(
                Ingredient.ofItems(Items.PRISMARINE_SHARD),
                Ingredient.ofItems(Items.PRISMARINE_CRYSTALS)
        ), new ItemStack(Items.SEA_LANTERN, 1), false, 13
        ));

		addRecipe("phantom_membrane", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES,
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Items.BONE_MEAL),
				Ingredient.ofItems(Items.BONE_MEAL),
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(CeruleanItems.BREADCRUMBS),
				Ingredient.ofItems(CeruleanBlocks.LUNARIUM)
		), new ItemStack(Items.PHANTOM_MEMBRANE)
		));

		addRecipe("name_tag", new DecayBrushRecipe.FadingBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Items.STRING),
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT)
		), new ItemStack(Items.NAME_TAG, 1)
		));

		addRecipe("clay", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES,
						Set.of(Color.ROSE), ALL_BRIGHTNESSES
				), 40, List.of(
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.CLAY_BALL, 2)
		));

		addRecipe("red_sand", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND)
		), new ItemStack(Blocks.RED_SAND, 1)
		));

		addRecipe("iron_nugget_filtering", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM,
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND),
				Ingredient.ofItems(Blocks.SAND)
		), new ItemStack(Items.IRON_NUGGET, 1)
		));

		// There's no copper nugget so this'll have to suffice
		addRecipe("copper_ingot_filtering", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM,
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.PATINA),
				Ingredient.ofItems(CeruleanItems.PATINA),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.COPPER_INGOT, 1)
		));

		addRecipe("gold_nugget_filtering", new InspirationBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ROSE), BRILLIANT_AND_CANDESCENT,
						Set.of(Color.CHARTREUSE), BRILLIANT_AND_CANDESCENT
				), 40, List.of(
				Ingredient.ofItems(Blocks.RED_SAND),
				Ingredient.ofItems(Blocks.RED_SAND),
				Ingredient.ofItems(Blocks.RED_SAND),
				Ingredient.ofItems(Blocks.RED_SAND)
		), new ItemStack(Items.GOLD_NUGGET, 1)
		));

		addRecipe("brownie", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(Items.BROWN_DYE),
				Ingredient.ofItems(Items.BROWN_DYE),
				Ingredient.ofItems(Items.BROWN_DYE),
				Ingredient.ofItems(Items.BROWN_DYE)
		), new ItemStack(CeruleanItems.BROWNIE, 1)
		));

		addRecipe("blueprint", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT, Brightness.CANDESCENT, Brightness.INNOCUOUS)
				), 40, List.of(
				Ingredient.ofItems(Items.PAPER),
				Ingredient.ofItems(Items.PAPER)
		), new ItemStack(CeruleanItems.BLUEPRINT, 1)
		));

		addRecipe("strainer", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
				Ingredient.ofItems(CeruleanBlocks.CORAL)
		), new ItemStack(CeruleanItems.CORAL_STRAINER, 1)
		));

        addRecipe("invert_strainer", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 40, List.of(
                Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
                Ingredient.ofItems(CeruleanItems.DUCTILE_ROD),
                Ingredient.ofItems(CeruleanBlocks.INVERT_CORAL)
        ), new ItemStack(CeruleanItems.INVERT_CORAL_STRAINER, 1)
        ));

		addRecipe("triode", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanBlocks.CORAL),
				Ingredient.ofItems(Items.GLASS_PANE),
				Ingredient.ofItems(Items.GLASS_PANE)
		), new ItemStack(CeruleanItems.TRIODE, 2)
		));

		addRecipe("invert_triode", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanBlocks.INVERT_CORAL),
				Ingredient.ofItems(Items.GLASS_PANE),
				Ingredient.ofItems(Items.GLASS_PANE)
		), new ItemStack(CeruleanItems.INVERT_TRIODE, 2)
		));

        addRecipe("invert_coral", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), Set.of(Brightness.BRILLIANT, Brightness.CANDESCENT, Brightness.INNOCUOUS)
                ), 40, List.of(
                Ingredient.ofItems(CeruleanBlocks.CORAL)
        ), new ItemStack(CeruleanBlocks.INVERT_CORAL, 1)
        ));

		addRecipe("item_inductor", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT),
				Ingredient.ofItems(CeruleanItems.DUCTILE_INGOT),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS)
		), new ItemStack(CeruleanBlocks.ITEM_INDUCTOR, 1)
		));

		addRecipe("item_expeller", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 40, List.of(
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
				Ingredient.ofItems(CeruleanItems.LUSTROUS_INGOT),
				Ingredient.ofItems(CeruleanItems.GLASS_LENS)
		), new ItemStack(CeruleanBlocks.ITEM_EXPELLER, 1)
		));

		addRecipe("honeycomb", new GluttonyStadiumBrushRecipe(
			CanvasRequirements.of(
					Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
			), Blocks.HONEY_BLOCK, 3, List.of(
				Ingredient.ofItems(Items.BOWL)
			), new ItemStack(Items.HONEYCOMB, 1)
		));

		addRecipe("gossip", new GossipBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
				)
		));

		addRecipe("steadfast_resolve", new SteadfastResolveBrushRecipe(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
				)
		));

        addRecipe("topiary", new TopiaryBrushRecipe(
                CanvasRequirements.of(CeruleanBlocks.CRUSHED_HALITE_BLOCK, Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM)
        ));

		// start simple color changing
		addRecipe("lily_of_the_valley_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.LILY_OF_THE_VALLEY, Blocks.POTTED_LILY_OF_THE_VALLEY), Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.LILY_OF_THE_VALLEY,
			Color.LILAC,
			0f
		));
		addRecipe("dandelion_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.DANDELION, Blocks.POTTED_DANDELION), Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.DANDELION,
			Color.CHARTREUSE,
			0f
		));
		addRecipe("rose_bush_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Blocks.ROSE_BUSH, Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.ROSE_BUSH,
			Color.ROSE,
			0f
		));
		addRecipe("allium_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.ALLIUM, Blocks.POTTED_ALLIUM), Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.ALLIUM,
			Color.VIRIDIAN,
			0f
		));
		addRecipe("blue_orchid_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.BLUE_ORCHID, Blocks.POTTED_BLUE_ORCHID), Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.BLUE_ORCHID,
			Color.TURQUOISE,
			0f
		));
		addRecipe("cornflower_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.CORNFLOWER, Blocks.POTTED_CORNFLOWER), Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.CORNFLOWER,
			Color.CERULEAN,
			0f
		));
		addRecipe("azure_bluet_filtering", new AgoraphobicGardeningBrushRecipe(
			CanvasRequirements.of(Set.of(Blocks.AZURE_BLUET, Blocks.POTTED_AZURE_BLUET), Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM),
			Blocks.AZURE_BLUET,
			Color.ASH,
			0f
		));
		// end simple color changing
		addRecipe("berry_flavoring", new BerryFlavoringBrushRecipe());
		addRecipe("berry_pie_flavoring", new BerryPieFlavoringBrushRecipe());
		addRecipe("bevvy_tasting", new BevvyTastingBrushRecipe());
		addRecipe("manifestation", new ManifestationBrushRecipe());
		addRecipe("anxiety_manifestation", new AnxietyManifestationBrushRecipe());
		addRecipe("cindering_afterglow", new CinderingAfterglowBrushRecipe(CanvasRequirements.of(
			Blocks.CAMPFIRE,
			ALL_COLORS,
			ALL_BRIGHTNESSES_EXCEPT_BRILLIANT
		), false));
		addRecipe("cindering_afterglow_twice", new CinderingAfterglowBrushRecipe(CanvasRequirements.of(
			Blocks.SOUL_CAMPFIRE,
			ALL_COLORS,
			Set.of(Brightness.DIM)
		), true));

		ServerLifecycleEvents.SERVER_STARTING.register(s -> {
			registerModded();
		});

        // Done at the very end to prefer the other recipes first

        addRecipe("empathy_stress", new EmpathyBrushRecipe(
                CanvasRequirements.of(
                        ALL_COLORS, ALL_BRIGHTNESSES
                ), false
        ));

        addRecipe("empathy_relief", new EmpathyBrushRecipe(
                CanvasRequirements.of(
                        CeruleanBlocks.ADDRESS_PLAQUE,
                        ALL_COLORS, ALL_BRIGHTNESSES
                ), true
        ));
	}

	private static void inkyBricks() {
		addRecipe("inky_bricks", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SPACEBRICKS)
		), new ItemStack(CeruleanBlocks.INKY_BRICKS, 1)
		));

		addRecipe("inky_brick_stairs", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SPACEBRICK_STAIRS)
		), new ItemStack(CeruleanBlocks.INKY_BRICK_STAIRS, 1)
		));

		addRecipe("inky_brick_slab", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SPACEBRICK_SLAB)
		), new ItemStack(CeruleanBlocks.INKY_BRICK_SLAB, 1)
		));

		addRecipe("inky_brick_wall", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SPACEBRICK_WALL)
		), new ItemStack(CeruleanBlocks.INKY_BRICK_WALL, 1)
		));

		addRecipe("polished_inky_bricks", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.POLISHED_SPACEROCK)
		), new ItemStack(CeruleanBlocks.POLISHED_INKY_BRICKS, 1)
		));

		addRecipe("chiseled_inky_bricks", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.CHISELED_SPACEROCK)
		), new ItemStack(CeruleanBlocks.CHISELED_INKY_BRICKS, 1)
		));

		addRecipe("smooth_inky_bricks", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SMOOTH_SPACEROCK)
		), new ItemStack(CeruleanBlocks.SMOOTH_INKY_BRICKS, 1)
		));

		addRecipe("inky_brick_pillar", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ASH), ALL_BRIGHTNESSES
				), 20, List.of(
				Ingredient.ofItems(CeruleanBlocks.SPACEROCK_PILLAR)
		), new ItemStack(CeruleanBlocks.INKY_BRICK_PILLAR, 1)
		));
	}

	private static void toolRecipes() {
		addRecipe("fuchsia_sword", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_SWORD)
		), new ItemStack(CeruleanItems.FUCHSIA_SWORD)
		));

		addRecipe("fuchsia_pickaxe", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_PICKAXE)
		), new ItemStack(CeruleanItems.FUCHSIA_PICKAXE)
		));

		addRecipe("fuchsia_axe", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_AXE)
		), new ItemStack(CeruleanItems.FUCHSIA_AXE)
		));

		addRecipe("fuchsia_shovel", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_SHOVEL)
		), new ItemStack(CeruleanItems.FUCHSIA_SHOVEL)
		));

		addRecipe("fuchsia_hoe", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 60, List.of(
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(CeruleanItems.FUCHSIA_INGOT),
				Ingredient.ofItems(Items.IRON_HOE)
		), new ItemStack(CeruleanItems.FUCHSIA_HOE)
		));
	}

    private static void armorRecipes() {
        // chain mail

        addRecipe("chainmail_helmet", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(Items.IRON_HELMET),
                Ingredient.ofItems(Items.CHAIN),
                Ingredient.ofItems(CeruleanItems.STAMP)
                ), new ItemStack(Items.CHAINMAIL_HELMET)
        ));

        addRecipe("chainmail_chestplate", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(Items.IRON_CHESTPLATE),
                Ingredient.ofItems(Items.CHAIN),
                Ingredient.ofItems(CeruleanItems.STAMP)
        ), new ItemStack(Items.CHAINMAIL_CHESTPLATE)
        ));

        addRecipe("chainmail_leggings", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(Items.IRON_LEGGINGS),
                Ingredient.ofItems(Items.CHAIN),
                Ingredient.ofItems(CeruleanItems.STAMP)
        ), new ItemStack(Items.CHAINMAIL_LEGGINGS)
        ));

        addRecipe("chainmail_boots", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 60, List.of(
                Ingredient.ofItems(Items.IRON_BOOTS),
                Ingredient.ofItems(Items.CHAIN),
                Ingredient.ofItems(CeruleanItems.STAMP)
        ), new ItemStack(Items.CHAINMAIL_BOOTS)
        ));
    }

    private static void petrichorRecipes() {
        addRecipe("petrichor_sg", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 8
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS),
                Ingredient.ofItems(CeruleanBlocks.SKYGRASS)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));

        addRecipe("petrichor_co", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 4
                Ingredient.ofItems(CeruleanBlocks.CORAL),
                Ingredient.ofItems(CeruleanBlocks.CORAL),
                Ingredient.ofItems(CeruleanBlocks.CORAL),
                Ingredient.ofItems(CeruleanBlocks.CORAL)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));

        addRecipe("petrichor_lu", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 4
                Ingredient.ofItems(CeruleanBlocks.LUNARIUM),
                Ingredient.ofItems(CeruleanBlocks.LUNARIUM),
                Ingredient.ofItems(CeruleanBlocks.LUNARIUM),
                Ingredient.ofItems(CeruleanBlocks.LUNARIUM)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));

        addRecipe("petrichor_sp", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 4
                Ingredient.ofItems(CeruleanBlocks.SPARKLESSBLOSSOM),
                Ingredient.ofItems(CeruleanBlocks.SPARKLESSBLOSSOM),
                Ingredient.ofItems(CeruleanBlocks.SPARKLESSBLOSSOM),
                Ingredient.ofItems(CeruleanBlocks.SPARKLESSBLOSSOM)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));

        addRecipe("petrichor_bl", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 2
                Ingredient.ofItems(CeruleanBlocks.BLUESHADE),
                Ingredient.ofItems(CeruleanBlocks.BLUESHADE)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));

        addRecipe("petrichor_st", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                // 2
                Ingredient.ofItems(CeruleanBlocks.STARBLOOM),
                Ingredient.ofItems(CeruleanBlocks.STARBLOOM)
        ), new ItemStack(CeruleanItems.PETRICHOR)
        ));
    }

    private static void citronFlowerRecipes() {
        addRecipe("citron_ab", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.AZURE_BLUET)
        ));

        addRecipe("citron_al", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.ALLIUM)
        ));

        addRecipe("citron_bo", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.BLUE_ORCHID)
        ));

        addRecipe("citron_cf", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.CORNFLOWER)
        ));

        addRecipe("citron_lv", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.LILY_OF_THE_VALLEY)
        ));

        addRecipe("citron_rb", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.ROSE_BUSH)
        ));

        addRecipe("citron_da", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON)
        ), new ItemStack(Items.DANDELION)
        ));


        addRecipe("citron_br", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ROSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.BEETROOT)
        ));

        addRecipe("citron_nw", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CERULEAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.NETHER_WART)
        ));

        addRecipe("citron_wh", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.WHEAT_SEEDS)
        ));

        addRecipe("citron_kp", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.ASH), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.KELP)
        ));

        addRecipe("citron_po", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.LILAC), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.POTATO)
        ));

        addRecipe("citron_ba", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.TURQUOISE), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.BAMBOO)
        ));

        addRecipe("citron_ca", new InspirationBrushRecipe.Uninspired(
                CanvasRequirements.of(
                        Set.of(Color.VIRIDIAN), ALL_BRIGHTNESSES_EXCEPT_DIM
                ), 30, List.of(
                Ingredient.ofItems(CeruleanItems.PETRICHOR),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.CITRON),
                Ingredient.ofItems(CeruleanItems.GLITTER)
        ), new ItemStack(Items.CARROT)
        ));
    }

	private static void saplingRecipes() {
		addRecipe("sapling_oak", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.OAK_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.OAK_SAPLING)
		));

		addRecipe("sapling_birch", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.BIRCH_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.BIRCH_SAPLING)
		));

		addRecipe("sapling_spruce", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.SPRUCE_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.SPRUCE_SAPLING)
		));

		addRecipe("sapling_jungle", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.JUNGLE_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.JUNGLE_SAPLING)
		));

		addRecipe("sapling_acacia", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.ACACIA_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.ACACIA_SAPLING)
		));
		addRecipe("sapling_dark_oak", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.DARK_OAK_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.DARK_OAK_SAPLING)
		));
		addRecipe("sapling_cherry", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.CHERRY_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.CHERRY_SAPLING)
		));
		addRecipe("sapling_mangrove", new InspirationBrushRecipe.Uninspired(
				CanvasRequirements.of(
						Set.of(Color.CHARTREUSE), ALL_BRIGHTNESSES_EXCEPT_DIM
				), 30, List.of(
				Ingredient.ofItems(Items.MANGROVE_PLANKS),
				Ingredient.ofItems(CeruleanItems.CRUSHED_HALITE)
		), new ItemStack(Items.MANGROVE_PROPAGULE)
		));
	}

	public static void addRecipe(String path, BrushRecipe recipe) {
		path = "/" + path;
		Identifier id = Cerulean.id(path);
		if (BY_ID.containsKey(id)) {
			throw new IllegalArgumentException("Brush recipe " + id + " is already registered!");
		}
		BY_ID.put(id, recipe);
		GET_ID.put(recipe, id);
		switch (recipe.getRequiredFlowInputs()) {
			case 1 -> SOLO_RECIPES.add(recipe);
			case 2 -> DUAL_RECIPES.add(recipe);
			default -> throw new UnsupportedOperationException("Only solo and dual brush recipes are supported");
		}
	}

	public static BrushRecipe getFirstValid(PigmentInventory inventory) {
		List<BrushRecipe> checked;
		if (inventory.opposing.empty()) {
			checked = SOLO_RECIPES;
		} else {
			checked = DUAL_RECIPES;
		}
		for (BrushRecipe recipe : checked) {
			if (recipe.matches(inventory.asInput(), inventory.world)) {
				return recipe;
			}
		}
		return null;
	}

	private static boolean registeredModded = false;
	public static void registerModded() {
		if (registeredModded) {
			return;
		}

		registeredModded = true;

		if (FabricLoader.getInstance().isModLoaded("pastel")) {
			PastelBrushRecipes.init();
		}
		if (FabricLoader.getInstance().isModLoaded("spectrum")) {
			SpectrumBrushRecipes.init();
		}
	}
}
