package net.tearpelato.falldrop_backport.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxSongPlayer;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylist;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylistAccess;
import net.tearpelato.falldrop_backport.client.player.PlaylistContainerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.OptionalInt;

@Mixin(JukeboxBlockEntity.class)
public abstract class JukeboxBlockEntityMixin extends BlockEntity implements JukeboxPlaylistAccess {

    @Unique
    private OptionalInt playlist$position = OptionalInt.empty();

    @Unique
    private final ContainerData playlist$data = new PlaylistContainerData(
            () -> this.playlist$position.orElse(-1),
            v -> this.playlist$position = OptionalInt.of(v));

    @Shadow
    public abstract ItemStack getTheItem();

    @Shadow
    public abstract void setTheItem(ItemStack stack);

    @Shadow
    public abstract JukeboxSongPlayer getSongPlayer();

    protected JukeboxBlockEntityMixin(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public ContainerData playlist$dataAccess() {
        return this.playlist$data;
    }

    @Override
    public boolean playlist$shouldLoop() {
        return JukeboxPlaylist.isMusicDisc(this.getTheItem())
                && this.level != null
                && JukeboxPlaylist.isInPlaylistMode(this.level, this.worldPosition);
    }

    @Override
    public void playlist$tryAdvance(boolean replayCurrentSongOtherwise) {
        if (this.level == null || this.level.isClientSide()) return;
        if (this.level.getBlockEntity(this.worldPosition.above()) instanceof Container container) {
            this.playlist$position = JukeboxPlaylist.findNextPlaylistPosition(
                    container, this.playlist$position.orElse(-1));
            if (this.playlist$position.isPresent()) {
                int slot = this.playlist$position.getAsInt();
                ItemStack next = container.getItem(slot);
                container.setItem(slot, this.getTheItem());
                this.setTheItem(next);
            } else if (replayCurrentSongOtherwise) {
                this.setTheItem(this.getTheItem());           // rigioca lo stesso disco
            }
        }
    }

    @Inject(method = "onSongChanged", at = @At("HEAD"))
    private void playlist$onSongChanged(CallbackInfo ci) {
        if (!this.getSongPlayer().isPlaying() && this.playlist$shouldLoop()) {
            this.playlist$tryAdvance(true);
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private static void playlist$tickWithRecord(Level level, BlockPos pos, BlockState state,
                                                JukeboxBlockEntity jukebox, CallbackInfo ci) {
        JukeboxPlaylistAccess access = (JukeboxPlaylistAccess) jukebox;
        if (!level.isClientSide() && !jukebox.getSongPlayer().isPlaying() && access.playlist$shouldLoop()) {
            access.playlist$tryAdvance(true);
        }
    }

    @Inject(method = "saveAdditional", at = @At("TAIL"))
    private void playlist$save(ValueOutput output, CallbackInfo ci) {
        if (this.playlist$position.isPresent()) {
            output.putInt("playlist_position", this.playlist$position.getAsInt());
        }
    }

    @Inject(method = "loadAdditional", at = @At("TAIL"))
    private void playlist$load(ValueInput input, CallbackInfo ci) {
        Optional<Integer> pos = input.getInt("playlist_position");
        this.playlist$position = pos.isPresent() ? OptionalInt.of(pos.get()) : OptionalInt.empty();
    }

    @ModifyExpressionValue(method = "popOutTheItem", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/phys/Vec3;offsetRandomXZ(Lnet/minecraft/util/RandomSource;F)Lnet/minecraft/world/phys/Vec3;"))
    private Vec3 playlist$popPosition(Vec3 original) {
        return JukeboxPlaylist.isInPlaylistMode(this.level, this.worldPosition)
                ? Vec3.atBottomCenterOf(this.worldPosition).add(0.0, 2.2, 0.0)
                : original;
    }

    @WrapWithCondition(method = "notifyItemChangedInJukebox", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;gameEvent(Lnet/minecraft/core/Holder;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/gameevent/GameEvent$Context;)V"))
    private boolean playlist$skipBlockChange(Level instance, Holder holder, BlockPos pos, GameEvent.Context context) {
        return !JukeboxPlaylist.isInPlaylistMode(level, pos);
    }
}
