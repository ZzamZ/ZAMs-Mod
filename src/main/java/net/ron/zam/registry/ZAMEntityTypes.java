package net.ron.zam.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.ron.zam.ZAMMod;

public class ZAMEntityTypes {
    public static final EntityType<Boat> ELDER_PINE_BOAT = register("elder_pine_boat", EntityType.Builder.<Boat>of((type, level) -> new Boat(type, level, () -> ZAMItems.ELDER_PINE_BOAT), MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));
    public static final EntityType<ChestBoat> ELDER_PINE_CHEST_BOAT = register("elder_pine_chest_boat", EntityType.Builder.<ChestBoat>of((type, level) -> new ChestBoat(type, level, () -> ZAMItems.ELDER_PINE_CHEST_BOAT), MobCategory.MISC).noLootTable().sized(1.375F, 0.5625F).eyeHeight(0.5625F).clientTrackingRange(10));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        var key = ResourceKey.create(Registries.ENTITY_TYPE, ZAMMod.id(name));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerEntities() {
        ZAMMod.LOGGER.info("Registering Entities for {}", ZAMMod.MOD_ID);
    }
}