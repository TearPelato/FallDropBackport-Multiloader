package net.tearpelato.falldrop_backport.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.tearpelato.falldrop_backport.client.jukebox.container.JukeboxMenu;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylist;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylistAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ChestBlockEntity.class)
public abstract class ChestBlockEntityMixin {

    @Inject(method = "createMenu(ILnet/minecraft/world/entity/player/Inventory;)Lnet/minecraft/world/inventory/AbstractContainerMenu;",
            at = @At("HEAD"), cancellable = true)
    private void playlist$createMenu(int containerId, Inventory inventory, CallbackInfoReturnable<AbstractContainerMenu> cir) {
        ChestBlockEntity self = (ChestBlockEntity) (Object) this;
        Level level = self.getLevel();
        if (level == null) return;
        BlockPos below = self.getBlockPos().below();
        if (level.getBlockEntity(below) instanceof JukeboxBlockEntity jukebox
                && JukeboxPlaylist.isInPlaylistMode(level, below)) {
            cir.setReturnValue(new JukeboxMenu(containerId, inventory, self,
                    ((JukeboxPlaylistAccess) jukebox).playlist$dataAccess()));
        }
    }
}
