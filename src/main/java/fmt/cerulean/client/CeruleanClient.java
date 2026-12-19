package fmt.cerulean.client;

import com.mojang.blaze3d.systems.RenderSystem;
import fmt.cerulean.Cerulean;
import fmt.cerulean.block.gate.ReverseGateBlock;
import fmt.cerulean.block.entity.WellBlockEntity;
import fmt.cerulean.client.effects.DreamscapeEffects;
import fmt.cerulean.client.effects.SkiesEffects;
import fmt.cerulean.client.model.OrigamiModel;
import fmt.cerulean.client.render.*;
import fmt.cerulean.client.render.entity.EmergencyRenderer;
import fmt.cerulean.client.render.entity.EmptyRenderer;
import fmt.cerulean.client.render.entity.MemoryFrameRenderer;
import fmt.cerulean.client.render.entity.OrigamiRenderer;
import fmt.cerulean.client.render.item.EyeOfVenderer;
import fmt.cerulean.client.screen.handled.OneshelfScreen;
import fmt.cerulean.client.screen.handled.ProjectorScreen;
import fmt.cerulean.client.screen.handled.RealityAnchorScreen;
import fmt.cerulean.client.tex.CeruleanAtlasSource;
import fmt.cerulean.client.tex.CeruleanModelLoadingPlugin;
import fmt.cerulean.flow.recipe.BrushRecipes;
import fmt.cerulean.fluid.CanisterFluidType;
import fmt.cerulean.item.StarItem;
import fmt.cerulean.net.CeruleanClientNetworking;
import fmt.cerulean.net.packet.UploadMemoryPacket;
import fmt.cerulean.registry.*;
import fmt.cerulean.registry.client.CeruleanBlockEntityRenderers;
import fmt.cerulean.registry.client.CeruleanParticles;
import fmt.cerulean.registry.client.CeruleanRenderLayers;
import fmt.cerulean.world.CeruleanDimensions;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.client.model.loading.v1.ModelLoadingPlugin;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.*;
import net.minecraft.block.RedstoneWireBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.item.ClampedModelPredicateProvider;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.*;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Identifier;

import java.io.IOException;

