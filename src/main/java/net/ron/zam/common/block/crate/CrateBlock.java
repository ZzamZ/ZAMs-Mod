package net.ron.zam.common.block.crate;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.ron.zam.registry.ZAMSounds;

import java.util.List;

public class CrateBlock extends BaseEntityBlock {
    public static final EnumProperty<Direction> FACING = BlockStateProperties.FACING;

    public CrateBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH));
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CrateBlockEntity(pos, state);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        return insertItems(stack, state, level, pos, player, player.isSecondaryUseActive());
    }

    public InteractionResult insertItems(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, boolean entireStack) {
        if (stack.isEmpty()) return InteractionResult.PASS;
        if (!(level.getBlockEntity(pos) instanceof CrateBlockEntity crate)) return InteractionResult.PASS;

        if (level instanceof ServerLevel serverLevel) {
            int inserted = crate.insert(player.hasInfiniteMaterials() ? stack.copy() : stack, entireStack);

            if (inserted > 0) {
                float pitch = 0.8F + crate.getFullness() * 0.4F;

                serverLevel.playSound(null, pos, ZAMSounds.CRATE_INSERT, SoundSource.BLOCKS, 0.35F, pitch);
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_INSERT_OVERLAY, SoundSource.BLOCKS, 0.6F, pitch);
                serverLevel.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, state), pos.getX() + 0.5D, pos.getY() + 1.05D, pos.getZ() + 0.5D, 5, 0.2D, 0.05D, 0.2D, 0.02D);
                serverLevel.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
                serverLevel.updateNeighbourForOutputSignal(pos, this);
            } else {
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_FULL, SoundSource.BLOCKS, 0.8F, 1.0F);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = super.getDrops(state, params);

        if (params.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof CrateBlockEntity crate && !crate.isEmpty()) {
            if (params.getOptionalParameter(LootContextParams.THIS_ENTITY) instanceof Player player && player.isShiftKeyDown()) {
                return crate.getContents().itemCopies().toList();
            }

            for (ItemStack stack : drops) {
                if (stack.is(asItem())) stack.applyComponents(crate.collectComponents());
            }
        }

        return drops;
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel && player.preventsBlockDrops() && level.getBlockEntity(pos) instanceof CrateBlockEntity crate && !crate.isEmpty()) {
            if (player.isShiftKeyDown()) {
                crate.getContents().itemCopies().forEach(stack -> Block.popResource(serverLevel, pos, stack));
            } else {
                ItemStack stack = new ItemStack(this);
                stack.applyComponents(crate.collectComponents());

                ItemEntity entity = new ItemEntity(level, pos.getX() + 0.5D, pos.getY() + 0.5D, pos.getZ() + 0.5D, stack);
                entity.setDefaultPickUpDelay();
                level.addFreshEntity(entity);
            }
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos, Direction direction) {
        return level.getBlockEntity(pos) instanceof CrateBlockEntity crate ? crate.getComparatorOutput() : 0;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getNearestLookingDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }
}