package fmt.cerulean.flow.recipe;

import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;

public class GluttonyStadiumBrushRecipe implements BrushRecipe {
	public final Block block;
	public final int chance;
	public final CanvasRequirements canvas;
	public final List<Ingredient> input;
	public final ItemStack output;
	
	public GluttonyStadiumBrushRecipe(CanvasRequirements canvas, Block block, int chance, List<Ingredient> ingredients, ItemStack output) {
		this.block = block;
		this.chance = chance;
		this.canvas = canvas;
		this.input = ingredients;
		this.output = output;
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
		BlockState state = inventory.world.getBlockState(inventory.pos);

		return canvas.canCraft(inventory.world, inventory.pos, inventory.flow) && state.isOf(block) && inventory.containsAll(input);
	}

	@Override
	public void craft(PigmentInventory inventory) {
		if (inventory.world.random.nextInt(100) < chance) {
			inventory.world.setBlockState(inventory.pos, Blocks.AIR.getDefaultState());
		}
		for (Ingredient i : input) {
			inventory.killItems(i, 1);
		}
		inventory.spawnResult(output.copy());
	}
}
