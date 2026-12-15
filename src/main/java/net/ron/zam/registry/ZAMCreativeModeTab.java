package net.ron.zam.registry;

import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.ron.zam.ZAMMod;
import net.ron.zam.util.cosmetic.CosmeticPatterns;

import java.util.LinkedHashSet;
import java.util.Set;

public final class ZAMCreativeModeTab {

    private static final String[] COLORS = {"white", "light_gray", "gray", "black", "brown", "red", "orange", "yellow", "lime", "green", "cyan", "light_blue", "blue", "purple", "magenta", "pink"};

    public static final CreativeModeTab ZAM_TAB = FabricCreativeModeTab.builder()
            .title(Component.translatable("itemGroup.zam"))
            .icon(() -> ZAMItems.collectionCases().isEmpty() ? ZAMItems.MUSIC_BOX.getDefaultInstance() : ZAMItems.collectionCases().getFirst().getDefaultInstance())
            .displayItems((parameters, output) -> {
                Set<Item> items = new LinkedHashSet<>();

                ZAMItems.collectionCases().forEach(items::add);
                add(items, ZAMItems.CASE_KEY);

                add(items, ZAMItems.MUSIC_DISC_DOG);
                ZAMItems.collectionDiscs().forEach(items::add);
                add(items, ZAMItems.MUSIC_BOX, ZAMItems.RECORD_SLEEVE);

                add(items,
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
                        ZAMBlocks.BAMBOO_RECORD_RACK,
                        ZAMBlocks.CRIMSON_RECORD_RACK,
                        ZAMBlocks.WARPED_RECORD_RACK);

                addByPath(items, "elder_pine_record_rack");

                add(items,
                        ZAMBlocks.ELDER_PINE_LOG,
                        ZAMBlocks.STRIPPED_ELDER_PINE_LOG,
                        ZAMBlocks.ELDER_PINE_WOOD,
                        ZAMBlocks.STRIPPED_ELDER_PINE_WOOD,
                        ZAMBlocks.ELDER_PINE_PLANKS,
                        ZAMBlocks.ELDER_PINE_STAIRS,
                        ZAMBlocks.ELDER_PINE_SLAB,
                        ZAMBlocks.ELDER_PINE_FENCE,
                        ZAMBlocks.ELDER_PINE_FENCE_GATE,
                        ZAMBlocks.ELDER_PINE_DOOR,
                        ZAMBlocks.ELDER_PINE_TRAPDOOR,
                        ZAMBlocks.ELDER_PINE_PRESSURE_PLATE,
                        ZAMBlocks.ELDER_PINE_BUTTON,
                        ZAMBlocks.ELDER_PINE_SHELF,
                        ZAMItems.ELDER_PINE_SIGN,
                        ZAMItems.ELDER_PINE_HANGING_SIGN,
                        ZAMBlocks.ELDER_PINE_LEAVES,
                        ZAMBlocks.ELDER_PINE_SAPLING);

                add(items,
                        ZAMBlocks.PINECONE,
                        ZAMBlocks.PINECONE_BLOCK,
                        ZAMBlocks.CARVED_PINECONE_BLOCK,
                        ZAMBlocks.ELDER_WING,
                        ZAMBlocks.DREAM_CATCHER,
                        ZAMBlocks.WILL_O_LANTERN);

                addShingles(items, "");

                for (String color : COLORS) {
                    addShingles(items, color + "_");
                }

                add(items,
                        ZAMBlocks.FAIRY_LANTERNS.white(),
                        ZAMBlocks.FAIRY_LANTERNS.lightGray(),
                        ZAMBlocks.FAIRY_LANTERNS.gray(),
                        ZAMBlocks.FAIRY_LANTERNS.black(),
                        ZAMBlocks.FAIRY_LANTERNS.brown(),
                        ZAMBlocks.FAIRY_LANTERNS.red(),
                        ZAMBlocks.FAIRY_LANTERNS.orange(),
                        ZAMBlocks.FAIRY_LANTERNS.yellow(),
                        ZAMBlocks.FAIRY_LANTERNS.lime(),
                        ZAMBlocks.FAIRY_LANTERNS.green(),
                        ZAMBlocks.FAIRY_LANTERNS.cyan(),
                        ZAMBlocks.FAIRY_LANTERNS.lightBlue(),
                        ZAMBlocks.FAIRY_LANTERNS.blue(),
                        ZAMBlocks.FAIRY_LANTERNS.purple(),
                        ZAMBlocks.FAIRY_LANTERNS.magenta(),
                        ZAMBlocks.FAIRY_LANTERNS.pink());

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

                var patterns = CosmeticPatterns.cosmeticPatterns(ZAMMod.MOD_ID);
                Set<Item> patternItems = new LinkedHashSet<>();

                for (ItemStack pattern : patterns) {
                    patternItems.add(pattern.getItem());
                }

                ZAMBlocks.completionBanners().forEach(block -> add(items, block));

                for (Item item : BuiltInRegistries.ITEM) {
                    Identifier id = BuiltInRegistries.ITEM.getKey(item);
                    if (id.getNamespace().equals(ZAMMod.MOD_ID)) {
                        items.add(item);
                    }
                }

                items.remove(Items.AIR);
                items.removeAll(patternItems);
                items.forEach(item -> output.accept(item));

                for (ItemStack pattern : patterns) {
                    output.accept(pattern);
                }
            }).build();

    private static void add(Set<Item> items, ItemLike... entries) {
        for (ItemLike entry : entries) {
            if (entry.asItem() != Items.AIR) {
                items.add(entry.asItem());
            }
        }
    }

    private static void addByPath(Set<Item> items, String path) {
        BuiltInRegistries.ITEM.getOptional(Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, path)).ifPresent(items::add);
    }

    private static void addShingles(Set<Item> items, String prefix) {
        addByPath(items, prefix + "pinecone_shingles");
        addByPath(items, prefix + "pinecone_shingle_stairs");
        addByPath(items, prefix + "pinecone_shingle_slab");
    }

    public static void registerCreativeModeTab() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, "zam"), ZAM_TAB);
        ZAMMod.LOGGER.info("Registering Creative Mode Tab for {}", ZAMMod.MOD_ID);
    }
}