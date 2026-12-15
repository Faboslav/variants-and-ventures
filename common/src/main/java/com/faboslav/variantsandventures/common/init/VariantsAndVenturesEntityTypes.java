package com.faboslav.variantsandventures.common.init;

import com.faboslav.variantsandventures.common.VariantsAndVentures;
import com.faboslav.variantsandventures.common.entity.mob.MurkEntity;
import com.faboslav.variantsandventures.common.entity.mob.ThicketEntity;
import com.faboslav.variantsandventures.common.entity.mob.VerdantEntity;
import com.faboslav.variantsandventures.common.events.lifecycle.AddSpawnBiomeModificationsEvent;
import com.faboslav.variantsandventures.common.events.lifecycle.RegisterEntityAttributesEvent;
import com.faboslav.variantsandventures.common.events.lifecycle.RegisterEntitySpawnRestrictionsEvent;
import com.faboslav.variantsandventures.common.registry.RegistryProvider;
import com.faboslav.variantsandventures.common.registry.RegistryProviders;
import com.faboslav.variantsandventures.common.tag.VariantsAndVenturesTags;
import com.faboslav.variantsandventures.common.versions.VersionedEntityTypeResourceId;
import com.faboslav.variantsandventures.common.versions.VersionedSpawnPlacementType;
import net.minecraft.SharedConstants;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.levelgen.Heightmap;

//? if < 26.2 {
/*import net.minecraft.world.level.block.Blocks;
*///?}

//? if < 26.4 {
/*import com.faboslav.variantsandventures.common.entity.mob.GelidEntity;
*///?}

import java.util.function.Supplier;

public final class VariantsAndVenturesEntityTypes
{
	public static final RegistryProvider<EntityType<?>> ENTITY_TYPES = RegistryProviders.create(BuiltInRegistries.ENTITY_TYPE, VariantsAndVentures.MOD_ID);
	public static boolean previousUseChoiceTypeRegistrations = SharedConstants.CHECK_DATA_FIXER_SCHEMA;

	//? if < 26.4 {
	/*public static final Supplier<EntityType<GelidEntity>> GELID;
	*///?}
	public static final Supplier<EntityType<MurkEntity>> MURK;
	public static final Supplier<EntityType<ThicketEntity>> THICKET;
	public static final Supplier<EntityType<VerdantEntity>> VERDANT;

	static {
		SharedConstants.CHECK_DATA_FIXER_SCHEMA = false;
		//? if < 26.4 {
		/*GELID = ENTITY_TYPES.register("gelid", () -> EntityType.Builder.of(GelidEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F).immuneTo(/^? if >= 26.2 {^/VariantsAndVenturesTags.GELID_IMMUNE_TO/^?} else {^//^Blocks.POWDER_SNOW^//^?}^/)/^? if >=1.21 {^/.eyeHeight(1.74F).passengerAttachments(2.075F).ridingOffset(-0.7F)/^?}^/.clientTrackingRange(8).build(VersionedEntityTypeResourceId.create("gelid")));
		*///?}
		MURK = ENTITY_TYPES.register("murk", () -> EntityType.Builder.of(MurkEntity::new, MobCategory.MONSTER).sized(0.6F, 1.99F)/*? if >=1.21 {*/.eyeHeight(1.74F).ridingOffset(-0.7F)/*?}*/.clientTrackingRange(8).build(VersionedEntityTypeResourceId.create("murk")));
		THICKET = ENTITY_TYPES.register("thicket", () -> EntityType.Builder.of(ThicketEntity::new, MobCategory.MONSTER).sized(0.6F, 1.95F)/*? if >=1.21 {*/.eyeHeight(1.74F).passengerAttachments(2.075F).ridingOffset(-0.7F)/*?}*/.clientTrackingRange(8).build(VersionedEntityTypeResourceId.create("thicket")));
		VERDANT = ENTITY_TYPES.register("verdant", () -> EntityType.Builder.of(VerdantEntity::new, MobCategory.MONSTER).sized(0.6F, 1.99F)/*? if >=1.21 {*/.eyeHeight(1.74F).ridingOffset(-0.7F)/*?}*/.clientTrackingRange(8).build(VersionedEntityTypeResourceId.create("verdant")));
		SharedConstants.CHECK_DATA_FIXER_SCHEMA = previousUseChoiceTypeRegistrations;
	}
	public static void registerEntityAttributes(RegisterEntityAttributesEvent event) {
		//? if < 26.4 {
		/*event.register(VariantsAndVenturesEntityTypes.GELID.get(), GelidEntity.createGelidAttributes());
		*///?}
		event.register(VariantsAndVenturesEntityTypes.MURK.get(), MurkEntity.createMurkAttributes());
		event.register(VariantsAndVenturesEntityTypes.THICKET.get(), ThicketEntity.createAttributes());
		event.register(VariantsAndVenturesEntityTypes.VERDANT.get(), VerdantEntity.createAttributes());
	}

	public static void registerEntitySpawnRestrictions(RegisterEntitySpawnRestrictionsEvent event) {
		event.register(
			MURK.get(),
			VersionedSpawnPlacementType.IN_WATER,
			Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
			MurkEntity::canSpawn
		);
	}

	public static void addSpawnBiomeModifications(AddSpawnBiomeModificationsEvent event) {
		if (VariantsAndVentures.getConfig().enableMurk && VariantsAndVentures.getConfig().enableMurkSpawns) {
			event.add(
				VariantsAndVenturesTags.HAS_MURK,
				MobCategory.MONSTER,
				MURK.get(),
				VariantsAndVentures.getConfig().murkSpawnWeight,
				VariantsAndVentures.getConfig().murkSpawnMinGroupSize,
				VariantsAndVentures.getConfig().murkSpawnMaxGroupSize
			);
		}
	}
}
