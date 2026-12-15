//? if >= 1.21 {
package com.faboslav.variantsandventures.common.init;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
import com.faboslav.variantsandventures.common.mixin.JigsawStructureAccessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.levelgen.structure.structures.JigsawStructure;
import net.minecraft.world.level.levelgen.structure.pools.alias.PoolAliasBinding;

//? if >=1.21.5 {
import net.minecraft.world.level.levelgen.structure.pools.alias.RandomGroupPoolAlias;
import net.minecraft.world.level.levelgen.structure.pools.alias.RandomPoolAlias;
import net.minecraft.util.random.WeightedList;
//?} else {
/*import net.minecraft.world.level.levelgen.structure.pools.alias.Random;
import net.minecraft.world.level.levelgen.structure.pools.alias.RandomGroup;
import net.minecraft.util.random.SimpleWeightedRandomList;
*///?}

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class VariantsAndVenturesStructurePoolAliases
{
	public static void init(MinecraftServer server) {
		updateTrialChamberSpawners(server);
	}

	private static void updateTrialChamberSpawners(MinecraftServer server) {
		var config = VariantsAndVentures.getConfig();
		//? if >=1.21.3 {
		var structureRegistry = server.registryAccess().lookupOrThrow(Registries.STRUCTURE);
		var structure = structureRegistry.getValue(VariantsAndVentures.makeNamespacedId("minecraft:trial_chambers"));
		/*?} else {*/
		/*var structureRegistry = server.registryAccess().registryOrThrow(Registries.STRUCTURE);
		var structure = structureRegistry.get(VariantsAndVentures.makeNamespacedId("minecraft:trial_chambers"));
		*//*?}*/

		if(!(structure instanceof JigsawStructure jigsawStructure)) {
			return;
		}

		var structureAccessor = ((JigsawStructureAccessor) (Object) jigsawStructure);

		List<PoolAliasBinding> originalPoolAliasBindings = structureAccessor.getPoolAliasBindings();
		List<PoolAliasBinding> newPoolAliasBindings = new ArrayList<>();

		for (PoolAliasBinding originalPoolAliasBinding : originalPoolAliasBindings) {
			//? if >=1.21.5 {
			if (originalPoolAliasBinding instanceof RandomGroupPoolAlias randomGroupStructurePoolAliasBinding)
			//?} else {
			/*if (originalPoolAliasBinding instanceof RandomGroup randomGroupStructurePoolAliasBinding)
			*///?}
			{
				//? if >=1.21.5 {
				RandomGroupPoolAlias newRandomGroupStructurePoolAliasBinding;
				var dataPoolBuilder = WeightedList.<List<PoolAliasBinding>>builder();
				//?} else {
				/*RandomGroup newRandomGroupStructurePoolAliasBinding;
				var dataPoolBuilder = SimpleWeightedRandomList.<List<PoolAliasBinding>>builder();
				*///?}
				var groups = randomGroupStructurePoolAliasBinding.groups().unwrap();

				for (var group : groups) {
					//? if >=1.21.5 {
					dataPoolBuilder.add(group.value());
					//?} else {
					/*dataPoolBuilder.add(group.data());
					 *///?}
				}

				if (config.enableMurkSpawnersInTrialChambers) {
					dataPoolBuilder.add(List.of(
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/ranged",
							"trial_chambers/spawner/ranged/murk"
						),
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/slow_ranged",
							"trial_chambers/spawner/slow_ranged/murk"
						)
					));
				}

				//? if >= 1.21.11 {
				if (config.enableParchedSpawnersInTrialChambers) {
					dataPoolBuilder.add(List.of(
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/ranged",
							"trial_chambers/spawner/ranged/parched"
						),
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/slow_ranged",
							"trial_chambers/spawner/slow_ranged/parched"
						)
					));
				}
				//?}

				if (config.enableVerdantSpawnersInTrialChambers) {
					dataPoolBuilder.add(List.of(
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/ranged",
							"trial_chambers/spawner/ranged/verdant"
						),
						PoolAliasBinding.direct(
							"trial_chambers/spawner/contents/slow_ranged",
							"trial_chambers/spawner/slow_ranged/verdant"
						)
					));
				}

				newRandomGroupStructurePoolAliasBinding = PoolAliasBinding.randomGroup(
					dataPoolBuilder.build()
				);

				newPoolAliasBindings.add(newRandomGroupStructurePoolAliasBinding);
			}
			//? if >=1.21.5 {
			else if (originalPoolAliasBinding instanceof RandomPoolAlias randomStructurePoolAliasBinding)
			//?} else {
			/*else if (originalPoolAliasBinding instanceof Random randomStructurePoolAliasBinding)
			*///?}
			{
				//? if >=1.21.5 {
				RandomPoolAlias newRandomStructurePoolAliasBinding;
				//?} else {
				/*Random newRandomStructurePoolAliasBinding;
				*///?}
				//? if >= 1.21.11 {
				var alias = randomStructurePoolAliasBinding.alias().identifier().getPath();
				//?} else {
				/*var alias = randomStructurePoolAliasBinding.alias().location().getPath();
				*///?}
				var registryKeys = randomStructurePoolAliasBinding.allTargets().toList();

				if (Objects.equals(alias, "trial_chambers/spawner/contents/melee")) {
					//? if >=1.21.5 {
					var dataPoolBuilder = WeightedList.<String>builder();
					//?} else {
					/*var dataPoolBuilder = SimpleWeightedRandomList.<String>builder();
					*///?}

					registryKeys.forEach(registryKey -> {
						//? if >= 1.21.11 {
						var value = registryKey.identifier().getPath();
						//?} else {
						/*var value = registryKey.location().getPath();
						*///?}
						dataPoolBuilder.add(value);
					});

					//? if >= 26.4 {
					if(config.enableFrostbiteSpawnersInTrialChambers) {
						dataPoolBuilder.add("trial_chambers/spawner/melee/frostbite");
					}
					//?}

					//? if < 26.4 {
					/*if(config.enableGelidSpawnersInTrialChambers) {
						dataPoolBuilder.add("trial_chambers/spawner/melee/gelid");
					}
					*///?}

					if(config.enableThicketSpawnersInTrialChambers) {
						dataPoolBuilder.add("trial_chambers/spawner/melee/thicket");
					}

					newRandomStructurePoolAliasBinding = PoolAliasBinding.random(
						alias, dataPoolBuilder.build()
					);
				} else {
					newRandomStructurePoolAliasBinding = randomStructurePoolAliasBinding;
				}

				newPoolAliasBindings.add(newRandomStructurePoolAliasBinding);
			} else {
				newPoolAliasBindings.add(originalPoolAliasBinding);
			}
		}

		structureAccessor.setPoolAliasBindings(newPoolAliasBindings);
	}

	private VariantsAndVenturesStructurePoolAliases() {
	}
}
//?}
