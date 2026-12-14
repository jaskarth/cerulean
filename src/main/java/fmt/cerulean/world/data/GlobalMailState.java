package fmt.cerulean.world.data;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.nbt.NbtList;
import net.minecraft.registry.RegistryWrapper.WrapperLookup;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.PersistentState;

import java.util.*;

public class GlobalMailState extends PersistentState {
	private final List<ItemStack> lostAndFound = new ArrayList<>();

	@Override
	public NbtCompound writeNbt(NbtCompound nbt, WrapperLookup registryLookup) {
        NbtCompound data = new NbtCompound();

        NbtList list = new NbtList();

        for (ItemStack stack : lostAndFound) {
            if (stack.isEmpty()) {
                continue;
            }
            list.add(stack.encodeAllowEmpty(registryLookup));
        }

        data.put("LostAndFound", list);
        nbt.put("Data", data);
		return nbt;
	}

	public static GlobalMailState readNbt(NbtCompound nbt, WrapperLookup registryLookup) {
		GlobalMailState state = new GlobalMailState();

        NbtCompound data = nbt.getCompound("Data");

        state.lostAndFound.clear();

        for (NbtElement el : data.getList("LostAndFound", NbtElement.COMPOUND_TYPE)) {
            ItemStack stack = ItemStack.fromNbtOrEmpty(registryLookup, (NbtCompound) el);
            state.lostAndFound.add(stack);
        }

		return state;
	}

    public Optional<ItemStack> getFromLostAndFound(Random random) {
        if (lostAndFound.isEmpty()) {
            return Optional.empty();
        }

        markDirty();
        return Optional.ofNullable(lostAndFound.remove(random.nextInt(lostAndFound.size())));
    }

    public void addToLostAndFound(ItemStack stack) {
        if (stack.isEmpty()) {
            return;
        }

        for (int i = 0; i < stack.getCount(); i++) {
            lostAndFound.add(stack.copyWithCount(1));
        }
        markDirty();
    }

	public static GlobalMailState get(ServerWorld world) {
		world = world.getServer().getOverworld();

		return world.getPersistentStateManager().getOrCreate(
				new Type<>(
						() -> new GlobalMailState(),
						(nbt, wrapper) -> readNbt(nbt, wrapper),
						// Fabric API handles null datafix types
						null
				),
				"cerulean_global_mail_state");
	}
}
