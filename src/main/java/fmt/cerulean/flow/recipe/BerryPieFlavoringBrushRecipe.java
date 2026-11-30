package fmt.cerulean.flow.recipe;

import fmt.cerulean.block.PipeBlock;
import fmt.cerulean.block.entity.PipeBlockEntity;
import fmt.cerulean.item.BerryItem;
import fmt.cerulean.item.BerryPieItem;
import fmt.cerulean.registry.CeruleanItemComponents;
import fmt.cerulean.registry.CeruleanItems;
import net.minecraft.block.BlockState;

public class BerryPieFlavoringBrushRecipe implements BrushRecipe {

	@Override
	public int getRequiredFlowInputs() {
		return 1;
	}

	@Override
	public int getCraftTime() {
		return 12;
	}

	@Override
	public boolean canCraft(PigmentInventory inventory) {
		if (inventory.containsAny(s -> s.isOf(CeruleanItems.BERRY_PIE) && s.get(CeruleanItemComponents.FLOW_AMOUNT) == null) && inventory.opposing.empty()) {
			return true;
		}
		return false;
	}

	@Override
	public void craft(PigmentInventory inventory) {
		inventory.removeItem(CeruleanItems.BERRY_PIE, 1);
        BlockState state = inventory.world.getBlockState(inventory.pos.offset(inventory.direction.getOpposite()));
        inventory.spawnResult(BerryPieItem.fromFlow(inventory.flow, PipeBlockEntity.getConnectionCount(state), PipeBlock.isEfficient(state)));
	}
}
