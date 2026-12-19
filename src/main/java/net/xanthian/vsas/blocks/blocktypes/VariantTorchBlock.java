package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TorchBlock;

public class VariantTorchBlock extends TorchBlock {

    public VariantTorchBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.TORCH).noOcclusion().noCollission(), ParticleTypes.FLAME);
    }
}