package fmt.cerulean.flow.recipe;

import java.util.Optional;
import java.util.Set;

import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.item.HoneycombItem;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;

public class SteadfastResolveBrushRecipe implements BrushRecipe {
	public final CanvasRequirements canvas;

	public SteadfastResolveBrushRecipe(CanvasRequirements canvas) {
		this.canvas = canvas;
	}

	@Override
	public int getCraftTime() {
		return 12;
	}

	@Override
	public int getRequiredFlowInputs() {
		return 1;
	}

	@Override
	public boolean canCraft(PigmentInventory inventory) {
		if (canvas.canCraft(inventory.world, inventory.pos, inventory.flow) && inventory.containsAny(Set.of(Items.HONEYCOMB))) {
			World world = inventory.world;
			BlockPos origin = inventory.pos;
			for (int i = 1; i < 5; i++) {
				BlockPos pos = origin.offset(inventory.direction, i);
				BlockState state = world.getBlockState(pos);
				BlockEntity be = world.getBlockEntity(pos);
				Optional<BlockState> opt = HoneycombItem.getWaxedState(state);
				if (be instanceof SignBlockEntity sbe && !sbe.isWaxed()) {
					return true;
				} else if (opt.isPresent()) {
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public void craft(PigmentInventory inventory) {
		inventory.removeItem(Items.HONEYCOMB, 1);
		World world = inventory.world;
		BlockPos origin = inventory.pos;
		for (int i = 1; i < 5; i++) {
			BlockPos pos = origin.offset(inventory.direction, i);
			BlockState state = world.getBlockState(pos);
			BlockEntity be = world.getBlockEntity(pos);
			Optional<BlockState> opt = HoneycombItem.getWaxedState(state);
			if (be instanceof SignBlockEntity sbe && !sbe.isWaxed()) {
				sbe.setWaxed(true);
				world.syncWorldEvent(WorldEvents.BLOCK_WAXED, pos, 0);
				return;
			} else if (opt.isPresent()) {
				world.setBlockState(pos, opt.get());
				world.syncWorldEvent(WorldEvents.BLOCK_WAXED, pos, 0);
				return;
			}
		}
	}
}
