package net.tearpelato.falldrop_backport.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.JukeboxBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.redstone.Orientation;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylist;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(JukeboxBlock.class)
public abstract class JukeboxBlockMixin extends BaseEntityBlock {

    protected JukeboxBlockMixin(BlockBehaviour.Properties properties) { super(properties); }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void playlist$defaultState(BlockBehaviour.Properties properties, CallbackInfo ci) {
        this.registerDefaultState(this.defaultBlockState().setValue(JukeboxPlaylist.PLAYLIST_MODE, false));
    }

    @Inject(method = "createBlockStateDefinition", at = @At("TAIL"))
    private void playlist$property(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(JukeboxPlaylist.PLAYLIST_MODE);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state == null ? null : state.setValue(JukeboxPlaylist.PLAYLIST_MODE,
                JukeboxPlaylist.isInPlaylistMode(context.getLevel(), context.getClickedPos()));
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block,
                                   @Nullable Orientation orientation, boolean movedByPiston) {
        BlockState updated = playlist$withUpdatedMode(state, level, pos);
        if (updated != state) {
            level.setBlock(pos, updated, 2);
        }
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks,
                                     BlockPos pos, Direction dir, BlockPos neighbourPos,
                                     BlockState neighbourState, RandomSource random) {
        return playlist$withUpdatedMode(state, level, pos);
    }

    @Unique
    private static BlockState playlist$withUpdatedMode(BlockState state, LevelReader level, BlockPos pos) {
        boolean should = JukeboxPlaylist.isInPlaylistMode(level, pos);
        return state.getValue(JukeboxPlaylist.PLAYLIST_MODE) == should
                ? state : state.setValue(JukeboxPlaylist.PLAYLIST_MODE, should);
    }

    @Inject(method = "getTicker", at = @At("HEAD"), cancellable = true)
    private <T extends BlockEntity> void playlist$ticker(Level level, BlockState state,
                                                         BlockEntityType<T> type, CallbackInfoReturnable<BlockEntityTicker<T>> cir) {
        if (!state.getValue(JukeboxBlock.HAS_RECORD)
                && state.getValue(JukeboxPlaylist.PLAYLIST_MODE)
                && !level.isClientSide()) {
            cir.setReturnValue(createTickerHelper(type, BlockEntityTypes.JUKEBOX, JukeboxPlaylist::tickWithoutRecord));
        }
    }
}