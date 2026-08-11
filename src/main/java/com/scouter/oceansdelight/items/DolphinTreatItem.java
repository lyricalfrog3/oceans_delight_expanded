package com.scouter.oceansdelight.items;

import com.scouter.oceansdelight.setup.Registration;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.dolphin.Dolphin;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.server.level.ServerPlayer;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.function.Consumer;

public class DolphinTreatItem extends Item {
    public static final List<MobEffectInstance> EFFECTS = List.of(
            new MobEffectInstance(MobEffects.SPEED, 600, 1),
            new MobEffectInstance(MobEffects.REGENERATION, 200, 0));

    public DolphinTreatItem(Properties properties) {
        super(properties);
    }

    public static void init() {
        UseEntityCallback.EVENT.register(DolphinTreatItem::onDolphinFed);
    }

    private static InteractionResult onDolphinFed(Player player, Level level, InteractionHand hand, Entity target, @Nullable EntityHitResult entityHitResult) {
        if (player.isSpectator()) {
            return InteractionResult.PASS;
        }

        ItemStack itemStack = player.getItemInHand(hand);

        if (target instanceof Dolphin dolphin && dolphin.isAlive() && itemStack.is(ODItems.DOLPHIN_TREAT)) {
            for (MobEffectInstance effect : EFFECTS) {
                dolphin.addEffect(new MobEffectInstance(effect));
            }
            level.playSound(null, target.blockPosition(), SoundEvents.GENERIC_EAT.value(), SoundSource.PLAYERS, 0.8F, 0.8F);

            for (int i = 0; i < 5; ++i) {
                level.addParticle(ParticleTypes.HAPPY_VILLAGER, dolphin.getRandomX(1.0D), dolphin.getRandomY() + 0.5D, dolphin.getRandomZ(1.0D),
                        level.getRandom().nextGaussian() * 0.02D, level.getRandom().nextGaussian() * 0.02D, level.getRandom().nextGaussian() * 0.02D);
            }

            if (!player.getAbilities().instabuild) {
                itemStack.shrink(1);
            }

            if (player instanceof ServerPlayer serverPlayer) {
                Registration.DOLPHIN_FED.trigger(serverPlayer);
            }

            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay tooltipDisplay, Consumer<Component> tooltipAdder, TooltipFlag flag) {
        tooltipAdder.accept(Component.translatable("oceansdelight.tooltip.dolphin_treat.when_fed").withStyle(ChatFormatting.GRAY));

        for (MobEffectInstance effectInstance : EFFECTS) {
            MutableComponent effectDescription = Component.literal(" ");
            effectDescription.append(Component.translatable(effectInstance.getDescriptionId()));

            if (effectInstance.getAmplifier() > 0) {
                effectDescription.append(" ").append(Component.translatable("potion.potency." + effectInstance.getAmplifier()));
            }

            if (effectInstance.getDuration() > 20) {
                effectDescription.append(" (").append(MobEffectUtil.formatDuration(effectInstance, 1.0F, context.tickRate())).append(")");
            }

            tooltipAdder.accept(effectDescription.withStyle(ChatFormatting.DARK_PURPLE));
        }
    }
}
