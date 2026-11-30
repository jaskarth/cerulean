package fmt.cerulean.client.render;

import fmt.cerulean.mixin.client.GameRendererAccessor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.util.Identifier;

public class CeruleanVfx {
    public static void updateIsInPlastic(boolean isInPlastic) {
        GameRenderer renderer = MinecraftClient.getInstance().gameRenderer;
        if (isInPlastic) {
            if (renderer.getPostProcessor() == null || !renderer.getPostProcessor().getName().contains("c_depthblur")) {
                ((GameRendererAccessor) renderer).invoke$loadPostProcessor(Identifier.ofVanilla("shaders/post/c_depthblur.json"));
            }
        } else {
            if (renderer.getPostProcessor() != null && renderer.getPostProcessor().getName().contains("c_depthblur")) {
                renderer.disablePostProcessor();
            }
        }
    }

    public static void updateWearingAnaglyphGlasses(boolean isWearing) {
        GameRenderer renderer = MinecraftClient.getInstance().gameRenderer;
        if (isWearing) {
            if (renderer.getPostProcessor() == null || !renderer.getPostProcessor().getName().contains("c_aberration")) {
                ((GameRendererAccessor) renderer).invoke$loadPostProcessor(Identifier.ofVanilla("shaders/post/c_aberration.json"));
            }
        } else {
            if (renderer.getPostProcessor() != null && renderer.getPostProcessor().getName().contains("c_aberration")) {
                renderer.disablePostProcessor();
            }
        }
    }
}
