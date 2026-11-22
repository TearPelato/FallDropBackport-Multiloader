package net.tearpelato.falldrop_backport.client.jukebox.playlist;

import net.minecraft.world.inventory.ContainerData;

public interface JukeboxPlaylistAccess {
    ContainerData playlist$dataAccess();
    boolean playlist$shouldLoop();
    void playlist$tryAdvance(boolean replayCurrentSongOtherwise);
}
