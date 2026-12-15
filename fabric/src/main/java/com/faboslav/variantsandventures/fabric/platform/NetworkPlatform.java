package com.faboslav.variantsandventures.fabric.platform;

import com.faboslav.variantsandventures.common.network.base.Network;
import com.faboslav.variantsandventures.fabric.network.FabricNetwork;
import net.minecraft.resources.Identifier;

public final class NetworkPlatform implements com.faboslav.variantsandventures.common.platform.NetworkPlatform
{
	@Override
	public Network create(Identifier channel, int protocolVersion) {
		return new FabricNetwork(channel, protocolVersion);
	}
}
