package net.ron.zam.common.block.crate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.ron.zam.registry.ZAMBlockEntities;
import net.ron.zam.registry.ZAMBlocks;
import net.ron.zam.registry.ZAMComponents;

public class CrateBlockEntity extends BlockEntity {
    private BundleContents contents = BundleContents.EMPTY;

    public CrateBlockEntity(BlockPos pos, BlockState state) {
        super(ZAMBlockEntities.CRATE, pos, state);
    }

    public boolean isEmpty() {
        return contents.isEmpty();
    }

    public boolean isFull() {
        return contents.weight().result().map(weight -> weight.doubleValue() >= 1.0).orElse(false);
    }

    public BundleContents getContents() {
        return contents;
    }

    public void setContents(BundleContents contents) {
        this.contents = contents;
        setChanged();
    }

    public float getFullness() {
        return contents.weight().result().map(weight -> (float) weight.doubleValue()).orElse(0.0F);
    }

    public int getComparatorOutput() {
        return Math.min(15, (int) Math.floor(getFullness() * 14.0F) + (isEmpty() ? 0 : 1));
    }

    public static int getUsedCapacity(BundleContents contents) {
        return contents.weight().result().map(weight -> Math.min(64, (int) Math.ceil(weight.doubleValue() * 64))).orElse(0);
    }

    public static boolean canInsert(ItemStack stack) {
        return BundleContents.canItemBeInBundle(stack)
                && !stack.is(ZAMBlocks.CRATE.asItem())
                && !stack.has(DataComponents.BUNDLE_CONTENTS)
                && !stack.has(DataComponents.CONTAINER)
                && !stack.has(ZAMComponents.CRATE_CONTENTS);
    }

    public int insert(ItemStack stack) {
        if (!canInsert(stack)) return 0;

        BundleContents.Mutable mutable = contents.asMutable();
        int inserted = mutable.tryInsert(stack);

        if (inserted > 0) setContents(mutable.toImmutable());

        return inserted;
    }

    public int insert(ItemStack stack, boolean entireStack) {
        if (stack.isEmpty()) return 0;
        if (entireStack) return insert(stack);

        ItemStack single = stack.copyWithCount(1);
        int inserted = insert(single);
        stack.shrink(inserted);

        return inserted;
    }

    @Override
    protected void applyImplicitComponents(DataComponentGetter components) {
        super.applyImplicitComponents(components);
        contents = components.getOrDefault(ZAMComponents.CRATE_CONTENTS, BundleContents.EMPTY);
        components.get(DataComponents.MAX_STACK_SIZE);
    }

    @Override
    protected void collectImplicitComponents(DataComponentMap.Builder components) {
        super.collectImplicitComponents(components);

        if (!contents.isEmpty()) {
            components.set(ZAMComponents.CRATE_CONTENTS, contents);
            components.set(DataComponents.MAX_STACK_SIZE, 1);
        }
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        contents = input.read("contents", BundleContents.CODEC).orElse(BundleContents.EMPTY);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);

        if (!contents.isEmpty()) {
            output.store("contents", BundleContents.CODEC, contents);
        }
    }
}