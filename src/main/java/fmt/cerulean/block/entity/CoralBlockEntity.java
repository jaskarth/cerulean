package fmt.cerulean.block.entity;

import fmt.cerulean.block.entity.base.SyncedBlockEntity;
import fmt.cerulean.registry.CeruleanBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.math.BlockPos;

public class CoralBlockEntity extends SyncedBlockEntity {
    public ItemStack stack = ItemStack.EMPTY;

    public CoralBlockEntity(BlockPos pos, BlockState state) {
        super(CeruleanBlockEntities.CORAL, pos, state);
    }

    @Override
    protected void readNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        stack = ItemStack.fromNbtOrEmpty(registryLookup, nbt.getCompound("Stack"));
    }

    @Override
    protected void writeNbt(NbtCompound nbt, RegistryWrapper.WrapperLookup registryLookup) {
        nbt.put("Stack", stack.encodeAllowEmpty(registryLookup));
    }
}
