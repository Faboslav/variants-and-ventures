package com.faboslav.variantsandventures.common.network;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
//? if < 26.4 {
/*import com.faboslav.variantsandventures.common.network.packet.SyncZombieIsShakingPacketFromServer;
*///?}

public final class MessageHandler
{
	public static final NetworkChannel DEFAULT_CHANNEL = new NetworkChannel(VariantsAndVentures.makeID("networking"), 1);

	public static void init() {
		//? if < 26.4 {
		/*DEFAULT_CHANNEL.register(SyncZombieIsShakingPacketFromServer.TYPE);
		*///?}
	}
}
