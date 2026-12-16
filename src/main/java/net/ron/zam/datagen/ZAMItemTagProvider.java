package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMItems;
import net.ron.zam.registry.ZAMTags;

import java.util.concurrent.CompletableFuture;

public class ZAMItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ZAMItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ZAMTags.COSMETIC_SWORDS).addOptionalTag(ItemTags.SWORDS);
        tag(ZAMTags.COSMETIC_PICKAXES).addOptionalTag(ItemTags.PICKAXES);
        tag(ZAMTags.COSMETIC_AXES).addOptionalTag(ItemTags.AXES);
        tag(ZAMTags.COSMETIC_SHOVELS).addOptionalTag(ItemTags.SHOVELS);
        tag(ZAMTags.COSMETIC_HOES).addOptionalTag(ItemTags.HOES);
        tag(ZAMTags.COSMETIC_SPEARS).addOptionalTag(ItemTags.SPEARS);
        tag(ZAMTags.COSMETIC_BOWS).addOptionalTag(ItemTags.BOW_ENCHANTABLE);
        tag(ZAMTags.COSMETIC_MACES).addOptionalTag(ItemTags.MACE_ENCHANTABLE);
        tag(ZAMTags.COSMETIC_FISHING_RODS).addOptionalTag(ItemTags.FISHING_ENCHANTABLE);
        tag(ZAMTags.COSMETIC_SHEARS).add(ItemIds.SHEARS);
        tag(ZAMTags.COSMETIC_HELMETS).addOptionalTag(ItemTags.HEAD_ARMOR);

        tag(ZAMTags.COSMETIC_KNIVES)
                .addOptionalTag(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", "tools/knife")))
                .addOptionalTag(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("farmersdelight", "tools/knives")));

        addItems(ZAMTags.ELDER_PINE_LOGS,
                ZAMBlocks.ELDER_PINE_LOG,
                ZAMBlocks.ELDER_PINE_WOOD,
                ZAMBlocks.STRIPPED_ELDER_PINE_LOG,
                ZAMBlocks.STRIPPED_ELDER_PINE_WOOD);

        tag(ItemTags.LOGS).addTag(ZAMTags.ELDER_PINE_LOGS);
        tag(ItemTags.LOGS_THAT_BURN).addTag(ZAMTags.ELDER_PINE_LOGS);

        addItems(ItemTags.PLANKS, ZAMBlocks.ELDER_PINE_PLANKS);
        addItems(ItemTags.WOODEN_STAIRS, ZAMBlocks.ELDER_PINE_STAIRS);
        addItems(ItemTags.WOODEN_SLABS, ZAMBlocks.ELDER_PINE_SLAB);
        addItems(ItemTags.WOODEN_FENCES, ZAMBlocks.ELDER_PINE_FENCE);
        addItems(ItemTags.FENCE_GATES, ZAMBlocks.ELDER_PINE_FENCE_GATE);
        addItems(ItemTags.WOODEN_BUTTONS, ZAMBlocks.ELDER_PINE_BUTTON);
        addItems(ItemTags.WOODEN_PRESSURE_PLATES, ZAMBlocks.ELDER_PINE_PRESSURE_PLATE);
        addItems(ItemTags.WOODEN_DOORS, ZAMBlocks.ELDER_PINE_DOOR);
        addItems(ItemTags.WOODEN_TRAPDOORS, ZAMBlocks.ELDER_PINE_TRAPDOOR);
        addItems(ItemTags.WOODEN_SHELVES, ZAMBlocks.ELDER_PINE_SHELF);
        addItems(ItemTags.SIGNS, ZAMItems.ELDER_PINE_SIGN);
        addItems(ItemTags.HANGING_SIGNS, ZAMItems.ELDER_PINE_HANGING_SIGN);
        addItems(ItemTags.LEAVES, ZAMBlocks.ELDER_PINE_LEAVES);
        addItems(ItemTags.SAPLINGS, ZAMBlocks.ELDER_PINE_SAPLING);
        addItems(ItemTags.COMPLETES_FIND_TREE_TUTORIAL, ZAMBlocks.ELDER_PINE_LOG);
        addItems(ItemTags.BOATS, ZAMItems.ELDER_PINE_BOAT);
        addItems(ItemTags.CHEST_BOATS, ZAMItems.ELDER_PINE_CHEST_BOAT);

        addItems(ZAMTags.PINECONE_SHINGLES, ZAMBlocks.PINECONE_SHINGLES);
        addItems(ZAMTags.PINECONE_SHINGLE_STAIRS, ZAMBlocks.PINECONE_SHINGLE_STAIRS);
        addItems(ZAMTags.PINECONE_SHINGLE_SLABS, ZAMBlocks.PINECONE_SHINGLE_SLAB);

        ZAMBlocks.DYED_PINECONE_SHINGLES.forEach(block -> addItems(ZAMTags.PINECONE_SHINGLES, block));
        ZAMBlocks.DYED_PINECONE_SHINGLE_STAIRS.forEach(block -> addItems(ZAMTags.PINECONE_SHINGLE_STAIRS, block));
        ZAMBlocks.DYED_PINECONE_SHINGLE_SLABS.forEach(block -> addItems(ZAMTags.PINECONE_SHINGLE_SLABS, block));
        ZAMBlocks.FAIRY_LANTERNS.forEach(block -> addItems(ZAMTags.FAIRY_LANTERNS, block));

        addItems(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_FLAT,
                ZAMBlocks.SEA_JELLY_BLOCK,
                ZAMBlocks.PINECONE_BLOCK,
                ZAMBlocks.CARVED_PINECONE_BLOCK,
                ZAMBlocks.WILL_O_LANTERN);

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_BOUNCY).addTag(ZAMTags.PINECONE_SHINGLES);

        addItems(ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS,
                ZAMItems.CASTLE_CRASHERS_FOUR_BRAVE_CHAMPS,
                ZAMItems.CASTLE_CRASHERS_FLUTEY,
                ZAMItems.CASTLE_CRASHERS_SPANISH_WALTZ,
                ZAMItems.CASTLE_CRASHERS_RACE_AROUND_THE_WORLD,
                ZAMItems.CASTLE_CRASHERS_JUMPER,
                ZAMItems.CASTLE_CRASHERS_SPACE_PIRATES,
                ZAMItems.CASTLE_CRASHERS_THE_SHOW,
                ZAMItems.CASTLE_CRASHERS_SIMPLE_SIGHT,
                ZAMItems.CASTLE_CRASHERS_FINAL_CONFRONTATION,
                ZAMItems.CASTLE_CRASHERS_ARCHETYPE,
                ZAMItems.CASTLE_CRASHERS_DARK_SKIES,
                ZAMItems.CASTLE_CRASHERS_RAGE_CHAMPIONS,
                ZAMItems.CASTLE_CRASHERS_BATTLEBLOCK,
                ZAMItems.CASTLE_CRASHERS_PLEASE_DONT,
                ZAMItems.CASTLE_CRASHERS_THE_ABDUCTION,
                ZAMItems.CASTLE_CRASHERS_WINTER_BLISS,
                ZAMItems.CASTLE_CRASHERS_BARRACKS_SONG,
                ZAMItems.CASTLE_CRASHERS_FLOODED_CASTLE,
                ZAMItems.CASTLE_CRASHERS_CHAOZ_JAPAN);

        addItems(ZAMTags.COD_ZOMBIES_MUSIC_DISCS,
                ZAMItems.COD_ZOMBIES_JUGGERNOG,
                ZAMItems.COD_ZOMBIES_SPEED_COLA,
                ZAMItems.COD_ZOMBIES_DOUBLE_TAP,
                ZAMItems.COD_ZOMBIES_QUICK_REVIVE,
                ZAMItems.COD_ZOMBIES_PHD,
                ZAMItems.COD_ZOMBIES_STAMINUP,
                ZAMItems.COD_ZOMBIES_DEADSHOT,
                ZAMItems.COD_ZOMBIES_MULE_KICK,
                ZAMItems.COD_ZOMBIES_TOMBSTONE,
                ZAMItems.COD_ZOMBIES_WHOS_WHO,
                ZAMItems.COD_ZOMBIES_VULTURE_AID,
                ZAMItems.COD_ZOMBIES_WIDOWS_WINE,
                ZAMItems.COD_ZOMBIES_ELEMENTAL_POP,
                ZAMItems.COD_ZOMBIES_DEATH_PERCEPTION,
                ZAMItems.COD_ZOMBIES_MELEE_MACCHIATO,
                ZAMItems.COD_ZOMBIES_WISP_TEA,
                ZAMItems.COD_ZOMBIES_SOE_JUGGERNOG,
                ZAMItems.COD_ZOMBIES_SOE_SPEED_COLA,
                ZAMItems.COD_ZOMBIES_SOE_DOUBLE_TAP,
                ZAMItems.COD_ZOMBIES_SOE_QUICK_REVIVE,
                ZAMItems.COD_ZOMBIES_SOE_MULE_KICK,
                ZAMItems.COD_ZOMBIES_PACK_A_PUNCH,
                ZAMItems.COD_ZOMBIES_FIRE_SALE,
                ZAMItems.COD_ZOMBIES_DAMNED,
                ZAMItems.COD_ZOMBIES_RUSTY_CAGE,
                ZAMItems.COD_ZOMBIES_SNAKESKIN_BOOTS,
                ZAMItems.COD_ZOMBIES_115,
                ZAMItems.COD_ZOMBIES_SHEPHERD_OF_FIRE);

        addItems(ZAMTags.COUNTER_STRIKE_MUSIC_DISCS,
                ZAMItems.COUNTER_STRIKE_DASHSTAR,
                ZAMItems.COUNTER_STRIKE_CARAMEL_DANCING,
                ZAMItems.COUNTER_STRIKE_EZ4ENCE,
                ZAMItems.COUNTER_STRIKE_FLASHBANG_DANCE,
                ZAMItems.COUNTER_STRIKE_ULTIMATE,
                ZAMItems.COUNTER_STRIKE_CRAB_RAVE,
                ZAMItems.COUNTER_STRIKE_GOLD_STEPS,
                ZAMItems.COUNTER_STRIKE_DIE_FOR_YOU,
                ZAMItems.COUNTER_STRIKE_GO_THEME,
                ZAMItems.COUNTER_STRIKE_2_THEME);

        addItems(ZAMTags.DRAGON_BALL_MUSIC_DISCS,
                ZAMItems.DRAGON_BALL_GT_RECAP,
                ZAMItems.DRAGON_BALL_THE_DRINK,
                ZAMItems.DRAGON_BALL_ULTIMATE_BATTLE,
                ZAMItems.DRAGON_BALL_ULTRA_INSTINCT,
                ZAMItems.DRAGON_BALL_GATEBREAKER,
                ZAMItems.DRAGON_BALL_DAN_DAN,
                ZAMItems.DRAGON_BALL_CHA_LA,
                ZAMItems.DRAGON_BALL_BROLY_VS_GOGETA);

        addItems(ZAMTags.ENTERTAINMENT_MUSIC_DISCS,
                ZAMItems.ENTERTAINMENT_GRAVITY_FALLS,
                ZAMItems.ENTERTAINMENT_CARS,
                ZAMItems.ENTERTAINMENT_INCREDIBLES,
                ZAMItems.ENTERTAINMENT_AVENGERS,
                ZAMItems.ENTERTAINMENT_LOTR,
                ZAMItems.ENTERTAINMENT_POTC,
                ZAMItems.ENTERTAINMENT_STRANGER_THINGS,
                ZAMItems.ENTERTAINMENT_INDIANA_JONES,
                ZAMItems.ENTERTAINMENT_AOT,
                ZAMItems.ENTERTAINMENT_ONE_PIECE,
                ZAMItems.ENTERTAINMENT_COWBOY_BEBOP,
                ZAMItems.ENTERTAINMENT_MINION_MARCH,
                ZAMItems.ENTERTAINMENT_STAR_WARS_DUEL_OF_THE_FATES,
                ZAMItems.ENTERTAINMENT_STAR_WARS_CANTINA_BAND,
                ZAMItems.ENTERTAINMENT_STAR_WARS_FORCE_MEDLEY,
                ZAMItems.ENTERTAINMENT_JURASSIC_PARK,
                ZAMItems.ENTERTAINMENT_HARRY_POTTER,
                ZAMItems.ENTERTAINMENT_HTTYD,
                ZAMItems.ENTERTAINMENT_INTERSTELLAR,
                ZAMItems.ENTERTAINMENT_JJK,
                ZAMItems.ENTERTAINMENT_DEMON_SLAYER,
                ZAMItems.ENTERTAINMENT_ARCANE);

        addItems(ZAMTags.GAMING_MUSIC_DISCS,
                ZAMItems.GAMING_WELCOME_TO_SNAXBURG,
                ZAMItems.GAMING_TETRIS,
                ZAMItems.GAMING_SKYRIM,
                ZAMItems.GAMING_RUNESCAPE,
                ZAMItems.GAMING_REPO,
                ZAMItems.GAMING_RDR2_TRAIN_HEIST,
                ZAMItems.GAMING_RDR2_HOUSE_SONG,
                ZAMItems.GAMING_RDR2_A_QUIET_TIME,
                ZAMItems.GAMING_DEADLOCK,
                ZAMItems.GAMING_PVZ,
                ZAMItems.GAMING_PIZZA_TIME,
                ZAMItems.GAMING_FORTNITE,
                ZAMItems.GAMING_DOOM,
                ZAMItems.GAMING_CASTLEVANIA,
                ZAMItems.GAMING_CELESTE,
                ZAMItems.GAMING_BLOONS,
                ZAMItems.GAMING_BALATRO,
                ZAMItems.GAMING_JERMA,
                ZAMItems.GAMING_CLASH,
                ZAMItems.GAMING_FNAF,
                ZAMItems.GAMING_JETPACK_JOYRIDE,
                ZAMItems.GAMING_DESTINY,
                ZAMItems.GAMING_THIS_IS_FNAF);

        addItems(ZAMTags.HALO_MUSIC_DISCS,
                ZAMItems.HALO_OVERTURE,
                ZAMItems.HALO_MAIN_THEME,
                ZAMItems.HALO_ONE_FINAL_EFFORT,
                ZAMItems.HALO_WARTHOG_RUN,
                ZAMItems.HALO_TO_GALAXY,
                ZAMItems.HALO_FLOOD_THEME,
                ZAMItems.HALO_COVENANT_DANCE,
                ZAMItems.HALO_PERIL);

        addItems(ZAMTags.HXH_MUSIC_DISCS,
                ZAMItems.HXH_HUNTING_FOR_YOUR_DREAM,
                ZAMItems.HXH_ALL_I_NEED_IS_MONEY,
                ZAMItems.HXH_HYORI_ITTAI,
                ZAMItems.HXH_HISOKA_THEME,
                ZAMItems.HXH_FROM_WHALE_ISLAND,
                ZAMItems.HXH_BOYS_BE_COURAGEOUS,
                ZAMItems.HXH_WORLD_OF_ADVENTURES,
                ZAMItems.HXH_DEPARTURE);

        addItems(ZAMTags.HOLIDAY_MUSIC_DISCS,
                ZAMItems.HOLIDAY_WONDERFUL_TIME_OF_THE_YEAR,
                ZAMItems.HOLIDAY_THE_CHRISTMAS_SONG,
                ZAMItems.HOLIDAY_FELIZ_NAVIDAD,
                ZAMItems.HOLIDAY_MARIAH_CAREY,
                ZAMItems.HOLIDAY_ROCKIN_AROUND_THE_CHRISTMAS_TREE,
                ZAMItems.HOLIDAY_JINGLE_BELL_ROCK,
                ZAMItems.HOLIDAY_WHITE_CHRISTMAS,
                ZAMItems.HOLIDAY_HEAVY_METAL_CHRISTMAS,
                ZAMItems.HOLIDAY_LAST_CHRISTMAS);

        addItems(ZAMTags.MINECRAFT_MUSIC_DISCS,
                ZAMItems.MINECRAFT_MINECRAFT,
                ZAMItems.MINECRAFT_SWEDEN,
                ZAMItems.MINECRAFT_ARIA_MATH,
                ZAMItems.MINECRAFT_HALLAND,
                ZAMItems.MINECRAFT_DALARNA,
                ZAMItems.MINECRAFT_SUBWOOFER_LULLABY,
                ZAMItems.MINECRAFT_MICE_ON_VENUS,
                ZAMItems.MINECRAFT_HAGGSTROM);

        addItems(ZAMTags.SPONGEBOB_MUSIC_DISCS,
                ZAMItems.SPONGEBOB_KRUSTY_KRAB,
                ZAMItems.SPONGEBOB_THE_LINEMAN,
                ZAMItems.SPONGEBOB_PUKA_A,
                ZAMItems.SPONGEBOB_AWARD_WINNERS_A,
                ZAMItems.SPONGEBOB_ANDY_ANNORAK,
                ZAMItems.SPONGEBOB_SWEET_VICTORY,
                ZAMItems.SPONGEBOB_JELLYFISH_JAM,
                ZAMItems.SPONGEBOB_THE_RAKE,
                ZAMItems.SPONGEBOB_HAWAIIAN_TRAIN,
                ZAMItems.SPONGEBOB_GARYS_SONG,
                ZAMItems.SPONGEBOB_CHILL_OUT,
                ZAMItems.SPONGEBOB_MAUI_BEACH,
                ZAMItems.SPONGEBOB_ME_FOR_YOU,
                ZAMItems.SPONGEBOB_SURF_BUGGY,
                ZAMItems.SPONGEBOB_DRUNKEN_SAILOR,
                ZAMItems.SPONGEBOB_CHA_CHA_NOVA,
                ZAMItems.SPONGEBOB_KELPY_G,
                ZAMItems.SPONGEBOB_CHRISTMAS,
                ZAMItems.SPONGEBOB_THEME_SONG);

        addItems(ZAMTags.STARDEW_VALLEY_MUSIC_DISCS,
                ZAMItems.STARDEW_VALLEY_OVERTURE,
                ZAMItems.STARDEW_VALLEY_SPRING,
                ZAMItems.STARDEW_VALLEY_SPRING_2,
                ZAMItems.STARDEW_VALLEY_SPRING_3,
                ZAMItems.STARDEW_VALLEY_PELICAN_TOWN,
                ZAMItems.STARDEW_VALLEY_DISTANT_BANJO,
                ZAMItems.STARDEW_VALLEY_SUMMER,
                ZAMItems.STARDEW_VALLEY_SUMMER_2,
                ZAMItems.STARDEW_VALLEY_SUMMER_3,
                ZAMItems.STARDEW_VALLEY_ADVENTURE_GUILD,
                ZAMItems.STARDEW_VALLEY_STARDROP_SALOON,
                ZAMItems.STARDEW_VALLEY_LUAU_FESTIVAL,
                ZAMItems.STARDEW_VALLEY_MOONLIGHT_JELLYFISH,
                ZAMItems.STARDEW_VALLEY_FALL,
                ZAMItems.STARDEW_VALLEY_FALL_2,
                ZAMItems.STARDEW_VALLEY_FALL_3,
                ZAMItems.STARDEW_VALLEY_LIBRARY,
                ZAMItems.STARDEW_VALLEY_FAIR,
                ZAMItems.STARDEW_VALLEY_SPIRITS_EVE,
                ZAMItems.STARDEW_VALLEY_WINTER,
                ZAMItems.STARDEW_VALLEY_WINTER_2,
                ZAMItems.STARDEW_VALLEY_WINTER_3,
                ZAMItems.STARDEW_VALLEY_WINTER_FESTIVAL,
                ZAMItems.STARDEW_VALLEY_COUNTRY_SHOP,
                ZAMItems.STARDEW_VALLEY_CALICO_DESERT,
                ZAMItems.STARDEW_VALLEY_CRYSTAL_BELLS,
                ZAMItems.STARDEW_VALLEY_FLICKER,
                ZAMItems.STARDEW_VALLEY_DEEP_WOODS,
                ZAMItems.STARDEW_VALLEY_NIGHT_MARKET,
                ZAMItems.STARDEW_VALLEY_SUBMARINE,
                ZAMItems.STARDEW_VALLEY_MOVIE_THEATER,
                ZAMItems.STARDEW_VALLEY_GINGER_ISLAND,
                ZAMItems.STARDEW_VALLEY_LEOS_SONG,
                ZAMItems.STARDEW_VALLEY_PROFESSOR_SNAILS_RADIO,
                ZAMItems.STARDEW_VALLEY_SUMMIT_CELEBRATION);

        addItems(ZAMTags.UNDERTALE_MUSIC_DISCS,
                ZAMItems.UNDERTALE_UNDERTALE,
                ZAMItems.UNDERTALE_FALLEN_DOWN,
                ZAMItems.UNDERTALE_RUINS,
                ZAMItems.UNDERTALE_HOME,
                ZAMItems.UNDERTALE_HEARTACHE,
                ZAMItems.UNDERTALE_SANS,
                ZAMItems.UNDERTALE_SNOWY,
                ZAMItems.UNDERTALE_DOGSONG,
                ZAMItems.UNDERTALE_SHOP,
                ZAMItems.UNDERTALE_BONETROUSLE,
                ZAMItems.UNDERTALE_DUMMY,
                ZAMItems.UNDERTALE_SPEAR_OF_JUSTICE,
                ZAMItems.UNDERTALE_ANOTHER_MEDIUM,
                ZAMItems.UNDERTALE_SPIDER_DANCE,
                ZAMItems.UNDERTALE_ITS_RAINING_SOMEWHERE_ELSE,
                ZAMItems.UNDERTALE_DEATH_BY_GLAMOUR,
                ZAMItems.UNDERTALE_ASGORE,
                ZAMItems.UNDERTALE_FINALE,
                ZAMItems.UNDERTALE_HOPES_AND_DREAMS,
                ZAMItems.UNDERTALE_MEGALOVANIA);

        tag(ConventionalItemTags.MUSIC_DISCS)
                .addTag(ZAMTags.CASTLE_CRASHERS_MUSIC_DISCS)
                .addTag(ZAMTags.COD_ZOMBIES_MUSIC_DISCS)
                .addTag(ZAMTags.COUNTER_STRIKE_MUSIC_DISCS)
                .addTag(ZAMTags.DRAGON_BALL_MUSIC_DISCS)
                .addTag(ZAMTags.ENTERTAINMENT_MUSIC_DISCS)
                .addTag(ZAMTags.GAMING_MUSIC_DISCS)
                .addTag(ZAMTags.HALO_MUSIC_DISCS)
                .addTag(ZAMTags.HOLIDAY_MUSIC_DISCS)
                .addTag(ZAMTags.HXH_MUSIC_DISCS)
                .addTag(ZAMTags.MINECRAFT_MUSIC_DISCS)
                .addTag(ZAMTags.SPONGEBOB_MUSIC_DISCS)
                .addTag(ZAMTags.STARDEW_VALLEY_MUSIC_DISCS)
                .addTag(ZAMTags.UNDERTALE_MUSIC_DISCS);

        addItems(ZAMTags.CASES,
                ZAMItems.CASTLE_CRASHERS_CASE,
                ZAMItems.COD_ZOMBIES_CASE,
                ZAMItems.COUNTER_STRIKE_CASE,
                ZAMItems.DRAGON_BALL_CASE,
                ZAMItems.ENTERTAINMENT_CASE,
                ZAMItems.GAMING_CASE,
                ZAMItems.HALO_CASE,
                ZAMItems.HOLIDAY_CASE,
                ZAMItems.HXH_CASE,
                ZAMItems.MINECRAFT_CASE,
                ZAMItems.SPONGEBOB_CASE,
                ZAMItems.STARDEW_VALLEY_CASE,
                ZAMItems.UNDERTALE_CASE);
    }

    private void addItems(TagKey<Item> key, ItemLike... items) {
        var builder = tag(key);
        for (ItemLike item : items) {
            builder.add(ZAMItems.getRK(item.asItem()));
        }
    }
}