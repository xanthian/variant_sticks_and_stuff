package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GrindstoneBlock;

public class VariantGrindstoneBlock extends GrindstoneBlock {
    public VariantGrindstoneBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.GRINDSTONE));
    }
}