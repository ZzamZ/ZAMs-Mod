package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.ron.zam.ZAMMod;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMTags;
import net.ron.zam.registry.ZAMTrimPatterns;

import java.util.concurrent.CompletableFuture;

public class ZAMRecipeProvider extends FabricRecipeProvider {
    public ZAMRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> recipeOutput) {
        return new RecipeProvider(recipes, recipeOutput) {
            @Override
            public void buildRecipes() {
                recordRackRecipe(output, Blocks.OAK_PLANKS, ZAMBlocks.OAK_RECORD_RACK);
                recordRackRecipe(output, Blocks.SPRUCE_PLANKS, ZAMBlocks.SPRUCE_RECORD_RACK);
                recordRackRecipe(output, Blocks.BIRCH_PLANKS, ZAMBlocks.BIRCH_RECORD_RACK);
                recordRackRecipe(output, Blocks.JUNGLE_PLANKS, ZAMBlocks.JUNGLE_RECORD_RACK);
                recordRackRecipe(output, Blocks.ACACIA_PLANKS, ZAMBlocks.ACACIA_RECORD_RACK);
                recordRackRecipe(output, Blocks.DARK_OAK_PLANKS, ZAMBlocks.DARK_OAK_RECORD_RACK);
                recordRackRecipe(output, Blocks.MANGROVE_PLANKS, ZAMBlocks.MANGROVE_RECORD_RACK);
                recordRackRecipe(output, Blocks.CHERRY_PLANKS, ZAMBlocks.CHERRY_RECORD_RACK);
                recordRackRecipe(output, Blocks.PALE_OAK_PLANKS, ZAMBlocks.PALE_OAK_RECORD_RACK);
                recordRackRecipe(output, Blocks.BAMBOO_PLANKS, ZAMBlocks.BAMBOO_RECORD_RACK);
                recordRackRecipe(output, Blocks.CRIMSON_PLANKS, ZAMBlocks.CRIMSON_RECORD_RACK);
                recordRackRecipe(output, Blocks.WARPED_PLANKS, ZAMBlocks.WARPED_RECORD_RACK);
                recordRackRecipe(output, Blocks.POPLAR_PLANKS, ZAMBlocks.POPLAR_RECORD_RACK);
                recordRackRecipe(output, ZAMBlocks.ELDER_PINE_PLANKS, ZAMBlocks.ELDER_PINE_RECORD_RACK);

                collectionCaseRecipe(output, ZAMItems.CASTLE_CRASHERS_CASE, ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.COD_ZOMBIES_CASE, ZAMTags.COD_ZOMBIES_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.COUNTER_STRIKE_CASE, ZAMTags.COUNTER_STRIKE_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.DRAGON_BALL_CASE, ZAMTags.DRAGON_BALL_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.ENTERTAINMENT_CASE, ZAMTags.ENTERTAINMENT_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.GAMING_CASE, ZAMTags.GAMING_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.HALO_CASE, ZAMTags.HALO_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.HOLIDAY_CASE, ZAMTags.HOLIDAY_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.HXH_CASE, ZAMTags.HXH_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.MINECRAFT_CASE, ZAMTags.MINECRAFT_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.SPONGEBOB_CASE, ZAMTags.SPONGEBOB_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.STARDEW_VALLEY_CASE, ZAMTags.STARDEW_VALLEY_MUSIC_DISCS);
                collectionCaseRecipe(output, ZAMItems.UNDERTALE_CASE, ZAMTags.UNDERTALE_MUSIC_DISCS);

                trimSmithing(BuiltInRegistries.ITEM.getResourceKey(ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE).orElseThrow(), ZAMTrimPatterns.CREST, ResourceKey.create(Registries.RECIPE, ZAMMod.id("crest_smithing_trim")));
                trimSmithing(BuiltInRegistries.ITEM.getResourceKey(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE).orElseThrow(), ZAMTrimPatterns.DWELLER, ResourceKey.create(Registries.RECIPE, ZAMMod.id("dweller_smithing_trim")));
                trimSmithing(BuiltInRegistries.ITEM.getResourceKey(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE).orElseThrow(), ZAMTrimPatterns.FROSTY, ResourceKey.create(Registries.RECIPE, ZAMMod.id("frosty_smithing_trim")));

                shapeless(RecipeCategory.MISC, ZAMItems.CASE_KEY)
                        .requires(Items.DIAMOND)
                        .requires(Items.GOLD_NUGGET)
                        .unlockedBy("has_case", has(ZAMTags.CASES)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.RECORD_SLEEVE)
                        .pattern("PPP").pattern("PEP").pattern("PPP")
                        .define('P', Items.PAPER)
                        .define('E', Items.EMERALD)
                        .unlockedBy("has_record_for_record_sleeve", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.MUSIC_BOX)
                        .pattern("  G").pattern("RDE").pattern("PPP")
                        .define('P', ItemTags.PLANKS)
                        .define('R', Items.REPEATER)
                        .define('D', Items.DIAMOND)
                        .define('E', Items.ECHO_SHARD)
                        .define('G', Items.GOLD_INGOT)
                        .unlockedBy("has_record_for_music_box", has(ConventionalItemTags.MUSIC_DISCS)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE, 2)
                        .pattern("DCD").pattern("DPD").pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('C', ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE)
                        .define('P', ZAMItems.SEA_JELLY)
                        .unlockedBy("has_crest_template", has(ZAMItems.CREST_ARMOR_TRIM_SMITHING_TEMPLATE)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE, 2)
                        .pattern("DdD").pattern("DSD").pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('d', ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE)
                        .define('S', Items.STONE)
                        .unlockedBy("has_dweller_template", has(ZAMItems.DWELLER_ARMOR_TRIM_SMITHING_TEMPLATE)).save(output);

                shaped(RecipeCategory.MISC, ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE, 2)
                        .pattern("DFD").pattern("DSD").pattern("DDD")
                        .define('D', Items.DIAMOND)
                        .define('F', ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE)
                        .define('S', Items.SNOW_BLOCK)
                        .unlockedBy("has_frosty_template", has(ZAMItems.FROSTY_ARMOR_TRIM_SMITHING_TEMPLATE)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.SEA_JELLY_BLOCK)
                        .pattern("JJJ").pattern("JJJ").pattern("JJJ")
                        .define('J', ZAMItems.SEA_JELLY)
                        .unlockedBy("has_sea_jelly", has(ZAMItems.SEA_JELLY)).save(output);

                shapeless(RecipeCategory.FOOD, ZAMItems.SEA_JELLY, 9)
                        .requires(ZAMBlocks.SEA_JELLY_BLOCK)
                        .unlockedBy("has_sea_jelly_block", has(ZAMBlocks.SEA_JELLY_BLOCK)).save(output);

                shapeless(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.ELDER_PINE_PLANKS, 4)
                        .requires(ZAMTags.ELDER_PINE_LOGS)
                        .group("planks")
                        .unlockedBy("has_logs", has(ZAMTags.ELDER_PINE_LOGS)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.ELDER_PINE_WOOD, 3)
                        .pattern("LL").pattern("LL")
                        .define('L', ZAMBlocks.ELDER_PINE_LOG)
                        .group("bark")
                        .unlockedBy("has_log", has(ZAMBlocks.ELDER_PINE_LOG)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.STRIPPED_ELDER_PINE_WOOD, 3)
                        .pattern("LL").pattern("LL")
                        .define('L', ZAMBlocks.STRIPPED_ELDER_PINE_LOG)
                        .group("bark")
                        .unlockedBy("has_log", has(ZAMBlocks.STRIPPED_ELDER_PINE_LOG)).save(output);

                stairRecipe(output, ZAMBlocks.ELDER_PINE_PLANKS, ZAMBlocks.ELDER_PINE_STAIRS, "wooden_stairs");
                slabRecipe(output, ZAMBlocks.ELDER_PINE_PLANKS, ZAMBlocks.ELDER_PINE_SLAB, "wooden_slab");

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.ELDER_PINE_FENCE, 3)
                        .pattern("PSP").pattern("PSP")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .define('S', Items.STICK)
                        .group("wooden_fence")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.REDSTONE, ZAMBlocks.ELDER_PINE_FENCE_GATE)
                        .pattern("SPS").pattern("SPS")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .define('S', Items.STICK)
                        .group("wooden_fence_gate")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.REDSTONE, ZAMBlocks.ELDER_PINE_DOOR, 3)
                        .pattern("PP").pattern("PP").pattern("PP")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .group("wooden_door")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.REDSTONE, ZAMBlocks.ELDER_PINE_TRAPDOOR, 2)
                        .pattern("PPP").pattern("PPP")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .group("wooden_trapdoor")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shapeless(RecipeCategory.REDSTONE, ZAMBlocks.ELDER_PINE_BUTTON)
                        .requires(ZAMBlocks.ELDER_PINE_PLANKS)
                        .group("wooden_button")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.REDSTONE, ZAMBlocks.ELDER_PINE_PRESSURE_PLATE)
                        .pattern("PP")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .group("wooden_pressure_plate")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMItems.ELDER_PINE_SIGN, 3)
                        .pattern("PPP").pattern("PPP").pattern(" S ")
                        .define('P', ZAMBlocks.ELDER_PINE_PLANKS)
                        .define('S', Items.STICK)
                        .group("sign")
                        .unlockedBy("has_planks", has(ZAMBlocks.ELDER_PINE_PLANKS)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMItems.ELDER_PINE_HANGING_SIGN, 6)
                        .pattern("C C").pattern("LLL").pattern("LLL")
                        .define('C', Items.IRON_CHAIN)
                        .define('L', ZAMBlocks.STRIPPED_ELDER_PINE_LOG)
                        .group("hanging_sign")
                        .unlockedBy("has_stripped_log", has(ZAMBlocks.STRIPPED_ELDER_PINE_LOG)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.ELDER_PINE_SHELF, 6)
                        .pattern("LLL").pattern("   ").pattern("LLL")
                        .define('L', ZAMBlocks.STRIPPED_ELDER_PINE_LOG)
                        .group("wooden_shelf")
                        .unlockedBy("has_stripped_log", has(ZAMBlocks.STRIPPED_ELDER_PINE_LOG)).save(output);

                woodenBoat(ZAMItems.ELDER_PINE_BOAT, ZAMBlocks.ELDER_PINE_PLANKS);
                chestBoat(ZAMItems.ELDER_PINE_CHEST_BOAT, ZAMItems.ELDER_PINE_BOAT);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.PINECONE_BLOCK)
                        .pattern("PPP").pattern("PPP").pattern("PPP")
                        .define('P', ZAMBlocks.PINECONE)
                        .unlockedBy("has_pinecone", has(ZAMBlocks.PINECONE)).save(output);

                shapeless(RecipeCategory.DECORATIONS, ZAMBlocks.PINECONE, 9)
                        .requires(ZAMBlocks.PINECONE_BLOCK)
                        .unlockedBy("has_pinecone_block", has(ZAMBlocks.PINECONE_BLOCK)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.WILL_O_LANTERN)
                        .pattern("P").pattern("T")
                        .define('P', ZAMBlocks.CARVED_PINECONE_BLOCK)
                        .define('T', Items.SOUL_TORCH)
                        .unlockedBy("has_carved_pinecone", has(ZAMBlocks.CARVED_PINECONE_BLOCK)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.PINECONE_SHINGLES, 4)
                        .pattern("PP").pattern("PP")
                        .define('P', ZAMBlocks.PINECONE)
                        .unlockedBy("has_pinecone", has(ZAMBlocks.PINECONE)).save(output);

                stairRecipe(output, ZAMBlocks.PINECONE_SHINGLES, ZAMBlocks.PINECONE_SHINGLE_STAIRS, "pinecone_shingle_stairs");
                slabRecipe(output, ZAMBlocks.PINECONE_SHINGLES, ZAMBlocks.PINECONE_SHINGLE_SLAB, "pinecone_shingle_slabs");

                for (DyeColor color : DyeColor.values()) {
                    Block shingles = ZAMBlocks.DYED_PINECONE_SHINGLES.pick(color);
                    Block stairs = ZAMBlocks.DYED_PINECONE_SHINGLE_STAIRS.pick(color);
                    Block slab = ZAMBlocks.DYED_PINECONE_SHINGLE_SLABS.pick(color);

                    shaped(RecipeCategory.BUILDING_BLOCKS, shingles, 8)
                            .pattern("SSS").pattern("SDS").pattern("SSS")
                            .define('S', ZAMBlocks.PINECONE_SHINGLES)
                            .define('D', Items.DYE.pick(color))
                            .group("zam:dyed_pinecone_shingles")
                            .unlockedBy("has_shingles", has(ZAMBlocks.PINECONE_SHINGLES)).save(output);

                    stairRecipe(output, shingles, stairs, "pinecone_shingle_stairs");
                    slabRecipe(output, shingles, slab, "pinecone_shingle_slabs");

                    shaped(RecipeCategory.DECORATIONS, ZAMBlocks.FAIRY_LANTERNS.pick(color), 4)
                            .pattern("PGP").pattern("PDP").pattern("PRP")
                            .define('P', ZAMBlocks.PINECONE)
                            .define('G', Items.GLOW_BERRIES)
                            .define('D', Items.DYE.pick(color))
                            .define('R', Ingredient.of(Items.RESIN_CLUMP, Items.HONEYCOMB))
                            .group("zam:fairy_lantern")
                            .unlockedBy("has_pinecone", has(ZAMBlocks.PINECONE)).save(output);
                }

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.CRATE)
                        .pattern("PPP").pattern("PSP").pattern("PPP")
                        .define('P', ItemTags.PLANKS)
                        .define('S', Items.STRING)
                        .unlockedBy("has_planks", has(ItemTags.PLANKS)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.COPPER_CAMPFIRE)
                        .pattern(" S ").pattern("SCS").pattern("LLL")
                        .define('S', Items.STICK)
                        .define('C', Items.COPPER_INGOT)
                        .define('L', ItemTags.LOGS)
                        .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.CARVED_WING, 2)
                        .pattern("F F").pattern("FPF").pattern(" F ")
                        .define('F', Items.FEATHER)
                        .define('P', ZAMBlocks.PINECONE)
                        .unlockedBy("has_pinecone", has(ZAMBlocks.PINECONE)).save(output);

                shaped(RecipeCategory.DECORATIONS, ZAMBlocks.DREAM_CATCHER)
                        .pattern("SPS").pattern("FsF").pattern(" F ")
                        .define('P', ZAMBlocks.PINECONE)
                        .define('S', Items.STICK)
                        .define('s', Items.STRING)
                        .define('F', Items.FEATHER)
                        .unlockedBy("has_feather", has(Items.FEATHER)).save(output);

                shaped(RecipeCategory.BUILDING_BLOCKS, ZAMBlocks.FISH_CRATE)
                        .pattern("FFF").pattern("FFF").pattern("FFF")
                        .define('F', Ingredient.of(Items.COD, Items.SALMON, Items.TROPICAL_FISH, Items.PUFFERFISH))
                        .unlockedBy("has_cod", has(Items.COD))
                        .unlockedBy("has_salmon", has(Items.SALMON))
                        .unlockedBy("has_tropical_fish", has(Items.TROPICAL_FISH))
                        .unlockedBy("has_pufferfish", has(Items.PUFFERFISH))
                        .save(output);
            }

            private void recordRackRecipe(RecipeOutput output, ItemLike planks, ItemLike rack) {
                shaped(RecipeCategory.MISC, rack)
                        .group("zam:record_rack")
                        .pattern("SSS").pattern("WWW")
                        .define('S', Items.STICK)
                        .define('W', planks)
                        .unlockedBy("has_record_for_" + BuiltInRegistries.ITEM.getKey(rack.asItem()).getPath(), has(ConventionalItemTags.MUSIC_DISCS)).save(output);
            }

            private void collectionCaseRecipe(RecipeOutput output, ItemLike collectionCase, TagKey<Item> discs) {
                shaped(RecipeCategory.MISC, collectionCase)
                        .pattern("SS").pattern("SS")
                        .define('S', discs)
                        .unlockedBy("has_record_for_" + BuiltInRegistries.ITEM.getKey(collectionCase.asItem()).getPath(), has(discs)).save(output);
            }

            private void stairRecipe(RecipeOutput output, ItemLike base, ItemLike stairs, String group) {
                shaped(RecipeCategory.BUILDING_BLOCKS, stairs, 4)
                        .pattern("B  ").pattern("BB ").pattern("BBB")
                        .define('B', base)
                        .group(group)
                        .unlockedBy("has_base", has(base)).save(output);
            }

            private void slabRecipe(RecipeOutput output, ItemLike base, ItemLike slab, String group) {
                shaped(RecipeCategory.BUILDING_BLOCKS, slab, 6)
                        .pattern("BBB")
                        .define('B', base)
                        .group(group)
                        .unlockedBy("has_base", has(base)).save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "ZAM Recipes";
    }
}