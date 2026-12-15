package com.faboslav.variantsandventures.common.platform;

import com.faboslav.variantsandventures.common.registry.RegistryProvider;
import net.minecraft.core.Registry;

public interface RegistryPlatform
{
	<T> RegistryProvider<T> create(Registry<T> registry, String namespace);
}
