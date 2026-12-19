package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneWallTorchBlock;

public class VariantWallRedstoneTorchBlock extends RedstoneWallTorchBlock {
    public VariantWallRedstoneTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.REDSTONE_WALL_TORCH).noOcclusion().noCollission());

    }
}