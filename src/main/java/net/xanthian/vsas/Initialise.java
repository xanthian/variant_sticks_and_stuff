package net.xanthian.vsas;

import net.minecraft.core.registries.Registries;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.RegisterEvent;
import net.xanthian.vsas.blocks.*;
import net.xanthian.vsas.compat.EveryCompatModule;
import net.xanthian.vsas.entity.EntityInit;
import net.xanthian.vsas.items.*;
import net.xanthian.vsas.util.*;

@Mod(Initialise.MOD_ID)
public class Initialise {

    public static final String MOD_ID = "vsas";

    // The static context accessor also exists on NeoForge 1.20.1.
    @SuppressWarnings("removal")
    public Initialise() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        modBus.addListener(this::register);
        modBus.addListener(this::commonSetup);
        modBus.addListener(EntityInit::registerAttributes);

        MinecraftForge.EVENT_BUS.addListener(LootTableModifiers::modifyLootTables);
        MinecraftForge.EVENT_BUS.addListener(ModPOITypes::onServerAboutToStart);
        MinecraftForge.EVENT_BUS.addListener(ModRegistries::onFurnaceFuelBurnTime);
        MinecraftForge.EVENT_BUS.addListener(VillagerTrades::registerTrades);

        // In a class of its own, as it cannot be loaded without Every Compat.
        if (ModList.get().isLoaded("everycomp")) EveryCompatModule.register();
    }

    private void register(RegisterEvent event) {
        if (event.getRegistryKey().equals(Registries.BLOCK)) {
            registerBlocks();
        } else if (event.getRegistryKey().equals(Registries.ITEM)) {
            registerItems();
        } else if (event.getRegistryKey().equals(Registries.ENTITY_TYPE)) {
            EntityInit.init();
        } else if (event.getRegistryKey().equals(Registries.CREATIVE_MODE_TAB)) {
            event.register(Registries.CREATIVE_MODE_TAB, Ids.mod("variant_sticks_and_stuff"), () -> ModItemGroup.ITEM_GROUP);
        }
    }

    private void registerBlocks() {
        ActivatorRails.registerActivatorRails();
        Campfires.registerCampfires();
        DetectorRails.registerDetectorRails();
        Grindstones.registerGrindstones();
        Ladders.registerLadders();
        Levers.registerLevers();
        PoweredRails.registerPoweredRails();
        Rails.registerRails();
        RedstoneTorches.registerRedstoneTorchBlocks();
        SoulCampfires.registerSoulCampfires();
        SoulTorches.registerSoulTorchBlocks();
        Torches.registerTorchBlocks();
    }

    private void registerItems() {
        Registration.registerBlockItems();

        ArmorStands.registerArmorStandItems();
        Arrows.registerArrowItems();
        Axes.registerAxeItems();
        Bows.registerBowItems();
        Brushes.registerBrushItems();
        Crossbows.registerCrossBowItems();
        FishingRods.registerFishingRodItems();
        Hoes.registerHoeItems();
        ItemFrames.registerItemFrameItems();
        OnAStick.registerOnAStickItems();
        Pickaxes.registerPickaxeItems();
        Shovels.registerShovelItems();
        Sticks.registerStickItems();
        Swords.registerSwordItems();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModPOITypes.init();
            ModRegistries.registerFuels();
            DispenserBehaviours.registerDispenserBehaviours();
        });
    }
}
