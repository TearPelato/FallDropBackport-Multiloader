package net.tearpelato.falldrop_backport.client.jukebox.playlist;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.JukeboxBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.tearpelato.falldrop_backport.init.ModTags;

import java.util.OptionalInt;

public final class JukeboxPlaylist {
    public static final BooleanProperty PLAYLIST_MODE = BooleanProperty.create("playlist_mode");

    public static boolean isMusicDisc(ItemStack item) {
        return item.has(DataComponents.JUKEBOX_PLAYABLE);
    }

    public static boolean isInPlaylistMode(LevelReader level, BlockPos pos) {
        BlockPos above = pos.above();
        BlockState blockAbove = level.getBlockState(above);
        BlockEntity entityAbove = level.getBlockEntity(above);
        return blockAbove.is(ModTags.Blocks.JUKEBOX_CONTAINERS)
                && entityAbove instanceof Container
                && (!(blockAbove.getBlock() instanceof ChestBlock)
                || ChestBlock.getBlockType(blockAbove) == DoubleBlockCombiner.BlockType.SINGLE);
    }

    public static OptionalInt findNextPlaylistPosition(Container container, int startPosition) {
        int startIndex = Math.clamp((long) startPosition, -1, container.getContainerSize());
        for (int offset = 1; offset <= container.getContainerSize(); ++offset) {
            int slot = (startIndex + offset) % container.getContainerSize();
            if (isMusicDisc(container.getItem(slot))) {
                return OptionalInt.of(slot);
            }
        }
        return OptionalInt.empty();
    }

    public static void tickWithoutRecord(Level level, BlockPos pos, BlockState state, JukeboxBlockEntity jukebox) {
        ((JukeboxPlaylistAccess) jukebox).playlist$tryAdvance(false);
    }
}