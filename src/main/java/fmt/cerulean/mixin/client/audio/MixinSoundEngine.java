package fmt.cerulean.mixin.client.audio;

import com.llamalad7.mixinextras.sugar.Local;
import fmt.cerulean.client.sound.CeruleanSfx;
import net.minecraft.client.sound.SoundEngine;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.EXTEfx;
import org.lwjgl.openal.SOFTOutputLimiter;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.nio.IntBuffer;

@Mixin(SoundEngine.class)
public class MixinSoundEngine {
    @ModifyArg(method = "init", at = @At(value = "INVOKE", target = "Lorg/lwjgl/openal/ALC10;alcCreateContext(JLjava/nio/IntBuffer;)J"), index = 1)
    public IntBuffer cerulean$get(IntBuffer attrList, @Local MemoryStack memoryStack) {
        int c = 0;
        if (attrList.capacity() == 3) {
            attrList = memoryStack.callocInt(5);
            // Vanilla attributes
            attrList.put(SOFTOutputLimiter.ALC_OUTPUT_LIMITER_SOFT).put(ALC10.ALC_TRUE);
            // We need 2 sends
            attrList.put(EXTEfx.ALC_MAX_AUXILIARY_SENDS).put(2);
            // Null terminator
            attrList.put(c++);

            attrList.flip();
            return attrList;
        } else {
            CeruleanSfx.SFX_ENABLED = false;
        }

        return attrList;
    }

    @Inject(method = "init", at = @At(value = "INVOKE", target = "Lorg/lwjgl/openal/AL;createCapabilities(Lorg/lwjgl/openal/ALCCapabilities;)Lorg/lwjgl/openal/ALCapabilities;", shift = At.Shift.AFTER))
    public void replicant$contextDebug(String deviceSpecifier, boolean directionalAudio, CallbackInfo ci) {
        CeruleanSfx.setup();
    }

    @Inject(method = "close", at = @At("HEAD"))
    private void cerulean$close(CallbackInfo ci) {
        CeruleanSfx.close();
    }
}
