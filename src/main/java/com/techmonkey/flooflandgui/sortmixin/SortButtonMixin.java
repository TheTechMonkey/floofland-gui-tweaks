package com.techmonkey.flooflandgui.sortmixin;

import io.github.jamalam360.sort_it_out.client.gui.SortButton;
import net.minecraft.client.gui.components.AbstractWidget;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Sort It Out has no setting to hide its sort buttons. Every sort button starts hidden and switched off,
 * so it is neither drawn nor clickable. Sorting still works with the sort key and by double-clicking an empty slot.
 */
@Mixin(value = SortButton.class, remap = false)
public class SortButtonMixin {
	@Inject(method = "<init>", at = @At("RETURN"))
	private void flooflandGui$hideSortButton(CallbackInfo ci) {
		AbstractWidget button = (AbstractWidget) (Object) this;
		button.setVisible(false);
		button.active = false;
	}
}
