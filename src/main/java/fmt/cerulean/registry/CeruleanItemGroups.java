package fmt.cerulean.registry;

import fmt.cerulean.Cerulean;
import fmt.cerulean.flow.FlowResource;
import fmt.cerulean.flow.FlowResources;
import fmt.cerulean.fluid.CanisterFluidType;
import fmt.cerulean.item.CanisterItem;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.Set;

public class CeruleanItemGroups {
	private static final Set<String> EXCLUDED = Set.of(
			"mimic", "inky_void", "faux", "mirage", "brush", "overlay", "ancient_photograph", "island_seed", "facade"
	);

	public static void init() {
		Registry.register(Registries.ITEM_GROUP, Cerulean.id("cerulean"), FabricItemGroup.builder()
				.displayName(Text.translatable("cerulean.group"))
				.icon(() -> new ItemStack(CeruleanItems.STARS.get(FlowResources.star(FlowResource.Color.CERULEAN, FlowResource.Brightness.BRILLIANT))))
				.entries((ctx, e) -> {
                    ItemStack painting = new ItemStack(Items.PAINTING);
                    NbtCompound nbt = new NbtCompound();
                    nbt.putString("variant", "cerulean:dreams");
                    nbt.putString("id", "minecraft:painting");
                    painting.set(DataComponentTypes.ENTITY_DATA, NbtComponent.of(nbt));
                    e.add(painting);

					for (RegistryEntry<Item> entry : Registries.ITEM.getIndexedEntries()) {
						Identifier id = entry.getKey().get().getValue();
						if (id.getNamespace().equals(Cerulean.ID) && !EXCLUDED.contains(id.getPath())) {
							e.add(new ItemStack(Registries.ITEM.get(id)));

                            // Add canisters for all fluids
                            if (entry.value() == CeruleanItems.CANISTER) {
                                for (CanisterFluidType type : CanisterFluidType.values()) {
                                    if (type == CanisterFluidType.EMPTY) {
                                        continue;
                                    }

                                    ItemStack stack = new ItemStack(Registries.ITEM.get(id));
                                    stack.set(CeruleanItemComponents.FLUID_TYPE, type);
                                    stack.set(CeruleanItemComponents.FLUID_AMOUNT, CanisterItem.FLUID_MAX);
                                    e.add(stack);
                                }
                            }
						}
					}
				}).build()
		);
	}
}
