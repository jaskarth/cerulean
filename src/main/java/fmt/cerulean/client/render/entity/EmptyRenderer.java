package fmt.cerulean.client.render.entity;

import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory.Context;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;

public class EmptyRenderer extends EntityRenderer<Entity> {

	public EmptyRenderer(Context ctx) {
		super(ctx);
	}

	@Override
	public Identifier getTexture(Entity entity) {
		return null;
	}
}
