package fmt.cerulean.flow.recipe;

import fmt.cerulean.block.BlueshadeBlock;
import fmt.cerulean.block.StarbloomBlock;
import fmt.cerulean.registry.CeruleanBlocks;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.state.property.IntProperty;

import java.util.List;

public class DecayBrushRecipe extends InspirationBrushRecipe.Uninspired {
    private final Block block;
    private final IntProperty property;

    public DecayBrushRecipe(Block block, IntProperty property, CanvasRequirements canvas, int time, List<Ingredient> input, ItemStack output) {
        super(canvas, time, input, output);
        this.block = block;
        this.property = property;
    }

    public static class UmbralBrushRecipe extends DecayBrushRecipe {
        public UmbralBrushRecipe(CanvasRequirements canvas, int time, List<Ingredient> input, ItemStack output) {
            super(CeruleanBlocks.STARBLOOM, StarbloomBlock.PETALS, canvas, time, input, output);
        }
    }

    public static class FadingBrushRecipe extends DecayBrushRecipe {
        public FadingBrushRecipe(CanvasRequirements canvas, int time, List<Ingredient> input, ItemStack output) {
            super(CeruleanBlocks.BLUESHADE, BlueshadeBlock.SATURATION, canvas, time, input, output);
        }
    }

    @Override
    public boolean canCraft(PigmentInventory inventory) {
        BlockState state = inventory.world.getBlockState(inventory.pos);

        return super.canCraft(inventory) && state.isOf(block) && state.get(property) > 0;
    }

    @Override
    public void craft(PigmentInventory inventory) {
        super.craft(inventory);

        BlockState state = inventory.world.getBlockState(inventory.pos);
        if (inventory.world.random.nextInt(5) == 0) {
            inventory.world.setBlockState(inventory.pos, state.with(property, state.get(property) - 1));
        }
    }
}
