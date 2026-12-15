//? if >= 26.4 {
package com.faboslav.variantsandventures.common.entity.event;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
import com.faboslav.variantsandventures.common.events.entity.EntitySpawnEvent;
import com.faboslav.variantsandventures.common.tag.VariantsAndVenturesTags;
import com.faboslav.variantsandventures.common.versions.VersionedEntityType;

public final class FrostbiteOnEntitySpawn
{
	public static boolean handleEntitySpawn(EntitySpawnEvent event) {
		return OnEntitySpawn.handleOnEntitySpawn(
			event,
			VersionedEntityType.ZOMBIE,
			VersionedEntityType.FROSTBITE,
			VariantsAndVentures.getConfig().enableBetterFrostbiteSpawns,
			VariantsAndVentures.getConfig().frostbiteSpawnChance,
			VariantsAndVentures.getConfig().frostbiteMinimumYLevel,
			VariantsAndVenturesTags.HAS_FROSTBITE
		);
	}
}
//?}