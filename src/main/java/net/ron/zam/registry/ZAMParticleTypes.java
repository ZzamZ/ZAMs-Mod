package net.ron.zam.registry;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.ron.zam.ZAMMod;

public class ZAMParticleTypes {
    public static final SimpleParticleType ELDER_PINE_LEAVES = Registry.register(BuiltInRegistries.PARTICLE_TYPE, Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, "elder_pine_leaves"), FabricParticleTypes.simple());

    public static void registerParticleTypes() {
        ZAMMod.LOGGER.info("Registering Particles for {}", ZAMMod.MOD_ID);
    }
}
