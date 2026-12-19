package com.techmonkey.flooflandgui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

/** Vanilla's dark grey label colour becomes white while an inventory/container screen is open (Default Dark Mode look). */
public final class DarkGuiText {
	private static final int LABEL_GREY = 0x404040;
	private static final int LABEL_GREY_ALT = 0x3F3F3F;
	private static final int WHITE = 0xFFFFFF;

	private DarkGuiText() {}

	public static int recolor(int color) {
		int rgb = color & 0xFFFFFF;
		if (rgb != LABEL_GREY && rgb != LABEL_GREY_ALT) return color;
		if (!(Minecraft.getInstance().gui.screen() instanceof AbstractContainerScreen<?>)) return color;
		int alpha = color >>> 24;
		return ((alpha == 0 ? 0xFF : alpha) << 24) | WHITE;
	}
}
