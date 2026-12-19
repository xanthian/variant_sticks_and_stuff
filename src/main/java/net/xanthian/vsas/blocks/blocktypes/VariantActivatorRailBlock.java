package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PoweredRailBlock;

public class VariantActivatorRailBlock extends PoweredRailBlock {
    public VariantActivatorRailBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.ACTIVATOR_RAIL));
    }
}