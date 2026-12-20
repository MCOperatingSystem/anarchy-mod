package net.kinggregv.anarchy;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Anarchy Mod: Minecraft ignores Mojang's list of blocked servers (see ServerNameResolverMixin). */
public final class AnarchyClient implements ClientModInitializer {
	public static final Logger LOG = LoggerFactory.getLogger("anarchy");
	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("anarchy-mod.properties");
	private static boolean enabled = true;
	private static boolean loaded;

	@Override
	public void onInitializeClient() {
		load();
		if (Boolean.getBoolean("anarchy.smoketest")) SmokeTest.register();
	}

	/** Read lazily too: the server list can be resolved before the entrypoint runs. */
	public static boolean enabled() {
		if (!loaded) load();
		return enabled;
	}

	public static void setEnabled(boolean value) {
		enabled = value;
		Properties p = new Properties();
		p.setProperty("join-blocked-servers", Boolean.toString(value));
		try (var out = Files.newOutputStream(FILE)) {
			p.store(out, "Anarchy Mod");
		} catch (IOException e) {
			LOG.warn("Couldn't save {}", FILE, e);
		}
	}

	private static synchronized void load() {
		loaded = true;
		if (!Files.exists(FILE)) return;
		Properties p = new Properties();
		try (var in = Files.newInputStream(FILE)) {
			p.load(in);
			enabled = !"false".equalsIgnoreCase(p.getProperty("join-blocked-servers", "true").strip());
		} catch (Exception e) {
			LOG.warn("Couldn't read {}, joining blocked servers stays on", FILE, e);
		}
	}

	public static void setScreen(Minecraft mc, Screen screen) {
		//? if >=26.2 {
		mc.gui.setScreen(screen);
		//?} else {
		/*mc.setScreen(screen);
		*///?}
	}

	public static Screen screen(Minecraft mc) {
		//? if >=26.2 {
		return mc.gui.screen();
		//?} else {
		/*return mc.screen;
		*///?}
	}
}
