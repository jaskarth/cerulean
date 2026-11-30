package fmt.cerulean.world.gen.feature.decoration;

import fmt.cerulean.block.PillarBlock;
import fmt.cerulean.block.entity.MirageBlockEntity;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.world.gen.feature.Decoration;
import fmt.cerulean.world.gen.synth.DecoratingWorld;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;

import java.util.Random;

public class TempleDecoration extends Decoration {
    @Override
    public void generate(DecoratingWorld world, Random random, BlockPos pos) {
        // floor
        for (int x = 0; x < 9; x++) {
            for (int z = 0; z < 13; z++) {
                writeState(world, pos.add(x, 0, z), CeruleanBlocks.SPACEBRICKS.getDefaultState());
            }
        }

        // centerpoint
        writeState(world, pos.add(4, 1, 6), CeruleanBlocks.SPACEROCK_PILLAR.getDefaultState().with(PillarBlock.PILLAR, PillarBlock.PillarState.BOTH));

        // columns
        writeColumn(world, pos.add(1, 1, 1));
        writeColumn(world, pos.add(1, 1, 4));
        writeColumn(world, pos.add(1, 1, 8));
        writeColumn(world, pos.add(1, 1, 11));

        writeColumn(world, pos.add(7, 1, 1));
        writeColumn(world, pos.add(7, 1, 4));
        writeColumn(world, pos.add(7, 1, 8));
        writeColumn(world, pos.add(7, 1, 11));

        writeColumn(world, pos.add(4, 1, 11));

        // horizontals

        for (int z = 0; z < 13; z++) {
            if (z == 0 || z == 6 || z == 12) {
                continue;
            }

            writeState(world, pos.add(1, 5, z), CeruleanBlocks.SMOOTH_SPACEROCK.getDefaultState());
            writeState(world, pos.add(7, 5, z), CeruleanBlocks.SMOOTH_SPACEROCK.getDefaultState());
        }

        for (int x = 0; x < 9; x++) {
            if (x == 0 || x == 8) {
                continue;
            }

            writeState(world, pos.add(x, 5, 11), CeruleanBlocks.SMOOTH_SPACEROCK.getDefaultState());
        }
    }

    private static void writeColumn(DecoratingWorld world, BlockPos pos) {
        for (int y = 0; y < 4; y++) {
            BlockState state = CeruleanBlocks.SPACEROCK_PILLAR.getDefaultState();
            if (y == 0) {
                state = state.with(PillarBlock.PILLAR, PillarBlock.PillarState.BOTTOM);
            } else if (y == 3) {
                state = state.with(PillarBlock.PILLAR, PillarBlock.PillarState.TOP);
            } else {
                state = state.with(PillarBlock.PILLAR, PillarBlock.PillarState.NEITHER);
            }

            writeState(world, pos.up(y), state);
        }
    }

    private static void writeState(DecoratingWorld world, BlockPos pos, BlockState state) {
        world.setBlockState(pos, CeruleanBlocks.MIRAGE.getDefaultState());
        if (world.getBlockEntity(pos) instanceof MirageBlockEntity mbe) {
            mbe.state = state;
            mbe.markDirty();
        }
    }
}
