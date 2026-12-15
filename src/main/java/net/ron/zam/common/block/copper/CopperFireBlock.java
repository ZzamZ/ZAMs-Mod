package net.ron.zam.common.block.copper;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.registry.ZAMTags;
import org.jetbrains.annotations.Nullable;

public class CopperFireBlock extends BaseFireBlock {

    public CopperFireBlock(Properties properties) {
        super(properties, 1.5F);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess tickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        return canSurvive(state, level, pos) ? defaultBlockState() : Blocks.AIR.defaultBlockState();
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        return isCopperBase(level.getBlockState(pos.below()));
    }

    @Override
    protected boolean canBurn(BlockState state) {
        return true;
    }

    @Override
    public void spawnDestroyByEntityParticles(Level level, @Nullable Entity entity, BlockPos pos, BlockState state) {
        level.levelEvent(entity, 1009, pos, 0);
    }

    public static boolean isCopperBase(BlockState state) {
        return state.is(ZAMTags.COPPER_FIRE_BLOCKS);
    }
}