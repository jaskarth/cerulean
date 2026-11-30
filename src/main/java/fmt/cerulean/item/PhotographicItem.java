package fmt.cerulean.item;

import fmt.cerulean.flow.FlowResource;
import fmt.cerulean.item.component.ColorTriplex;
import fmt.cerulean.item.component.PhotoComponent;
import fmt.cerulean.registry.CeruleanItemComponents;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class PhotographicItem extends GlitterItem {
    public PhotographicItem(Settings settings) {
        super(settings);
    }

    @Override
	public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
		PhotoComponent photo = stack.get(CeruleanItemComponents.PHOTO);
		if (photo != null) {
			if (photo.id() == -1) {
				tooltip.add(Text.literal(Formatting.DARK_GRAY + "Photo #" + Formatting.OBFUSCATED + photo.id()));
			} else {
				tooltip.add(Text.literal(Formatting.DARK_GRAY + "Photo #" + photo.id()));
			}
		}

		super.appendTooltip(stack, context, tooltip, type);
	}

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 1200;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        return ItemUsage.consumeHeldItem(world, user, hand);
    }
}
