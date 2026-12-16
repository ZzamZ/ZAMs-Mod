package net.ron.zam.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.FallingBlockRenderer;
import net.minecraft.client.renderer.entity.state.FallingBlockRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.client.PineconeFallingRenderState;
import net.ron.zam.registry.ZAMBlocks;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FallingBlockRenderer.class)
public abstract class FallingBlockRendererMixin {
    @WrapMethod(method = "createRenderState()Lnet/minecraft/client/renderer/entity/state/FallingBlockRenderState;")
    private FallingBlockRenderState zam$createRenderState(Operation<FallingBlockRenderState> original) {
        return new PineconeFallingRenderState();
    }

    @WrapMethod(method = "extractRenderState(Lnet/minecraft/world/entity/item/FallingBlockEntity;Lnet/minecraft/client/renderer/entity/state/FallingBlockRenderState;F)V")
    private void zam$extractPinecone(FallingBlockEntity entity, FallingBlockRenderState state, float partialTicks, Operation<Void> original) {
        original.call(entity, state, partialTicks);

        if (!(state instanceof PineconeFallingRenderState pineconeState)) return;

        pineconeState.pinecone.clear();

        if (!entity.getBlockState().is(ZAMBlocks.PINECONE)) return;

        RandomSource random = RandomSource.create(entity.getId());

        pineconeState.rotationOffset = random.nextFloat() * 360.0F;
        pineconeState.spinSpeed = 8.0F + random.nextFloat() * 8.0F;
        pineconeState.tumbleSpeed = 3.0F + random.nextFloat() * 4.0F;
        pineconeState.tilt = random.nextFloat() * 40.0F - 20.0F;

        if (random.nextBoolean()) pineconeState.spinSpeed *= -1.0F;
        if (random.nextBoolean()) pineconeState.tumbleSpeed *= -1.0F;

        Minecraft.getInstance().getItemModelResolver().updateForNonLiving(
                pineconeState.pinecone,
                new ItemStack(ZAMBlocks.PINECONE),
                ItemDisplayContext.GROUND,
                entity);
    }

    @WrapMethod(method = "submit(Lnet/minecraft/client/renderer/entity/state/FallingBlockRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V")
    private void zam$submitPinecone(FallingBlockRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera, Operation<Void> original) {
        if (!(state instanceof PineconeFallingRenderState pineconeState) || pineconeState.pinecone.isEmpty()) {
            original.call(state, poseStack, collector, camera);
            return;
        }

        poseStack.pushPose();
        poseStack.translate(0.0F, 0.2F, 0.0F);

        poseStack.rotate(Axis.YP.rotationDegrees(pineconeState.rotationOffset + state.ageInTicks * pineconeState.spinSpeed));
        poseStack.rotate(Axis.XP.rotationDegrees(state.ageInTicks * pineconeState.tumbleSpeed));
        poseStack.rotate(Axis.ZP.rotationDegrees(pineconeState.tilt));

        poseStack.scale(0.65F, 0.65F, 0.65F);

        pineconeState.pinecone.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);

        poseStack.popPose();
    }
}