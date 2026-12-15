package com.faboslav.variantsandventures.common.mixin.datafix;

import net.minecraft.util.datafix.schemas.V1460;
import org.spongepowered.asm.mixin.Mixin;

//? if >= 26.4 {
import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.types.templates.TypeTemplate;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Map;
import java.util.function.Supplier;
//?}

@Mixin(V1460.class)
public abstract class V1460Mixin
{
	//? if >= 26.4 {
	@Shadow
	protected static void registerMob(Schema schema, Map<String, Supplier<TypeTemplate>> map, String string) {
	}

	@Inject(method = "registerEntities", at = @At("RETURN"))
	public void registerModdedEntities(Schema schema, CallbackInfoReturnable<Map<String, Supplier<TypeTemplate>>> cir) {
		var registeredEntities = cir.getReturnValue();

		registerMob(schema, registeredEntities, "variantsandventures:gelid");
	}
	//?}
}