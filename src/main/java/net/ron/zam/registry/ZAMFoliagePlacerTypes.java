package net.ron.zam.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.worldgen.ElderPineFoliagePlacer;

public class ZAMFoliagePlacerTypes {
    public static final FoliagePlacerType<ElderPineFoliagePlacer> ELDER_PINE_FOLIAGE_PLACER = Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE,
                    Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, "elder_pine_foliage_placer"), new FoliagePlacerType<>(ElderPineFoliagePlacer.CODEC));

    public static void registerFoliagePlacerTypes() {
        ZAMMod.LOGGER.info("Registering Foliage Placers for {}", ZAMMod.MOD_ID);
    }
}