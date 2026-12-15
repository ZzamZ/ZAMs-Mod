package net.ron.zam.registry;

import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.ron.zam.ZAMMod;
import net.ron.zam.common.block.*;
import net.ron.zam.common.block.banner.CompletionBannerBlock;
import net.ron.zam.common.block.copper.CopperCampfireBlock;
import net.ron.zam.common.block.copper.CopperFireBlock;
import net.ron.zam.common.block.crate.CrateBlock;
import net.ron.zam.common.block.crate.CrateBlockItem;
import net.ron.zam.common.block.fortune.MarinersFortuneChestBlock;
import net.ron.zam.common.block.record_rack.RecordRackBlock;
import net.ron.zam.common.block.wood.ElderPineDoorBlock;
import net.ron.zam.common.block.wood.ElderPineLeavesBlock;
import net.ron.zam.common.item.CompletionBannerItem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;

public final class ZAMBlocks {
    private static final List<CompletionBannerBlock> COMPLETION_BANNERS = new ArrayList<>();
    public static final BlockSetType ELDER_PINE_BLOCK_SET = new BlockSetType(true, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, BlockSoundSets.CHERRY_WOOD, SoundEvents.CHERRY_WOOD_DOOR_CLOSE, SoundEvents.CHERRY_WOOD_DOOR_OPEN, SoundEvents.CHERRY_WOOD_TRAPDOOR_CLOSE, SoundEvents.CHERRY_WOOD_TRAPDOOR_OPEN, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_OFF, SoundEvents.CHERRY_WOOD_PRESSURE_PLATE_CLICK_ON, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_OFF, SoundEvents.CHERRY_WOOD_BUTTON_CLICK_ON);
    public static final WoodType ELDER_PINE_WOOD_TYPE = new WoodTypeBuilder().blockSoundSet(BlockSoundSets.CHERRY_WOOD).fenceGateCloseSound(SoundEvents.CHERRY_WOOD_FENCE_GATE_CLOSE).fenceGateOpenSound(SoundEvents.CHERRY_WOOD_FENCE_GATE_OPEN).hangingSignBlockSoundSet(BlockSoundSets.CHERRY_WOOD_HANGING_SIGN).build(Identifier.fromNamespaceAndPath(ZAMMod.MOD_ID, "elder_pine"), ELDER_PINE_BLOCK_SET);

    public static final CompletionBannerBlock CASTLE_CRASHERS_COMPLETION_BANNER = completionBanner("castle_crashers_completion_banner", "Castle Crashers");
    public static final CompletionBannerBlock COD_ZOMBIES_COMPLETION_BANNER = completionBanner("cod_zombies_completion_banner", "Call of Duty Zombies");
    public static final CompletionBannerBlock COUNTER_STRIKE_COMPLETION_BANNER = completionBanner("counter_strike_completion_banner", "Counter Strike");
    public static final CompletionBannerBlock DRAGON_BALL_COMPLETION_BANNER = completionBanner("dragon_ball_completion_banner", "Dragon Ball");
    public static final CompletionBannerBlock ENTERTAINMENT_COMPLETION_BANNER = completionBanner("entertainment_completion_banner", "Entertainment");
    public static final CompletionBannerBlock GAMING_COMPLETION_BANNER = completionBanner("gaming_completion_banner", "Gaming");
    public static final CompletionBannerBlock HALO_COMPLETION_BANNER = completionBanner("halo_completion_banner", "Halo");
    public static final CompletionBannerBlock HOLIDAY_COMPLETION_BANNER = completionBanner("holiday_completion_banner", "Holiday");
    public static final CompletionBannerBlock HXH_COMPLETION_BANNER = completionBanner("hxh_completion_banner", "Hunter X Hunter");
    public static final CompletionBannerBlock MINECRAFT_COMPLETION_BANNER = completionBanner("minecraft_completion_banner", "Minecraft");
    public static final CompletionBannerBlock SPONGEBOB_COMPLETION_BANNER = completionBanner("spongebob_completion_banner", "SpongeBob SquarePants");
    public static final CompletionBannerBlock STARDEW_VALLEY_COMPLETION_BANNER = completionBanner("stardew_valley_completion_banner", "Stardew Valley");
    public static final CompletionBannerBlock UNDERTALE_COMPLETION_BANNER = completionBanner("undertale_completion_banner", "Undertale");

