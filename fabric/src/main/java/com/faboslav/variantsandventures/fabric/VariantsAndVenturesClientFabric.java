package com.faboslav.variantsandventures.fabric;

import com.faboslav.variantsandventures.common.VariantsAndVenturesClient;
import com.faboslav.variantsandventures.common.events.client.RegisterEntityLayersEvent;
import com.faboslav.variantsandventures.common.events.client.RegisterEntityRenderersEvent;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

//? if >= 26.4 {
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
*///?}

//? if < 1.21.4 {
/*import com.faboslav.variantsandventures.common.events.item.RegisterItemColorEvent;
import net.fabricmc.fabric.api.client.rendering.v1.ColorProviderRegistry;
*///?}

@SuppressWarnings({"deprecation"})
public final class VariantsAndVenturesClientFabric implements ClientModInitializer
{
	@Override
	public void onInitializeClient() {
		VariantsAndVenturesClient.init();

		initEvents();
	}

	private void initEvents() {
		//? if >= 26.4 {
		RegisterEntityRenderersEvent.EVENT.invoke(new RegisterEntityRenderersEvent(VariantsAndVenturesClientFabric::registerEntityRenderer));
		//?} else {
		/*RegisterEntityRenderersEvent.EVENT.invoke(new RegisterEntityRenderersEvent(EntityRendererRegistry::register));
		*///?}
		RegisterEntityLayersEvent.EVENT.invoke(new RegisterEntityLayersEvent((type, supplier) -> ModelLayerRegistry.registerModelLayer(type, supplier::get)));
		//? if < 1.21.4 {
		/*RegisterItemColorEvent.EVENT.invoke(new RegisterItemColorEvent(ColorProviderRegistry.ITEM::register));
		*///?}
	}

	//? if >= 26.4 {
	private static <T extends Entity> void registerEntityRenderer(
		EntityType<? extends T> type,
		EntityRendererProvider<T> factory
	) {
		EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, type, factory);
	}
	//?}
}
