package fmt.cerulean.client.render.frame;

import com.mojang.blaze3d.platform.GlConst;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import fmt.cerulean.client.render.CeruleanShaders;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.render.*;
import net.minecraft.client.texture.NativeImage;

import java.nio.file.Files;
import java.nio.file.Paths;

public class WindowLikeFramebuffer extends SimpleFramebuffer {
	public WindowLikeFramebuffer(int width, int height) {
		super(width, height, true, MinecraftClient.IS_SYSTEM_MAC);
		setClearColor(0f, 0f, 0f, 0f);
	}

	public void clear() {
		clear(MinecraftClient.IS_SYSTEM_MAC);
		beginWrite(true);
	}

	public void begin() {
		beginWrite(true);
	}

	public void end() {
		endWrite();
		MinecraftClient.getInstance().getFramebuffer().beginWrite(true);
	}

    public void copyColorFrom(Framebuffer framebuffer) {
        RenderSystem.assertOnRenderThreadOrInit();
        GlStateManager._glBindFramebuffer(GlConst.GL_READ_FRAMEBUFFER, framebuffer.fbo);
        GlStateManager._glBindFramebuffer(GlConst.GL_DRAW_FRAMEBUFFER, this.fbo);
        GlStateManager._glBlitFrameBuffer(
                0, 0, framebuffer.textureWidth, framebuffer.textureHeight, 0, 0, this.textureWidth, this.textureHeight, GlConst.GL_COLOR_BUFFER_BIT, GlConst.GL_NEAREST
        );
        GlStateManager._glBindFramebuffer(GlConst.GL_FRAMEBUFFER, 0);
    }

    public void drawWithColorModulator(int width, int height, boolean disableBlend) {
        this.drawInternal(width, height, disableBlend);
    }

    private void drawInternal(int width, int height, boolean disableBlend) {
        RenderSystem.assertOnRenderThread();
        GlStateManager._colorMask(true, true, true, false);
        GlStateManager._disableDepthTest();
        GlStateManager._depthMask(false);
        GlStateManager._viewport(0, 0, width, height);
        if (disableBlend) {
            GlStateManager._disableBlend();
        } else {
            GlStateManager._enableBlend();
            RenderSystem.defaultBlendFunc();
        }

        ShaderProgram shaderProgram = CeruleanShaders.BLIT_COLOR;
        shaderProgram.addSampler("DiffuseSampler", this.colorAttachment);
        shaderProgram.getUniform("ColorModulate").set(RenderSystem.getShaderColor());

        shaderProgram.bind();
        BufferBuilder bufferBuilder = RenderSystem.renderThreadTesselator().begin(VertexFormat.DrawMode.QUADS, VertexFormats.BLIT_SCREEN);
        bufferBuilder.vertex(0.0F, 0.0F, 0.0F);
        bufferBuilder.vertex(1.0F, 0.0F, 0.0F);
        bufferBuilder.vertex(1.0F, 1.0F, 0.0F);
        bufferBuilder.vertex(0.0F, 1.0F, 0.0F);
        BufferRenderer.draw(bufferBuilder.end());
        shaderProgram.unbind();
        GlStateManager._depthMask(true);
        GlStateManager._colorMask(true, true, true, true);
    }

	public void debugWrite() {
		int width = this.textureWidth;
		int height = this.textureHeight;
		NativeImage nativeImage = new NativeImage(width, height, false);
		RenderSystem.bindTexture(this.getColorAttachment());
		nativeImage.loadFromTextureImage(0, true);
		nativeImage.mirrorVertically();
		try {
			Files.write(Paths.get("debug_wlfb.png"), nativeImage.getBytes());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
