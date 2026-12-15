package net.ron.zam.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.ron.zam.registry.ZAMSounds;
import net.ron.zam.registry.ZAMTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CarvedPineconeBlock extends HorizontalDirectionalBlock {

    private static final int[] KEY = new int[]{0, 3, 5, 10, 14, 15, 21, 22};

    public CarvedPineconeBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.blockEvent(pos, this, 0, 0);
    }

    @Override
    public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.hasNeighborSignal(pos))
            level.blockEvent(pos, this, 0, 0);
    }

    @Override
    protected @NotNull InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {

        return this.triggerEvent(state, level, pos, 0, 0)
                ? InteractionResult.SUCCESS
                : InteractionResult.PASS;
    }

    @Override
    public boolean triggerEvent(BlockState state, Level level, BlockPos pos, int i0, int i1) {
        if (!level.getBlockState(pos.relative(state.getValue(FACING))).isSolid()) {

            int below = 0;
            int above = 0;

            while (level.getBlockState(pos.below(below + 1)).is(ZAMTags.PINECONE_NOTE_BLOCKS)) {
                below++;
            }

            while (level.getBlockState(pos.above(above + 1)).is(ZAMTags.PINECONE_NOTE_BLOCKS)) {
                above++;
            }

            int pitch = KEY[(KEY.length - 1) - ((below + above) % KEY.length)];

            level.playSound(null, pos, ZAMSounds.PINECONE_NOTE, SoundSource.RECORDS, 0.35f, (float) Math.pow(2d, (pitch - 10d) / 12d));

            level.addParticle(ParticleTypes.NOTE, pos.getX() + 0.5d, pos.getY() + above + 1.2d,
                    pos.getZ() + 0.5d, pitch / (double) KEY.length, 0d, 0d);

            return true;
        }
        return false;
    }

    @Override
    protected void neighborChanged(BlockState blockState, Level level, BlockPos blockPos, Block block, @Nullable Orientation orientation, boolean bl) {
        if (!level.isClientSide() && level.hasNeighborSignal(blockPos)) {
            level.scheduleTick(blockPos, this, 2);
        }
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState()
                .setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}