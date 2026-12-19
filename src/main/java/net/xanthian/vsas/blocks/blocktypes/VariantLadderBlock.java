package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LadderBlock;

public class VariantLadderBlock extends LadderBlock {
    public VariantLadderBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.LADDER).noOcclusion());

    }

}