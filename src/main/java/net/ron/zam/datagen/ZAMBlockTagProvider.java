package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMTags;

import java.util.concurrent.CompletableFuture;

public class ZAMBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ZAMBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        addBlocks(ZAMTags.ELDER_PINE_LOG_BLOCKS,
                ZAMBlocks.ELDER_PINE_LOG,
                ZAMBlocks.ELDER_PINE_WOOD,
                ZAMBlocks.STRIPPED_ELDER_PINE_LOG,
                ZAMBlocks.STRIPPED_ELDER_PINE_WOOD);

        tag(BlockTags.LOGS).addTag(ZAMTags.ELDER_PINE_LOG_BLOCKS);
        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY).addTag(ZAMTags.ELDER_PINE_LOG_BLOCKS);

        addBlocks(BlockTags.OVERWORLD_NATURAL_LOGS, ZAMBlocks.ELDER_PINE_LOG);
        addBlocks(BlockTags.PLANKS, ZAMBlocks.ELDER_PINE_PLANKS);
        addBlocks(BlockTags.WOODEN_STAIRS, ZAMBlocks.ELDER_PINE_STAIRS);
        addBlocks(BlockTags.WOODEN_SLABS, ZAMBlocks.ELDER_PINE_SLAB);
        addBlocks(BlockTags.WOODEN_FENCES, ZAMBlocks.ELDER_PINE_FENCE);
        addBlocks(BlockTags.FENCE_GATES, ZAMBlocks.ELDER_PINE_FENCE_GATE);
        addBlocks(BlockTags.WOODEN_BUTTONS, ZAMBlocks.ELDER_PINE_BUTTON);
        addBlocks(BlockTags.WOODEN_PRESSURE_PLATES, ZAMBlocks.ELDER_PINE_PRESSURE_PLATE);
        addBlocks(BlockTags.WOODEN_DOORS, ZAMBlocks.ELDER_PINE_DOOR);
        addBlocks(BlockTags.WOODEN_TRAPDOORS, ZAMBlocks.ELDER_PINE_TRAPDOOR);
        addBlocks(BlockTags.WOODEN_SHELVES, ZAMBlocks.ELDER_PINE_SHELF);
        addBlocks(BlockTags.STANDING_SIGNS, ZAMBlocks.ELDER_PINE_SIGN);
        addBlocks(BlockTags.WALL_SIGNS, ZAMBlocks.ELDER_PINE_WALL_SIGN);
        addBlocks(BlockTags.CEILING_HANGING_SIGNS, ZAMBlocks.ELDER_PINE_HANGING_SIGN);
        addBlocks(BlockTags.WALL_HANGING_SIGNS, ZAMBlocks.ELDER_PINE_WALL_HANGING_SIGN);
        addBlocks(BlockTags.FLOWER_POTS, ZAMBlocks.POTTED_ELDER_PINE_SAPLING, ZAMBlocks.POTTED_DWARF_ELDER_PINE);
        addBlocks(BlockTags.LEAVES, ZAMBlocks.ELDER_PINE_LEAVES);
        addBlocks(BlockTags.SAPLINGS, ZAMBlocks.ELDER_PINE_SAPLING);
        addBlocks(BlockTags.REPLACEABLE_BY_TREES, ZAMBlocks.ELDER_PINE_LEAVES, ZAMBlocks.ELDER_PINE_SAPLING);
        addBlocks(BlockTags.SHEARS_EXTREME_BREAKING_SPEED, ZAMBlocks.ELDER_PINE_LEAVES);
        addBlocks(BlockTags.COMPLETES_FIND_TREE_TUTORIAL, ZAMBlocks.ELDER_PINE_LOG);

        addBlocks(ZAMTags.PINECONE_PRODUCING_SOIL, Blocks.PODZOL);
        addBlocks(ZAMTags.PINECONE_NOTE_BLOCKS, ZAMBlocks.PINECONE_BLOCK, ZAMBlocks.CARVED_PINECONE_BLOCK, ZAMBlocks.WILL_O_LANTERN);

        addBlocks(ZAMTags.PINECONE_SHINGLE_BLOCKS, ZAMBlocks.PINECONE_SHINGLES);
        addBlocks(ZAMTags.PINECONE_SHINGLE_STAIR_BLOCKS, ZAMBlocks.PINECONE_SHINGLE_STAIRS);
        addBlocks(ZAMTags.PINECONE_SHINGLE_SLAB_BLOCKS, ZAMBlocks.PINECONE_SHINGLE_SLAB);

        ZAMBlocks.DYED_PINECONE_SHINGLES.forEach(block -> addBlocks(ZAMTags.PINECONE_SHINGLE_BLOCKS, block));
        ZAMBlocks.DYED_PINECONE_SHINGLE_STAIRS.forEach(block -> addBlocks(ZAMTags.PINECONE_SHINGLE_STAIR_BLOCKS, block));
        ZAMBlocks.DYED_PINECONE_SHINGLE_SLABS.forEach(block -> addBlocks(ZAMTags.PINECONE_SHINGLE_SLAB_BLOCKS, block));
        ZAMBlocks.FAIRY_LANTERNS.forEach(block -> addBlocks(ZAMTags.FAIRY_LANTERN_BLOCKS, block));

        tag(BlockTags.STAIRS).addTag(ZAMTags.PINECONE_SHINGLE_STAIR_BLOCKS);
        tag(BlockTags.SLABS).addTag(ZAMTags.PINECONE_SHINGLE_SLAB_BLOCKS);

        addBlocks(BlockTags.CAMPFIRES, ZAMBlocks.COPPER_CAMPFIRE);
        addBlocks(BlockTags.FIRE, ZAMBlocks.COPPER_FIRE);

        addBlocks(BlockTags.INFINIBURN_OVERWORLD, Blocks.RAW_COPPER_BLOCK);
        addBlocks(BlockTags.INFINIBURN_NETHER, Blocks.RAW_COPPER_BLOCK);
        addBlocks(BlockTags.INFINIBURN_END, Blocks.RAW_COPPER_BLOCK);

        addBlocks(BlockTags.INSIDE_STEP_SOUND_BLOCKS, ZAMBlocks.PINECONE);
        addBlocks(BlockTags.WASHED_AWAY_BY_FLUIDS, ZAMBlocks.PINECONE, ZAMBlocks.DWARF_ELDER_PINE);

        Blocks.COPPER_BLOCK.forEach(block -> addBlocks(ZAMTags.COPPER_FIRE_BLOCKS, block));
        Blocks.CHISELED_COPPER.forEach(block -> addBlocks(ZAMTags.COPPER_FIRE_BLOCKS, block));
        Blocks.COPPER_GRATE.forEach(block -> addBlocks(ZAMTags.COPPER_FIRE_BLOCKS, block));
        Blocks.CUT_COPPER.forEach(block -> addBlocks(ZAMTags.COPPER_FIRE_BLOCKS, block));

        addBlocks(ZAMTags.COPPER_FIRE_BLOCKS, Blocks.RAW_COPPER_BLOCK, Blocks.COPPER_ORE, Blocks.DEEPSLATE_COPPER_ORE);
        addBlocks(BlockTags.SAND, ZAMBlocks.SAND_PATH);

        tag(BlockTags.MINEABLE_WITH_AXE)
                .addTag(ZAMTags.ELDER_PINE_LOG_BLOCKS)
                .addTag(ZAMTags.PINECONE_SHINGLE_BLOCKS)
                .addTag(ZAMTags.PINECONE_SHINGLE_STAIR_BLOCKS)
                .addTag(ZAMTags.PINECONE_SHINGLE_SLAB_BLOCKS)
                .addTag(ZAMTags.FAIRY_LANTERN_BLOCKS);

        addBlocks(BlockTags.MINEABLE_WITH_AXE,
                ZAMBlocks.ELDER_PINE_PLANKS,
                ZAMBlocks.ELDER_PINE_STAIRS,
                ZAMBlocks.ELDER_PINE_SLAB,
                ZAMBlocks.ELDER_PINE_FENCE,
                ZAMBlocks.ELDER_PINE_FENCE_GATE,
                ZAMBlocks.ELDER_PINE_BUTTON,
                ZAMBlocks.ELDER_PINE_PRESSURE_PLATE,
                ZAMBlocks.ELDER_PINE_DOOR,
                ZAMBlocks.ELDER_PINE_TRAPDOOR,
                ZAMBlocks.ELDER_PINE_SIGN,
                ZAMBlocks.ELDER_PINE_WALL_SIGN,
                ZAMBlocks.ELDER_PINE_HANGING_SIGN,
                ZAMBlocks.ELDER_PINE_WALL_HANGING_SIGN,
                ZAMBlocks.ELDER_PINE_SHELF,
                ZAMBlocks.PINECONE_BLOCK,
                ZAMBlocks.CARVED_PINECONE_BLOCK,
                ZAMBlocks.WILL_O_LANTERN,
                ZAMBlocks.FISH_CRATE,
                ZAMBlocks.CRATE,
                ZAMBlocks.COPPER_CAMPFIRE,
                ZAMBlocks.CARVED_WING,
                ZAMBlocks.DREAM_CATCHER,
                ZAMBlocks.OAK_RECORD_RACK,
                ZAMBlocks.SPRUCE_RECORD_RACK,
                ZAMBlocks.BIRCH_RECORD_RACK,
                ZAMBlocks.JUNGLE_RECORD_RACK,
                ZAMBlocks.ACACIA_RECORD_RACK,
                ZAMBlocks.DARK_OAK_RECORD_RACK,
                ZAMBlocks.MANGROVE_RECORD_RACK,
                ZAMBlocks.CHERRY_RECORD_RACK,
                ZAMBlocks.PALE_OAK_RECORD_RACK,
                ZAMBlocks.BAMBOO_RECORD_RACK,
                ZAMBlocks.CRIMSON_RECORD_RACK,
                ZAMBlocks.WARPED_RECORD_RACK,
                ZAMBlocks.POPLAR_RECORD_RACK,
                ZAMBlocks.ELDER_PINE_RECORD_RACK);

        ZAMBlocks.completionBanners().forEach(block -> addBlocks(BlockTags.MINEABLE_WITH_AXE, block));

        addBlocks(BlockTags.MINEABLE_WITH_PICKAXE, ZAMBlocks.MARINERS_FORTUNE);
        addBlocks(BlockTags.MINEABLE_WITH_SHOVEL, ZAMBlocks.SAND_PATH);
        addBlocks(BlockTags.MINEABLE_WITH_HOE, ZAMBlocks.ELDER_PINE_LEAVES, ZAMBlocks.SEA_JELLY_BLOCK);
    }

    private void addBlocks(TagKey<Block> key, Block... blocks) {
        var builder = tag(key);
        for (Block block : blocks) {
            builder.add(block.properties().blockIdOrThrow());
        }
    }
}