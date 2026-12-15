package net.ron.zam.registry;


import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

public class ZAMSoundTypes {
    public static final ResourceKey<BlockSoundSet> FAIRY_LANTERN = ResourceKey.create(Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath("zam", "fairy_lantern"));
    public static final ResourceKey<BlockSoundSet> PINECONE = ResourceKey.create(Registries.BLOCK_SOUND_SET, Identifier.fromNamespaceAndPath("zam", "pinecone"));

}