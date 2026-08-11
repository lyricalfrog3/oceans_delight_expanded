package com.scouter.oceansdelight;
import com.scouter.oceansdelight.items.DolphinTreatItem;
import com.scouter.oceansdelight.items.ODItems;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableSource;
import com.scouter.oceansdelight.setup.Registration;
import net.fabricmc.api.ModInitializer;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.predicates.entity.EntityEquipmentPredicate;
import net.minecraft.advancements.predicates.entity.EntityPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.Locale;

public class OceansDelight implements ModInitializer {
    public static final String MODID = "oceansdelight";
    public static final Logger LOGGER = LoggerFactory.getLogger("oceansdelight");

    @Override
    public void onInitialize() {
        Registration.init();
        DolphinTreatItem.init();
        this.registerLootTable();
        this.registerFishingLoot();
    }


    public static Identifier prefix(String name) {
        return Identifier.fromNamespaceAndPath(MODID, name.toLowerCase(Locale.ROOT));
    }

    public static void registerLootTable() {
        LootTableEvents.MODIFY.register(OceansDelight::modifyTable);
    }

    private static final Identifier FISHING_FISH_LOOT = Identifier.fromNamespaceAndPath("minecraft", "gameplay/fishing/fish");

    public static void registerFishingLoot() {
        LootTableEvents.MODIFY_DROPS.register((holder, context, drops) -> {
            if (holder.is(FISHING_FISH_LOOT) && !drops.isEmpty() && context.getRandom().nextFloat() < 0.12F) {
                drops.set(0, new ItemStack(ODItems.TENTACLES));
            }
        });
    }

    private static void modifyTable(ResourceKey<LootTable> key, LootTable.Builder tableBuilder, LootTableSource source, HolderLookup.Provider registries) {
        scavengingLoot(key, tableBuilder, source, registries);
    }

    private static void scavengingLoot(ResourceKey<LootTable> key, LootTable.Builder tableBuilder, LootTableSource source, HolderLookup.Provider registries) {

        if (key == EntityTypes.SQUID.getDefaultLootTable().orElse(null) || key == EntityTypes.GLOW_SQUID.getDefaultLootTable().orElse(null)) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.TENTACLES)
                    .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(registries.lookupOrThrow(Registries.ITEM), ModTags.Items.KNIVES))
                    )))));
        }

        if (key == EntityTypes.ELDER_GUARDIAN.getDefaultLootTable().orElse(null) ) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.ELDER_GUARDIAN_SLAB)
                    .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(registries.lookupOrThrow(Registries.ITEM), ModTags.Items.KNIVES))
                    )))));
        }

        if (key == EntityTypes.GUARDIAN.getDefaultLootTable().orElse(null) ) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.GUARDIAN)));
        }

    }
}
