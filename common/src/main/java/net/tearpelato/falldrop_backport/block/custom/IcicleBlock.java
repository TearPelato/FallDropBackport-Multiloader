package net.tearpelato.falldrop_backport.block.custom;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SpeleothemBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.SpeleothemThickness;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.falldrop_backport.init.ModTags;
import org.jspecify.annotations.Nullable;

import java.util.List;

public class IcicleBlock extends SpeleothemBlock {
    private static final int MAX_GROWING_LENGTH = 4;
    private static final int BREAKS_IF_ABOVE_LIGHT_LEVEL = 4;
    private static final BooleanProperty ATTACHED = BlockStateProperties.ATTACHED;
    private static final List<Direction> ONLY_GROW_STALACTITES = List.of(Direction.DOWN);
    private static final float DRIP_PROBABILITY_PER_ANIMATE_TICK = 0.02F;
    public static final MapCodec<IcicleBlock> CODEC = RecordCodecBuilder.mapCodec((i) -> i.group(BlockState.CODEC.fieldOf("block_to_grow_on").forGetter((b) -> b.blockToGrowOn), propertiesCodec()).apply(i, IcicleBlock::new));
    
    public IcicleBlock(BlockState blockToGrowOn, BlockBehaviour.Properties properties) {
        super(blockToGrowOn, properties);
        this.registerDefaultState(this.defaultBlockState().setValue(ATTACHED, false));
    }

    @Override
    public MapCodec<? extends SpeleothemBlock> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(ATTACHED);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;

        boolean attached = isStalactiteStartPos(state, context.getLevel(), context.getClickedPos())
                || isStalagmiteStartPos(state, context.getLevel(), context.getClickedPos());
        return state.setValue(ATTACHED, attached);
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
        entity.causeFallDamage(fallDistance + 2.0, 2.0F, this.getFallDamageSource(entity));
    }

    @Override
    protected int getStalactiteLandingSound() {
        return 1055;
    }

    @Override
    protected int getMaxGrowthLength() {
        return MAX_GROWING_LENGTH;
    }

    @Override
    protected boolean canGrow(LevelReader level, BlockPos pos) {
        if (!super.canGrow(level, pos)) return false;
        return !this.wouldMelt(level, pos) && isStalactite(level.getBlockState(pos));
    }

    private static boolean isStalagmite(BlockState state) {
        return state.is(BlockTags.SPELEOTHEMS) && state.getValue(TIP_DIRECTION) == Direction.UP;
    }

    private static boolean isTip(BlockState state, boolean includeMergedTip) {
        if (!state.is(BlockTags.SPELEOTHEMS)) return false;
        SpeleothemThickness thickness = state.getValue(THICKNESS);
        return thickness == SpeleothemThickness.TIP
                || (includeMergedTip && thickness == SpeleothemThickness.TIP_MERGE);
    }

    private static boolean isStalagmiteStartPos(BlockState state, LevelReader level, BlockPos pos) {
        return isStalagmite(state) && !level.getBlockState(pos.below()).is(state.getBlock());
    }

    private static void spawnFallingStalactite(BlockState state, ServerLevel level, BlockPos pos) {
        BlockPos.MutableBlockPos fallPos = pos.mutable();

        for (BlockState fallState = state; isStalactite(fallState); fallState = level.getBlockState(fallPos)) {
            FallingBlockEntity entity = FallingBlockEntity.fall(level, fallPos, fallState);
            if (isTip(fallState, true)) {
                int size = Math.max(1 + pos.getY() - fallPos.getY(), 6);
                float damage = 1.0F * size;
                entity.setHurtsEntities(damage, 40);
                break;
            }
            fallPos.move(Direction.DOWN);
        }
    }

    private void spawnDripParticle(Level level, BlockPos pos, BlockState state, BlockPos posAbove, @Nullable Fluid fluid) {
        Vec3 offset = state.getOffset(pos);
        double x = pos.getX() + 0.5 + offset.x;
        double y = (pos.getY() + 1) - 0.6875 - 0.0625;
        double z = pos.getZ() + 0.5 + offset.z;

        ParticleOptions particle = this.getDripParticle(level, fluid, posAbove);
        if (particle != null) {
            level.addParticle(particle, x, y, z, 0.0, 0.0, 0.0);
        }
    }

    @Nullable
    protected ParticleOptions getDripParticle(Level level, @Nullable Fluid fluidAbove, BlockPos posAbove) {
        return new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.SNOW.defaultBlockState());
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (isFreeHangingStalactite(state)) {
            if (random.nextFloat() <= DRIP_PROBABILITY_PER_ANIMATE_TICK) {
                this.spawnDripParticle(level, pos, state, pos.above(), null);
            }
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (!this.isStartPos(state, level, pos) && this.wouldMelt(level, pos)) {
            if (!isStalagmite(state) && (!isTip(state, true) || level.getBlockState(pos.below()).isAir())) {
                spawnFallingStalactite(state, level, pos);   // ora è il nostro metodo
            } else {
                level.destroyBlock(pos, true);
            }
        } else {
            super.randomTick(state, level, pos, random);
        }
    }

    private boolean isStartPos(BlockState state, LevelReader level, BlockPos pos) {
        return isStalactiteStartPos(state, level, pos) || isStalagmiteStartPos(state, level, pos);
    }

    private boolean wouldMelt(LevelReader level, BlockPos pos) {
        return level.environmentAttributes().getValue(EnvironmentAttributes.WATER_EVAPORATES, pos)
                || this.isTooBright(level, pos)
                || this.isAboveMeltingBlock(level, pos);
    }

    private boolean isAboveMeltingBlock(LevelReader level, BlockPos pos) {
        return level.getBlockState(pos.below()).is(ModTags.Blocks.MELTS_ICICLE_ABOVE)
                || level.getBlockState(pos.below(2)).is(ModTags.Blocks.MELTS_ICICLE_ABOVE);
    }

    private boolean isTooBright(LevelReader level, BlockPos pos) {
        return level.getBrightness(LightLayer.BLOCK, pos) > BREAKS_IF_ABOVE_LIGHT_LEVEL;
    }
}