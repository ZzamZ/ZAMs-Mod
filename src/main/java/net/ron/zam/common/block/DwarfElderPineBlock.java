package net.ron.zam.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealSource;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.ron.zam.registry.ZAMBlocks;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

public class DwarfElderPineBlock extends Block implements BonemealableBlock {

    public static final EnumProperty<Part> PART = EnumProperty.create("part", Part.class);
    public static final EnumProperty<Lantern> LANTERN = EnumProperty.create("lantern", Lantern.class);
    public static final BooleanProperty STAR = BooleanProperty.create("star");

    private static final VoxelShape SINGLE_SHAPE = Block.box(3, 0, 3, 13, 13, 13);
    private static final VoxelShape BOTTOM_SHAPE = Block.box(2, 0, 2, 14, 16, 14);
    private static final VoxelShape MIDDLE_SHAPE = Block.box(3, 0, 3, 13, 16, 13);
    private static final VoxelShape TOP_SHAPE = Block.box(4, 0, 4, 12, 13, 12);

    public DwarfElderPineBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any()
                .setValue(PART, Part.SINGLE)
                .setValue(LANTERN, Lantern.NONE)
                .setValue(STAR, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(PART, LANTERN, STAR);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return switch (state.getValue(PART)) {
            case SINGLE -> SINGLE_SHAPE;
            case BOTTOM -> BOTTOM_SHAPE;
            case MIDDLE -> MIDDLE_SHAPE;
            case TOP -> TOP_SHAPE;
        };
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockPos below = pos.below();
        BlockState belowState = level.getBlockState(below);

        return belowState.is(this)
                || belowState.is(BlockTags.LEAVES)
                || canSupportCenter(level, below, Direction.UP);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();

        BlockState below = level.getBlockState(pos.below());
        BlockState above = level.getBlockState(pos.above());

        boolean hasBelow = below.is(this);
        boolean hasAbove = above.is(this);

        return defaultBlockState()
                .setValue(PART, getPart(hasBelow, hasAbove))
                .setValue(STAR, hasBelow && !hasAbove && below.getValue(STAR));
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess tickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            tickAccess.scheduleTick(pos, this, 1);
        }

        boolean hasBelow = direction == Direction.DOWN
                ? neighborState.is(this)
                : level.getBlockState(pos.below()).is(this);

        boolean hasAbove = direction == Direction.UP
                ? neighborState.is(this)
                : level.getBlockState(pos.above()).is(this);

