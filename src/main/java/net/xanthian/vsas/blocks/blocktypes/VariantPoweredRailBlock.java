package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PoweredRailBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class VariantPoweredRailBlock extends PoweredRailBlock {
    public VariantPoweredRailBlock() {
        // Forge treats a PoweredRailBlock as an activator rail unless told otherwise. It also links all powered rails itself.
        super(BlockBehaviour.Properties.copy(Blocks.POWERED_RAIL), true);
    }
}
