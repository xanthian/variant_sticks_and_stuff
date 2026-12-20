package net.xanthian.vsas.util;

import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.GameData;
import net.xanthian.vsas.blocks.Grindstones;

import java.util.Map;
import java.util.Objects;

public class ModPOITypes {

    public static void init() {
        PoiType weaponsmith = Objects.requireNonNull(ForgeRegistries.POI_TYPES.getValue(PoiTypes.WEAPONSMITH.location()));
        Map<BlockState, PoiType> poiStatesToType = GameData.getBlockStatePointOfInterestTypeMap();

        for (Block block : Grindstones.MOD_GRINDSTONES.values()) {
            for (BlockState blockState : block.getStateDefinition().getPossibleStates()) {
                poiStatesToType.putIfAbsent(blockState, weaponsmith);
            }
        }
    }

    // Forge rebuilds the map when it restores registry snapshots between worlds, which drops our states.
    public static void onServerAboutToStart(ServerAboutToStartEvent event) {
        init();
    }
}
