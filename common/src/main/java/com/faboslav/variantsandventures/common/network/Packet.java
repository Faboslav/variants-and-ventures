package com.faboslav.variantsandventures.common.network;

import com.faboslav.variantsandventures.common.network.base.PacketType;

public interface Packet<T extends Packet<T>>
{
	PacketType<T> type();
}
