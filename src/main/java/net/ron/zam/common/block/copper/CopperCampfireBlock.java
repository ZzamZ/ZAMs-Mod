package net.ron.zam.common.block.copper;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.ron.zam.registry.ZAMBlockEntities;
import org.jetbrains.annotations.Nullable;

public class CopperCampfireBlock extends CampfireBlock {

    public CopperCampfireBlock(Properties properties) {
        super(false, 1, properties);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CopperCampfireBlockEntity(pos, state);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {

        if (level instanceof ServerLevel) {
            if (state.getValue(LIT)) {
                return createTickerHelper(type, ZAMBlockEntities.COPPER_CAMPFIRE,
                        CopperCampfireBlockEntity::serverTickLit);
            }
            return createTickerHelper(type, ZAMBlockEntities.COPPER_CAMPFIRE,
                    CopperCampfireBlockEntity::serverTickUnlit);
        }

        return state.getValue(LIT) ? createTickerHelper(type, ZAMBlockEntities.COPPER_CAMPFIRE,
                CopperCampfireBlockEntity::clientTick) : null;
    }
}