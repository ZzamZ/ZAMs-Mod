package net.ron.zam.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.worldgen.ElderPineTrunkPlacer;

public class ZAMTrunkPlacerTypes {
    public static final TrunkPlacerType<ElderPineTrunkPlacer> ELDER_PINE_TRUNK_PLACER = Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE,
            Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, "elder_pine_trunk_placer"), new TrunkPlacerType<>(ElderPineTrunkPlacer.CODEC));

    public static void registerTrunkPlacerTypes() {
        ZAMMod.LOGGER.info("Registering Trunk Placers for {}", ZAMMod.MOD_ID);
    }
}