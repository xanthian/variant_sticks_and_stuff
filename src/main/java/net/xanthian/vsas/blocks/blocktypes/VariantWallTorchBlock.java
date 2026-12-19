package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallTorchBlock;

public class VariantWallTorchBlock extends WallTorchBlock {
    public VariantWallTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.WALL_TORCH).noOcclusion().noCollission(), ParticleTypes.FLAME);
    }
}