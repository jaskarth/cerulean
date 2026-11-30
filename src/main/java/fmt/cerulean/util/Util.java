package fmt.cerulean.util;

import io.netty.buffer.ByteBuf;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;

public class Util {
	public static final PacketCodec<ByteBuf, Optional<BlockPos>> OPTIONAL_NETWORK_BLOCKPOS = new PacketCodec<>() {
		public Optional<BlockPos> decode(ByteBuf byteBuf) {
			boolean opt = byteBuf.readBoolean();
			if (opt) {
				return Optional.of(PacketByteBuf.readBlockPos(byteBuf));
			} else {
				return Optional.empty();
			}
		}

		public void encode(ByteBuf byteBuf, Optional<BlockPos> optional) {
			if (optional.isPresent()) {
				byteBuf.writeBoolean(true);
				PacketByteBuf.writeBlockPos(byteBuf, optional.get());
			} else {
				byteBuf.writeBoolean(false);
			}
		}
	};

	public static final Direction[] DIRECTIONS = Direction.values();

	public static <T> T pick(List<T> list, Random random) {
		return list.get(random.nextInt(list.size()));
	}

	public static int remuxColor(int c) {
		int r = c & 0xFF;
		int g = (c >> 8) & 0xFF;
		int b = (c >> 16) & 0xFF;

		return (r << 16) | (g << 8) | (b << 0);
	}

    public static @Nullable ItemEntity buildDroppedStack(World world, BlockPos pos, ItemStack stack) {
        double d = EntityType.ITEM.getHeight() / 2.0;
        double e = pos.getX() + 0.5 + MathHelper.nextDouble(world.random, -0.25, 0.25);
        double f = pos.getY() + 0.5 + MathHelper.nextDouble(world.random, -0.25, 0.25) - d;
        double g = pos.getZ() + 0.5 + MathHelper.nextDouble(world.random, -0.25, 0.25);
        return buildDroppedStack(world, () -> new ItemEntity(world, e, f, g, stack), stack);
    }

    private static @Nullable ItemEntity buildDroppedStack(World world, Supplier<ItemEntity> itemEntitySupplier, ItemStack stack) {
        if (!world.isClient && !stack.isEmpty() && world.getGameRules().getBoolean(GameRules.DO_TILE_DROPS)) {
            return itemEntitySupplier.get();
        }

        return null;
    }
}
