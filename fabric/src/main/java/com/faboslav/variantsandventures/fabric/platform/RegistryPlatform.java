package com.faboslav.variantsandventures.fabric.platform;

import com.faboslav.variantsandventures.common.registry.RegistryProvider;
import com.faboslav.variantsandventures.fabric.registry.FabricRegistryProvider;
import net.minecraft.core.Registry;

public final class RegistryPlatform implements com.faboslav.variantsandventures.common.platform.RegistryPlatform
{
	@Override
	public <T> RegistryProvider<T> create(Registry<T> registry, String namespace) {
		return new FabricRegistryProvider<>(registry, namespace);
	}
}
