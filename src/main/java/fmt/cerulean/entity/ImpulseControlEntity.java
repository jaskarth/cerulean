package fmt.cerulean.entity;

import java.util.*;

import com.google.common.base.Predicates;
import com.google.common.collect.Maps;

import fmt.cerulean.registry.CeruleanEntities;
import fmt.cerulean.registry.CeruleanItems;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.block.entity.SignText;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.data.DataTracker.Builder;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.network.listener.ClientPlayPacketListener;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.server.network.EntityTrackerEntry;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

public class ImpulseControlEntity extends Entity {
	private static final Map<String, String> CORRECTIVE_BEHAVIORS = Maps.newHashMap();
	static {
		CORRECTIVE_BEHAVIORS.put("reality", "dream");
		CORRECTIVE_BEHAVIORS.put("real", "fake");
		CORRECTIVE_BEHAVIORS.put("together", "apart");
		CORRECTIVE_BEHAVIORS.put("close", "far");
		CORRECTIVE_BEHAVIORS.put("awake", "asleep");
		CORRECTIVE_BEHAVIORS.put("dark", "light");
		CORRECTIVE_BEHAVIORS.put("dim", "bright");
		CORRECTIVE_BEHAVIORS.put("painting", "threshold");
		CORRECTIVE_BEHAVIORS.put("obsession", "art");
		CORRECTIVE_BEHAVIORS.put("candor", "deception");
		CORRECTIVE_BEHAVIORS.put("true", "false");
		CORRECTIVE_BEHAVIORS.put("blue", "cerulean");
		CORRECTIVE_BEHAVIORS.put("green", "viridian");
		CORRECTIVE_BEHAVIORS.put("red", "rose");
		CORRECTIVE_BEHAVIORS.put("pink", "lilac");
		CORRECTIVE_BEHAVIORS.put("gray", "ash");
		CORRECTIVE_BEHAVIORS.put("yellow", "chartreuse");
		CORRECTIVE_BEHAVIORS.put("cyan", "turquoise");
	}

	private int time = 0;

	public ImpulseControlEntity(EntityType<?> type, World world) {
		super(type, world);
	}

	public ImpulseControlEntity(World world, BlockPos pos) {
		super(CeruleanEntities.IMPULSE_CONTROL, world);
		this.setPosition(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
	}

	public static void callOfTheVoid(ServerWorld world, BlockPos pos) {
		if (world.getEntitiesByClass(ImpulseControlEntity.class, Box.enclosing(pos, pos).expand(1), Predicates.alwaysTrue()).size() > 0) {
			return;
		}
		boolean impose = false;
		BlockEntity be = world.getBlockEntity(pos);
		if (be instanceof SignBlockEntity sign) {
			if (hasSinfulDesire(sign.getFrontText()) || hasSinfulDesire(sign.getBackText())) {
				impose = true;
			}
		}
		if (impose) {
			world.spawnEntity(new ImpulseControlEntity(world, pos));
		}
	}

	private static boolean hasSinfulDesire(SignText sign) {
		for (Text text : sign.getMessages(false)) {
			String[] parts = text.getString().split(" ");
			for (String part : parts) {
				part = part.toLowerCase();
				if (CORRECTIVE_BEHAVIORS.containsKey(part)) {
					return true;
				}
			}
		}
		return false;
	}

	private static SignText impose(SignText sign) {
		int line = 0;
		for (Text text : sign.getMessages(false)) {
			String[] parts = text.getString().split(" ");
			for (int i = 0; i < parts.length; i++) {
				String part = parts[i].toLowerCase();
				if (CORRECTIVE_BEHAVIORS.containsKey(part)) {
					parts[i] = CORRECTIVE_BEHAVIORS.get(part);
				}
			}
			sign = sign.withMessage(line, Text.of(String.join(" ", parts)));
			line++;
		}
		return sign;
	}

	@Override
	public void tick() {
		World world = this.getWorld();
		time++;
		if (time > 20 * 6) {
			this.kill();
		} else if (time == 50 && !world.isClient) {
			BlockEntity be = world.getBlockEntity(this.getBlockPos());
			if (be instanceof SignBlockEntity sign) {
				sign.setText(impose(sign.getFrontText()), true);
				sign.setText(impose(sign.getBackText()), false);
				if (sign.isWaxed()) {
					sign.setWaxed(false);
					ItemEntity entity = new ItemEntity(world, this.getX(), this.getY(), this.getZ(), CeruleanItems.ABERRANT_WAX.getDefaultStack());
					entity.setToDefaultPickupDelay();
					world.spawnEntity(entity);
					playSound(SoundEvents.ITEM_HONEYCOMB_WAX_ON, 0.8f, 0.6f);
				}
			}
		}
	}

    public static String uncorrected(Random random) {
        Set<String> uncorrected = CORRECTIVE_BEHAVIORS.keySet();
        int skip = random.nextInt(uncorrected.size());
        Iterator<String> itr = uncorrected.iterator();
        for (int i = 0; i < skip; i++) {
            itr.next();
        }

        return itr.next();
    }

    public static String corrected(Random random) {
        Collection<String> uncorrected = CORRECTIVE_BEHAVIORS.values();
        int skip = random.nextInt(uncorrected.size());
        Iterator<String> itr = uncorrected.iterator();
        for (int i = 0; i < skip; i++) {
            itr.next();
        }

        return itr.next();
    }

	public float getHeat() {
		if (time < 40) {
			return time / 40f;
		} else if (time > 20 * 3) {
			return 1f - ((time - 20 * 3) / 20f);
		}
		return 1;
	}

	@Override
	public void initDataTracker(Builder builder) {
	}

	@Override
	public void readCustomDataFromNbt(NbtCompound nbt) {
	}

	@Override
	public void writeCustomDataToNbt(NbtCompound nbt) {
	}

	@Override
	public Packet<ClientPlayPacketListener> createSpawnPacket(EntityTrackerEntry entityTrackerEntry) {
		return new EntitySpawnS2CPacket(this, entityTrackerEntry);
	}

	@Override
	public void onSpawnPacket(EntitySpawnS2CPacket packet) {
		super.onSpawnPacket(packet);
	}
}
