package com.faboslav.variantsandventures.common.platform;

import java.util.ServiceLoader;

public final class PlatformHooks
{
	public static final RegistryPlatform REGISTRY_PLATFORM = load(RegistryPlatform.class);
	public static final NetworkPlatform NETWORK_PLATFORM = load(NetworkPlatform.class);

	public static <T> T load(Class<T> service) {
		T loadedService = ServiceLoader.load(service)
			.findFirst()
			.orElseThrow(() -> new NullPointerException("No implementation found for " + service.getName()));
		return loadedService;
	}
}