    public static final Block SEA_JELLY_BLOCK = registerBlock("sea_jelly_block", properties -> new SeaJellyBlock(properties.mapColor(MapColor.COLOR_LIGHT_BLUE).strength(0.3F).lightLevel(state -> 15).sound(BlockSoundSets.FROGLIGHT)));
    public static final Block MARINERS_FORTUNE = registerBlock("mariners_fortune", properties -> new MarinersFortuneChestBlock(() -> ZAMBlockEntities.MARINERS_FORTUNE_CHEST, properties.mapColor(MapColor.METAL).strength(3.0F, 6.0F).sound(BlockSoundSets.METAL)), (block, properties) -> new BlockItem(block, properties.rarity(Rarity.RARE)));
    public static final Block SAND_PATH = registerBlock("sand_path", properties -> new SandPathBlock(properties.mapColor(MapColor.SAND).strength(0.25F).sound(BlockSoundSets.SAND).instrument(NoteBlockInstrument.SNARE).pushReaction(PushReaction.POPPED)));
    public static final Block FISH_CRATE = registerBlock("fish_crate", properties -> new Block(properties.mapColor(MapColor.WOOD).strength(2.0F, 3.0F).sound(BlockSoundSets.WOOD)));
    public static final Block CRATE = registerBlock("crate", properties -> new CrateBlock(properties.mapColor(MapColor.WOOD).strength(2.5F).sound(BlockSoundSets.WOOD).pushReaction(PushReaction.IMMOVEABLE)), CrateBlockItem::new);
    public static final Block COPPER_CAMPFIRE = registerBlock("copper_campfire", properties -> new CopperCampfireBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(2.0F).lightLevel(state -> state.getValue(CampfireBlock.LIT) ? 13 : 0).noOcclusion().sound(BlockSoundSets.WOOD)));
    public static final Block COPPER_FIRE = registerBlockWithoutBlockItem("copper_fire", properties -> new CopperFireBlock(properties.mapColor(MapColor.EMERALD).noCollision().instabreak().lightLevel(state -> 13).sound(BlockSoundSets.FIRE)));

    public static final Block ELDER_PINE_PLANKS = registerBlock("elder_pine_planks", properties -> new Block(elderPineProperties(properties)));
    public static final Block ELDER_PINE_LOG = registerBlock("elder_pine_log", properties -> new RotatedPillarBlock(elderPineProperties(properties)));
    public static final Block ELDER_PINE_WOOD = registerBlock("elder_pine_wood", properties -> new RotatedPillarBlock(elderPineProperties(properties)));
    public static final Block STRIPPED_ELDER_PINE_LOG = registerBlock("stripped_elder_pine_log", properties -> new RotatedPillarBlock(elderPineProperties(properties)));
    public static final Block STRIPPED_ELDER_PINE_WOOD = registerBlock("stripped_elder_pine_wood", properties -> new RotatedPillarBlock(elderPineProperties(properties)));
    public static final Block ELDER_PINE_LEAVES = registerBlock("elder_pine_leaves", properties -> new ElderPineLeavesBlock(0.01F, ZAMParticleTypes.ELDER_PINE_LEAVES, properties.mapColor(MapColor.COLOR_RED).strength(0.2F).randomTicks().sound(BlockSoundSets.CHERRY_LEAVES).noOcclusion().ignitedByLava().isValidSpawn(Blocks::ocelotOrParrot).isSuffocating(Blocks::never).isViewBlocking((state, level, pos, direction) -> false).isRedstoneConductor(Blocks::never).pushReaction(PushReaction.POPPED)));    public static final Block ELDER_PINE_SAPLING = registerBlock("elder_pine_sapling", properties -> new SaplingBlock(ZAMTreeGrowers.ELDER_PINE, properties.mapColor(MapColor.COLOR_RED).noCollision().randomTicks().instabreak().sound(BlockSoundSets.CHERRY_SAPLING).pushReaction(PushReaction.POPPED)));
    public static final Block POTTED_ELDER_PINE_SAPLING = registerBlockWithoutBlockItem("potted_elder_pine_sapling", properties -> new FlowerPotBlock(ELDER_PINE_SAPLING, properties.instabreak().noOcclusion().pushReaction(PushReaction.POPPED)));
    public static final Block ELDER_PINE_STAIRS = registerBlock("elder_pine_stairs", properties -> new StairBlock(ELDER_PINE_PLANKS.defaultBlockState(), elderPineProperties(properties)));
    public static final Block ELDER_PINE_SLAB = registerBlock("elder_pine_slab", properties -> new SlabBlock(elderPineProperties(properties)));
    public static final Block ELDER_PINE_FENCE = registerBlock("elder_pine_fence", properties -> new FenceBlock(elderPineProperties(properties)));
    public static final Block ELDER_PINE_FENCE_GATE = registerBlock("elder_pine_fence_gate", properties -> new FenceGateBlock(ELDER_PINE_WOOD_TYPE, elderPineProperties(properties).forceSolidOn()));
    public static final Block ELDER_PINE_BUTTON = registerBlock("elder_pine_button", properties -> new ButtonBlock(ELDER_PINE_BLOCK_SET, 30, properties.noCollision().strength(0.5F).pushReaction(PushReaction.POPPED)));
    public static final Block ELDER_PINE_PRESSURE_PLATE = registerBlock("elder_pine_pressure_plate", properties -> new PressurePlateBlock(ELDER_PINE_BLOCK_SET, properties.mapColor(MapColor.COLOR_RED).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(0.5F).ignitedByLava().pushReaction(PushReaction.POPPED)));
    public static final Block ELDER_PINE_DOOR = registerBlock("elder_pine_door", properties -> new ElderPineDoorBlock(ELDER_PINE_BLOCK_SET, properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().pushReaction(PushReaction.POPPED)));
    public static final Block ELDER_PINE_TRAPDOOR = registerBlock("elder_pine_trapdoor", properties -> new TrapDoorBlock(ELDER_PINE_BLOCK_SET, properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(3.0F).noOcclusion().ignitedByLava().isValidSpawn(Blocks::never)));
    public static final Block ELDER_PINE_SIGN = registerBlockWithoutBlockItem("elder_pine_sign", properties -> new StandingSignBlock(ELDER_PINE_WOOD_TYPE, elderPineSignProperties(properties)));
    public static final Block ELDER_PINE_WALL_SIGN = registerBlockWithoutBlockItem("elder_pine_wall_sign", properties -> new WallSignBlock(ELDER_PINE_WOOD_TYPE, elderPineSignProperties(properties).overrideLootTable(ELDER_PINE_SIGN.getLootTable())));
    public static final Block ELDER_PINE_HANGING_SIGN = registerBlockWithoutBlockItem("elder_pine_hanging_sign", properties -> new CeilingHangingSignBlock(ELDER_PINE_WOOD_TYPE, elderPineSignProperties(properties)));
    public static final Block ELDER_PINE_WALL_HANGING_SIGN = registerBlockWithoutBlockItem("elder_pine_wall_hanging_sign", properties -> new WallHangingSignBlock(ELDER_PINE_WOOD_TYPE, elderPineSignProperties(properties).overrideLootTable(ELDER_PINE_HANGING_SIGN.getLootTable())));
    public static final Block ELDER_PINE_SHELF = registerBlock("elder_pine_shelf", properties -> new ShelfBlock(elderPineProperties(properties).sound(BlockSoundSets.SHELF)));

    // Pinecone Blocks
    public static final Block PINECONE = registerBlock("pinecone", properties -> new Pinecone(properties.mapColor(MapColor.COLOR_BROWN).noCollision().instabreak().sound(ZAMSoundTypes.PINECONE).pushReaction(PushReaction.POPPED)));
    public static final Block PINECONE_BLOCK = registerBlock("pinecone_block", properties -> new PineconeBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(2F, 3F).sound(ZAMSoundTypes.PINECONE)));
    public static final Block CARVED_PINECONE_BLOCK = registerBlock("carved_pinecone_block", properties -> new CarvedPineconeBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(2F, 3F).sound(ZAMSoundTypes.PINECONE).randomTicks()));
    public static final Block WILL_O_LANTERN = registerBlock("will_o_lantern", properties -> new WillOLanternBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(2F, 3F).sound(ZAMSoundTypes.PINECONE).lightLevel(state -> 10)));
    public static final Block ELDER_WING = registerBlock("elder_wing", properties -> new FeatherWingBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(0.1F).noOcclusion().noCollision().sound(ZAMSoundTypes.PINECONE)));
    public static final Block DREAM_CATCHER = registerBlock("dream_catcher", properties -> new DreamCatcherBlock(properties.mapColor(MapColor.COLOR_BROWN).strength(0.1F).noOcclusion().noCollision().sound(BlockSoundSets.AZALEA)));

    // Pinecone Shingles
    public static final Block PINECONE_SHINGLES = pineconeShingles("pinecone_shingles", MapColor.COLOR_BROWN);
    public static final Block PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("pinecone_shingle_stairs", PINECONE_SHINGLES, MapColor.COLOR_BROWN);
    public static final Block PINECONE_SHINGLE_SLAB = pineconeShingleSlab("pinecone_shingle_slab", MapColor.COLOR_BROWN);
    public static final Block WHITE_PINECONE_SHINGLES = pineconeShingles("white_pinecone_shingles", MapColor.SNOW);
    public static final Block WHITE_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("white_pinecone_shingle_stairs", WHITE_PINECONE_SHINGLES, MapColor.SNOW);
    public static final Block WHITE_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("white_pinecone_shingle_slab", MapColor.SNOW);
    public static final Block LIGHT_GRAY_PINECONE_SHINGLES = pineconeShingles("light_gray_pinecone_shingles", MapColor.COLOR_LIGHT_GRAY);
    public static final Block LIGHT_GRAY_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("light_gray_pinecone_shingle_stairs", LIGHT_GRAY_PINECONE_SHINGLES, MapColor.COLOR_LIGHT_GRAY);
    public static final Block LIGHT_GRAY_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("light_gray_pinecone_shingle_slab", MapColor.COLOR_LIGHT_GRAY);
    public static final Block GRAY_PINECONE_SHINGLES = pineconeShingles("gray_pinecone_shingles", MapColor.COLOR_GRAY);
    public static final Block GRAY_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("gray_pinecone_shingle_stairs", GRAY_PINECONE_SHINGLES, MapColor.COLOR_GRAY);
    public static final Block GRAY_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("gray_pinecone_shingle_slab", MapColor.COLOR_GRAY);
    public static final Block BLACK_PINECONE_SHINGLES = pineconeShingles("black_pinecone_shingles", MapColor.COLOR_BLACK);
    public static final Block BLACK_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("black_pinecone_shingle_stairs", BLACK_PINECONE_SHINGLES, MapColor.COLOR_BLACK);
    public static final Block BLACK_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("black_pinecone_shingle_slab", MapColor.COLOR_BLACK);
    public static final Block BROWN_PINECONE_SHINGLES = pineconeShingles("brown_pinecone_shingles", MapColor.COLOR_BROWN);
    public static final Block BROWN_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("brown_pinecone_shingle_stairs", BROWN_PINECONE_SHINGLES, MapColor.COLOR_BROWN);
    public static final Block BROWN_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("brown_pinecone_shingle_slab", MapColor.COLOR_BROWN);
    public static final Block RED_PINECONE_SHINGLES = pineconeShingles("red_pinecone_shingles", MapColor.COLOR_RED);
    public static final Block RED_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("red_pinecone_shingle_stairs", RED_PINECONE_SHINGLES, MapColor.COLOR_RED);
    public static final Block RED_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("red_pinecone_shingle_slab", MapColor.COLOR_RED);
    public static final Block ORANGE_PINECONE_SHINGLES = pineconeShingles("orange_pinecone_shingles", MapColor.COLOR_ORANGE);
    public static final Block ORANGE_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("orange_pinecone_shingle_stairs", ORANGE_PINECONE_SHINGLES, MapColor.COLOR_ORANGE);
    public static final Block ORANGE_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("orange_pinecone_shingle_slab", MapColor.COLOR_ORANGE);
    public static final Block YELLOW_PINECONE_SHINGLES = pineconeShingles("yellow_pinecone_shingles", MapColor.COLOR_YELLOW);
    public static final Block YELLOW_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("yellow_pinecone_shingle_stairs", YELLOW_PINECONE_SHINGLES, MapColor.COLOR_YELLOW);
    public static final Block YELLOW_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("yellow_pinecone_shingle_slab", MapColor.COLOR_YELLOW);
    public static final Block LIME_PINECONE_SHINGLES = pineconeShingles("lime_pinecone_shingles", MapColor.COLOR_LIGHT_GREEN);
    public static final Block LIME_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("lime_pinecone_shingle_stairs", LIME_PINECONE_SHINGLES, MapColor.COLOR_LIGHT_GREEN);
    public static final Block LIME_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("lime_pinecone_shingle_slab", MapColor.COLOR_LIGHT_GREEN);
    public static final Block GREEN_PINECONE_SHINGLES = pineconeShingles("green_pinecone_shingles", MapColor.COLOR_GREEN);
    public static final Block GREEN_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("green_pinecone_shingle_stairs", GREEN_PINECONE_SHINGLES, MapColor.COLOR_GREEN);
    public static final Block GREEN_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("green_pinecone_shingle_slab", MapColor.COLOR_GREEN);
    public static final Block CYAN_PINECONE_SHINGLES = pineconeShingles("cyan_pinecone_shingles", MapColor.COLOR_CYAN);
    public static final Block CYAN_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("cyan_pinecone_shingle_stairs", CYAN_PINECONE_SHINGLES, MapColor.COLOR_CYAN);
    public static final Block CYAN_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("cyan_pinecone_shingle_slab", MapColor.COLOR_CYAN);
    public static final Block LIGHT_BLUE_PINECONE_SHINGLES = pineconeShingles("light_blue_pinecone_shingles", MapColor.COLOR_LIGHT_BLUE);
    public static final Block LIGHT_BLUE_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("light_blue_pinecone_shingle_stairs", LIGHT_BLUE_PINECONE_SHINGLES, MapColor.COLOR_LIGHT_BLUE);
    public static final Block LIGHT_BLUE_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("light_blue_pinecone_shingle_slab", MapColor.COLOR_LIGHT_BLUE);
    public static final Block BLUE_PINECONE_SHINGLES = pineconeShingles("blue_pinecone_shingles", MapColor.COLOR_BLUE);
    public static final Block BLUE_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("blue_pinecone_shingle_stairs", BLUE_PINECONE_SHINGLES, MapColor.COLOR_BLUE);
    public static final Block BLUE_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("blue_pinecone_shingle_slab", MapColor.COLOR_BLUE);
    public static final Block PURPLE_PINECONE_SHINGLES = pineconeShingles("purple_pinecone_shingles", MapColor.COLOR_PURPLE);
    public static final Block PURPLE_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("purple_pinecone_shingle_stairs", PURPLE_PINECONE_SHINGLES, MapColor.COLOR_PURPLE);
    public static final Block PURPLE_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("purple_pinecone_shingle_slab", MapColor.COLOR_PURPLE);
    public static final Block MAGENTA_PINECONE_SHINGLES = pineconeShingles("magenta_pinecone_shingles", MapColor.COLOR_MAGENTA);
    public static final Block MAGENTA_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("magenta_pinecone_shingle_stairs", MAGENTA_PINECONE_SHINGLES, MapColor.COLOR_MAGENTA);
    public static final Block MAGENTA_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("magenta_pinecone_shingle_slab", MapColor.COLOR_MAGENTA);
    public static final Block PINK_PINECONE_SHINGLES = pineconeShingles("pink_pinecone_shingles", MapColor.COLOR_PINK);
    public static final Block PINK_PINECONE_SHINGLE_STAIRS = pineconeShingleStairs("pink_pinecone_shingle_stairs", PINK_PINECONE_SHINGLES, MapColor.COLOR_PINK);
    public static final Block PINK_PINECONE_SHINGLE_SLAB = pineconeShingleSlab("pink_pinecone_shingle_slab", MapColor.COLOR_PINK);

    public static final Block OAK_RECORD_RACK = recordRack("oak_record_rack", BlockSoundSets.WOOD);
    public static final Block SPRUCE_RECORD_RACK = recordRack("spruce_record_rack", BlockSoundSets.WOOD);
    public static final Block BIRCH_RECORD_RACK = recordRack("birch_record_rack", BlockSoundSets.WOOD);
    public static final Block DARK_OAK_RECORD_RACK = recordRack("dark_oak_record_rack", BlockSoundSets.WOOD);
    public static final Block MANGROVE_RECORD_RACK = recordRack("mangrove_record_rack", BlockSoundSets.WOOD);
    public static final Block CHERRY_RECORD_RACK = recordRack("cherry_record_rack", BlockSoundSets.CHERRY_WOOD);
    public static final Block JUNGLE_RECORD_RACK = recordRack("jungle_record_rack", BlockSoundSets.WOOD);
    public static final Block ACACIA_RECORD_RACK = recordRack("acacia_record_rack", BlockSoundSets.WOOD);
    public static final Block CRIMSON_RECORD_RACK = recordRack("crimson_record_rack", BlockSoundSets.NETHER_WOOD);
    public static final Block BAMBOO_RECORD_RACK = recordRack("bamboo_record_rack", BlockSoundSets.BAMBOO_WOOD);
    public static final Block WARPED_RECORD_RACK = recordRack("warped_record_rack", BlockSoundSets.NETHER_WOOD);
    public static final Block PALE_OAK_RECORD_RACK = recordRack("pale_oak_record_rack", BlockSoundSets.WOOD);
    public static final Block POPLAR_RECORD_RACK = recordRack("poplar_record_rack", BlockSoundSets.WOOD);
    public static final Block ELDER_PINE_RECORD_RACK = recordRack("elder_pine_record_rack", BlockSoundSets.CHERRY_WOOD);

    public static final ColorCollection<FairyLanternBlock> FAIRY_LANTERNS = ColorCollection.VALUES.map(color -> fairyLantern(color.getSerializedName() + "_fairy_lantern", color == DyeColor.WHITE ? MapColor.TERRACOTTA_BROWN : getMapColor(color)));

    public static List<CompletionBannerBlock> completionBanners() {
        return List.copyOf(COMPLETION_BANNERS);
    }

    private static CompletionBannerBlock completionBanner(String name, String collection) {
        CompletionBannerBlock banner = registerBlock(name, properties -> new CompletionBannerBlock(properties.mapColor(MapColor.WOOL).strength(1.0F).sound(BlockSoundSets.WOOD).noOcclusion().pushReaction(PushReaction.POPPED)),
                (block, properties) -> new CompletionBannerItem(block, collection, properties.rarity(Rarity.EPIC)));
        COMPLETION_BANNERS.add(banner);
        return banner;
    }

    private static Block recordRack(String name, ResourceKey<BlockSoundSet> sound) {
        return registerBlock(name, properties -> new RecordRackBlock(properties.strength(1.0F).sound(sound)));
    }

    private static FairyLanternBlock fairyLantern(String name, MapColor color) {
        return registerBlock(name, properties -> new FairyLanternBlock(properties.mapColor(color).strength(2.0F, 3.0F)
                .sound(ZAMSoundTypes.FAIRY_LANTERN).lightLevel(state -> 15)));
    }

    private static MapColor getMapColor(DyeColor color) {
        return switch (color) {
            case WHITE -> MapColor.SNOW;
            case ORANGE -> MapColor.COLOR_ORANGE;
            case MAGENTA -> MapColor.COLOR_MAGENTA;
            case LIGHT_BLUE -> MapColor.COLOR_LIGHT_BLUE;
            case YELLOW -> MapColor.COLOR_YELLOW;
            case LIME -> MapColor.COLOR_LIGHT_GREEN;
            case PINK -> MapColor.COLOR_PINK;
            case GRAY -> MapColor.COLOR_GRAY;
            case LIGHT_GRAY -> MapColor.COLOR_LIGHT_GRAY;
            case CYAN -> MapColor.COLOR_CYAN;
            case PURPLE -> MapColor.COLOR_PURPLE;
            case BLUE -> MapColor.COLOR_BLUE;
            case BROWN -> MapColor.COLOR_BROWN;
            case GREEN -> MapColor.COLOR_GREEN;
            case RED -> MapColor.COLOR_RED;
            case BLACK -> MapColor.COLOR_BLACK;
        };
    }

    private static BlockBehaviour.Properties elderPineProperties(BlockBehaviour.Properties properties) {
        return properties.mapColor(MapColor.COLOR_RED).instrument(NoteBlockInstrument.BASS).strength(2.0F, 3.0F).sound(BlockSoundSets.CHERRY_WOOD).ignitedByLava();
    }

    private static BlockBehaviour.Properties elderPineSignProperties(BlockBehaviour.Properties properties) {
        return properties.mapColor(MapColor.COLOR_RED).forceSolidOn().instrument(NoteBlockInstrument.BASS).noCollision().strength(1.0F).ignitedByLava();
    }

    private static Block pineconeShingles(String name, MapColor color) {
        return registerBlock(name, properties -> new Block(pineconeProperties(properties, color)));
    }

    private static Block pineconeShingleStairs(String name, Block base, MapColor color) {
        return registerBlock(name, properties -> new StairBlock(base.defaultBlockState(), pineconeProperties(properties, color)));
    }

    private static Block pineconeShingleSlab(String name, MapColor color) {
        return registerBlock(name, properties -> new SlabBlock(pineconeProperties(properties, color)));
    }

    private static BlockBehaviour.Properties pineconeProperties(BlockBehaviour.Properties properties, MapColor color) {
        return properties.mapColor(color).strength(2.0F, 3.0F).sound(ZAMSoundTypes.PINECONE);
    }

    private static <T extends Block> T registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, T> factory) {
        var id = ZAMMod.id(name);
        var key = ResourceKey.create(Registries.BLOCK, id);
        return Registry.register(BuiltInRegistries.BLOCK, id,
                factory.apply(BlockBehaviour.Properties.of().setId(key)));
    }

    private static <T extends Block> T registerBlock(String name, Function<BlockBehaviour.Properties, T> factory) {
        return registerBlock(name, factory, BlockItem::new);
    }

    private static <T extends Block> T registerBlock(String name, Function<BlockBehaviour.Properties, T> factory, BiFunction<T, Item.Properties, BlockItem> itemFactory) {
        T block = registerBlockWithoutBlockItem(name, factory);
        registerBlockItem(name, block, itemFactory);
        return block;
    }

    private static <T extends Block> void registerBlockItem(String name, T block, BiFunction<T, Item.Properties, BlockItem> itemFactory) {
        ZAMItems.registerItem(name, properties -> itemFactory.apply(block, properties.useBlockDescriptionPrefix()));
    }

    public static void registerBlocks() {
        ZAMMod.LOGGER.info("Registering Blocks for {}", ZAMMod.MOD_ID);
    }
}