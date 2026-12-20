package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RailBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class VariantRailBlock extends RailBlock {
    public VariantRailBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.RAIL).noOcclusion());
    }
}
