package fmt.cerulean.mixin.client;

import fmt.cerulean.client.render.frame.CeruleanFramebuffers;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.JsonEffectShaderProgram;
import net.minecraft.client.gl.PostEffectPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PostEffectPass.class)
public class MixinPostEffectPass {
    @Shadow
    @Final
    private JsonEffectShaderProgram program;

    @Shadow
    @Final
    public Framebuffer input;

    @Inject(method = "render", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gl/JsonEffectShaderProgram;bindSampler(Ljava/lang/String;Ljava/util/function/IntSupplier;)V", ordinal = 0))
    private void cerulean$addShaderFragments(float time, CallbackInfo ci) {
        this.program.bindSampler("Cerulean_DepthSampler", CeruleanFramebuffers.getMainCopy_DepthIncipient()::getDepthAttachment);
        this.program.bindSampler("Cerulean_MainSampler", CeruleanFramebuffers.getMainCopy_ColorIncipient()::getColorAttachment);
        float far = MinecraftClient.getInstance().gameRenderer.getFarPlaneDistance();
        this.program.getUniformByNameOrDummy("Cerulean_FarPlane").set(far);
    }
}
