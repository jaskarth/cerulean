package fmt.cerulean.client.render.entity;

import fmt.cerulean.Cerulean;
import fmt.cerulean.client.model.OrigamiModel;
import fmt.cerulean.entity.OrigamiEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;

public class OrigamiRenderer extends MobEntityRenderer<OrigamiEntity, SinglePartEntityModel<OrigamiEntity>> {
    private static final Identifier TEXTURE = Cerulean.id("textures/entity/origami.png");

    public OrigamiRenderer(EntityRendererFactory.Context context) {
        super(context, new OrigamiModel<>(context.getPart(OrigamiModel.LAYER)), 0.15F);
    }

    @Override
    protected void setupTransforms(OrigamiEntity entity, MatrixStack matrices, float animationProgress, float bodyYaw, float tickDelta, float scale) {
        super.setupTransforms(entity, matrices, animationProgress, bodyYaw, tickDelta, scale);
        float j = 4.3F * MathHelper.sin(0.4F * animationProgress);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(j));
        matrices.translate(0, MathHelper.cos(0.2F * animationProgress) * 0.02, 0);
    }

    @Override
    public Identifier getTexture(OrigamiEntity entity) {
        return TEXTURE;
    }
}
