package net.ron.zam.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.ron.zam.registry.ZAMBlocks;

public class PineconeBlock extends RotatedPillarBlock {
    public PineconeBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {

        if (!stack.is(Items.SHEARS)) return InteractionResult.PASS;

        if (level instanceof ServerLevel) {

            Direction face = hit.getDirection();
            Direction facing = face.getAxis() == Direction.Axis.Y ? player.getDirection().getOpposite() : face;

            level.playSound(null, pos, SoundEvents.PUMPKIN_CARVE, SoundSource.BLOCKS, 1f, 1f);
            level.setBlock(pos, ZAMBlocks.CARVED_PINECONE_BLOCK.defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, facing), 11);

            stack.hurtAndBreak(1, player, hand.asEquipmentSlot());
            level.gameEvent(player, GameEvent.SHEAR, pos);
            player.awardStat(Stats.ITEM_USED.get(Items.SHEARS));

            return InteractionResult.SUCCESS;
        }

        return InteractionResult.SUCCESS;
    }
}