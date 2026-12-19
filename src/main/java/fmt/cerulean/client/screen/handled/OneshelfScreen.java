package fmt.cerulean.client.screen.handled;

import fmt.cerulean.Cerulean;
import fmt.cerulean.screen.OneshelfScreenHandler;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class OneshelfScreen extends HandledScreen<OneshelfScreenHandler> {
	private static final Identifier TEXTURE = Cerulean.id("textures/gui/block/oneshelf.png");
	private final OneshelfScreenHandler handler;

	public OneshelfScreen(OneshelfScreenHandler handler, PlayerInventory inventory, Text title) {
		super(handler, inventory, title);
		this.handler = handler;
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		super.render(context, mouseX, mouseY, delta);
		this.drawMouseoverTooltip(context, mouseX, mouseY);
	}

	@Override
	protected void drawBackground(DrawContext context, float delta, int mouseX, int mouseY) {
		context.drawTexture(TEXTURE, x, y, 0, 0, this.backgroundWidth, this.backgroundHeight);
	}
}
