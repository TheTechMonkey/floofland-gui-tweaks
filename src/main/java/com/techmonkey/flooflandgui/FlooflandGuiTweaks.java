package com.techmonkey.flooflandgui;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class FlooflandGuiTweaks implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		if (FabricLoader.getInstance().isModLoaded("trashslot")) {
			TrashSlotSettingsReset.runOnce();
		}
	}
}
