package fmt.cerulean.flow.recipe;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.Fertilizable;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldEvents;

public class TopiaryBrushRecipe implements BrushRecipe {
    public final CanvasRequirements canvas;

    public TopiaryBrushRecipe(CanvasRequirements canvas) {
        this.canvas = canvas;
    }

    @Override
    public int getCraftTime() {
        return 60;
    }

    @Override
    public int getRequiredFlowInputs() {
        return 1;
    }

    @Override
    public boolean canCraft(PigmentInventory inventory) {
        return canvas.canCraft(inventory.world, inventory.pos, inventory.flow);
    }

    @Override
    public void craft(PigmentInventory inventory) {
        World world = inventory.world;
        BlockPos pos = inventory.pos;

        BlockState up = world.getBlockState(pos.up());
        if (up.isOf(Blocks.BAMBOO) || up.isOf(Blocks.BAMBOO_SAPLING)) {
            if (world.random.nextInt(10) == 0 && up.getBlock() instanceof Fertilizable fertilizable) {
                fertilizable.grow((ServerWorld) world, world.random, pos.up(), up);
                world.syncWorldEvent(WorldEvents.BONE_MEAL_USED, pos.up(), 15);
            }
        } else if (up.isOf(Blocks.SUGAR_CANE)) {
            tickTopBlock(world, pos, Blocks.SUGAR_CANE);
        } else if (up.isOf(Blocks.CACTUS)) {
            tickTopBlock(world, pos, Blocks.CACTUS);
        }
    }

    private void tickTopBlock(World world, BlockPos pos, Block block) {
        BlockPos cursor = pos.up();
        while (world.getBlockState(cursor.up()).isOf(block)) {
            cursor = cursor.up();
        }

        for (int i = 0; i < 3; i++) {
            // Get the block every time to make sure the state update sticks
            world.getBlockState(cursor).randomTick((ServerWorld) world, cursor, world.random);
        }
        // TODO: particles don't work for non fertilizables
        world.syncWorldEvent(WorldEvents.BONE_MEAL_USED, cursor, 15);
    }
}
