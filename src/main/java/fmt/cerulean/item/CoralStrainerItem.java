package fmt.cerulean.item;

import fmt.cerulean.registry.CeruleanItemComponents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class CoralStrainerItem extends Item {
    private final boolean invert;

    public CoralStrainerItem(Settings settings, boolean invert) {
		super(settings);
        this.invert = invert;
    }

	@Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
		if (stack.contains(CeruleanItemComponents.ITEM_STACK)) {
			ItemStack st = stack.get(CeruleanItemComponents.ITEM_STACK);
            String s = "Straining ";
            if (invert) {
                s += "against ";
            }
            tooltip.add(Text.literal(Formatting.GRAY + s + Formatting.RESET).append(st.getName()).append(Formatting.GRAY + "..."));
		} else {
            if (invert) {
                tooltip.add(Text.of(Formatting.GRAY + "Everything...?"));
            } else {
                tooltip.add(Text.of(Formatting.GRAY + "Empty...?"));
            }
		}
	}
}
