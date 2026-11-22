package net.tearpelato.falldrop_backport.client.player;

import net.minecraft.world.inventory.ContainerData;

import java.util.function.IntConsumer;
import java.util.function.IntSupplier;

public class PlaylistContainerData implements ContainerData {
    private final IntSupplier getter;
    private final IntConsumer setter;

    public PlaylistContainerData(IntSupplier getter, IntConsumer setter) {
        this.getter = getter;
        this.setter = setter;
    }

    @Override
    public int get(int id) {
        return id == 0 ? getter.getAsInt() : 0;
    }

    @Override
    public void set(int id, int value) {
        if (id == 0) setter.accept(value);
    }

    @Override
    public int getCount() {
        return 1;
    }
}