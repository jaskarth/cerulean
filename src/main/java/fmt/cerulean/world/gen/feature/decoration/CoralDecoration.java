package fmt.cerulean.world.gen.feature.decoration;

import fmt.cerulean.Cerulean;
import fmt.cerulean.block.entity.CoralBlockEntity;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanItems;
import fmt.cerulean.world.gen.synth.DecoratingWorld;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.Random;

public class CoralDecoration extends CeruleanPlantDecoration {
    private static final RegistryKey<LootTable> CORAL_CAPTURED = RegistryKey.of(RegistryKeys.LOOT_TABLE, Cerulean.id("gameplay/coral_captured"));
    private static final RegistryKey<LootTable> CORAL_CAPTURED_SPECIAL = RegistryKey.of(RegistryKeys.LOOT_TABLE, Cerulean.id("gameplay/coral_captured_special"));
    private static final RegistryKey<LootTable> CORAL_CAPTURED_POLYETHYLENE = RegistryKey.of(RegistryKeys.LOOT_TABLE, Cerulean.id("gameplay/coral_captured_plasticlogged"));

    private final boolean special;
    public CoralDecoration(int hSpread, int vSpread, int count, Block block, boolean special) {
        super(hSpread, vSpread, count, block);
        this.special = special;
    }

    @Override
    protected void onSetBlock(DecoratingWorld world, Random random, BlockPos pos, BlockState oldState) {
        if (world.getBlockEntity(pos) instanceof CoralBlockEntity cbe) {
            if (random.nextInt(4096) == 0) {
                cbe.stack = new ItemStack(CeruleanItems.BROWNIE);
                return;
            }

            LootTable table =
                    world.getServer().getReloadableRegistries().getLootTable(
                            special ? CORAL_CAPTURED_SPECIAL :
                                    (oldState.isOf(CeruleanBlocks.POLYETHYLENE) ? CORAL_CAPTURED_POLYETHYLENE : CORAL_CAPTURED));
            LootContextParameterSet.Builder builder = new LootContextParameterSet.Builder(world.getServerWorld())
                    .add(LootContextParameters.ORIGIN, Vec3d.ofCenter(pos));

            ObjectArrayList<ItemStack> loot = table.generateLoot(builder.build(LootContextTypes.CHEST), random.nextLong());
            if (!loot.isEmpty()) {
                cbe.stack = loot.getFirst().copy();
            }
        }
    }
}
