package com.faboslav.variantsandventures.neoforge;

import com.faboslav.variantsandventures.common.VariantsAndVenturesClient;
import com.faboslav.variantsandventures.common.events.client.RegisterEntityLayersEvent;
import com.faboslav.variantsandventures.common.events.client.RegisterEntityRenderersEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

//? if >= 26.4 {
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.RegisterEvent;
//?}

//? if < 1.21.4 {
/*import com.faboslav.variantsandventures.common.events.item.RegisterItemColorEvent;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
*///?}

public final class VariantsAndVenturesClientNeoForge
{
	public static void init(IEventBus modEventBus, IEventBus eventBus) {
		VariantsAndVenturesClient.init();

		modEventBus.addListener(VariantsAndVenturesClientNeoForge::onClientSetup);
		modEventBus.addListener(VariantsAndVenturesClientNeoForge::onRegisterEntityRenderers);
		modEventBus.addListener(VariantsAndVenturesClientNeoForge::onRegisterEntityLayers);
		//? if < 1.21.4 {
		/*modEventBus.addListener(VariantsAndVenturesClientNeoForge::onRegisterItemColors);
		*///?}
	}

	private static void onClientSetup(final FMLClientSetupEvent event) {
		event.enqueueWork(() -> {
			if (ModList.get().isLoaded("yet_another_config_lib_v3")) {
				ModLoadingContext.get().registerExtensionPoint(IConfigScreenFactory.class, () -> (client, screen) -> {
					return VariantsAndVenturesClient.getConfigScreen(screen);
				});
			}
		});
	}

	//? if >= 26.4 {
	private static void onRegisterEntityRenderers(RegisterEvent event) {
		event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
			RegisterEntityRenderersEvent.EVENT.invoke(new RegisterEntityRenderersEvent(VariantsAndVenturesClientNeoForge.registerEntityRenderer(helper)));
		});
	}

	private static RegisterEntityRenderersEvent.Registrar registerEntityRenderer(
		RegisterEvent.RegisterHelper<EntityRendererProvider<?>> helper
	) {
		return new RegisterEntityRenderersEvent.Registrar()
		{
			@Override
			public <T extends Entity> void register(
				EntityType<? extends T> type,
				EntityRendererProvider<T> factory
			) {
				helper.register(BuiltInRegistries.ENTITY_TYPE.getKey(type), factory);
			}
		};
	}
	//?} else {
	/*private static void onRegisterEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		RegisterEntityRenderersEvent.EVENT.invoke(new RegisterEntityRenderersEvent(event::registerEntityRenderer));
	}
	*///?}

	private static void onRegisterEntityLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
		RegisterEntityLayersEvent.EVENT.invoke(new RegisterEntityLayersEvent(event::registerLayerDefinition));
	}

	//? if < 1.21.4 {
	/*private static void onRegisterItemColors(RegisterColorHandlersEvent.Item event) {
		RegisterItemColorEvent.EVENT.invoke(new RegisterItemColorEvent(event::register));
	}
	*///?}
}
