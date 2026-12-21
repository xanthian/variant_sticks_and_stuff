package net.xanthian.vsas.util;

import net.minecraft.world.entity.ai.village.poi.PoiType;
import net.minecraft.world.entity.ai.village.poi.PoiTypes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.server.ServerAboutToStartEvent;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.GameData;
import net.xanthian.vsas.blocks.Grindstones;

import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class ModPOITypes {

    /** Grindstones made for the woods of other mods. */
    public static final Set<Block> OTHER_GRINDSTONES = new HashSet<>();

    public static void init() {
        PoiType weaponsmith = Objects.requireNonNull(ForgeRegistries.POI_TYPES.getValue(PoiTypes.WEAPONSMITH.location()));
        Map<BlockState, PoiType> poiStatesToType = GameData.getBlockStatePointOfInterestTypeMap();

        Set<Block> grindstones = new HashSet<>(Grindstones.MOD_GRINDSTONES.values());
        grindstones.addAll(OTHER_GRINDSTONES);
        for (Block block : grindstones) {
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
