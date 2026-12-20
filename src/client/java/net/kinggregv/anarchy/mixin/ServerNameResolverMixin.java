package net.kinggregv.anarchy.mixin;

import net.kinggregv.anarchy.UnblockedCheck;
import net.minecraft.client.multiplayer.resolver.AddressCheck;
import net.minecraft.client.multiplayer.resolver.ServerNameResolver;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Every server address (joining and the server list's ping) goes through ServerNameResolver's AddressCheck. */
@Mixin(ServerNameResolver.class)
abstract class ServerNameResolverMixin {
	@ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true)
	private static AddressCheck anarchy$unblock(AddressCheck mojang) {
		return new UnblockedCheck(mojang);
	}
}
