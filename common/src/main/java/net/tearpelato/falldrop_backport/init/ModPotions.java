package net.tearpelato.falldrop_backport.init;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.tearpelato.craftcorelib.api.registry.HolderRegistry;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.falldrop_backport.Constants;

public class ModPotions {

    public static final HolderRegistry<Potion> FREEZING = ObjectRegistries.registerPotion(Constants.vanilla("freezing"),
            ()-> new Potion("freezing", new MobEffectInstance(ModMobEffects.FREEZING.holder(), 900)));

    public static final ObjectRegistries<Potion> LONG_FREEZING = ObjectRegistries.registerPotion(Constants.vanilla("long_freezing"),
            ()-> new Potion("long_freezing", new MobEffectInstance(ModMobEffects.FREEZING.holder(), 1800)));



    public static void init() {}
}