public class CeruleanClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		CeruleanRenderLayers.init();
		CeruleanParticles.init();
		CeruleanBlockEntityRenderers.init();

		DimensionRenderingRegistry.registerDimensionEffects(Cerulean.id("dreamscape"), new DreamscapeEffects());
		DimensionRenderingRegistry.registerDimensionEffects(Cerulean.id("skies"), new SkiesEffects());

		DimensionRenderingRegistry.registerSkyRenderer(RegistryKey.of(RegistryKeys.WORLD, CeruleanDimensions.DREAMSCAPE), new DreamscapeRenderer());
		DimensionRenderingRegistry.registerSkyRenderer(RegistryKey.of(RegistryKeys.WORLD, Cerulean.id("skies")), new SkiesRenderer());

		CeruleanClientNetworking.init();

		ColorProviderRegistry.ITEM.register((stack, index) -> {
			return 0xFF000000 | WellBlockEntity.getRgb(((StarItem) stack.getItem()).resource);
		}, CeruleanItems.STARS.values().stream().toArray(i -> new ItemConvertible[i]));

		ColorProviderRegistry.BLOCK.register((state, world, pos, index) ->
				RedstoneWireBlock.getWireColor(state.get(ReverseGateBlock.POWER)), CeruleanBlocks.REVERSE_GATE);


		FluidRenderHandlerRegistry.INSTANCE.register(CeruleanFluids.POLYETHYLENE,
				new SimpleFluidRenderHandler(Cerulean.id("block/polyethylene"),
						Cerulean.id("block/polyethylene"), Cerulean.id("block/transparent")));

		ClampedModelPredicateProvider fluidType = (stack, world, entity, seed) -> {
			return (stack.getOrDefault(CeruleanItemComponents.FLUID_TYPE, CanisterFluidType.EMPTY).ordinal() + 1) / 100.f;
		};
		ModelPredicateProviderRegistry.register(CeruleanItems.CANISTER, Identifier.of("fluid_type"), fluidType);
		ModelPredicateProviderRegistry.register(CeruleanItems.EYE_OF_RETURN_TO_SENDER, Identifier.of("awakened"), (stack, world, entity, seed) -> {
			if (stack.contains(CeruleanItemComponents.RETURN_TO_SENDER) && stack.get(CeruleanItemComponents.RETURN_TO_SENDER).target().isPresent()) {
				return 1;
			}
			return 0;
		});

		FluidRenderHandlerRegistry.INSTANCE.register(CeruleanFluids.REALIZED_POLYETHYLENE, CeruleanFluids.REALIZED_POLYETHYLENE_FLOWING, SimpleFluidRenderHandler.coloredWater(0x999999));

		ModelLoadingPlugin.register(new CeruleanModelLoadingPlugin());
		AtlasSourceTypeRegistry.register(Identifier.of("cerulean"), CeruleanAtlasSource.TYPE);

		BuiltinItemRendererRegistry.INSTANCE.register(CeruleanItems.EYE_OF_VENDOR, new EyeOfVenderer());

		EntityRendererRegistry.register(CeruleanEntities.MEMORY_FRAME, MemoryFrameRenderer::new);
		EntityRendererRegistry.register(CeruleanEntities.OXIDATION_POTION, FlyingItemEntityRenderer::new);
		EntityRendererRegistry.register(CeruleanEntities.IMPULSE_CONTROL, EmptyRenderer::new);

        EntityModelLayerRegistry.registerModelLayer(OrigamiModel.LAYER, OrigamiModel::getTexturedModelData);
		EntityRendererRegistry.register(CeruleanEntities.ORIGAMI, OrigamiRenderer::new);

		HandledScreens.register(CeruleanScreenHandlers.REALITY_ANCHOR, RealityAnchorScreen::new);
		HandledScreens.register(CeruleanScreenHandlers.PROJECTOR, ProjectorScreen::new);
		HandledScreens.register(CeruleanScreenHandlers.ONESHELF, OneshelfScreen::new);

		WorldRenderEvents.AFTER_ENTITIES.register((ctx) -> {
			ItemStack stack = MinecraftClient.getInstance().player.getMainHandStack();

			if (stack.isOf(CeruleanItems.BLUEPRINT)) {
				RenderVfx.renderHeldBlueprint(ctx, stack);
			}
		});

		WorldRenderEvents.BEFORE_BLOCK_OUTLINE.register((ctx, boctx) -> {
			ItemStack stack = MinecraftClient.getInstance().player.getMainHandStack();

			if (stack.isOf(CeruleanItems.BLUEPRINT)) {
				return false;
			}

			if (ClientState.remember.k() > 0) {
				return false;
			}

			return true;
		});

		WorldRenderEvents.LAST.register(ctx -> {

			boolean shouldRender = !ClientState.EMERGENCIES.isEmpty();
			if (shouldRender) {
				EmergencyRenderer.handle(ctx);
				ClientState.EMERGENCIES.clear();
			}

			if (ClientState.remember.k() > 0) {
				MinecraftClient client = MinecraftClient.getInstance();
				Framebuffer framebuffer = client.getFramebuffer();

				int width = framebuffer.textureWidth;
				int height = framebuffer.textureHeight;
				NativeImage nativeImage = new NativeImage(width, height, false);
				RenderSystem.bindTexture(framebuffer.getColorAttachment());
				nativeImage.loadFromTextureImage(0, true);
				nativeImage.mirrorVertically();

				byte[] data = null;

				int min = Math.min(width, height);

				NativeImage nm2 = new NativeImage(min, min, false);
				nativeImage.resizeSubRectTo((width - min) / 2, (height - min) / 2, min, min, nm2);
				nativeImage.close();

				try {
					data = nm2.getBytes();
					nm2.close();
				} catch (IOException e) {
					e.printStackTrace();
				}

				if (data != null) {
					ClientPlayNetworking.send(new UploadMemoryPacket(data, client.player.headYaw, client.player.getPitch(), ClientState.remember.k() - 1));
				}

				if (ClientState.shouldEnact && ClientState.remember == ClientState.MemoryKind.SWEEP_K1) {
					ClientState.remember = ClientState.MemoryKind.ENACT_K2;
				} else {
					ClientState.remember = ClientState.MemoryKind.NONE;
				}
			}
		});

		ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
			client.execute(() -> {
				ClientState.PHOTOS.close();
			});
		});

		ClientLifecycleEvents.CLIENT_STARTED.register(c -> {
			BrushRecipes.registerModded();
		});

        CoreShaderRegistrationCallback.EVENT.register(callback -> {
            callback.register(Identifier.ofVanilla("blit_screen_depth"), VertexFormats.BLIT_SCREEN, s -> CeruleanShaders.BLIT_SCREEN_DEPTH = s);
            callback.register(Identifier.ofVanilla("blit_color"), VertexFormats.BLIT_SCREEN, s -> CeruleanShaders.BLIT_COLOR = s);
            callback.register(Identifier.ofVanilla("rendertype_cerulean_photo"), VertexFormats.POSITION_COLOR_TEXTURE_LIGHT, s -> CeruleanShaders.RENDERTYPE_CERULEAN_PHOTO = s);
            callback.register(Identifier.ofVanilla("rendertype_cerulean_photonegative"), VertexFormats.POSITION_COLOR_TEXTURE_LIGHT, s -> CeruleanShaders.RENDERTYPE_CERULEAN_PHOTONEGATIVE = s);
        });

        ItemTooltipCallback.EVENT.register((stack, ctx, type, tooltip) -> {
            // Skip past the existing modifier text with index 3

            if (stack.isOf(CeruleanItems.ANAGLYPH_GLASSES)) {
                tooltip.add(3, Text.translatable("cerulean.modifier.anaglyph_glasses").formatted(Formatting.BLUE));
            }

            if (stack.isOf(CeruleanItems.SWIMMING_GOGGLES)) {
                tooltip.add(3, Text.translatable("cerulean.modifier.swimming_goggles").formatted(Formatting.BLUE));
            }
        });
	}
}
