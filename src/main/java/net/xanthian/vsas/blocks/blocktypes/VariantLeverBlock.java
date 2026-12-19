package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeverBlock;

public class VariantLeverBlock extends LeverBlock {
    public VariantLeverBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.LEVER));
    }
}