package fmt.cerulean.client.render.block;

import fmt.cerulean.block.CoralBlock;
import fmt.cerulean.block.entity.CoralBlockEntity;
import fmt.cerulean.util.SixSideOffsetter;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;

import java.util.Random;

public class CoralRenderer implements BlockEntityRenderer<CoralBlockEntity> {
    private final ItemRenderer itemRenderer;

    public CoralRenderer(BlockEntityRendererFactory.Context ctx) {
        this.itemRenderer = ctx.getItemRenderer();
    }

    @Override
    public void render(CoralBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (!entity.stack.isEmpty()) {
            matrices.push();

            Random random = new Random(entity.getPos().hashCode());

            matrices.translate(0.5, 0.425 + random.nextDouble(0.1), 0.5);

            BlockState state = entity.getCachedState();
            Vec3d offset = SixSideOffsetter.INSTANCE.evaluate(state, entity.getWorld(), entity.getPos());
            matrices.translate(offset.x, offset.y, offset.z);

            Direction direction = state.get(CoralBlock.FACING);

            float pitch;
            float yaw;
            if (direction.getAxis().isHorizontal()) {
                pitch = 0;
                yaw = direction.getHorizontal() * 90;
            } else {
                pitch = -90 * direction.getDirection().offset();
                yaw = 0;
            }

            // base rotation
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F - yaw));

            // rotation tweaks
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(random.nextInt(4) * 90));
            matrices.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(90));

            // aesthetic
            matrices.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(15));
            matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(15));
            matrices.multiply(RotationAxis.NEGATIVE_X.rotationDegrees(15));

            BakedModel model = this.itemRenderer.getModel(entity.stack, entity.getWorld(), null, random.nextInt());
            itemRenderer.renderItem(entity.stack, ModelTransformationMode.GROUND, false, matrices, vertexConsumers, light, OverlayTexture.DEFAULT_UV, model);
            matrices.pop();
        }
    }
}
