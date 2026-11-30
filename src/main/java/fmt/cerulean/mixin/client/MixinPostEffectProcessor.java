package fmt.cerulean.mixin.client;

import fmt.cerulean.client.render.frame.CeruleanFramebuffers;
import fmt.cerulean.client.render.frame.WindowLikeFramebuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.PostEffectProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PostEffectProcessor.class)
public class MixinPostEffectProcessor {
    @Inject(method = "render", at = @At("HEAD"))
    private void cerulean$copyMainFb(float tickDelta, CallbackInfo ci) {
        WindowLikeFramebuffer fb = CeruleanFramebuffers.getMainCopy_ColorIncipient();
        fb.clear();
        fb.copyColorFrom(MinecraftClient.getInstance().getFramebuffer());
        MinecraftClient.getInstance().getFramebuffer().beginWrite(false);
    }
}
