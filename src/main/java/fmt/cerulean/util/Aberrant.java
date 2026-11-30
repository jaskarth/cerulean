package fmt.cerulean.util;

import net.minecraft.item.ItemStack;

public interface Aberrant {
	
	boolean cerulean$isWaxed();

	void cerulean$setWaxed(boolean waxed);

	ItemStack cerulean$getTemplate(int slot);
}
