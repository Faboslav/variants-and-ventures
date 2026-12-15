package com.faboslav.variantsandventures.common.mixin.datafix;

import org.spongepowered.asm.mixin.Mixin;
import net.minecraft.util.datafix.DataFixers;

//? if >= 26.4 {
import com.faboslav.variantsandventures.common.datafix.fixes.GelidFix;
import com.faboslav.variantsandventures.common.datafix.fixes.GelidTrialSpawnerFix;
import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.datafixers.DataFixerBuilder;
import com.mojang.datafixers.schemas.Schema;
import net.minecraft.util.datafix.fixes.ItemRenameFix;
import net.minecraft.util.datafix.schemas.NamespacedSchema;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;
//?}

@Mixin(DataFixers.class)
public abstract class DataFixersMixin
{
	//? if >= 26.4 {
	@Definition(id = "builder", local = @Local(type = DataFixerBuilder.class, argsOnly = true))
	@Definition(id = "addSchema", method = "Lcom/mojang/datafixers/DataFixerBuilder;addSchema(ILjava/util/function/BiFunction;)Lcom/mojang/datafixers/schemas/Schema;", remap = false)
	@Expression("builder.addSchema(5122, ?)")
	@WrapOperation(method = "addFixers", at = @At("MIXINEXTRAS:EXPRESSION"))
	private static Schema addFrostbiteVersionFixes(
		DataFixerBuilder builder,
		int version,
		BiFunction<Integer, Schema, Schema> factory,
		Operation<Schema> original
	) {
		var schema = original.call(builder, version, factory);
		builder.addFixer(new GelidFix(schema));
		builder.addFixer(new GelidTrialSpawnerFix(schema));

		var frostbiteRenames = Map.of(
			"variantsandventures:gelid_spawn_egg", "minecraft:frostbite_spawn_egg"
		);

		builder.addFixer(ItemRenameFix.create(schema, "Rename variants&ventures gelid spawn egg to vanilla frostbite spawn egg", createRenamer(frostbiteRenames)));
		return schema;
	}

	@Unique
	private static UnaryOperator<String> createRenamer(Map<String, String> map) {
		return (string) -> map.getOrDefault(NamespacedSchema.ensureNamespaced(string), string);
	}
	//?}
}