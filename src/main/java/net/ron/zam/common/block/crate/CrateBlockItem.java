package net.ron.zam.common.block.crate;

import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.BundleContents;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.block.Block;
import net.ron.zam.registry.ZAMComponents;

import java.util.function.Consumer;

public class CrateBlockItem extends BlockItem {
    public CrateBlockItem(Block block, Properties properties) {
        super(block, properties.dispensed(DispenseBehaviorIds.SHULKER_BOX));
    }

    @Override
    public boolean canFitInsideContainerItems() {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, tooltip, flag);

        BundleContents contents = stack.getOrDefault(ZAMComponents.CRATE_CONTENTS, BundleContents.EMPTY);
        tooltip.accept(Component.translatable("tooltip.zam.crate.capacity", CrateBlockEntity.getUsedCapacity(contents), 64).withStyle(ChatFormatting.GRAY));

        if (Minecraft.getInstance().hasShiftDown()) {
            tooltip.accept(Component.translatable("tooltip.zam.crate.insert").withStyle(ChatFormatting.GRAY));
            tooltip.accept(Component.translatable("tooltip.zam.crate.insert_stack").withStyle(ChatFormatting.GRAY));
            tooltip.accept(Component.translatable("tooltip.zam.crate.extract").withStyle(ChatFormatting.GRAY));
        } else {
            tooltip.accept(Component.translatable("tooltip.zam.hold_shift").withStyle(ChatFormatting.DARK_GRAY));
        }
    }
}