package net.ron.zam.common.block.wood;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ElderPineDoorBlock extends DoorBlock {

    public ElderPineDoorBlock(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        VoxelShape shape = super.getShape(state, level, pos, context);
        var bounds = shape.bounds();

        double minY = bounds.minY * 16;
        double maxY = bounds.maxY * 16;

        if (state.getValue(HALF) == DoubleBlockHalf.LOWER) {
            minY += 3;
        } else {
            maxY -= 4;
        }

        return box(bounds.minX * 16, minY, bounds.minZ * 16, bounds.maxX * 16, maxY, bounds.maxZ * 16);
    }
}