package fmt.cerulean.flow.recipe;

import org.spongepowered.include.com.google.common.base.Objects;

import com.google.common.base.Predicates;

import fmt.cerulean.entity.ImpulseControlEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class GossipBrushRecipe implements BrushRecipe {
	public final CanvasRequirements canvas;

	public GossipBrushRecipe(CanvasRequirements canvas) {
		this.canvas = canvas;
	}

	@Override
	public int getRequiredFlowInputs() {
		return 1;
	}

	@Override
	public int getCraftTime() {
		return 40;
	}

	@Override
	public boolean canCraft(PigmentInventory inventory) {
		World world = inventory.world;
		BlockPos pos = inventory.pos;
		BlockEntity be = world.getBlockEntity(pos);
		if (canvas.canCraft(world, pos, inventory.flow) && be instanceof SignBlockEntity sbe) {
			if (world.getEntitiesByClass(ImpulseControlEntity.class, Box.enclosing(pos, pos), Predicates.alwaysTrue()).size() > 0) {
				return false;
			}
			for (int i = 1; i < 4; i++) {
				BlockPos other = pos.offset(inventory.direction, i);
				if (world.getBlockEntity(other) instanceof SignBlockEntity sbe2) {
					for (int side = 0; side < 2; side++) {
						for (int line = 0; line < 4; line++) {
							String t1 = sbe.getText(side == 0).getMessage(line, false).getString();
							String t2 = sbe2.getText(side == 0).getMessage(line, false).getString();
							if (!Objects.equal(t1, t2)) {
								return true;
							}
						}
					}
				}
			}
		}
		return false;
	}

	@Override
	public void craft(PigmentInventory inventory) {
		World world = inventory.world;
		BlockPos pos = inventory.pos;
		BlockEntity be = world.getBlockEntity(pos);
		if (be instanceof SignBlockEntity sbe) {
			for (int i = 1; i < 4; i++) {
				BlockPos other = pos.offset(inventory.direction, i);
				if (world.getBlockEntity(other) instanceof SignBlockEntity sbe2) {
					for (int side = 0; side < 2; side++) {
						for (int line = 0; line < 4; line++) {
							String t1 = sbe.getText(side == 0).getMessage(line, false).getString();
							String t2 = sbe2.getText(side == 0).getMessage(line, false).getString();
							if (!Objects.equal(t1, t2)) {
								sbe2.setText(sbe.getText(false), false);
								sbe2.setText(sbe.getText(true), true);
								Random random = world.getRandom();
								for (int p = 0; p < 10; p++) {
									double x = pos.getX() + random.nextDouble() - 0.5;
									double y = pos.getY() + random.nextDouble() - 0.5;
									double z = pos.getZ() + random.nextDouble() - 0.5;
									world.addParticle(ParticleTypes.HAPPY_VILLAGER, x, y, z, 0, 0, 0);
								}
								return;
							}
						}
					}
				}
			}
		}
	}
}
