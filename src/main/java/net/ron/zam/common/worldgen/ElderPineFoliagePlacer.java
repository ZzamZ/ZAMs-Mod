package net.ron.zam.common.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.ron.zam.common.block.wood.ElderPineLeavesBlock;
import net.ron.zam.registry.ZAMFoliagePlacerTypes;
import net.ron.zam.registry.ZAMTags;

public class ElderPineFoliagePlacer extends FoliagePlacer {
    public static final MapCodec<ElderPineFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> foliagePlacerParts(instance).apply(instance, ElderPineFoliagePlacer::new));

    public ElderPineFoliagePlacer(IntProvider radius, IntProvider offset) {
        super(radius, offset);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return ZAMFoliagePlacerTypes.ELDER_PINE_FOLIAGE_PLACER;
    }

    @Override
    protected void createFoliage(WorldGenLevel level, FoliageSetter setter, RandomSource random, TreeFeature config, int treeHeight, FoliageAttachment attachment, int foliageHeight, int leafRadius, int offset) {
        BlockPos soilPos = attachment.pos().below(treeHeight + 1);
        boolean producing = level.getBlockState(soilPos).is(ZAMTags.PINECONE_PRODUCING_SOIL);

        FoliageSetter pineconeSetter = new FoliageSetter() {
            @Override
            public void set(BlockPos pos, BlockState state) {
                if (state.hasProperty(ElderPineLeavesBlock.PRODUCING)) {
                    state = state.setValue(ElderPineLeavesBlock.PRODUCING, producing);
                }

                setter.set(pos, state);
            }

            @Override
            public boolean isSet(BlockPos pos) {
                return setter.isSet(pos);
            }
        };

        for (int depth = 0; depth <= foliageHeight; depth++) {
            int radius;

            if (depth == 0) {
                radius = 0;
            } else if (depth <= 2) {
                radius = 1;
            } else if (depth == foliageHeight) {
                radius = 1;
            } else {
                radius = depth % 3 == 0 ? 1 : 2;
            }

            placeLeavesRow(level, pineconeSetter, random, config, attachment.pos(), Math.min(radius, leafRadius), offset - depth, false);
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int treeHeight, TreeFeature config) {
        return Math.max(4, treeHeight - 3);
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int dx, int y, int dz, int radius, boolean doubleTrunk) {
        if (radius == 0) return false;
        if (radius == 1) return dx == 1 && dz == 1;
        if (dx + dz > 3) return true;

        return dx + dz == 3 && random.nextBoolean();
    }
}