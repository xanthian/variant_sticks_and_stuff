package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TorchBlock;

public class VariantSoulTorchBlock extends TorchBlock {

    public VariantSoulTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.SOUL_TORCH).noOcclusion().noCollission(), ParticleTypes.SOUL_FIRE_FLAME);
    }
}