package fmt.cerulean.client.model;

import fmt.cerulean.Cerulean;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.model.EntityModelPartNames;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.entity.Entity;

public class OrigamiModel<T extends Entity> extends SinglePartEntityModel<T> {
    public static final EntityModelLayer LAYER = new EntityModelLayer(Cerulean.id("origami"), "main");

    private final ModelPart root;

    public OrigamiModel(ModelPart root) {
        this.root = root;
    }

    @Override
    public ModelPart getPart() {
        return this.root;
    }

    public static TexturedModelData getTexturedModelData() {
        ModelData modelData = new ModelData();

        ModelPartData data = modelData.getRoot();

        data.addChild(
                EntityModelPartNames.BODY,
                ModelPartBuilder.create().uv(0, -11).cuboid(0.0F, -5.5F, -5.5F, 0.0F, 11.0F, 11.0F),
                ModelTransform.pivot(0.0F, 22.0F, 0.0F)
        );

        return TexturedModelData.of(modelData, 32, 32);
    }

    @Override
    public void setAngles(T entity, float limbAngle, float limbDistance, float animationProgress, float headYaw, float headPitch) {

    }
}
