package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DetectorRailBlock;

public class VariantDetectorRailBlock extends DetectorRailBlock {
    public VariantDetectorRailBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.DETECTOR_RAIL));
    }
}