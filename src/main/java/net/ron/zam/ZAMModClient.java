package net.ron.zam;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ClientTooltipComponentCallback;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.CampfireRenderer;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.core.WritableRegistry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.ron.zam.common.client.ZAMModelLayers;
import net.ron.zam.common.client.model.CompletionBannerModel;
import net.ron.zam.common.client.renderer.CompletionBannerRenderer;
import net.ron.zam.common.client.renderer.MarinersFortuneChestRenderer;
import net.ron.zam.common.client.renderer.RecordRackBlockEntityRenderer;
import net.ron.zam.common.gui.cases.CaseMenu;
import net.ron.zam.common.gui.cases.CaseScreen;
import net.ron.zam.common.gui.record_rack.RecordRackScreen;
import net.ron.zam.common.packet.CaseRollResultPacket;
import net.ron.zam.registry.*;
import net.ron.zam.common.gui.cases.CaseSpinScreen;
import net.ron.zam.util.musicbox.SoundTracker;
import net.ron.zam.util.tooltip.*;

public class ZAMModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>)BuiltInClientRegistries.MENU_SCREEN, ZAMMenuTypes.CASE, CaseScreen::new);
        MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>)BuiltInClientRegistries.MENU_SCREEN,ZAMMenuTypes.RECORD_RACK, RecordRackScreen::new);

        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ZAMBlockEntities.COMPLETION_BANNER, CompletionBannerRenderer::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ZAMBlockEntities.RECORD_RACK, RecordRackBlockEntityRenderer::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ZAMBlockEntities.MARINERS_FORTUNE_CHEST, MarinersFortuneChestRenderer::new);
        BlockEntityRenderers.register((WritableRegistry<BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ZAMBlockEntities.COPPER_CAMPFIRE, CampfireRenderer::new);

        ModelLayerRegistry.registerModelLayer(ZAMModelLayers.COMPLETION_BANNER, CompletionBannerModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(ZAMModelLayers.ELDER_PINE_BOAT, BoatModel::createBoatModel);
        ModelLayerRegistry.registerModelLayer(ZAMModelLayers.ELDER_PINE_CHEST_BOAT, BoatModel::createChestBoatModel);

        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ZAMEntityTypes.ELDER_PINE_BOAT, context -> new BoatRenderer(context, ZAMModelLayers.ELDER_PINE_BOAT));
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ZAMEntityTypes.ELDER_PINE_CHEST_BOAT, context -> new BoatRenderer(context, ZAMModelLayers.ELDER_PINE_CHEST_BOAT));

        ParticleProviderRegistry.getInstance().register(ZAMParticleTypes.ELDER_PINE_LEAVES, FallingLeavesParticle.PoplarProvider::new);

        ClientTooltipComponentCallback.EVENT.register(data -> {
            if (data instanceof CosmeticPatternTooltip pattern) {
                return new CosmeticPatternClientTooltip(pattern);
            }

            if (data instanceof RecordSleeveTooltip sleeve) {
                return new RecordSleeveClientTooltip(sleeve);
            }

            if (data instanceof MusicBoxTooltip musicBox) {
                return new MusicBoxClientTooltip(musicBox);
            }

            if (data instanceof CompletionBannerTooltip banner) {
                return new CompletionBannerClientTooltip(banner);
            }

            if (data instanceof RowItemsTooltip row) {
                return new RowItemsClientTooltip(row);
            }

            return null;
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            SoundTracker.tick();
        });

        ClientPlayNetworking.registerGlobalReceiver(CaseRollResultPacket.TYPE, (packet, context) -> {
            var player = context.player();
            if (!(player.containerMenu instanceof CaseMenu menu)) return;

            int slotIndex = packet.rewardIndex();
            if (slotIndex < 0 || slotIndex >= menu.getLootItems().size()) return;

            var entry = menu.getCaseEntry();
            var caseItem = BuiltInRegistries.ITEM.getValue(entry.id());
            var title = new ItemStack(caseItem).getHoverName();

            player.level().playLocalSound(
                    player.getX(), player.getY(), player.getZ(),
                    ZAMSounds.CASE_SPIN, SoundSource.UI, 3.0F, 1.0F, false);

            context.client().gui.setScreen(
                    new CaseSpinScreen(menu.getLootItems(), title, entry, slotIndex));
        });
    }
}