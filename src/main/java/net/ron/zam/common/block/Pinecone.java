package net.ron.zam.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Fallable;
import net.minecraft.world.level.block.LeafLitterBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.registry.ZAMBlocks;

public class Pinecone extends LeafLitterBlock implements Fallable {

    public Pinecone(Properties properties) {
        super(properties);
    }

    public static void release(ServerLevel level, BlockPos pos) {
        if (!canRelease(level, pos)) return;

        BlockState state = ZAMBlocks.PINECONE.defaultBlockState();
        FallingBlockEntity entity = FallingBlockEntity.fall(level, pos, state);
        entity.dropItem = false;
        entity.disableDrop();
    }

    @Override
    public void onBrokenAfterFall(Level level, BlockPos pos, FallingBlockEntity entity) {
        if (level.isClientSide()) return;
        if (tryAccumulate(level, pos)) return;
        if (tryAccumulate(level, pos.below())) return;

        BlockPos target = level.isEmptyBlock(pos) ? pos : pos.above();
        BlockState state = entity.getBlockState();

        if (level.isEmptyBlock(target) && state.canSurvive(level, target)) {
            level.setBlockAndUpdate(target, state);
        }
    }

    public static boolean canRelease(LevelReader level, BlockPos pos) {
        if (!level.isEmptyBlock(pos)) return false;

        BlockPos.MutableBlockPos cursor = pos.mutable();

        while (cursor.getY() >= level.getMinY()) {
            BlockState state = level.getBlockState(cursor);

            if (state.is(ZAMBlocks.PINECONE)) return state.getValue(AMOUNT) < 4;
            if (!state.isAir()) return ZAMBlocks.PINECONE.defaultBlockState().canSurvive(level, cursor.above());

            cursor.move(Direction.DOWN);
        }

        return false;
    }

    private boolean tryAccumulate(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        if (!state.is(this)) return false;

        int amount = state.getValue(AMOUNT);

        if (amount < 4) {
            level.setBlockAndUpdate(pos, state.setValue(AMOUNT, amount + 1));
        }

        return true;
    }
}