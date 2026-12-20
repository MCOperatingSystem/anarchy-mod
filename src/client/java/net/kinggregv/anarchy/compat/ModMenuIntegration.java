package net.kinggregv.anarchy.compat;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.kinggregv.anarchy.AnarchyScreen;

/** The settings button for Anarchy Mod in Mod Menu's mod list. Only loaded when Mod Menu is installed. */
public final class ModMenuIntegration implements ModMenuApi {
	@Override
	public ConfigScreenFactory<?> getModConfigScreenFactory() {
		return AnarchyScreen::new;
	}
}
