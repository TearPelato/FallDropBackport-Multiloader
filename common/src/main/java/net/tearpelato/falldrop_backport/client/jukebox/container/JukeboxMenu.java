package net.tearpelato.falldrop_backport.client.jukebox.container;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.tearpelato.falldrop_backport.client.jukebox.playlist.JukeboxPlaylist;
import net.tearpelato.falldrop_backport.init.ModMenuTypes;

import java.util.OptionalInt;

public class JukeboxMenu extends ChestMenu {
    private final Container container;
    private final ContainerData data;

    public JukeboxMenu(int containerId, Inventory inventory) {
        this(containerId, inventory, new SimpleContainer(27), new SimpleContainerData(1));
    }

    public JukeboxMenu(int containerId, Inventory inventory, Container container, ContainerData data) {
        super(ModMenuTypes.JUKEBOX_MENU.get(), containerId, inventory, container, 3);
        this.container = container;
        this.data = data;
        this.addDataSlots(data);
    }

    public OptionalInt getPlayingNextPos() {
        return JukeboxPlaylist.findNextPlaylistPosition(this.container, this.data.get(0));
    }
}
