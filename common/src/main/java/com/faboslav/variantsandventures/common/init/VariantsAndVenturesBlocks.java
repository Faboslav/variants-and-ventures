package com.faboslav.variantsandventures.common.init;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
import com.faboslav.variantsandventures.common.registry.RegistryProvider;
import com.faboslav.variantsandventures.common.registry.RegistryProviders;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * @see Blocks
 */
public final class VariantsAndVenturesBlocks
{
	public static final RegistryProvider<Block> BLOCKS = RegistryProviders.create(BuiltInRegistries.BLOCK, VariantsAndVentures.MOD_ID);

	private VariantsAndVenturesBlocks() {
	}
}
