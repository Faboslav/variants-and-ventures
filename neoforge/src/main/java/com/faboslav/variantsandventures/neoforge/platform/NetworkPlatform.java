package com.faboslav.variantsandventures.neoforge.platform;

import com.faboslav.variantsandventures.common.network.base.Network;
import com.faboslav.variantsandventures.neoforge.network.NeoForgeNetwork;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;

public final class NetworkPlatform implements com.faboslav.variantsandventures.common.platform.NetworkPlatform
{
	private static NeoForgeNetwork network;

	@Override
	public Network create(Identifier channel, int protocolVersion) {
		network = new NeoForgeNetwork(channel, protocolVersion);
		return network;
	}

	public static void onRegisterPayloadHandlers(RegisterPayloadHandlersEvent event) {
		if (network != null) {
			network.onNetworkSetup(event);
		}
	}
}
