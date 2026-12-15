//? if >= 26.4 {
package com.faboslav.variantsandventures.common.datafix.fixes;

import com.mojang.datafixers.schemas.Schema;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Dynamic;
import net.minecraft.util.datafix.fixes.SimpleEntityRenameFix;

import java.util.Objects;

public class GelidFix extends SimpleEntityRenameFix
{
	public GelidFix(Schema outputSchema) {
		super("GelidFix", outputSchema, false);
	}

	@Override
	protected Pair<String, Dynamic<?>> getNewNameAndTag(String name, Dynamic<?> tag) {
		if (Objects.equals("variantsandventures:gelid", name)) {
			return Pair.of("minecraft:frostbite", tag);
		}

		return Pair.of(name, tag);
	}
}
//?}