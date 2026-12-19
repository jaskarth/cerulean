package fmt.cerulean.item;

import fmt.cerulean.block.PipeBlock;
import fmt.cerulean.util.Aberrant;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;

public class AberrantWaxItem extends Item {

	public AberrantWaxItem(Settings settings) {
		super(settings);
	}
	
	@Override
	public ActionResult useOnBlock(ItemUsageContext context) {
		ItemStack stack = context.getStack();
		World world = context.getWorld();
		BlockPos pos = context.getBlockPos();
		BlockEntity be = world.getBlockEntity(pos);
		BlockState state = world.getBlockState(pos);
		Block block = state.getBlock();
		if (be instanceof Aberrant aberrant) {
			if (!aberrant.cerulean$isWaxed()) {
				stack.decrement(1);
			}
			aberrant.cerulean$setWaxed(true);
			world.syncWorldEvent(context.getPlayer(), WorldEvents.BLOCK_SCRAPED, pos, 0);
			if (world.isClient) {
				context.getPlayer().playSound(SoundEvents.ITEM_HONEYCOMB_WAX_ON, 1f, 0.6f);
			}
			return ActionResult.SUCCESS;
		} else if (block instanceof PipeBlock && !state.get(PipeBlock.ABERRANT_WAXED)) {
			world.setBlockState(pos, state.with(PipeBlock.ABERRANT_WAXED, true));
			stack.decrement(1);
			world.syncWorldEvent(context.getPlayer(), WorldEvents.BLOCK_SCRAPED, pos, 0);
			if (world.isClient) {
				context.getPlayer().playSound(SoundEvents.ITEM_HONEYCOMB_WAX_ON, 1f, 0.6f);
			}
			return ActionResult.SUCCESS;
		}
		return super.useOnBlock(context);
	}
}
