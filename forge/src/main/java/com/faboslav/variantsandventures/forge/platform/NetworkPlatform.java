package com.faboslav.variantsandventures.forge.platform;

import com.faboslav.variantsandventures.common.network.base.Network;
import com.faboslav.variantsandventures.forge.network.ForgeNetwork;
import net.minecraft.resources.Identifier;

public final class NetworkPlatform implements com.faboslav.variantsandventures.common.platform.NetworkPlatform
{
	@Override
	public Network create(Identifier channel, int protocolVersion) {
		return new ForgeNetwork(channel, protocolVersion);
	}
}
