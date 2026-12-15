package net.ron.zam.common.block.crate;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;

public class CrateInteraction {
    public static void register() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || !player.isSecondaryUseActive()) return InteractionResult.PASS;

            ItemStack stack = player.getItemInHand(hand);
            BlockState state = level.getBlockState(hit.getBlockPos());

            if (stack.isEmpty() || !(state.getBlock() instanceof CrateBlock crate)) return InteractionResult.PASS;

            return crate.insertItems(stack, state, level, hit.getBlockPos(), player, true);
        });
    }
}