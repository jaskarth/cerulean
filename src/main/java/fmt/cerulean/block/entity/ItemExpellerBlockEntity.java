package fmt.cerulean.block.entity;

import fmt.cerulean.block.ItemActuatorBlock;
import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.HopperBlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Random;

public class ItemExpellerBlockEntity extends ItemActuatorBlockEntity {
	public ItemExpellerBlockEntity(BlockPos pos, BlockState state) {
		super(CeruleanBlockEntities.ITEM_EXPELLER, pos, state);
	}

	public static void serverTick(World world, BlockPos pos, BlockState state, ItemExpellerBlockEntity iebe) {
		if (iebe.cooldown > 0) {
			iebe.cooldown--;
			iebe.markDirty();
			return;
		}

		if (iebe.isPowered) {
			return;
		}

		Direction dir = state.get(ItemActuatorBlock.FACING).getOpposite();
        boolean invert = state.get(ItemActuatorBlock.FILTERED) == ItemActuatorBlock.FilterType.INVERT;

		Inventory inv = HopperBlockEntity.getInventoryAt(world, pos.offset(dir));
		if (inv == null || inv.isEmpty()) {
			return;
		}

		int slot = findSlot(inv, new Random(), iebe.filter, invert);
		if (slot == -1) {
			return;
		}

		ItemStack stack = inv.getStack(slot);
		ItemStack copy = stack.copy();
		copy.setCount(1);
		stack.decrement(1);

		Vec3d vec3d = Vec3d.ofCenter(pos);
		Vec3d vec3d2 = vec3d.offset(dir, 0);

        Boolean plastic = state.get(ItemActuatorBlock.PLASTICLOGGED);
        ItemEntity itemEntity = expelItem(world, copy, 2, dir.getOpposite(), vec3d2, 0.4, plastic);
        world.spawnEntity(itemEntity);

		iebe.cooldown = 4;
	}

	private static int findSlot(Inventory inventory, Random random, ItemStack filter, boolean invert) {
		int i = -1;
		int j = 1;

		for (int k = 0; k < inventory.size(); k++) {
			if (!inventory.getStack(k).isEmpty()
				&& random.nextInt(j++) == 0
				&& (matchesFilter(inventory.getStack(k), filter, invert))) {
				i = k;
			}
		}

		return i;
	}

    public static boolean matchesFilter(ItemStack stack, ItemStack filter, boolean invert) {
        if (filter.isEmpty()) {
            return true;
        }

        return (stack.isOf(filter.getItem())) == !invert;
    }

	public static ItemEntity expelItem(World world, ItemStack stack, double speed, Direction side, Position pos, double extraY, boolean plastic) {
		double x = pos.getX();
		double y = pos.getY();
		double z = pos.getZ();
		boolean isY = side.getAxis() == net.minecraft.util.math.Direction.Axis.Y;
		if (isY) {
			y -= 0.125;
		} else {
			y -= 0.15625;
		}

		ItemEntity itemEntity = new ItemEntity(world, x, y, z, stack);
        setItemEntityVelocity(world, speed, 0.0172275, side, extraY, plastic, itemEntity);

        return itemEntity;
	}

    public static void setItemEntityVelocity(World world, double speed, double sideDeviation, Direction side, double extraY, boolean plastic, ItemEntity itemEntity) {
        boolean isY = side.getAxis() == Direction.Axis.Y;
        double deviation = world.random.nextDouble() * 0.1 + 0.2;

        double deviationY = deviation;
        if (side == Direction.UP && !plastic) {
            deviationY += extraY;
        }

        double vx = sideDeviation;
        double vy = sideDeviation;
        double vz = sideDeviation;

        if (plastic) {
            isY = true;
            vx *= Math.abs(side.getOffsetX());
            vy *= Math.abs(side.getOffsetY());
            vz *= Math.abs(side.getOffsetZ());
        }

        itemEntity.setVelocity(
                world.random.nextTriangular((double) side.getOffsetX() * deviation, vx * speed),
                world.random.nextTriangular(isY ? (double) side.getOffsetY() * deviationY : 0.2, vy * speed),
                world.random.nextTriangular((double) side.getOffsetZ() * deviation, vz * speed)
        );
    }
}
