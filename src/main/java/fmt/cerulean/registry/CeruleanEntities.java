package fmt.cerulean.registry;

import fmt.cerulean.Cerulean;
import fmt.cerulean.entity.ImpulseControlEntity;
import fmt.cerulean.entity.MemoryFrameEntity;
import fmt.cerulean.entity.OrigamiEntity;
import fmt.cerulean.entity.OxidationPotionEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.passive.TropicalFishEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class CeruleanEntities {
	public static final EntityType<MemoryFrameEntity> MEMORY_FRAME = register("memory_frame",
			EntityType.Builder.create(	MemoryFrameEntity::new, SpawnGroup.MISC)
					.dimensions(0.5F, 0.5F)
					.maxTrackingRange(10)
					.trackingTickInterval(Integer.MAX_VALUE).build("memory_frame")
			);

	public static final EntityType<OxidationPotionEntity> OXIDATION_POTION = register("oxiation_potion",
			EntityType.Builder.create((EntityType.EntityFactory<OxidationPotionEntity>) OxidationPotionEntity::new, SpawnGroup.MISC)
					.dimensions(0.25F, 0.25F)
					.maxTrackingRange(4)
					.trackingTickInterval(10)
					.build("oxiation_potion")
	);

    public static final EntityType<OrigamiEntity> ORIGAMI = register("origami",
            EntityType.Builder.create(OrigamiEntity::new, SpawnGroup.WATER_AMBIENT)
                    .dimensions(0.5F, 0.4F)
                    .eyeHeight(0.26F)
                    .maxTrackingRange(4)
                    .build("origami")
    );

	public static final EntityType<ImpulseControlEntity> IMPULSE_CONTROL = register("impulse_control",
			EntityType.Builder.create((EntityType.EntityFactory<ImpulseControlEntity>) ImpulseControlEntity::new, SpawnGroup.MISC)
					.dimensions(1F, 1F)
					.maxTrackingRange(10)
					.build("impulse_control")
	);

	public static void init() {
        FabricDefaultAttributeRegistry.register(ORIGAMI, OrigamiEntity.createOrigamiAttributes());
	}

	private static <T extends Entity> EntityType<T> register(String id, EntityType<T> type) {
		return Registry.register(Registries.ENTITY_TYPE, Cerulean.id(id), type);
	}
}
