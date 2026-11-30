package fmt.cerulean.mixin.transfixture;

import fmt.cerulean.Cerulean;
import fmt.cerulean.client.effects.DreamscapeEffects;
import fmt.cerulean.client.effects.SkiesEffects;
import net.fabricmc.fabric.api.client.rendering.v1.DimensionRenderingRegistry;
import net.minecraft.client.render.DimensionEffects;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(targets = "net.neoforged.neoforge.client.event.RegisterDimensionSpecialEffectsEvent")
@Pseudo
public class MixinRegisterDimensionSpecialEffectsEvent {

	@Inject(method = "<init>(Ljava/util/Map;)V", at = @At("TAIL"))
	public void cerulean$injectDimensionEffects(Map<Identifier, DimensionEffects> effects, CallbackInfo ci) {
        effects.put(Cerulean.id("dreamscape"), new DreamscapeEffects());
        effects.put(Cerulean.id("skies"), new SkiesEffects());
	}
}