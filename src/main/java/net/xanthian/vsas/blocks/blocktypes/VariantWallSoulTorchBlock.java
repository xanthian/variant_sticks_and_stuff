package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WallTorchBlock;

public class VariantWallSoulTorchBlock extends WallTorchBlock {
    public VariantWallSoulTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.SOUL_WALL_TORCH).noOcclusion().noCollission(), ParticleTypes.SOUL_FIRE_FLAME);
    }
}