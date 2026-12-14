package fmt.cerulean.flow.recipe;

import com.google.common.collect.Lists;
import fmt.cerulean.block.PlaqueBlock;
import fmt.cerulean.block.entity.AddressPlaqueBlockEntity;
import fmt.cerulean.item.component.ReturnToSenderComponent;
import fmt.cerulean.registry.CeruleanItemComponents;
import fmt.cerulean.registry.CeruleanItems;
import fmt.cerulean.world.data.GlobalMailState;
import net.minecraft.item.ItemStack;
import net.minecraft.server.world.ServerWorld;

import java.util.List;
import java.util.Optional;
import java.util.Random;

public class SelfishnessBrushRecipe implements BrushRecipe {
	public CanvasRequirements canvas;

	public SelfishnessBrushRecipe(CanvasRequirements canvas) {
		this.canvas = canvas;
	}

	@Override
	public int getCraftTime() {
		return 40;
	}

	@Override
	public int getRequiredFlowInputs() {
		return 1;
	}

	@Override
	public boolean canCraft(PigmentInventory inventory) {
        if (inventory.world.getBlockEntity(inventory.pos) instanceof AddressPlaqueBlockEntity apbe) {
            if (!"Lost & Found".equals(apbe.address)) {
                return false;
            }
        }

		return canvas.canCraft(inventory.world, inventory.pos, inventory.flow) && inventory.getHeldStacks().isEmpty();
	}

	@Override
	public void craft(PigmentInventory inventory) {
        if (inventory.world.getBlockEntity(inventory.pos) instanceof AddressPlaqueBlockEntity apbe) {
            if (!"Lost & Found".equals(apbe.address)) {
                return;
            }
        }

        if (inventory.world instanceof ServerWorld serverWorld) {
            GlobalMailState state = GlobalMailState.get(serverWorld);
            Optional<ItemStack> lost = state.getFromLostAndFound(new Random(serverWorld.random.nextLong()));
            lost.ifPresent(inventory::spawnResult);
        }
	}
}
