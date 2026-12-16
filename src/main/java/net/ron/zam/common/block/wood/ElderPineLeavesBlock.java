package net.ron.zam.common.block.wood;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.UntintedParticleLeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.ron.zam.common.block.Pinecone;

import java.util.Optional;

public class ElderPineLeavesBlock extends UntintedParticleLeavesBlock implements BonemealableBlock {
    public static final BooleanProperty PRODUCING = BooleanProperty.create("producing");
    private static final float PINECONE_CHANCE = 0.01F;

    public ElderPineLeavesBlock(float particleChance, ParticleOptions particle, Properties properties) {
        super(particleChance, particle, Optional.empty(), properties);
        registerDefaultState(defaultBlockState().setValue(PRODUCING, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(PRODUCING);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return super.isRandomlyTicking(state)
                || state.getValue(PRODUCING) && !state.getValue(PERSISTENT);
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        super.randomTick(state, level, pos, random);

        BlockState currentState = level.getBlockState(pos);
        if (!currentState.is(this)) return;

        if (random.nextFloat() < PINECONE_CHANCE && canProducePinecone(level, pos, currentState)) {
            releasePinecone(level, pos);
        }
    }

    private boolean canProducePinecone(LevelReader level, BlockPos pos, BlockState state) {
        return state.getValue(PRODUCING)
                && !state.getValue(PERSISTENT)
                && state.getValue(DISTANCE) < 7
                && Pinecone.canRelease(level, pos.below());
    }

    private void releasePinecone(ServerLevel level, BlockPos pos) {
        Pinecone.release(level, pos.below());
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        return canProducePinecone(level, pos, state);
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        if (canProducePinecone(level, pos, state)) {
            releasePinecone(level, pos);
        }
    }
}