package fmt.cerulean.client.render;

import fmt.cerulean.client.render.frame.CeruleanFramebuffers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;

import java.util.OptionalDouble;
import java.util.function.Function;

public abstract class CeruleanRenderTypes extends RenderLayer {
	public static final RenderLayer TRANSLUCENT_BOX = of(
			"translucent_box", VertexFormats.POSITION_COLOR_TEXTURE_LIGHT_NORMAL,
			VertexFormat.DrawMode.QUADS, 2097152, true, true,
			translucent(TRANSLUCENT_PROGRAM)
					.layering(POLYGON_OFFSET_LAYERING)
					.build(true)
	);

	public static final RenderLayer TRANSLUCENT_BOX_ADDITIVE = of(
			"translucent_box", VertexFormats.POSITION_COLOR_TEXTURE_LIGHT_NORMAL,
			VertexFormat.DrawMode.QUADS, 2097152, true, true,
			translucent(TRANSLUCENT_PROGRAM)
					.layering(POLYGON_OFFSET_LAYERING)
					.transparency(ADDITIVE_TRANSPARENCY)
					.build(true)
	);

	public static final RenderLayer LINES_WIDER = of(
			"lines_wider",
			VertexFormats.LINES,
			VertexFormat.DrawMode.LINES,
			1536,
			RenderLayer.MultiPhaseParameters.builder()
					.program(LINES_PROGRAM)
					.lineWidth(new RenderPhase.LineWidth(OptionalDouble.of(3.75)))
					.layering(VIEW_OFFSET_Z_LAYERING)
					.transparency(TRANSLUCENT_TRANSPARENCY)
					.target(ITEM_ENTITY_TARGET)
					.writeMaskState(ALL_MASK)
					.cull(DISABLE_CULLING)
					.build(false)
	);

    public static final RenderPhase.Target TARGET_MAINCOPY2 = new RenderPhase.Target("cerulean_maincopy2", () -> {
        CeruleanFramebuffers.getMainCopy2().beginWrite(false);
    }, () -> {
        MinecraftClient.getInstance().getFramebuffer().beginWrite(false);
    });

    public static final RenderLayer SOLID_MAINCOPY2 = of(
            "cerulean_solid_maincopy2",
            VertexFormats.POSITION_COLOR_TEXTURE_LIGHT_NORMAL,
            VertexFormat.DrawMode.QUADS,
            4194304,
            true,
            false,
            RenderLayer.MultiPhaseParameters.builder()
                    .lightmap(ENABLE_LIGHTMAP)
                    .program(SOLID_PROGRAM)
                    .texture(MIPMAP_BLOCK_ATLAS_TEXTURE)
                    .target(TARGET_MAINCOPY2)
                    .build(true)
    );

    private static final Function<Identifier, RenderLayer> CERULEAN_PHOTO = Util.memoize(
            texture -> of(
                    "cerulean_photo",
                    VertexFormats.POSITION_COLOR_TEXTURE_LIGHT,
                    VertexFormat.DrawMode.QUADS,
                    786432,
                    false,
                    true,
                    MultiPhaseParameters.builder()
                            .program(new ShaderProgram(() -> CeruleanShaders.RENDERTYPE_CERULEAN_PHOTO))
                            .texture(new Texture(texture, false, false))
                            .transparency(TRANSLUCENT_TRANSPARENCY)
                            .lightmap(ENABLE_LIGHTMAP)
                            .build(false)
            )
    );

    private static final Function<Identifier, RenderLayer> CERULEAN_PHOTONEGATIVE = Util.memoize(
            texture -> of(
                    "cerulean_photonegative",
                    VertexFormats.POSITION_COLOR_TEXTURE_LIGHT,
                    VertexFormat.DrawMode.QUADS,
                    786432,
                    false,
                    true,
                    MultiPhaseParameters.builder()
                            .program(new ShaderProgram(() -> CeruleanShaders.RENDERTYPE_CERULEAN_PHOTONEGATIVE))
                            .texture(new Texture(texture, false, false))
                            .transparency(TRANSLUCENT_TRANSPARENCY)
                            .lightmap(ENABLE_LIGHTMAP)
                            .build(false)
            )
    );

	public static RenderLayer.MultiPhaseParameters.Builder translucent(RenderPhase.ShaderProgram program) {
		return RenderLayer.MultiPhaseParameters.builder()
				.lightmap(ENABLE_LIGHTMAP)
				.program(program)
				.texture(new RenderPhase.Texture(Identifier.of("textures/misc/white.png"), false, false))
				.transparency(TRANSLUCENT_TRANSPARENCY)
				.target(TRANSLUCENT_TARGET)
				.cull(RenderPhase.DISABLE_CULLING);
	}

    public static RenderLayer getCeruleanPhoto(Identifier texture) {
        return CERULEAN_PHOTO.apply(texture);
    }

    public static RenderLayer getCeruleanPhotonegative(Identifier texture) {
        return CERULEAN_PHOTONEGATIVE.apply(texture);
    }

	private CeruleanRenderTypes(String name, VertexFormat vertexFormat, VertexFormat.DrawMode drawMode, int expectedBufferSize, boolean hasCrumbling, boolean translucent, Runnable startAction, Runnable endAction) {
		super(name, vertexFormat, drawMode, expectedBufferSize, hasCrumbling, translucent, startAction, endAction);
	}
}
