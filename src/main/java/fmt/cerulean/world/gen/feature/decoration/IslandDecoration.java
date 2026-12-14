package fmt.cerulean.world.gen.feature.decoration;

import fmt.cerulean.block.entity.WellBlockEntity;
import fmt.cerulean.flow.FlowResource;
import fmt.cerulean.flow.FlowResources;
import fmt.cerulean.flow.FlowState;
import fmt.cerulean.registry.CeruleanBlocks;
import fmt.cerulean.registry.CeruleanFluids;
import fmt.cerulean.world.gen.feature.Decoration;
import fmt.cerulean.world.gen.synth.DecoratingWorld;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.noise.DoublePerlinNoiseSampler;
import net.minecraft.util.math.noise.OctavePerlinNoiseSampler;
import net.minecraft.util.math.random.CheckedRandom;
import net.minecraft.util.math.random.ChunkRandom;
import net.minecraft.world.StructureWorldAccess;

import java.util.Random;

public class IslandDecoration extends Decoration {
    private static final CoralDecoration SPECIAL_CORAL = new CoralDecoration(4, 4, 64, CeruleanBlocks.CORAL, true);

	@Override
	public void generate(DecoratingWorld world, Random random, BlockPos pos) {
		double radius = 3 + random.nextInt(4);
		int radMax = (int) radius;

        boolean isPolyethylene = world.getBlockState(pos).getFluidState().isOf(CeruleanFluids.POLYETHYLENE);

		OctavePerlinNoiseSampler noise = OctavePerlinNoiseSampler.create(new ChunkRandom(new CheckedRandom(world.getSeed())), -3, 1.0);

		double radiusdiv = 3.0;
		double radiusdivsub = 0.06 + random.nextDouble(0.03);

		int oy = pos.getY();

		// TODO: check for space first!

		for (int y = oy; y > 0; y--) {
			if (radius <= 0 || radiusdiv <= 0) {
				break;
			}

			for (int x = -radMax; x <= radMax; x++) {
				for (int z = -radMax; z <= radMax; z++) {
					double dx = x / radius;
					double dz = z / radius;

					BlockPos local = new BlockPos(pos.getX() + x, y, pos.getZ() + z);
					if (dx * dx + dz * dz < 1 + (noise.sample(local.getX(), local.getY(), local.getZ()) * 0.25)) {
						world.setBlockState(local, CeruleanBlocks.SPACEROCK.getDefaultState());
					}
				}
			}

			radius -= (1 / radiusdiv);
			radiusdiv -= radiusdivsub;
		}

		if (random.nextInt(2) == 0) {
			BlockPos bp = new BlockPos(pos.getX(), oy, pos.getZ());
			world.setBlockState(bp, CeruleanBlocks.STAR_WELL.getDefaultState());
			BlockEntity be = world.getBlockEntity(bp);
			if (be instanceof WellBlockEntity wbe) {
				FlowResource.Brightness brightness = switch (random.nextInt(5)) {
                    case 0 -> FlowResource.Brightness.CANDESCENT;
					case 1, 2 -> FlowResource.Brightness.INNOCUOUS;
					default -> FlowResource.Brightness.WANING;
				};
				FlowState flow = new FlowState(FlowResources.star(FlowResource.Color.values()[random.nextInt(FlowResource.Color.amount)], brightness),
						random.nextInt(4_000) + 4_000);
				wbe.setFlow(flow);
			}
		} else if (random.nextInt(2) == 0 && radMax > 4) {
            DoublePerlinNoiseSampler sampler = DoublePerlinNoiseSampler.create(new CheckedRandom(random.nextLong()), -4, 1.0);

            for (int x = -3; x <= 3; x++) {
                for (int z = -3; z <= 3; z++) {
                    for (int y = -3; y <= 3; y++) {
                        BlockPos local = pos.add(x, y, z);
                        double dx = x / 3.0;
                        double dy = y / 3.0;
                        double dz = z / 3.0;

                        if (Math.sqrt((dx * dx) + (dy * dy) + (dz * dz)) < 1 + (sampler.sample(local.getX(), local.getY(), local.getZ()) * 0.25)) {
                            world.setBlockState(local, isPolyethylene ? CeruleanBlocks.POLYETHYLENE.getDefaultState() : Blocks.AIR.getDefaultState());
                        }
                    }
                }
            }

            SPECIAL_CORAL.generate(world, random, pos.down());
        }
	}
}
