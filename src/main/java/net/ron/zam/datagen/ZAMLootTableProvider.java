package net.ron.zam.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootSubProvider;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.BonusLevelTableCondition;
import net.minecraft.world.level.storage.loot.predicates.InvertedLootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.ints.UniformGenerator;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMItems;

import java.util.concurrent.CompletableFuture;

public class ZAMLootTableProvider extends FabricBlockLootSubProvider {
    public ZAMLootTableProvider(FabricPackOutput packOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(packOutput, registriesFuture);
    }

    @Override
    public void generate() {
        dropSelf(ZAMBlocks.OAK_RECORD_RACK);
        dropSelf(ZAMBlocks.SPRUCE_RECORD_RACK);
        dropSelf(ZAMBlocks.BIRCH_RECORD_RACK);
        dropSelf(ZAMBlocks.JUNGLE_RECORD_RACK);
        dropSelf(ZAMBlocks.ACACIA_RECORD_RACK);
        dropSelf(ZAMBlocks.DARK_OAK_RECORD_RACK);
        dropSelf(ZAMBlocks.MANGROVE_RECORD_RACK);
        dropSelf(ZAMBlocks.CHERRY_RECORD_RACK);
        dropSelf(ZAMBlocks.PALE_OAK_RECORD_RACK);
        dropSelf(ZAMBlocks.BAMBOO_RECORD_RACK);
        dropSelf(ZAMBlocks.CRIMSON_RECORD_RACK);
        dropSelf(ZAMBlocks.WARPED_RECORD_RACK);
        dropSelf(ZAMBlocks.POPLAR_RECORD_RACK);
        dropSelf(ZAMBlocks.ELDER_PINE_RECORD_RACK);

        dropSelf(ZAMBlocks.MARINERS_FORTUNE);
        dropSelf(ZAMBlocks.SEA_JELLY_BLOCK);
        dropOther(ZAMBlocks.SAND_PATH, Blocks.SAND);
        dropSelf(ZAMBlocks.FISH_CRATE);
        dropSelf(ZAMBlocks.CRATE);
        dropSelf(ZAMBlocks.CARVED_WING);
        dropSelf(ZAMBlocks.DREAM_CATCHER);

        add(ZAMBlocks.COPPER_CAMPFIRE, block -> createSilkTouchDispatchTable(block,
                applyExplosionCondition(Items.COPPER_INGOT, LootItem.lootTableItem(Items.COPPER_INGOT)
                        .apply(SetItemCountFunction.setCount(Holder.direct(new ConstantValue(2)))))));

        add(ZAMBlocks.COPPER_FIRE, noDrop());

        dropSelf(ZAMBlocks.ELDER_PINE_PLANKS);
        dropSelf(ZAMBlocks.ELDER_PINE_LOG);
        dropSelf(ZAMBlocks.ELDER_PINE_WOOD);
        dropSelf(ZAMBlocks.STRIPPED_ELDER_PINE_LOG);
        dropSelf(ZAMBlocks.STRIPPED_ELDER_PINE_WOOD);
        dropSelf(ZAMBlocks.ELDER_PINE_SAPLING);
        dropSelf(ZAMBlocks.ELDER_PINE_STAIRS);
        dropSelf(ZAMBlocks.ELDER_PINE_FENCE);
        dropSelf(ZAMBlocks.ELDER_PINE_FENCE_GATE);
        dropSelf(ZAMBlocks.ELDER_PINE_BUTTON);
        dropSelf(ZAMBlocks.ELDER_PINE_PRESSURE_PLATE);
        dropSelf(ZAMBlocks.ELDER_PINE_TRAPDOOR);
        dropSelf(ZAMBlocks.ELDER_PINE_SHELF);

        dropOther(ZAMBlocks.ELDER_PINE_SIGN, ZAMItems.ELDER_PINE_SIGN);
        dropOther(ZAMBlocks.ELDER_PINE_HANGING_SIGN, ZAMItems.ELDER_PINE_HANGING_SIGN);

        dropSelf(ZAMBlocks.DWARF_ELDER_PINE);
        dropPottedContents(ZAMBlocks.POTTED_DWARF_ELDER_PINE);

        add(ZAMBlocks.ELDER_PINE_SLAB, createSlabItemTable(ZAMBlocks.ELDER_PINE_SLAB));
        add(ZAMBlocks.ELDER_PINE_DOOR, createDoorTable(ZAMBlocks.ELDER_PINE_DOOR));
        add(ZAMBlocks.POTTED_ELDER_PINE_SAPLING, createPotFlowerItemTable(ZAMBlocks.ELDER_PINE_SAPLING));
        add(ZAMBlocks.ELDER_PINE_LEAVES, createElderPineLeavesDrops());

        add(ZAMBlocks.PINECONE, createSegmentedBlockDrops(ZAMBlocks.PINECONE));
        dropSelf(ZAMBlocks.PINECONE_BLOCK);
        dropSelf(ZAMBlocks.CARVED_PINECONE_BLOCK);
        dropSelf(ZAMBlocks.WILL_O_LANTERN);

        dropSelf(ZAMBlocks.PINECONE_SHINGLES);
        dropSelf(ZAMBlocks.PINECONE_SHINGLE_STAIRS);
        add(ZAMBlocks.PINECONE_SHINGLE_SLAB, createSlabItemTable(ZAMBlocks.PINECONE_SHINGLE_SLAB));

        ZAMBlocks.DYED_PINECONE_SHINGLES.forEach(this::dropSelf);
        ZAMBlocks.DYED_PINECONE_SHINGLE_STAIRS.forEach(this::dropSelf);
        ZAMBlocks.DYED_PINECONE_SHINGLE_SLABS.forEach(block -> add(block, createSlabItemTable(block)));

        ZAMBlocks.completionBanners().forEach(this::dropCompletionBanner);
        ZAMBlocks.FAIRY_LANTERNS.forEach(this::dropSelf);
    }

