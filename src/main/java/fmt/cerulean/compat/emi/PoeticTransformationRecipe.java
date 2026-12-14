package fmt.cerulean.compat.emi;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.recipe.EmiRecipeCategory;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import fmt.cerulean.registry.CeruleanItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class PoeticTransformationRecipe extends BasicEmiRecipe {
    public final List<OrderedText> info;

    public PoeticTransformationRecipe(Identifier id, EmiStack input, EmiStack output, Text info) {
        super(CeruleanEmiPlugin.POETIC_TRANSFORMATION,id, 100, 39 + (EmiBrushRecipe.split(info).size() * 12));
        inputs.add(input);
        outputs.add(output);
        this.info = EmiBrushRecipe.split(info);
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        int cx = getDisplayWidth() / 2 - 9;
        widgets.addSlot(EmiIngredient.of(ItemTags.SIGNS), cx, 0);

        widgets.addTexture(EmiTexture.EMPTY_ARROW, cx - 4, 18 + 1);
        widgets.addSlot(inputs.get(0), cx - 30, 18);
        widgets.addSlot(outputs.get(0), cx + 28, 18);

        MinecraftClient client = MinecraftClient.getInstance();
        int y = 39;
        for (OrderedText i : info) {
            int tw = client.textRenderer.getWidth(i);
            widgets.addText(i, (getDisplayWidth() - tw) / 2, y, 0xFFFFFFFF, true);
            y += 12;
        }
    }
}
