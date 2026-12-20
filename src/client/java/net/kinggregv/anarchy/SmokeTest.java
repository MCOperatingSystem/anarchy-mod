package net.kinggregv.anarchy;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerNameResolver;

import java.lang.reflect.Field;

/**
 * Automated in-game check, run with ./gradlew :VERSION:runClient -Psmoketest: opens the settings
 * screen, checks the server resolver uses the unblocking check and that a blocked address gets
 * through, then prints "[anarchy smoke test] OK" (or FAILED) and quits.
 */
final class SmokeTest {
	private SmokeTest() {}

	private static int ticks;

	static void register() {
		ClientTickEvents.END_CLIENT_TICK.register(mc -> {
			ticks++;
			if (ticks == 300) {
				AnarchyClient.setScreen(mc, new AnarchyScreen(AnarchyClient.screen(mc)));
			} else if (ticks == 360) {
				String problem;
				try {
					problem = run(mc);
				} catch (Throwable t) {
					t.printStackTrace();
					problem = t.toString();
				}
				System.out.println(problem == null ? "[anarchy smoke test] OK" : "[anarchy smoke test] FAILED: " + problem);
				System.out.flush();
				Runtime.getRuntime().halt(problem == null ? 0 : 1);
			}
		});
	}

	private static String run(net.minecraft.client.Minecraft mc) throws Exception {
		if (!(AnarchyClient.screen(mc) instanceof AnarchyScreen s)) return "settings screen not open";
		s.onClose();
		AddressCheck check = null;
		for (Field f : ServerNameResolver.class.getDeclaredFields()) {
			if (f.getType() == AddressCheck.class) {
				f.setAccessible(true);
				check = (AddressCheck) f.get(ServerNameResolver.DEFAULT);
			}
		}
		if (!(check instanceof UnblockedCheck)) return "resolver check is " + check;
		AddressCheck blockAll = new AddressCheck() {
			public boolean isAllowed(net.minecraft.client.multiplayer.resolver.ResolvedServerAddress a) { return false; }
			public boolean isAllowed(ServerAddress a) { return false; }
		};
		ServerAddress blocked = ServerAddress.parseString("blocked.example");
		if (!new UnblockedCheck(blockAll).isAllowed(blocked)) return "blocked server still refused";
		AnarchyClient.setEnabled(false);
		boolean refusedWhenOff = !new UnblockedCheck(blockAll).isAllowed(blocked);
		AnarchyClient.setEnabled(true);
		if (!refusedWhenOff) return "turning the mod off didn't restore Mojang's list";
		return null;
	}
}