        return state.setValue(PART, getPart(hasBelow, hasAbove))
                .setValue(STAR, !hasAbove && state.getValue(STAR));
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!state.canSurvive(level, pos)) {
            level.destroyBlock(pos, true);
        }
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        Lantern current = state.getValue(LANTERN);

        if (stack.is(Items.SHEARS)) {
            if (state.getValue(STAR)) {
                return removeDecoration(stack, state.setValue(STAR, false),
                        new ItemStack(Items.NETHER_STAR), level, pos, player, hand);
            }

            if (current != Lantern.NONE) {
                return removeDecoration(stack, state.setValue(LANTERN, Lantern.NONE),
                        new ItemStack(current.block()), level, pos, player, hand);
            }

            return InteractionResult.PASS;
        }

        if (stack.is(Items.NETHER_STAR)
                && !state.getValue(STAR)
                && !level.getBlockState(pos.above()).is(this)) {

            return addDecoration(stack, state.setValue(STAR, true),
                    level, pos, player);
        }

        Lantern lantern = Lantern.fromStack(stack);

        if (lantern != Lantern.NONE && current == Lantern.NONE) {
            return addDecoration(stack, state.setValue(LANTERN, lantern),
                    level, pos, player);
        }

        return InteractionResult.PASS;
    }

    private InteractionResult addDecoration(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player) {
        if (level instanceof ServerLevel) {
            if (!level.setBlockAndUpdate(pos, state)) return InteractionResult.PASS;

            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));

            if (!player.isCreative()) {
                stack.shrink(1);
            }

            level.playSound(null, pos, SoundEvents.ITEM_FRAME_ADD_ITEM,
                    SoundSource.BLOCKS, 0.7F, 1.0F);

            level.gameEvent(player, GameEvent.BLOCK_CHANGE, pos);
        }

        return InteractionResult.SUCCESS;
    }

    private InteractionResult removeDecoration(ItemStack stack, BlockState state, ItemStack decoration, Level level, BlockPos pos, Player player, InteractionHand hand) {
        if (level instanceof ServerLevel) {
            if (!level.setBlockAndUpdate(pos, state)) return InteractionResult.PASS;

            popResource(level, pos, decoration);

            player.awardStat(Stats.ITEM_USED.get(stack.getItem()));
            stack.hurtAndBreak(1, player, hand.asEquipmentSlot());

            level.playSound(null, pos, SoundEvents.SNOW_GOLEM_SHEAR,
                    SoundSource.BLOCKS, 0.8F, 1.0F);

            level.gameEvent(player, GameEvent.SHEAR, pos);
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        List<ItemStack> drops = new ArrayList<>(super.getDrops(state, params));

        if (drops.isEmpty()) return drops;

        Lantern lantern = state.getValue(LANTERN);

        if (lantern != Lantern.NONE) {
            drops.add(new ItemStack(lantern.block()));
        }

        if (state.getValue(STAR)) {
            drops.add(new ItemStack(Items.NETHER_STAR));
        }

        return drops;
    }

    @Override
    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state, BonemealSource source) {
        BlockPos top = getTop(level, pos);

        return top.getY() < level.getMaxY()
                && level.isEmptyBlock(top.above());
    }

    @Override
    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        return true;
    }

    @Override
    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state, BonemealSource source) {
        BlockPos top = getTop(level, pos);

        if (top.getY() >= level.getMaxY() || !level.isEmptyBlock(top.above())) return;

        BlockState topState = level.getBlockState(top);

        level.setBlockAndUpdate(top.above(), defaultBlockState()
                .setValue(PART, Part.TOP)
                .setValue(STAR, topState.getValue(STAR)));
    }

    private BlockPos getTop(LevelReader level, BlockPos pos) {
        BlockPos.MutableBlockPos cursor = pos.mutable();

        while (cursor.getY() < level.getMaxY()
                && level.getBlockState(cursor.above()).is(this)) {
            cursor.move(Direction.UP);
        }

        return cursor.immutable();
    }

    private static Part getPart(boolean below, boolean above) {
        if (below && above) return Part.MIDDLE;
        if (below) return Part.TOP;
        if (above) return Part.BOTTOM;
        return Part.SINGLE;
    }

    public static int getLightLevel(BlockState state) {
        if (state.getValue(LANTERN) != Lantern.NONE) return 15;
        return state.getValue(STAR) ? 10 : 0;
    }

    public enum Part implements StringRepresentable {
        SINGLE,
        BOTTOM,
        MIDDLE,
        TOP;

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }

    public enum Lantern implements StringRepresentable {
        NONE(() -> Blocks.AIR),
        WHITE(() -> ZAMBlocks.FAIRY_LANTERNS.white()),
        LIGHT_GRAY(() -> ZAMBlocks.FAIRY_LANTERNS.lightGray()),
        GRAY(() -> ZAMBlocks.FAIRY_LANTERNS.gray()),
        BLACK(() -> ZAMBlocks.FAIRY_LANTERNS.black()),
        BROWN(() -> ZAMBlocks.FAIRY_LANTERNS.brown()),
        RED(() -> ZAMBlocks.FAIRY_LANTERNS.red()),
        ORANGE(() -> ZAMBlocks.FAIRY_LANTERNS.orange()),
        YELLOW(() -> ZAMBlocks.FAIRY_LANTERNS.yellow()),
        LIME(() -> ZAMBlocks.FAIRY_LANTERNS.lime()),
        GREEN(() -> ZAMBlocks.FAIRY_LANTERNS.green()),
        CYAN(() -> ZAMBlocks.FAIRY_LANTERNS.cyan()),
        LIGHT_BLUE(() -> ZAMBlocks.FAIRY_LANTERNS.lightBlue()),
        BLUE(() -> ZAMBlocks.FAIRY_LANTERNS.blue()),
        PURPLE(() -> ZAMBlocks.FAIRY_LANTERNS.purple()),
        MAGENTA(() -> ZAMBlocks.FAIRY_LANTERNS.magenta()),
        PINK(() -> ZAMBlocks.FAIRY_LANTERNS.pink());

        private final Supplier<Block> block;

        Lantern(Supplier<Block> block) {
            this.block = block;
        }

        public Block block() {
            return block.get();
        }

        public static Lantern fromStack(ItemStack stack) {
            for (Lantern lantern : values()) {
                if (lantern != NONE && stack.is(lantern.block().asItem())) {
                    return lantern;
                }
            }

            return NONE;
        }

        @Override
        public String getSerializedName() {
            return name().toLowerCase(Locale.ROOT);
        }
    }
}