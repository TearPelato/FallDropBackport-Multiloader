package net.tearpelato.falldrop_backport.init;

import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.SulfurCubeArchetype;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.enchantment.ConditionalEffect;
import net.minecraft.world.item.enchantment.LevelBasedValue;
import net.minecraft.world.item.enchantment.effects.ReplaceDisk;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.AllOfCondition;
import net.minecraft.world.level.storage.loot.predicates.InvertedLootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.tearpelato.falldrop_backport.Constants;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class ModArcheType {
    public static final ResourceKey<SulfurCubeArchetype> COLD = createKey("cold");

    public static void bootstrap(BootstrapContext<SulfurCubeArchetype> ctx) {
       // ctx.register(COLD, ModTags.Items.SULFUR_CUBE_ARCHETYPE_COLD,archetype(-0.5F, 0.1F, 0.05F, 0.01F), false, Optional.empty(), Optional.empty(), knockBackHitScale(0.6625F, 0.09F), soundSettings(SoundEvents.SULFUR_CUBE_FAST_SLIDING_HIT, SoundEvents.SULFUR_CUBE_FAST_SLIDING_HIT, 0.05F, 1.0F), List.of(new ConditionalEffect(new ReplaceDisk(LevelBasedValue.constant(3.0F), LevelBasedValue.constant(1.0F), new Vec3i(0, -1, 0), Optional.of(BlockPredicate.allOf(BlockPredicate.matchesTag(BlockTags.AIR), BlockPredicate.matchesBlocks(Blocks.WATER), BlockPredicate.matchesFluids(Fluids.WATER), BlockPredicate.unobstructed())), BlockStateProvider.simple(Blocks.FROSTED_ICE), Optional.of(GameEvent.BLOCK_PLACE)), Optional.of(Holder.direct(AllOfCondition.allOf(new LootItemCondition.Builder[]{LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(net.minecraft.advancements.predicates.entity.EntityFlagsPredicate.Builder.flags().setOnGround(true))), InvertedLootItemCondition.invert(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().vehicle(EntityPredicate.Builder.entity())))}).build())))));


    }









    private static Function<ResourceKey<SulfurCubeArchetype>, SulfurCubeArchetype.AttributeEntry> add(Holder<Attribute> attr, double amount) {
        return key -> new SulfurCubeArchetype.AttributeEntry(attr,
                new AttributeModifier(modifierId(key, "add", attr), amount, AttributeModifier.Operation.ADD_VALUE));
    }

    private static Function<ResourceKey<SulfurCubeArchetype>, SulfurCubeArchetype.AttributeEntry> multiply(Holder<Attribute> attr, double amount) {
        return key -> new SulfurCubeArchetype.AttributeEntry(attr,
                new AttributeModifier(modifierId(key, "mul", attr), amount - 1.0D,
                        AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));
    }

    private static Identifier modifierId(ResourceKey<SulfurCubeArchetype> key, String op, Holder<Attribute> attr) {
        return Identifier.fromNamespaceAndPath(key.identifier().getNamespace(),
                key.identifier().getPath() + "_" + op + "_" + attr.unwrapKey().orElseThrow().identifier().getPath());
    }

    private static List<Function<ResourceKey<SulfurCubeArchetype>, SulfurCubeArchetype.AttributeEntry>> archetype(
            float speed, float bounce, float friction, float drag) {
        return List.of(
                add(Attributes.KNOCKBACK_RESISTANCE, -speed),
                add(Attributes.EXPLOSION_KNOCKBACK_RESISTANCE, -speed),
                add(Attributes.BOUNCINESS, bounce),
                multiply(Attributes.FRICTION_MODIFIER, friction),
                multiply(Attributes.AIR_DRAG_MODIFIER, drag));
    }

    private static SulfurCubeArchetype.KnockbackModifiers knockBackHitScale(final float horizontalPower, final float verticalPower) {
        return new SulfurCubeArchetype.KnockbackModifiers(horizontalPower, verticalPower);
    }

    private static SulfurCubeArchetype.SoundSettings soundSettings(final Holder<SoundEvent> hitSound, final Holder<SoundEvent> pushSound, final float threshold, final float cooldown) {
        return new SulfurCubeArchetype.SoundSettings(hitSound, pushSound, threshold, cooldown);
    }

    public static ResourceKey<SulfurCubeArchetype> createKey(String id) {
        return ResourceKey.create(Registries.SULFUR_CUBE_ARCHETYPE,Constants.vanilla(id));
    }
}
