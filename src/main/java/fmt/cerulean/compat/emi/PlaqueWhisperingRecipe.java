package fmt.cerulean.compat.emi;

import dev.emi.emi.api.recipe.BasicEmiRecipe;
import dev.emi.emi.api.render.EmiTexture;
import dev.emi.emi.api.stack.EmiIngredient;
import dev.emi.emi.api.stack.EmiStack;
import dev.emi.emi.api.widget.WidgetHolder;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.world.CeruleanDimensions;
import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.text.OrderedText;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class PlaqueWhisperingRecipe extends BasicEmiRecipe {

    public PlaqueWhisperingRecipe(Identifier id) {
        super(CeruleanEmiPlugin.PLAQUE_WHISPERING,id, 100, 32 + (2 * 12));
    }

    @Override
    public void addWidgets(WidgetHolder widgets) {
        int cx = getDisplayWidth() / 2 - 9;
        widgets.addSlot(EmiStack.of(CeruleanBlocks.DECORATIVE_PLAQUE), cx, 0);

        MinecraftClient client = MinecraftClient.getInstance();

        Text text;
        if (client.world.getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES)) {
            text = Text.translatable("info.cerulean.plaque.corrected");
        } else {
            text = Text.translatable("info.cerulean.plaque.uncorrected");
        }

        List<OrderedText> info = EmiBrushRecipe.split(text);

        int y = 21;
        for (OrderedText i : info) {
            int tw = client.textRenderer.getWidth(i);
            widgets.addText(i, (getDisplayWidth() - tw) / 2, y, 0xFFFFFFFF, true);
            y += 12;
        }
    }
}