    private void dropCompletionBanner(Block block) {
        add(block, createSingleItemTable(block)
                .apply(CopyComponentsFunction.copyComponentsFromBlockEntity(LootContextParams.BLOCK_ENTITY)
                        .include(DataComponents.CUSTOM_DATA)
                        .include(DataComponents.LORE)));
    }

    private LootTable.Builder createElderPineLeavesDrops() {
        var fortune = enchantments.getOrThrow(Enchantments.FORTUNE);

        return createSilkTouchOrShearsDispatchTable(ZAMBlocks.ELDER_PINE_LEAVES, applyExplosionCondition(ZAMBlocks.ELDER_PINE_SAPLING, LootItem.lootTableItem(ZAMBlocks.ELDER_PINE_SAPLING)).when(BonusLevelTableCondition.bonusLevelFlatChance(
                fortune, NORMAL_LEAVES_SAPLING_CHANCES))).withPool(LootPool.lootPool().when(doesNotHaveSilkTouch()).when(InvertedLootItemCondition.invert(hasShears())).add(applyExplosionDecay(ZAMBlocks.PINECONE,
                        LootItem.lootTableItem(ZAMBlocks.PINECONE).apply(SetItemCountFunction.setCount(Holder.direct(new UniformGenerator(Holder.direct(new ConstantValue(1)),
                                        Holder.direct(new ConstantValue(2)))))).when(BonusLevelTableCondition.bonusLevelFlatChance(fortune, 0.02F, 0.022222223F, 0.025F, 0.033333335F, 0.1F)))))
                .withPool(LootPool.lootPool().when(doesNotHaveSilkTouch()).when(InvertedLootItemCondition.invert(hasShears())).add(applyExplosionCondition(ZAMBlocks.DWARF_ELDER_PINE,
                                LootItem.lootTableItem(ZAMBlocks.DWARF_ELDER_PINE)).when(BonusLevelTableCondition.bonusLevelFlatChance(fortune, 0.005F, 0.0055555557F, 0.00625F, 0.008333334F, 0.025F))));
    }
}