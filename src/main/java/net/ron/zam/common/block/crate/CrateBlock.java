package net.ron.zam.common.block.crate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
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
        if (stack.isEmpty() || player.isSecondaryUseActive()) return InteractionResult.PASS;
        if (!(level.getBlockEntity(pos) instanceof CrateBlockEntity crate)) return InteractionResult.PASS;

        if (level instanceof ServerLevel serverLevel) {
            int inserted = crate.insert(player.hasInfiniteMaterials() ? stack.copy() : stack);

            if (inserted > 0) {
                float pitch = 0.9F + level.getRandom().nextFloat() * 0.2F;
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_INSERT, SoundSource.BLOCKS, 0.8F, pitch);
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_INSERT_OVERLAY, SoundSource.BLOCKS, 0.7F, pitch);
                serverLevel.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
                serverLevel.updateNeighbourForOutputSignal(pos, this);
            } else {
                float pitch = 0.95F + level.getRandom().nextFloat() * 0.1F;
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_FULL, SoundSource.BLOCKS, 0.35F, pitch);
                serverLevel.playSound(null, pos, ZAMSounds.CRATE_FULL_OVERLAY, SoundSource.BLOCKS, 0.6F, pitch);
            }
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = super.getDrops(state, params);
        if (!(params.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof CrateBlockEntity crate) || crate.isEmpty()) return drops;

        var tool = params.getOptionalParameter(LootContextParams.TOOL);
        var silkTouch = params.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);

        if (tool != null && EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) > 0) {
            for (ItemStack stack : drops) {
                if (stack.is(asItem())) stack.applyComponents(crate.collectComponents());
            }
            return drops;
        }

        return crate.getContents().itemCopies().toList();
    }

    @Override
    public void playerDestroy(ServerLevel level, ServerPlayer player, BlockPos pos, BlockState state, BlockEntity blockEntity, ItemStack tool) {
        super.playerDestroy(level, player, pos, state, blockEntity, tool);

        if (level instanceof ServerLevel serverLevel && blockEntity instanceof CrateBlockEntity crate && !crate.isEmpty()) {
            var silkTouch = serverLevel.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.SILK_TOUCH);
            if (EnchantmentHelper.getItemEnchantmentLevel(silkTouch, tool) == 0) playSmashSound(serverLevel, pos);
        }
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (level instanceof ServerLevel serverLevel && player.preventsBlockDrops() && level.getBlockEntity(pos) instanceof CrateBlockEntity crate && !crate.isEmpty()) {
            crate.getContents().itemCopies().forEach(stack -> Block.popResource(serverLevel, pos, stack));
            playSmashSound(serverLevel, pos);
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    private void playSmashSound(ServerLevel level, BlockPos pos) {
        float pitch = 0.9F + level.getRandom().nextFloat() * 0.2F;
        level.playSound(null, pos, ZAMSounds.CRATE_SMASH, SoundSource.BLOCKS, 0.85F, pitch);
        level.playSound(null, pos, ZAMSounds.CRATE_SMASH_OVERLAY, SoundSource.BLOCKS, 0.15F, pitch);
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