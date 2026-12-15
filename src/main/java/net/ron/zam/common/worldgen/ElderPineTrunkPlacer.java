package net.ron.zam.common.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.ron.zam.registry.ZAMTags;
import net.ron.zam.registry.ZAMTrunkPlacerTypes;

import java.util.List;
import java.util.function.BiConsumer;

public class ElderPineTrunkPlacer extends TrunkPlacer {
    public static final MapCodec<ElderPineTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> trunkPlacerParts(instance).apply(instance, ElderPineTrunkPlacer::new));

    public ElderPineTrunkPlacer(int baseHeight, int heightRandA, int heightRandB) {
        super(baseHeight, heightRandA, heightRandB);
    }

    @Override
    protected TrunkPlacerType<?> type() {
        return ZAMTrunkPlacerTypes.ELDER_PINE_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.FoliageAttachment> placeTrunk(WorldGenLevel level, BiConsumer<BlockPos, BlockState> setter, RandomSource random, int height, BlockPos origin, TreeFeature config) {
        if (!level.getBlockState(origin.below()).is(ZAMTags.PINECONE_PRODUCING_SOIL)) {
            placeBelowTrunkBlock(level, setter, random, origin.below(), config);
        }

        Direction branchDirection = null;
        int branches = 0;
        int foliageHeight = Math.max(4, height - 3);

        for (int y = 0; y < height; y++) {
            BlockPos pos = origin.above(y);
            placeLog(level, setter, random, pos, config);

            int depth = height - y;
            boolean belowCanopy = depth > foliageHeight;
            boolean insideWideLayer = depth >= 3 && depth < foliageHeight && depth % 3 != 0;

            if (branches < 2 && y >= 2 && y < height - 4 && (belowCanopy || insideWideLayer) && random.nextInt(6) == 0) {
                Direction direction = branchDirection == null
                        ? Direction.Plane.HORIZONTAL.getRandomDirection(random)
                        : branchDirection.getOpposite();

                if (placeLog(level, setter, random, pos.relative(direction), config,
                        state -> state.setValue(RotatedPillarBlock.AXIS, direction.getAxis()))) {
                    branchDirection = direction;
                    branches++;
                }
            }
        }

        return List.of(new FoliagePlacer.FoliageAttachment(origin.above(height), 0, false));
    }
}