package net.ron.zam.common.block.copper;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.CampfireCookingRecipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.CampfireBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.registry.ZAMBlockEntities;
import net.ron.zam.registry.ZAMBlocks;

public class CopperCampfireBlockEntity extends CampfireBlockEntity {

    private static final RecipeManager.CachedCheck<SingleRecipeInput, CampfireCookingRecipe> RECIPE_CHECK = RecipeManager.createCheck(RecipeType.CAMPFIRE_COOKING);

    public CopperCampfireBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public boolean isValidBlockState(BlockState state) {
        return state.is(ZAMBlocks.COPPER_CAMPFIRE);
    }

    @Override
    public BlockEntityType<?> getType() {
        return ZAMBlockEntities.COPPER_CAMPFIRE;
    }


    public static void serverTickLit(Level level, BlockPos pos, BlockState state, CopperCampfireBlockEntity be) {
        CampfireBlockEntity.cookTick((ServerLevel) level, pos, state, be, RECIPE_CHECK);
    }

    public static void serverTickUnlit(Level level, BlockPos pos, BlockState state, CopperCampfireBlockEntity be) {
        CampfireBlockEntity.cooldownTick(level, pos, state, be);
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, CopperCampfireBlockEntity be) {
        CampfireBlockEntity.particleTick(level, pos, state, be);
    }
}