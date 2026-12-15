package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.SulfurCubeArchetypes;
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
        var copperFireBlocks = tag(ZAMTags.COPPER_FIRE_BLOCKS);

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ZAMBlocks.OAK_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.SPRUCE_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.BIRCH_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.JUNGLE_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.ACACIA_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.DARK_OAK_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.MANGROVE_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.CHERRY_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.PALE_OAK_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.BAMBOO_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.CRIMSON_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.WARPED_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.POPLAR_RECORD_RACK.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_RECORD_RACK.properties().blockIdOrThrow())

                .add(ZAMBlocks.FISH_CRATE.properties().blockIdOrThrow())
                .add(ZAMBlocks.COPPER_CAMPFIRE.properties().blockIdOrThrow())
                .add(ZAMBlocks.CRATE.properties().blockIdOrThrow())

                .add(ZAMBlocks.FAIRY_LANTERNS.white().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lightGray().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.gray().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.black().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.brown().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.red().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.orange().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.yellow().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lime().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.green().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.cyan().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.lightBlue().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.blue().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.purple().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.magenta().properties().blockIdOrThrow())
                .add(ZAMBlocks.FAIRY_LANTERNS.pink().properties().blockIdOrThrow())

                .add(ZAMBlocks.ELDER_PINE_LOG.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_WOOD.properties().blockIdOrThrow())
                .add(ZAMBlocks.STRIPPED_ELDER_PINE_LOG.properties().blockIdOrThrow())
                .add(ZAMBlocks.STRIPPED_ELDER_PINE_WOOD.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_PLANKS.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_STAIRS.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_SLAB.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_FENCE.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_FENCE_GATE.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_BUTTON.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_PRESSURE_PLATE.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_DOOR.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_TRAPDOOR.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_SIGN.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_WALL_SIGN.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_HANGING_SIGN.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_WALL_HANGING_SIGN.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_SHELF.properties().blockIdOrThrow())

                .add(ZAMBlocks.CASTLE_CRASHERS_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.COD_ZOMBIES_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.COUNTER_STRIKE_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.DRAGON_BALL_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.ENTERTAINMENT_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.GAMING_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.HALO_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.HOLIDAY_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.HXH_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.MINECRAFT_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.SPONGEBOB_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.STARDEW_VALLEY_COMPLETION_BANNER.properties().blockIdOrThrow())
                .add(ZAMBlocks.UNDERTALE_COMPLETION_BANNER.properties().blockIdOrThrow());

        tag(BlockTags.PREVENTS_NEARBY_LEAF_DECAY)
                .add(ZAMBlocks.ELDER_PINE_LOG.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_WOOD.properties().blockIdOrThrow())
                .add(ZAMBlocks.STRIPPED_ELDER_PINE_LOG.properties().blockIdOrThrow())
                .add(ZAMBlocks.STRIPPED_ELDER_PINE_WOOD.properties().blockIdOrThrow());

        tag(BlockTags.LEAVES)
                .add(ZAMBlocks.ELDER_PINE_LEAVES.properties().blockIdOrThrow());

        tag(BlockTags.SAPLINGS)
                .add(ZAMBlocks.ELDER_PINE_SAPLING.properties().blockIdOrThrow());

        tag(BlockTags.REPLACEABLE_BY_TREES)
                .add(ZAMBlocks.ELDER_PINE_LEAVES.properties().blockIdOrThrow())
                .add(ZAMBlocks.ELDER_PINE_SAPLING.properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ZAMBlocks.MARINERS_FORTUNE.properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(ZAMBlocks.SAND_PATH.properties().blockIdOrThrow());

        tag(BlockTags.SAND)
                .add(ZAMBlocks.SAND_PATH.properties().blockIdOrThrow());

        tag(ZAMTags.PINECONE_PRODUCING_SOIL)
                .add(Blocks.PODZOL.properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(ZAMBlocks.ELDER_PINE_LEAVES.properties().blockIdOrThrow())
                .add(ZAMBlocks.SEA_JELLY_BLOCK.properties().blockIdOrThrow());

        tag(BlockTags.CAMPFIRES)
                .add(ZAMBlocks.COPPER_CAMPFIRE.properties().blockIdOrThrow());

        tag(BlockTags.FIRE)
                .add(ZAMBlocks.COPPER_FIRE.properties().blockIdOrThrow());

        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ZAMBlocks.COPPER_CAMPFIRE.properties().blockIdOrThrow());

        tag(BlockTags.INFINIBURN_OVERWORLD)
                .add(Blocks.RAW_COPPER_BLOCK.properties().blockIdOrThrow());

        tag(BlockTags.INFINIBURN_NETHER)
                .add(Blocks.RAW_COPPER_BLOCK.properties().blockIdOrThrow());

        tag(BlockTags.INFINIBURN_END)
                .add(Blocks.RAW_COPPER_BLOCK.properties().blockIdOrThrow());

        Blocks.COPPER_BLOCK.forEach(block -> copperFireBlocks.add(block.properties().blockIdOrThrow()));
        Blocks.CHISELED_COPPER.forEach(block -> copperFireBlocks.add(block.properties().blockIdOrThrow()));
        Blocks.COPPER_GRATE.forEach(block -> copperFireBlocks.add(block.properties().blockIdOrThrow()));
        Blocks.CUT_COPPER.forEach(block -> copperFireBlocks.add(block.properties().blockIdOrThrow()));

        copperFireBlocks.add(Blocks.RAW_COPPER_BLOCK.properties().blockIdOrThrow()).add(Blocks.COPPER_ORE.properties().blockIdOrThrow()).add(Blocks.DEEPSLATE_COPPER_ORE.properties().blockIdOrThrow());
    }
}
