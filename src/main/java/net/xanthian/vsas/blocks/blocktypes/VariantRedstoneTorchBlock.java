package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneTorchBlock;

public class VariantRedstoneTorchBlock extends RedstoneTorchBlock {

    public VariantRedstoneTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.REDSTONE_TORCH).noOcclusion().noCollission());
    }
}