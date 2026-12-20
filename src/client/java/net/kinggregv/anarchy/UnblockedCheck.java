package net.kinggregv.anarchy;

import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ResolvedServerAddress;
import net.minecraft.client.multiplayer.resolver.ServerAddress;

/** Wraps Mojang's blocked-server check: while the mod is on, every server is allowed. */
public record UnblockedCheck(AddressCheck mojang) implements AddressCheck {
	@Override
	public boolean isAllowed(ResolvedServerAddress address) {
		boolean allowed = mojang.isAllowed(address);
		if (allowed || !AnarchyClient.enabled()) return allowed;
		AnarchyClient.LOG.info("Mojang blocked {} ({}), joining anyway", address.getHostName(), address.getHostIp());
		return true;
	}

	@Override
	public boolean isAllowed(ServerAddress address) {
		boolean allowed = mojang.isAllowed(address);
		if (allowed || !AnarchyClient.enabled()) return allowed;
		AnarchyClient.LOG.info("Mojang blocked {}, joining anyway", address.getHost());
		return true;
	}
}
