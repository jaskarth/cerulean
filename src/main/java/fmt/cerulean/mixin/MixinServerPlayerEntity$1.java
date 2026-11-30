package fmt.cerulean.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import fmt.cerulean.util.SyncHandlerDuck;
import net.minecraft.server.network.ServerPlayerEntity;

@Mixin(targets = "net/minecraft/server/network/ServerPlayerEntity$1")
public class MixinServerPlayerEntity$1 implements SyncHandlerDuck {
	@Shadow
	ServerPlayerEntity field_29182;

	@Override
	public ServerPlayerEntity cerulean$getPlayer() {
		return field_29182;
	}
}
