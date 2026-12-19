package fmt.cerulean.registry;

import java.util.Map;

import com.google.common.collect.Maps;

import fmt.cerulean.Cerulean;
import fmt.cerulean.flow.FlowResource;
import fmt.cerulean.flow.FlowResource.Brightness;
import fmt.cerulean.flow.FlowResource.Color;
import fmt.cerulean.flow.FlowResources;
import fmt.cerulean.item.*;
import fmt.cerulean.util.FuchsiaToolMaterial;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class CeruleanItems {
	// Ingredients
	public static final Item GLIMMERCRUMB = register("glimmercrumb", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(8).saturationModifier(0.2f).build())
	));
	public static final Item GLITTERCRUMB = register("glittercrumb", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(6).saturationModifier(0.2f).build())
	));
	public static final Item HALITE = register("halite", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(1).saturationModifier(0.2f).snack().build())
	));
	public static final Item CRUSHED_HALITE = register("crushed_halite", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(1).saturationModifier(0.2f).snack().build())
	));
	public static final Item ROCK_CANDY = register("rock_candy", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).snack().build())
	));
	public static final Item GRANULATED_ROCK_CANDY = register("granulated_rock_candy", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(3).saturationModifier(0.8f).snack().build())
	));
	public static final Item PETRICHOR = register("petrichor", new PetrichorItem(new Item.Settings()));
	public static final Item FUCHSIA_INGOT = register("fuchsia_ingot", new Item(new Item.Settings()));
	public static final Item LUSTROUS_INGOT = register("lustrous_ingot", new Item(new Item.Settings()));
	public static final Item DUCTILE_INGOT = register("ductile_ingot", new Item(new Item.Settings()));
	public static final Item GLITTERING_COAL = register("glittering_coal", new Item(new Item.Settings()));
	public static final Item EXPOSED_COPPER_INGOT = register("exposed_copper_ingot", new Item(new Item.Settings()));
	public static final Item WEATHERED_COPPER_INGOT = register("weathered_copper_ingot", new Item(new Item.Settings()));
	public static final Item OXIDIZED_COPPER_INGOT = register("oxidized_copper_ingot", new Item(new Item.Settings()));
	public static final Item GLASS_LENS = register("glass_lens", new Item(new Item.Settings()));
	public static final Item DUCTILE_ROD = register("ductile_rod", new AliasedBlockItem(CeruleanBlocks.PLANTED_STICK, new Item.Settings()));
    public static final Item PLANTED_ROCK_CANDY = register("planted_rock_candy", new AliasedBlockItem(CeruleanBlocks.ROCK_CANDY, new Item.Settings()));
	public static final Item UNINITIATED_GLITTER = register("uninitiated_glitter", new GlitterItem(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(2).saturationModifier(0.2f).snack().build())
	));
	public static final Item IMBIBED_GLITTER = register("imbibed_glitter", new GlitterItem(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(3).saturationModifier(0.2f).snack().build())
	));
	public static final Item AWAKENED_GLITTER = register("awakened_glitter", new GlitterItem(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(3).saturationModifier(0.2f).snack().build())
	));
	public static final Item GLITTER = register("glitter", new GlitterItem(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(4).saturationModifier(0.2f).snack().build())
	));
	public static final Item PATINA = register("patina", new Item(new Item.Settings()));
	public static final Item ABERRANT_WAX = register("aberrant_wax", new AberrantWaxItem(new Item.Settings()));
	// Food
	public static final Item BERRIES = register("berries", new BerryItem(CeruleanBlocks.REEDS, new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(4).saturationModifier(0.1f).alwaysEdible().build())
	));
    public static final Item BERRY_PIE = register("berry_pie", new BerryPieItem(new Item.Settings()
            .food(new FoodComponent.Builder().nutrition(8).saturationModifier(0.75f).alwaysEdible().build())
    ));
	public static final Item KEY_LIME_PIE = register("key_lime_pie", new BerryPieItem(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(20).saturationModifier(1.0f)
					.statusEffect(new StatusEffectInstance(StatusEffects.SATURATION, 1800, 0), 1.0f)
					.statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 1200, 2), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 1800, 0), 1.0F)
					.build())
	));
	public static final Item OXIDIZED_CARROT = register("oxidized_carrot", new Item(new Item.Settings()
			.food(new FoodComponent.Builder()
					.nutrition(3)
					.saturationModifier(0.1f)
					.statusEffect(new StatusEffectInstance(StatusEffects.POISON, 400, 1), 1.0F)
					.statusEffect(new StatusEffectInstance(CeruleanStatusEffects.OXIDIZED, 400, 0), 1.0F)
					.build()
			)));
	public static final Item BREADCRUMBS = register("breadcrumbs", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(2).saturationModifier(0.2f).snack().build())
	));
	public static final Item CANDY_APPLE = register("candy_apple", new Item(new Item.Settings()
			.food(new FoodComponent.Builder()
					.nutrition(8)
					.saturationModifier(0.2f)
					.alwaysEdible()
					.statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 3600, 2), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 3600, 1), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 3600, 0), 1.0F)
					.build()
	)));
	public static final Item CLEMENTINE = register("clementine", new Item(new Item.Settings()
			.food(new FoodComponent.Builder()
					.nutrition(8)
					.saturationModifier(0.2f)
					.alwaysEdible()
					.statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.SATURATION, 100, 0), 1.0F)
					.statusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 1800, 0), 1.0F)
					.build()
			)));

    public static final Item BALL_BEARING = register("ball_bearing", new Item(new Item.Settings()
            .food(new FoodComponent.Builder()
                    .nutrition(8)
                    .saturationModifier(0.4f)
                    .alwaysEdible()
                    .statusEffect(new StatusEffectInstance(StatusEffects.SPEED, 3600, 0), 1.0F)
                    .statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 100, 0), 1.0F)
                    .statusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 3600, 0), 1.0F)
                    .build()
            )));

    public static final Item CITRON = register("citron", new AliasedBlockItem(CeruleanBlocks.SKYVINE, new Item.Settings()
            .food(new FoodComponent.Builder().nutrition(5).saturationModifier(0.2f).build())
    ));

	public static final Item BROWNIE = register("brownie", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(4).saturationModifier(0.4f).snack()
					.statusEffect(new StatusEffectInstance(StatusEffects.SATURATION, 40, 0), 0.5F)
					.build())
	));
	public static final Item HALITE_SALAD = register("halite_salad", new Item(new Item.Settings()
			.food(new FoodComponent.Builder().nutrition(6).saturationModifier(0.8f).usingConvertsTo(Items.BOWL).build())
	));
	// Tools
	public static final Item BRUSH = register("brush", new StrictBrushItem(new Item.Settings().maxCount(1)));
	public static final Item FUCHSIA_SWORD = register("fuchsia_sword", new SwordItem(FuchsiaToolMaterial.INSTANCE,  new Item.Settings()
			.attributeModifiers(SwordItem.createAttributeModifiers(FuchsiaToolMaterial.INSTANCE, 3, -2.4F))));
	public static final Item FUCHSIA_SHOVEL = register("fuchsia_shovel", new ShovelItem(FuchsiaToolMaterial.INSTANCE, new Item.Settings()
			.attributeModifiers(ShovelItem.createAttributeModifiers(FuchsiaToolMaterial.INSTANCE, 1.5F, -3.0F))));
	public static final Item FUCHSIA_PICKAXE = register("fuchsia_pickaxe", new PickaxeItem(FuchsiaToolMaterial.INSTANCE, new Item.Settings()
			.attributeModifiers(PickaxeItem.createAttributeModifiers(FuchsiaToolMaterial.INSTANCE, 1, -2.8F))));
	public static final Item FUCHSIA_AXE = register("fuchsia_axe", new AxeItem(FuchsiaToolMaterial.INSTANCE, new Item.Settings()
			.attributeModifiers(AxeItem.createAttributeModifiers(FuchsiaToolMaterial.INSTANCE, 6.0F, -3.0F))));
	public static final Item FUCHSIA_HOE = register("fuchsia_hoe", new HoeItem(FuchsiaToolMaterial.INSTANCE, new Item.Settings()
			.attributeModifiers(HoeItem.createAttributeModifiers(FuchsiaToolMaterial.INSTANCE, 0, -3.0F))));
	public static final Item CANISTER = register("canister", new CanisterItem(new Item.Settings().maxCount(1)));
    public static final Item ANAGLYPH_GLASSES = register("anaglyph_glasses", new ArmorItem(CeruleanArmorMaterials.ANAGLYPH_GLASSES, ArmorItem.Type.HELMET, new Item.Settings().maxCount(1)));
    public static final Item SWIMMING_GOGGLES = register("swimming_goggles", new ArmorItem(CeruleanArmorMaterials.SWIMMING_GOGGLES, ArmorItem.Type.HELMET, new Item.Settings().maxCount(1)));
	// Weirdo tools
	public static final Item STAMP = register("stamp", new Item(new Item.Settings()));
	public static final Item ORB = register("orb", new Item(new Item.Settings()));
	public static final Item MOVRB = register("movrb", new MovrbItem(new Item.Settings()));
	public static final Item JORB = register("jorb", new JorbItem(new Item.Settings()));
	public static final Item KORB = register("korb", new KorbItem(new Item.Settings()));
	public static final Item LORB = register("lorb", new LorbItem(new Item.Settings()));
	public static final Item EYE_OF_VENDOR = register("eye_of_vendor", new EyeOfVendorItem(new Item.Settings().maxCount(1)));
	public static final Item EYE_OF_MENDER = register("eye_of_mender", new EyeOfMenderItem(new Item.Settings().maxCount(16)));
	public static final Item EYE_OF_RETURN_TO_SENDER = register("eye_of_return_to_sender", new EyeOfReturnToSenderItem(new Item.Settings().maxCount(1)));
	public static final Item CARDS = register("cards", new CardsItem(new Item.Settings().maxCount(1)));
	public static final Item REFLECTIVE_LENS = register("reflective_lens", new ReflectiveLensItem(new Item.Settings()));
	public static final Item CAMERA = register("camera", new CameraItem(new Item.Settings().maxCount(1)));
	public static final Item FILM = register("film", new Item(new Item.Settings()));
	public static final Item PHOTONEGATIVE = register("photonegative", new PhotographicItem(new Item.Settings().maxCount(1)));
	public static final Item PHOTOGRAPH = register("photograph", new PhotographicItem(new Item.Settings()));
	public static final Item ANCIENT_PHOTOGRAPH = register("ancient_photograph", new FauxtoItem(new Item.Settings()));
	public static final Item SPARKLING_WATER = register("sparkling_water", new SparklingWaterItem(new Item.Settings()));
	public static final Item OXIDATION_POTION = register("oxidation_potion", new OxidationPotionItem(new Item.Settings()));
	public static final Item SPLASH_OXIDATION_POTION = register("splash_oxidation_potion", new SplashOxidationPotionItem(new Item.Settings()));
	public static final Item BLUEPRINT = register("blueprint", new BlueprintItem(new Item.Settings().maxDamage(256)));
	public static final Item CORAL_STRAINER = register("coral_strainer", new CoralStrainerItem(new Item.Settings().maxCount(1), false));
	public static final Item INVERT_CORAL_STRAINER = register("invert_coral_strainer", new CoralStrainerItem(new Item.Settings().maxCount(1), true));
	public static final Item TRIODE = register("triode", new Item(new Item.Settings()));
	public static final Item INVERT_TRIODE = register("invert_triode", new Item(new Item.Settings()));

	// Just for EMI
	public static final Map<FlowResource, Item> STARS = Maps.newHashMap();

	public static void init() {
		for (Color color : Color.values()) {
			for (Brightness brightness : Brightness.values()) {
				FlowResource res = FlowResources.star(color, brightness);
				Item star = register(brightness.name + "_" + color.name + "_star", new StarItem(res, new Item.Settings()));
				STARS.put(res, star);
			}
		}

		FuelRegistry.INSTANCE.add(GLITTERING_COAL, 3200);
	}

	private static Item register(String path, Item item) {
		return Registry.register(Registries.ITEM, Cerulean.id(path), item);
	}
}
