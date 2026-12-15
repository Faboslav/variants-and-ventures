package com.faboslav.variantsandventures.common.platform;

import com.faboslav.variantsandventures.common.network.base.Network;
import net.minecraft.resources.Identifier;

public interface NetworkPlatform
{
	Network create(Identifier channel, int protocolVersion);
}
