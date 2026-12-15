package com.faboslav.variantsandventures.common.tag;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;

public final class VariantsAndVenturesTags
{
	//? if >= 1.21 {
	public static final TagKey<Biome> HAS_BOGGED = biomeTag("has_bogged");
	//?}
	//? if >= 26.4 {
	public static final TagKey<Biome> HAS_FROSTBITE = biomeTag("has_frostbite");
	//?} else {
	/*public static final TagKey<Biome> HAS_GELID = biomeTag("has_gelid");
	*///?}
	public static final TagKey<Biome> HAS_HUSK = biomeTag("has_husk");
	public static final TagKey<Biome> HAS_MURK = biomeTag("has_murk");
	//? if >= 1.21.11 {
	public static final TagKey<Biome> HAS_PARCHED = biomeTag("has_parched");
	//?}
	public static final TagKey<Biome> HAS_STRAY = biomeTag("has_stray");
	public static final TagKey<Biome> HAS_THICKET = biomeTag("has_thicket");
	public static final TagKey<Biome> HAS_VERDANT = biomeTag("has_verdant");

	//? if < 26.4 {
	/*public static final TagKey<Block> GELID_IMMUNE_TO = blockTag("gelid_immune_to");
	*///?}

	private static TagKey<Biome> biomeTag(String name) {
		return TagKey.create(Registries.BIOME, VariantsAndVentures.makeID(name));
	}

	private static TagKey<Block> blockTag(String name) {
		return TagKey.create(Registries.BLOCK, VariantsAndVentures.makeID(name));
	}

	public static void init() {
	}
}
