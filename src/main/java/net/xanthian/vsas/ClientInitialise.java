package net.xanthian.vsas;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemFrameRenderer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterColorHandlersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.Arrows;
import net.xanthian.vsas.items.Bows;
import net.xanthian.vsas.items.Brushes;
import net.xanthian.vsas.items.Crossbows;
import net.xanthian.vsas.items.FishingRods;
import net.xanthian.vsas.renderer.VariantArmorStandRenderer;
import net.xanthian.vsas.renderer.VariantFrameModels;
import net.xanthian.vsas.renderer.arrows.*;

import static net.xanthian.vsas.renderer.VariantItemsClientRenderer.*;

@Mod.EventBusSubscriber(modid = Initialise.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientInitialise {

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityInit.ACACIA_ARROW, AcaciaArrowRender::new);
        event.registerEntityRenderer(EntityInit.BAMBOO_ARROW, BambooArrowRender::new);
        event.registerEntityRenderer(EntityInit.BIRCH_ARROW, BirchArrowRender::new);
        event.registerEntityRenderer(EntityInit.CHERRY_ARROW, CherryArrowRender::new);
        event.registerEntityRenderer(EntityInit.CRIMSON_ARROW, CrimsonArrowRender::new);
        event.registerEntityRenderer(EntityInit.DARK_OAK_ARROW, DarkOakArrowRender::new);
        event.registerEntityRenderer(EntityInit.JUNGLE_ARROW, JungleArrowRender::new);
        event.registerEntityRenderer(EntityInit.OAK_ARROW, OakArrowRender::new);
        event.registerEntityRenderer(EntityInit.MANGROVE_ARROW, MangroveArrowRender::new);
        event.registerEntityRenderer(EntityInit.WARPED_ARROW, WarpedArrowRender::new);
        EntityInit.ITEM_FRAMES.values().forEach(type -> event.registerEntityRenderer(type, ItemFrameRenderer::new));
        EntityInit.GLOW_ITEM_FRAMES.values().forEach(type -> event.registerEntityRenderer(type, ItemFrameRenderer::new));
        EntityInit.ARMOR_STANDS.forEach((wood, type) -> event.registerEntityRenderer(type, context -> new VariantArmorStandRenderer(context, wood)));
    }

    @SubscribeEvent
    public static void registerModels(ModelEvent.RegisterAdditional event) {
        VariantFrameModels.forEach(event::register);
    }

    @SubscribeEvent
    public static void registerItemColours(RegisterColorHandlersEvent.Item event) {
        event.register((stack, layer) -> layer == 0 ? PotionUtils.getColor(stack) : -1, Arrows.MOD_TIPPED_ARROWS.values().toArray(Item[]::new));
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(ClientInitialise::initialiseClient);
    }

    // Render layers are set here rather than in the models so that resource packs replacing the models still work.
    @SuppressWarnings("removal")
    private static void initialiseClient() {

        for (Item bows : Bows.MOD_BOWS.values()) {
            registerBowPredicates(bows);
        }
        for (Item brushes : Brushes.MOD_BRUSHES.values()) {
            registerBrushPredicates(brushes);
        }
        for (Item crossbows : Crossbows.MOD_CROSSBOWS.values()) {
            registerCrossbowPredicates(crossbows);
        }

        for (Item rods : FishingRods.MOD_FISHING_RODS.values()) {
            registerRodPredicates(rods);
        }

        for (Block ladders : Ladders.MOD_LADDERS.values()) {
            ItemBlockRenderTypes.setRenderLayer(ladders, RenderType.cutout());
        }

        for (Block levers : Levers.MOD_LEVERS.values()) {
            ItemBlockRenderTypes.setRenderLayer(levers, RenderType.cutout());
        }

        for (Block grindstones : Grindstones.MOD_GRINDSTONES.values()) {
            ItemBlockRenderTypes.setRenderLayer(grindstones, RenderType.cutout());
        }

        for (Block campfires : Campfires.MOD_CAMPFIRES.values()) {
            ItemBlockRenderTypes.setRenderLayer(campfires, RenderType.cutout());
        }

        for (Block campfires : SoulCampfires.MOD_SOUL_CAMPFIRES.values()) {
            ItemBlockRenderTypes.setRenderLayer(campfires, RenderType.cutout());
        }

        for (Block rails : ActivatorRails.MOD_ACTIVATOR_RAILS.values()) {
            ItemBlockRenderTypes.setRenderLayer(rails, RenderType.cutout());
        }

        for (Block rails : DetectorRails.MOD_DETECTOR_RAILS.values()) {
            ItemBlockRenderTypes.setRenderLayer(rails, RenderType.cutout());
        }

        for (Block rails : PoweredRails.MOD_POWERED_RAILS.values()) {
            ItemBlockRenderTypes.setRenderLayer(rails, RenderType.cutout());
        }

        for (Block rails : Rails.MOD_RAILS.values()) {
            ItemBlockRenderTypes.setRenderLayer(rails, RenderType.cutout());
        }

        for (Block redstonetorch : RedstoneTorches.MOD_REDSTONE_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(redstonetorch, RenderType.cutout());
        }

        for (Block soultorch : SoulTorches.MOD_SOUL_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(soultorch, RenderType.cutout());
        }

        for (Block torch : Torches.MOD_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(torch, RenderType.cutout());
        }
        for (Block redstonetorch : RedstoneTorches.MOD_REDSTONE_WALL_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(redstonetorch, RenderType.cutout());
        }

        for (Block soultorch : SoulTorches.MOD_SOUL_WALL_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(soultorch, RenderType.cutout());
        }

        for (Block torch : Torches.MOD_WALL_TORCHES.values()) {
            ItemBlockRenderTypes.setRenderLayer(torch, RenderType.cutout());
        }
    }
}
