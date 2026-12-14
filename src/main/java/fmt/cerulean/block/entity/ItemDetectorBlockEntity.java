package fmt.cerulean.block.entity;

import fmt.cerulean.block.ItemDetectorBlock;
import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;

import java.util.List;

public class ItemDetectorBlockEntity extends BlockEntity {
	private int detected;

	public ItemDetectorBlockEntity(BlockPos pos, BlockState state) {
		super(CeruleanBlockEntities.ITEM_DETECTOR, pos, state);
	}

	public static void serverTick(World world, BlockPos pos, BlockState state, ItemDetectorBlockEntity ibe) {
		Direction facing = state.get(ItemDetectorBlock.FACING);
		BlockPos checkPos = pos.offset(facing);
		boolean powered = state.get(ItemDetectorBlock.POWERED);
		boolean updated = false;
		// TODO: optimize for solid blocks?
		List<ItemEntity> list = world.getEntitiesByClass(ItemEntity.class, new Box(checkPos), e -> true);
		if (list.isEmpty() && powered) {
			world.setBlockState(pos, state.with(ItemDetectorBlock.POWERED, false));
			updated = true;
		} else if (!list.isEmpty() && !powered) {
			world.setBlockState(pos, state.with(ItemDetectorBlock.POWERED, true));
			updated = true;
		}

		int detected = 0;
		for (ItemEntity it : list) {
			detected += it.getStack().getCount();
			if (detected >= 15) {
				detected = 15;
				break;
			}
		}

		if (detected != ibe.detected) {
			ibe.detected = detected;
			ibe.markDirty();
		}
		if (updated) {
			Block block = ibe.getCachedState().getBlock();
			BlockPos opposite = pos.offset(facing.getOpposite());
			world.updateNeighbor(opposite, block, pos);
			world.updateNeighborsExcept(opposite, block, facing);
		}
	}

	@Override
	protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
		detected = nbt.getInt("Detected");
	}

	@Override
	protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
		nbt.putInt("Detected", detected);
	}

	public int getDetected() {
		return detected;
	}
}
