package net.ron.zam.registry;

import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;

public final class ZAMBlockInteractions {

    public static void register() {
        BlockTransformerHelper.registerStripping(ZAMBlocks.ELDER_PINE_LOG, ZAMBlocks.STRIPPED_ELDER_PINE_LOG);
        BlockTransformerHelper.registerStripping(ZAMBlocks.ELDER_PINE_WOOD, ZAMBlocks.STRIPPED_ELDER_PINE_WOOD);

        var flammable = FlammableBlockRegistry.getDefaultInstance();

        flammable.add(ZAMBlocks.ELDER_PINE_LOG, 5, 5);
        flammable.add(ZAMBlocks.ELDER_PINE_WOOD, 5, 5);
        flammable.add(ZAMBlocks.STRIPPED_ELDER_PINE_LOG, 5, 5);
        flammable.add(ZAMBlocks.STRIPPED_ELDER_PINE_WOOD, 5, 5);
        flammable.add(ZAMBlocks.ELDER_PINE_PLANKS, 5, 20);
        flammable.add(ZAMBlocks.ELDER_PINE_STAIRS, 5, 20);
        flammable.add(ZAMBlocks.ELDER_PINE_SLAB, 5, 20);
        flammable.add(ZAMBlocks.ELDER_PINE_FENCE, 5, 20);
        flammable.add(ZAMBlocks.ELDER_PINE_FENCE_GATE, 5, 20);
        flammable.add(ZAMBlocks.ELDER_PINE_LEAVES, 30, 60);
        flammable.add(ZAMBlocks.DWARF_ELDER_PINE, 60, 100);
    }
}