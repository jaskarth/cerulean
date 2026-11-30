package fmt.cerulean.mixin.client.audio;

import com.llamalad7.mixinextras.sugar.Local;
import fmt.cerulean.client.sound.CeruleanSfx;
import net.minecraft.client.sound.Channel;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.client.sound.SoundSystem;
import net.minecraft.sound.SoundCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundSystem.class)
public class MixinSoundSystem {
    @Inject(method = "play(Lnet/minecraft/client/sound/SoundInstance;)V", at = @At(value = "INVOKE", target = "Ljava/util/Map;put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", ordinal = 1, shift = At.Shift.BEFORE))
    private void cerulean$addSfx(SoundInstance sound, CallbackInfo ci, @Local Channel.SourceManager sourceManager) {
        if (!CeruleanSfx.SFX_ENABLED) {
            return;
        }

        int pointer = sourceManager.source.pointer;

        if (sound.getCategory() != SoundCategory.MASTER && sound.getCategory() != SoundCategory.MUSIC) {
            CeruleanSfx.applyTo(pointer);
        }
    }
}