package net.ron.zam.registry;

import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

public class ZAMTreeGrowers {
    public static final TreeGrower ELDER_PINE = new TreeGrower(WeightedList.of(ZAMFeatures.ELDER_PINE_KEY), WeightedList.of(), WeightedList.of(), null);
}