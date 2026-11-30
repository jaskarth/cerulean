package fmt.cerulean.client.render.block;

import fmt.cerulean.block.entity.FacadeBlockEntity;
import fmt.cerulean.client.render.CeruleanRenderTypes;
import fmt.cerulean.client.render.frame.CeruleanFramebuffers;
import fmt.cerulean.client.render.frame.WindowLikeFramebuffer;
import fmt.cerulean.registry.CeruleanBlocks;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.*;
import net.minecraft.client.render.block.BlockModelRenderer;
import net.minecraft.client.render.block.BlockRenderManager;
import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import net.minecraft.client.render.block.entity.BlockEntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class FacadeRenderer implements BlockEntityRenderer<FacadeBlockEntity> {
	private final BlockRenderManager manager;

	public FacadeRenderer(BlockEntityRendererFactory.Context ctx) {
		this.manager = ctx.getRenderManager();
	}

	@Override
	public void render(FacadeBlockEntity entity, float tickDelta, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
		BlockModelRenderer.enableBrightnessCache();

		BlockPos pos = entity.getPos();
		BlockState state = CeruleanBlocks.FACADE.getDefaultState();
		RenderLayer renderLayer = RenderLayers.getMovingBlockLayer(state);

		VertexConsumer vertexConsumer = vertexConsumers.getBuffer(renderLayer);
		World world = entity.getWorld();
		this.manager
				.getModelRenderer()
				.render(world, this.manager.getModel(state), state, pos, matrices, vertexConsumer, false, Random.create(), state.getRenderingSeed(pos), overlay);

        vertexConsumer = vertexConsumers.getBuffer(CeruleanRenderTypes.SOLID_MAINCOPY2);

        this.manager
                .getModelRenderer()
                .render(world, this.manager.getModel(state), state, pos, matrices, vertexConsumer, false, Random.create(), state.getRenderingSeed(pos), overlay);

		BlockModelRenderer.disableBrightnessCache();
	}

	@Override
	public int getRenderDistance() {
		return Integer.MAX_VALUE;
	}
}
