package net.ron.zam.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.common.block.copper.CopperFireBlock;
import net.ron.zam.registry.ZAMBlocks;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BaseFireBlock.class)
public class BaseFireBlockMixin {
    @Inject(method = "getState", at = @At("RETURN"), cancellable = true)
    private static void zam$useCopperFire(BlockGetter level, BlockPos pos, CallbackInfoReturnable<BlockState> cir) {
        BlockState below = level.getBlockState(pos.below());

        if (CopperFireBlock.isCopperBase(below)) {
            cir.setReturnValue(ZAMBlocks.COPPER_FIRE.defaultBlockState());
        }
    }
}