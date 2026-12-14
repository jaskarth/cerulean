package fmt.cerulean.world.gen.feature.decoration;

import fmt.cerulean.block.SkyvineBlock;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.util.Util;
import fmt.cerulean.util.Vec2i;
import fmt.cerulean.world.gen.feature.Decoration;
import fmt.cerulean.world.gen.synth.DecoratingWorld;
import fmt.cerulean.world.gen.synth.IslandParameters;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.Heightmap;

import java.util.Random;

public class VinesDecoration extends Decoration {
    @Override
    public void generate(DecoratingWorld world, Random random, BlockPos pos) {
        IslandParameters params = IslandParameters.get(world.getSeed(), pos);
        Vec2i c = params.center();

        ChunkPos cp = new ChunkPos(pos);
        if (params.concave() && Math.abs(cp.x - (c.x() >> 4)) <= 2 && Math.abs(cp.z - (c.z() >> 4)) <= 2) {
            for (int x = 0; x < 16; x++) {
                for (int z = 0; z < 16; z++) {
                    if (random.nextInt(3) != 0) {
                        continue;
                    }

                    int y = world.getTopY(Heightmap.Type.OCEAN_FLOOR, pos.getX() + x, pos.getZ() + z);

                    if (y > 0) {
                        for (int dy = 0; dy < 40; dy++) {
                            if (random.nextInt(2) != 0) {
                                continue;
                            }

                            // Try to place a few going down
                            int length = 3 + random.nextInt(3);
                            for (int ay = 0; ay < length; ay++) {
                                BlockPos local = pos.add(x, y + dy - ay, z);
                                BlockState localState = world.getBlockState(local);
                                boolean ok = false;
                                if (localState.isAir() || localState.isOf(CeruleanBlocks.POLYETHYLENE) || localState.isOf(CeruleanBlocks.SKYVINE)) {
                                    for (Direction dir : Util.DIRECTIONS) {
                                        if (dir == Direction.DOWN) {
                                            continue;
                                        }

                                        if (world.getBlockState(local.offset(dir)).isOf(CeruleanBlocks.SPACEROCK)) {
                                            if (localState.isOf(CeruleanBlocks.SKYVINE)) {
                                                world.setBlockState(local, world.getBlockState(local)
                                                        .with(SkyvineBlock.getFacingProperty(dir), true)
                                                );
                                            } else {
                                                world.setBlockState(local, CeruleanBlocks.SKYVINE.getDefaultState()
                                                        .with(SkyvineBlock.getFacingProperty(dir), true)
                                                        .with(SkyvineBlock.FRUIT, random.nextInt(7) == 0)
                                                        .with(SkyvineBlock.PLASTICLOGGED, localState.isOf(CeruleanBlocks.POLYETHYLENE))
                                                );
                                            }
                                            ok = true;
                                        }
                                    }
                                }

                                if (!ok) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
