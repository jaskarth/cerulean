package fmt.cerulean.item;

import fmt.cerulean.block.entity.PipeBlockEntity;
import fmt.cerulean.flow.FlowState;
import fmt.cerulean.registry.CeruleanItemComponents;
import fmt.cerulean.registry.CeruleanItems;
import fmt.cerulean.world.CeruleanDimensions;
import net.minecraft.block.Block;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.world.World;

public class BerryPieItem extends Item {

	public BerryPieItem(Settings settings) {
		super(settings);
	}

	public static ItemStack fromFlow(FlowState flow, int connections, boolean efficient) {
		ItemStack stack = new ItemStack(CeruleanItems.BERRY_PIE);
        int count = 0;
        for (FlowState cur = flow; !cur.empty(); cur = PipeBlockEntity.depressure(cur, connections, efficient)) {
            count++;
        }
		stack.set(CeruleanItemComponents.FLOW_AMOUNT, Math.max(0, count - 1));
		return stack;
	}

	@Override
	public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
		Integer flow = stack.get(CeruleanItemComponents.FLOW_AMOUNT);
		if (flow != null) {
			if (user instanceof PlayerEntity player && world.getDimensionEntry().getKey().get().getValue().equals(CeruleanDimensions.SKIES)) {
				player.sendMessage(Text.translatable("message.cerulean.flow_amount", flow), true);
			}
		}
		return super.finishUsing(stack, world, user);
	}
}
