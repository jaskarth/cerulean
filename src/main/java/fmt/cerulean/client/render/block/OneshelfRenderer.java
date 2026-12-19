package fmt.cerulean.client.render.block;

import fmt.cerulean.block.entity.OneshelfBlockEntity;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.world.LightType;
import net.minecraft.world.World;

import java.util.List;

public class OneshelfRenderer implements BlockEntityRenderer<OneshelfBlockEntity> {
	private static final List<Direction> DIRECTIONS = List.of(Direction.WEST, Direction.NORTH, Direction.EAST, Direction.SOUTH);
	private final ItemRenderer itemRenderer;

	public OneshelfRenderer(BlockEntityRendererFactory.Context ctx) {
		this.itemRenderer = ctx.getItemRenderer();
	}

	@Override
	public void render(OneshelfBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
		BlockModelRenderer.enableBrightnessCache();

		World world = entity.getWorld();
		ItemStack stack = entity.getHeldStacks().get(0);
		BlockPos pos = entity.getPos();

		matrices.push();
		matrices.translate(0.5f, 0.5f, 0.5f);
		for (int i = 0; i < 4; i++) {
			matrices.multiply(RotationAxis.NEGATIVE_Y.rotationDegrees(90));
			matrices.push();
			matrices.translate(0.0f, 0.0f, 0.5001f);
			matrices.scale(0.4f, 0.4f, 0.0001f);
			BlockPos local = pos.offset(DIRECTIONS.get(i));
			int lightHere = WorldRenderer.getLightmapCoordinates(world, local);
			this.itemRenderer.renderItem(stack, ModelTransformationMode.GUI, lightHere, overlay, matrices, vertexConsumers, world, overlay);
			matrices.pop();
		}
		matrices.pop();

		BlockModelRenderer.disableBrightnessCache();
	}
}
