package fmt.cerulean.world.gen.synth;

import fmt.cerulean.util.Vec2d;
import fmt.cerulean.util.Vec2i;
import net.minecraft.util.math.BlockPos;

import java.util.Random;

public record IslandParameters(
		Vec2i center,
		int startOff,
		double distOffset,
		boolean plasticlogged,
		boolean cavity,
		boolean concave
) {
	public static IslandParameters get(Vec2i center, long data) {
		Random random = new Random(data);

		int startOff = random.nextInt(7) - 3;
		double distOffset = random.nextDouble() * 2.5;

		boolean plasticlogged = random.nextInt(7) == 0;
		boolean cavity = random.nextInt() > 0;

        // 20% chance with cavity, 40% chance otherwise
		boolean concave = cavity ? random.nextInt(5) == 0 : random.nextInt(5) <= 1;

		return new IslandParameters(
				center,
				startOff,
				distOffset,
				plasticlogged,
				cavity,
                concave
		);
	}

	public static IslandParameters get(long seed, BlockPos pos) {
		double scale = 48.0 * 4;
		Voronoi vn = new Voronoi(seed);
		int x = pos.getX();
		int z = pos.getZ();
		long uniq = vn.get(x / scale, z / scale);
		Vec2d cp = vn.getCellPos(x / scale, z / scale, scale);
		Vec2i center = cp.floor();

		return IslandParameters.get(center, uniq);
	}
}
