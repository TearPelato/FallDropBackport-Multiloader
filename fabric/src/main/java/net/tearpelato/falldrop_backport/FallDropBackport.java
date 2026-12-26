package net.tearpelato.falldrop_backport;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.tearpelato.craftcorelib.api.registry.ObjectRegistries;
import net.tearpelato.falldrop_backport.entity.world.level.entities.zombie.Frostbite;
import net.tearpelato.falldrop_backport.fabric.init.*;
import net.tearpelato.falldrop_backport.init.*;
import terrablender.api.TerraBlenderApi;

public class FallDropBackport implements ModInitializer, TerraBlenderApi {

    @Override
    public void onInitialize() {
        ModCreativeTabs.init();
        ModSounds.init();
        ModEntities.init();
        ModItems.init();
        ModBlocks.init();

        ModParticleTypes.init();
        ModTrunkPlacerTypes.init();
        ModFoliagePlacerTypes.init();
        ModEntities.init();
        ModBlockEntities.init();
        ModStats.init();

        ModMapDecorationTypes.init();
        ModTreeDecoratorType.init();
        ModEntityDataSerializer.init();
        ModFeatures.init();
        ModMaterialConditions.init();
        ModMenuTypes.init();
        ModMobEffects.init();
        ModPotions.init();

        ObjectRegistries.createAll(Constants.NAMESPACE);


        ModFlammableBlocks.init();
        ModStrippableBlocks.init();
        ModFuels.init();
        ModPotionsRecipes.init();
        ModLootTableModifiers.init();
        FabricDefaultAttributeRegistry.register(ModEntities.FROSTBITE.get(), Frostbite.createAttributes());
    }

    @Override
    public void onTerraBlenderInitialized() {

        ModBiomes.registerBiomes();
    }
}
