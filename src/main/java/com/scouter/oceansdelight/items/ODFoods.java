package com.scouter.oceansdelight.items;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModEffects;

public class ODFoods {

    public static final int BRIEF_DURATION = 600;    // 30 seconds
    public static final int SHORT_DURATION = 1200;    // 1 minute
    public static final int MEDIUM_DURATION = 3600;    // 3 minutes
    public static final int LONG_DURATION = 6000;    // 5 minutes

    public static final FoodProperties TENTACLES = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .build();
    public static final Consumable TENTACLES_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties CUT_TENTACLES = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .build();

    public static final FoodProperties SQUID_RINGS = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.5F)
            .build();

    public static final FoodProperties TENTACLE_ON_A_STICK = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .build();

    public static final FoodProperties BAKED_TENTACLE_ON_A_STICK = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.6F)
            .build();

    public static final FoodProperties STUFFED_SQUID = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.2F)
            .build();
    public static final Consumable STUFFED_SQUID_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties COOKED_STUFFED_SQUID = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.3F)
            .build();
    public static final Consumable COOKED_STUFFED_SQUID_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, SHORT_DURATION, 0), 1.0F))
            .build();


    public static final FoodProperties GUARDIAN_TAIL = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.2F)
            .build();

    public static final FoodProperties COOKED_GUARDIAN_TAIL = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.4F)
            .build();

    public static final FoodProperties BOWL_OF_GUARDIAN_SOUP = new FoodProperties.Builder()
            .nutrition(15)
            .saturationModifier(0.8F)
            .build();
    public static final Consumable BOWL_OF_GUARDIAN_SOUP_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties ELDER_GUARDIAN_SLAB = new FoodProperties.Builder()
            .nutrition(9)
            .saturationModifier(0.4F)
            .build();

    public static final FoodProperties ELDER_GUARDIAN_SLICE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .build();
    public static final Consumable ELDER_GUARDIAN_SLICE_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.MINING_FATIGUE, 3000, 0), 0.5F))
            .build();

    public static final FoodProperties COOKED_ELDER_GUARDIAN_SLICE = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.3F)
            .build();
    public static final Consumable COOKED_ELDER_GUARDIAN_SLICE_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8F)
            .build();

    public static final FoodProperties ELDER_GUARDIAN_ROLL = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();

    public static final FoodProperties CABBAGE_WRAPPED_ELDER_GUARDIAN = new FoodProperties.Builder()
            .nutrition(15)
            .saturationModifier(1F)
            .build();
    public static final Consumable CABBAGE_WRAPPED_ELDER_GUARDIAN_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties BRAISED_SEA_PICKLE = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.5F)
            .build();

    public static final FoodProperties STUFFED_COD = new FoodProperties.Builder()
            .nutrition(3)
            .saturationModifier(0.2F)
            .build();

    public static final FoodProperties KELP_CRUSTED_COD = new FoodProperties.Builder()
            .nutrition(5)
            .saturationModifier(0.6F)
            .build();

    public static final FoodProperties COOKED_STUFFED_COD = new FoodProperties.Builder()
            .nutrition(6)
            .saturationModifier(0.8F)
            .build();
    public static final Consumable COOKED_STUFFED_COD_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties HONEY_FRIED_KELP = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.1F)
            .alwaysEdible()
            .build();
    public static final Consumable HONEY_FRIED_KELP_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8F)
            .build();

    public static final FoodProperties SEAGRASS_SALAD = new FoodProperties.Builder()
            .nutrition(2)
            .saturationModifier(0.4F)
            .build();

    public static final FoodProperties FUGU_SLICE = new FoodProperties.Builder()
            .nutrition(1)
            .saturationModifier(0.1F)
            .build();
    public static final Consumable FUGU_SLICE_CONSUMABLE = Consumables.defaultFood()
            .consumeSeconds(0.8F)
            .build();

    public static final FoodProperties FUGU_ROLL = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();

    public static final FoodProperties SQUID_INK_PASTA = new FoodProperties.Builder()
            .nutrition(8)
            .saturationModifier(0.7F)
            .build();
    public static final Consumable SQUID_INK_PASTA_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties FISH_AND_CHIPS = new FoodProperties.Builder()
            .nutrition(10)
            .saturationModifier(0.8F)
            .build();
    public static final Consumable FISH_AND_CHIPS_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F))
            .build();

    public static final FoodProperties TURTLE_EGG_OMELETTE = new FoodProperties.Builder()
            .nutrition(7)
            .saturationModifier(0.6F)
            .build();
    public static final Consumable TURTLE_EGG_OMELETTE_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0), 1.0F))
            .build();
}
