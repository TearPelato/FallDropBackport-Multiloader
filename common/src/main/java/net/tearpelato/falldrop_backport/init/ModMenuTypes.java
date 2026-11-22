package net.tearpelato.falldrop_backport.init;

import net.minecraft.world.inventory.MenuType;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.falldrop_backport.Constants;
import net.tearpelato.falldrop_backport.client.jukebox.container.JukeboxMenu;

public class ModMenuTypes {

    public static final ObjectRegistries<MenuType<JukeboxMenu>> JUKEBOX_MENU = ObjectRegistries.registerMenu(Constants.vanilla("jukebox_menu"), JukeboxMenu::new);


    public static void init() {}
}
