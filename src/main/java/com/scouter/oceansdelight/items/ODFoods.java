package com.scouter.oceansdelight.items;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import vectorwing.farmersdelight.common.registry.ModEffects;

import java.util.List;

public class ODFoods {

    public static final int BRIEF_DURATION = 600;    // 30 seconds
    public static final int SHORT_DURATION = 1200;    // 1 minute
    public static final int MEDIUM_DURATION = 3600;    // 3 minutes
    public static final int LONG_DURATION = 6000;    // 5 minutes

    public static final Consumable DEFAULT_FOOD_CONSUMABLE = foodConsumable(1.6F, 1.0F, List.of());
    public static final Consumable FAST_FOOD_CONSUMABLE = foodConsumable(0.8F, 1.0F, List.of());

    public static final FoodProperties TENTACLES = food(3, 0.3F);
    public static final Consumable TENTACLES_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0)));

    public static final FoodProperties CUT_TENTACLES = food(1, 0.1F);

    public static final FoodProperties SQUID_RINGS = food(5, 0.5F);

    public static final FoodProperties TENTACLE_ON_A_STICK = food(3, 0.3F);

    public static final FoodProperties BAKED_TENTACLE_ON_A_STICK = food(6, 0.6F);

    public static final FoodProperties STUFFED_SQUID = food(5, 0.2F);
    public static final Consumable STUFFED_SQUID_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(MobEffects.BLINDNESS, BRIEF_DURATION, 0)));

    public static final FoodProperties COOKED_STUFFED_SQUID = food(8, 0.3F);
    public static final Consumable COOKED_STUFFED_SQUID_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, SHORT_DURATION, 0)));

    public static final FoodProperties GUARDIAN_TAIL = food(2, 0.2F);

    public static final FoodProperties COOKED_GUARDIAN_TAIL = food(6, 0.4F);

    public static final FoodProperties BOWL_OF_GUARDIAN_SOUP = food(15, 0.8F);
    public static final Consumable BOWL_OF_GUARDIAN_SOUP_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, MEDIUM_DURATION, 0)));

    public static final FoodProperties ELDER_GUARDIAN_SLAB = food(9, 0.4F);

    public static final FoodProperties ELDER_GUARDIAN_SLICE = food(1, 0.1F);
    public static final Consumable ELDER_GUARDIAN_SLICE_CONSUMABLE = foodConsumable(1.6F, 0.5F,
            List.of(new MobEffectInstance(MobEffects.MINING_FATIGUE, 3000, 0)));

    public static final FoodProperties COOKED_ELDER_GUARDIAN_SLICE = food(3, 0.3F);

    public static final FoodProperties ELDER_GUARDIAN_ROLL = food(7, 0.6F);

    public static final FoodProperties CABBAGE_WRAPPED_ELDER_GUARDIAN = food(15, 1.0F);
    public static final Consumable CABBAGE_WRAPPED_ELDER_GUARDIAN_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0)));

    public static final FoodProperties FUGU_SLICE = food(1, 0.1F);

    public static final FoodProperties FUGU_ROLL = food(7, 0.6F);

    public static final FoodProperties BRAISED_SEA_PICKLE = food(8, 0.5F);

    public static final FoodProperties STUFFED_COD = food(3, 0.2F);

    public static final FoodProperties KELP_CRUSTED_COD = food(5, 0.6F);

    public static final FoodProperties COOKED_STUFFED_COD = food(6, 0.8F);
    public static final Consumable COOKED_STUFFED_COD_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0)));

    public static final FoodProperties HONEY_FRIED_KELP = new FoodProperties.Builder()
            .nutrition(4)
            .saturationModifier(0.1F)
            .alwaysEdible()
            .build();

    public static final FoodProperties SEAGRASS_SALAD = food(2, 0.4F);

    public static final FoodProperties FISH_AND_CHIPS = food(10, 0.8F);
    public static final Consumable FISH_AND_CHIPS_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0)));

    public static final FoodProperties TURTLE_EGG_OMELETTE = food(7, 0.6F);
    public static final Consumable TURTLE_EGG_OMELETTE_CONSUMABLE = foodConsumable(1.6F, 1.0F,
            List.of(new MobEffectInstance(ModEffects.COMFORT, BRIEF_DURATION, 0)));

    private static FoodProperties food(int nutrition, float saturationModifier) {
        return new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturationModifier)
                .build();
    }

    private static Consumable foodConsumable(float consumeSeconds, float effectProbability, List<MobEffectInstance> effects) {
        Consumable.Builder builder = Consumable.builder()
                .consumeSeconds(consumeSeconds)
                .animation(ItemUseAnimation.EAT)
                .hasConsumeParticles(true);
        if (!effects.isEmpty()) {
            builder.onConsume(new ApplyStatusEffectsConsumeEffect(effects, effectProbability));
        }
        return builder.build();
    }
}
