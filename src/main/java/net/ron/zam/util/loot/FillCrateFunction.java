package net.ron.zam.util.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.Validatable;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.ron.zam.registry.ZAMComponents;

public record FillCrateFunction(Holder<LootTable> lootTable) implements LootItemFunction {
    public static final MapCodec<FillCrateFunction> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            LootTable.CODEC.fieldOf("loot_table").forGetter(FillCrateFunction::lootTable)).apply(instance, FillCrateFunction::new));

    @Override
    public MapCodec<FillCrateFunction> codec() {
        return CODEC;
    }

    @Override
    public void validate(ValidationContext context) {
        Validatable.validateHolder(context, "loot_table", lootTable);
    }

    @Override
    public ItemStack apply(ItemStack stack, LootContext context) {
        BundleContents.Mutable contents = new BundleContents.Mutable();

        lootTable.value().getRandomItemsRaw(context, item -> {
            contents.tryInsert(item.copy());
        });

        stack.set(ZAMComponents.CRATE_CONTENTS, contents.toImmutable());
        stack.set(DataComponents.MAX_STACK_SIZE, 1);

        return stack;
    }
}