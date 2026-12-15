package net.ron.zam.registry;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.*;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class ZAMCreativeModeTab {

    private static final DyeColor[] COLORS = {
            DyeColor.WHITE, DyeColor.LIGHT_GRAY, DyeColor.GRAY, DyeColor.BLACK,
            DyeColor.BROWN, DyeColor.RED, DyeColor.ORANGE, DyeColor.YELLOW,
            DyeColor.LIME, DyeColor.GREEN, DyeColor.CYAN, DyeColor.LIGHT_BLUE,
            DyeColor.BLUE, DyeColor.PURPLE, DyeColor.MAGENTA, DyeColor.PINK
    };

    public static final CreativeModeTab ZAM_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("itemGroup.zam"))
            .icon(ZAMItems.CASE_KEY::getDefaultInstance)
            .displayItems((parameters, output) -> {

                Set<Item> items = new LinkedHashSet<>(ZAMItems.collectionCases());
                add(items, ZAMItems.CASE_KEY);

                add(items, ZAMItems.MUSIC_DISC_DOG);
                items.addAll(ZAMItems.collectionDiscs());
                add(items, ZAMItems.MUSIC_BOX, ZAMItems.RECORD_SLEEVE);
                add(items, recordRacks());

                add(items, elderPineBuildingBlocks());
                add(items,
                        ZAMBlocks.ELDER_PINE_SHELF,
                        ZAMItems.ELDER_PINE_SIGN,
                        ZAMItems.ELDER_PINE_HANGING_SIGN,
                        ZAMItems.ELDER_PINE_BOAT,
                        ZAMItems.ELDER_PINE_CHEST_BOAT,
                        ZAMBlocks.ELDER_PINE_LEAVES,
                        ZAMBlocks.ELDER_PINE_SAPLING);

                add(items,
                        ZAMBlocks.PINECONE,
                        ZAMBlocks.PINECONE_BLOCK,
                        ZAMBlocks.CARVED_PINECONE_BLOCK,
                        ZAMBlocks.WILL_O_LANTERN,
                        ZAMBlocks.CARVED_WING,
                        ZAMBlocks.DREAM_CATCHER,
                        ZAMBlocks.PINECONE_SHINGLES,
                        ZAMBlocks.PINECONE_SHINGLE_STAIRS,
                        ZAMBlocks.PINECONE_SHINGLE_SLAB);

                add(items, dyedShingles());
                add(items, fairyLanterns());
                add(items, ZAMBlocks.COPPER_CAMPFIRE);

                add(items,
                        ZAMBlocks.MARINERS_FORTUNE,
                        ZAMBlocks.CRATE,
                        ZAMBlocks.FISH_CRATE,
                        ZAMItems.SEA_JELLY,
                        ZAMBlocks.SEA_JELLY_BLOCK,
                        ZAMBlocks.SAND_PATH);

                add(items,
                        ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE,
                        ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE,
                        ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE);

                ZAMBlocks.completionBanners().forEach(block -> add(items, block));

                items.forEach(output::accept);
                CosmeticPatterns.cosmeticPatterns(ZAMMod.MOD_ID).forEach(output::accept);
            }).build();

    public static void registerCreativeModeTab() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, ZAMMod.id("zam"), ZAM_TAB);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.BUILDING_BLOCKS).register(output -> {
            output.insertAfter(Items.POPLAR_BUTTON, elderPineBuildingBlocks());

            output.insertAfter(Items.MUD_BRICK_WALL,
                    ZAMBlocks.PINECONE_SHINGLES,
                    ZAMBlocks.PINECONE_SHINGLE_STAIRS,
                    ZAMBlocks.PINECONE_SHINGLE_SLAB);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COLORED_BLOCKS).register(output -> {
            output.insertAfter(Items.DYED_TERRACOTTA.pink(), dyedShingles());
            output.insertAfter(Blocks.DYED_CANDLE.pink(), fairyLanterns());
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.NATURAL_BLOCKS).register(output -> {
            output.insertAfter(Blocks.POPLAR_LOG, ZAMBlocks.ELDER_PINE_LOG);
            output.insertAfter(Blocks.YELLOW_POPLAR_LEAVES, ZAMBlocks.ELDER_PINE_LEAVES);
            output.insertAfter(Blocks.POPLAR_SAPLING, ZAMBlocks.ELDER_PINE_SAPLING);
            output.insertAfter(Blocks.LEAF_LITTER, ZAMBlocks.PINECONE);
            output.insertAfter(Blocks.MELON, ZAMBlocks.PINECONE_BLOCK, ZAMBlocks.CARVED_PINECONE_BLOCK, ZAMBlocks.WILL_O_LANTERN);
            output.insertAfter(Blocks.DEAD_HORN_CORAL_FAN, ZAMBlocks.SEA_JELLY_BLOCK);
            output.insertAfter(Blocks.SAND, ZAMBlocks.SAND_PATH);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FUNCTIONAL_BLOCKS).register(output -> {
            output.insertAfter(Items.COPPER_LANTERN.waxed().oxidized(), fairyLanterns());
            output.insertAfter(Items.SOUL_CAMPFIRE, ZAMBlocks.COPPER_CAMPFIRE);
            output.insertAfter(Items.PEARLESCENT_FROGLIGHT, ZAMBlocks.SEA_JELLY_BLOCK);
            output.insertAfter(Items.POPLAR_SHELF, ZAMBlocks.ELDER_PINE_SHELF);
            output.insertAfter(Items.LECTERN, recordRacks());

            output.insertAfter(Items.POPLAR_HANGING_SIGN,
                    ZAMItems.ELDER_PINE_SIGN,
                    ZAMItems.ELDER_PINE_HANGING_SIGN);

            output.insertAfter(Items.COPPER_CHEST.waxed().oxidized(), ZAMBlocks.MARINERS_FORTUNE);
            output.insertAfter(Items.BARREL, ZAMBlocks.CRATE, ZAMBlocks.FISH_CRATE);
            output.insertAfter(Items.FLOWER_POT, ZAMBlocks.CARVED_WING, ZAMBlocks.DREAM_CATCHER);

            var banners = ZAMBlocks.completionBanners();
            if (banners.isEmpty()) return;

            var stacks = output.getDisplayStacks();
            for (int i = stacks.size() - 1; i >= 0; i--) {
                ItemStack stack = stacks.get(i);
                if (stack.is(Items.PAINTING)) {
                    output.insertAfter(stack, banners.toArray(Block[]::new));
                    break;
                }
            }
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.REDSTONE_BLOCKS).register(output -> {
            output.insertAfter(Blocks.JUKEBOX, ZAMBlocks.OAK_RECORD_RACK);
            output.insertAfter(Blocks.CHEST, ZAMBlocks.MARINERS_FORTUNE);
            output.insertAfter(Blocks.BARREL, ZAMBlocks.CRATE);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(output -> {
            output.insertAfter(Items.POPLAR_CHEST_BOAT,
                    ZAMItems.ELDER_PINE_BOAT,
                    ZAMItems.ELDER_PINE_CHEST_BOAT);

            var cases = ZAMItems.collectionCases();
            if (!cases.isEmpty()) {
                output.insertBefore(Items.MUSIC_DISC_13, cases.toArray(Item[]::new));
            }

            output.insertAfter(Items.MUSIC_DISC_CAT, ZAMItems.MUSIC_DISC_DOG);
            output.insertAfter(Items.GOAT_HORN, ZAMItems.MUSIC_BOX);
            output.insertAfter(ZAMItems.MUSIC_BOX, ZAMItems.RECORD_SLEEVE);

            var discs = ZAMItems.collectionDiscs();
            if (!discs.isEmpty()) {
                output.insertAfter(Items.MUSIC_DISC_FLURRY, discs.toArray(Item[]::new));
            }
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(output -> {
            output.insertAfter(Items.TROPICAL_FISH, ZAMItems.SEA_JELLY);
        });

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.insertAfter(Items.TIDE_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE);
            output.insertAfter(Items.RESIN_CLUMP, ZAMItems.SEA_JELLY);
            output.insertAfter(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE);
            output.insertAfter(Items.COAST_ARMOR_TRIM_SMITHING_TEMPLATE, ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE);
            output.insertAfter(Items.OMINOUS_TRIAL_KEY, ZAMItems.CASE_KEY);
            output.insertAfter(Items.GUSTER_BANNER_PATTERN, CosmeticPatterns.cosmeticPatterns(ZAMMod.MOD_ID));
        });

        ZAMMod.LOGGER.info("Registering Creative Mode Items for {}", ZAMMod.MOD_ID);
    }

    private static ItemLike[] elderPineBuildingBlocks() {
        return new ItemLike[]{
                ZAMBlocks.ELDER_PINE_LOG,
                ZAMBlocks.ELDER_PINE_WOOD,
                ZAMBlocks.STRIPPED_ELDER_PINE_LOG,
                ZAMBlocks.STRIPPED_ELDER_PINE_WOOD,
                ZAMBlocks.ELDER_PINE_PLANKS,
                ZAMBlocks.ELDER_PINE_STAIRS,
                ZAMBlocks.ELDER_PINE_SLAB,
                ZAMBlocks.ELDER_PINE_FENCE,
                ZAMBlocks.ELDER_PINE_FENCE_GATE,
                ZAMBlocks.ELDER_PINE_DOOR,
                ZAMBlocks.ELDER_PINE_TRAPDOOR,
                ZAMBlocks.ELDER_PINE_PRESSURE_PLATE,
                ZAMBlocks.ELDER_PINE_BUTTON
        };
    }

    private static ItemLike[] recordRacks() {
        return new ItemLike[]{
                ZAMBlocks.OAK_RECORD_RACK,
                ZAMBlocks.SPRUCE_RECORD_RACK,
                ZAMBlocks.BIRCH_RECORD_RACK,
                ZAMBlocks.JUNGLE_RECORD_RACK,
                ZAMBlocks.ACACIA_RECORD_RACK,
                ZAMBlocks.DARK_OAK_RECORD_RACK,
                ZAMBlocks.MANGROVE_RECORD_RACK,
                ZAMBlocks.CHERRY_RECORD_RACK,
                ZAMBlocks.PALE_OAK_RECORD_RACK,
                ZAMBlocks.POPLAR_RECORD_RACK,
                ZAMBlocks.ELDER_PINE_RECORD_RACK,
                ZAMBlocks.BAMBOO_RECORD_RACK,
                ZAMBlocks.CRIMSON_RECORD_RACK,
                ZAMBlocks.WARPED_RECORD_RACK
        };
    }

    private static ItemLike[] dyedShingles() {
        List<ItemLike> items = new ArrayList<>();

        for (DyeColor color : COLORS) {
            items.add(ZAMBlocks.DYED_PINECONE_SHINGLES.pick(color));
        }

        for (DyeColor color : COLORS) {
            items.add(ZAMBlocks.DYED_PINECONE_SHINGLE_STAIRS.pick(color));
        }

        for (DyeColor color : COLORS) {
            items.add(ZAMBlocks.DYED_PINECONE_SHINGLE_SLABS.pick(color));
        }

        return items.toArray(ItemLike[]::new);
    }

    private static ItemLike[] fairyLanterns() {
        return Arrays.stream(COLORS)
                .map(ZAMBlocks.FAIRY_LANTERNS::pick)
                .toArray(ItemLike[]::new);
    }

    private static void add(Set<Item> items, ItemLike... entries) {
        for (ItemLike entry : entries) {
            if (entry.asItem() != Items.AIR) {
                items.add(entry.asItem());
            }
        }
    }
}