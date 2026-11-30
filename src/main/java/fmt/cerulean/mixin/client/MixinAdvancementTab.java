package fmt.cerulean.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import fmt.cerulean.advancement.CeruleanAdvancementTab;
import fmt.cerulean.advancement.CeruleanAdvancementWidget;
import net.minecraft.advancement.AdvancementDisplay;
import net.minecraft.advancement.PlacedAdvancement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.advancement.AdvancementTab;
import net.minecraft.client.gui.screen.advancement.AdvancementTabType;
import net.minecraft.client.gui.screen.advancement.AdvancementWidget;
import net.minecraft.client.gui.screen.advancement.AdvancementsScreen;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(AdvancementTab.class)
public class MixinAdvancementTab {
    @WrapOperation(method = "<init>(Lnet/minecraft/client/MinecraftClient;Lnet/minecraft/client/gui/screen/advancement/AdvancementsScreen;Lnet/minecraft/client/gui/screen/advancement/AdvancementTabType;ILnet/minecraft/advancement/PlacedAdvancement;Lnet/minecraft/advancement/AdvancementDisplay;)V",
            at = @At(value = "NEW", target = "net/minecraft/client/gui/screen/advancement/AdvancementWidget"))
    private AdvancementWidget cerulean$widget(AdvancementTab tab, MinecraftClient client, PlacedAdvancement root, AdvancementDisplay display, Operation<AdvancementWidget> original) {
        if ((Object)this instanceof CeruleanAdvancementTab) {
            return new CeruleanAdvancementWidget((AdvancementTab) (Object)this, client, root, display);
        }
        return original.call(this, client, root, display);
    }

	@Inject(method = "create", at = @At("HEAD"), cancellable = true)
	private static void cerulean$createTab(MinecraftClient client, AdvancementsScreen screen, int index, PlacedAdvancement root, CallbackInfoReturnable<AdvancementTab> cir) {
		if (root.getAdvancementEntry().id().getNamespace().equals("cerulean")) {
			Optional<AdvancementDisplay> optional = root.getAdvancement().display();
			if (optional.isEmpty()) {
				cir.setReturnValue(null);
			} else {
				for (AdvancementTabType advancementTabType : AdvancementTabType.values()) {
					if (index < advancementTabType.getTabCount()) {
						cir.setReturnValue(new CeruleanAdvancementTab(client, screen, advancementTabType, index, root, optional.get()));
						return;
					}

					index -= advancementTabType.getTabCount();
				}

				cir.setReturnValue(null);
			}
		}
	}
}
