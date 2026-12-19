package net.xanthian.vsas.blocks.blocktypes;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.BaseRailBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.properties.RailShape;

public class VariantRailBlock extends BaseRailBlock {
    public VariantRailBlock() {
        super(false, BlockBehaviour.Properties.copy(Blocks.RAIL).noOcclusion());
        this.registerDefaultState(this.stateDefinition.any().setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_SOUTH).setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    public Property<RailShape> getShapeProperty() {
        return BlockStateProperties.RAIL_SHAPE;
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        switch (rotation) {
            case CLOCKWISE_180 -> {
                return switch (state.getValue(BlockStateProperties.RAIL_SHAPE)) {
                    case ASCENDING_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_WEST);
                    case ASCENDING_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_EAST);
                    case ASCENDING_NORTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_SOUTH);
                    case ASCENDING_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_NORTH);
                    case SOUTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_WEST);
                    case SOUTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_EAST);
                    case NORTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_EAST);
                    case NORTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_WEST);
                    default -> state;
                };
            }
            case COUNTERCLOCKWISE_90 -> {
                return switch (state.getValue(BlockStateProperties.RAIL_SHAPE)) {
                    case NORTH_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.EAST_WEST);
                    case EAST_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_SOUTH);
                    case ASCENDING_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_NORTH);
                    case ASCENDING_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_SOUTH);
                    case ASCENDING_NORTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_WEST);
                    case ASCENDING_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_EAST);
                    case SOUTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_EAST);
                    case SOUTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_EAST);
                    case NORTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_WEST);
                    case NORTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_WEST);
                };
            }
            case CLOCKWISE_90 -> {
                return switch (state.getValue(BlockStateProperties.RAIL_SHAPE)) {
                    case NORTH_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.EAST_WEST);
                    case EAST_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_SOUTH);
                    case ASCENDING_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_SOUTH);
                    case ASCENDING_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_NORTH);
                    case ASCENDING_NORTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_EAST);
                    case ASCENDING_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_WEST);
                    case SOUTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_WEST);
                    case SOUTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_WEST);
                    case NORTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_EAST);
                    case NORTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_EAST);
                };
            }
        }
        return state;
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        RailShape railShape = state.getValue(BlockStateProperties.RAIL_SHAPE);
        switch (mirror) {
            case LEFT_RIGHT -> {
                return switch (railShape) {
                    case ASCENDING_NORTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_SOUTH);
                    case ASCENDING_SOUTH -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_NORTH);
                    case SOUTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_EAST);
                    case SOUTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_WEST);
                    case NORTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_WEST);
                    case NORTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_EAST);
                    default -> state;
                };
            }
            case FRONT_BACK -> {
                return switch (railShape) {
                    case ASCENDING_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_WEST);
                    case ASCENDING_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.ASCENDING_EAST);
                    case SOUTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_WEST);
                    case SOUTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.SOUTH_EAST);
                    case NORTH_WEST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_EAST);
                    case NORTH_EAST -> state.setValue(BlockStateProperties.RAIL_SHAPE, RailShape.NORTH_WEST);
                    default -> state;
                };
            }
        }
        return super.mirror(state, mirror);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(BlockStateProperties.RAIL_SHAPE, BlockStateProperties.WATERLOGGED);
    }
}