package net.tearpelato.falldrop_backport.client.jukebox.container;

import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;

public class JukeboxScreen extends ContainerScreen {
    private static final Component PLAYING_NEXT = Component.translatable("record.playingNext");
    private final JukeboxMenu jukeboxMenu;

    public JukeboxScreen(ChestMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        this.jukeboxMenu = (JukeboxMenu) menu;
    }

    @Override
    protected List<Component> getTooltipFromContainerItem(ItemStack stack) {
        List<Component> tooltip = new ArrayList<>(super.getTooltipFromContainerItem(stack));
        Slot hovered = this.hoveredSlot;
        if (hovered != null && hovered.hasItem()) {
            OptionalInt next = this.jukeboxMenu.getPlayingNextPos();
            if (next.isPresent() && hovered.index == next.getAsInt()) {
                tooltip.add(PLAYING_NEXT);
            }
        }
        return tooltip;
    }
}