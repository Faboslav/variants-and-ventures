package com.faboslav.variantsandventures.common.network.base;

import com.faboslav.variantsandventures.common.network.Packet;

public interface ClientboundPacketType<T extends Packet<T>> extends PacketType<T>
{
	Runnable handle(T message);
}
