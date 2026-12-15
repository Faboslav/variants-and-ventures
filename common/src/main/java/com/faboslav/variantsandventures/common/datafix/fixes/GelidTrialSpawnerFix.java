//? if >= 26.4 {
package com.faboslav.variantsandventures.common.datafix.fixes;

import com.mojang.datafixers.DSL;
import com.mojang.datafixers.Typed;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import net.minecraft.util.datafix.fixes.NamedEntityFix;
import net.minecraft.util.datafix.fixes.References;

import java.util.Objects;

public class GelidTrialSpawnerFix extends NamedEntityFix
{
	public GelidTrialSpawnerFix(Schema outputSchema) {
		super(outputSchema, false, "GelidTrialSpawnerFix", References.BLOCK_ENTITY, "minecraft:trial_spawner");
	}

	@Override
	protected Typed<?> fix(Typed<?> entity) {
		return entity.update(DSL.remainderFinder(), tag -> tag
			.update("normal_config", GelidTrialSpawnerFix::fixConfig)
			.update("ominous_config", GelidTrialSpawnerFix::fixConfig)
		);
	}

	private static Dynamic<?> fixConfig(Dynamic<?> config) {
		return config.update("spawn_potentials", spawnPotentials -> spawnPotentials.createList(
			spawnPotentials.asStream().map(spawnPotential -> spawnPotential.update("data", data -> data.update("entity", entity -> entity.update("id", id -> {
				if (Objects.equals("variantsandventures:gelid", id.asString(""))) {
					return id.createString("minecraft:frostbite");
				}

				return id;
			}))))
		));
	}
}
//?}