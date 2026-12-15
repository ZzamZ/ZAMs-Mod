package net.ron.zam.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.worldgen.ElderPineFoliagePlacer;
import net.ron.zam.common.worldgen.ElderPineTrunkPlacer;

public class ZAMFeatures {
    public static final ResourceKey<Feature> ELDER_PINE_KEY = registerKey("elder_pine");

    public static void bootstrap(BootstrapContext<Feature> context) {
        context.register(ELDER_PINE_KEY, new TreeFeature.Builder(
                BlockStateProvider.of(ZAMBlocks.ELDER_PINE_LOG),
                new ElderPineTrunkPlacer(10, 3, 1),
                BlockStateProvider.of(ZAMBlocks.ELDER_PINE_LEAVES),
                new ElderPineFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0)),
                new TwoLayersFeatureSize(3, 0, 2),
                BlockStateProvider.holderOf(Blocks.DIRT)
        ).ignoreVines().build());
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, name));
    }
}