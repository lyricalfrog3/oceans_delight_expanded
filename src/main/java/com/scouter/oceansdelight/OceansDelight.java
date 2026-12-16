package com.scouter.oceansdelight;
import com.scouter.oceansdelight.items.DolphinTreatItem;
import com.scouter.oceansdelight.items.ODItems;
import com.scouter.oceansdelight.setup.Registration;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.fabricmc.fabric.api.loot.v2.LootTableSource;
import net.minecraft.advancements.critereon.EntityEquipmentPredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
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


    public static ResourceLocation prefix(String name) {
        return new ResourceLocation(MODID, name.toLowerCase(Locale.ROOT));
    }

    public static void registerLootTable() {
        LootTableEvents.MODIFY.register((resourceManager, lootDataManager, key, builder, source) -> scavengingLoot(key, builder, source));
    }

    public static void registerFishingLoot() {
        // Only the fish sub-table is replaced: the vanilla root table keeps its junk and
        // treasure pools (and Luck of the Sea), tentacles simply join the fish roll.
        LootTableEvents.REPLACE.register((resourceManager, lootDataManager, key, table, source) -> {
            if (key.equals(BuiltInLootTables.FISHING_FISH)) {
                return LootTable.lootTable()
                        .setParamSet(LootContextParamSets.FISHING)
                        .setRandomSequence(key)
                        .withPool(LootPool.lootPool()
                                .add(LootItem.lootTableItem(Items.COD).setWeight(60))
                                .add(LootItem.lootTableItem(Items.SALMON).setWeight(25))
                                .add(LootItem.lootTableItem(Items.PUFFERFISH).setWeight(13))
                                .add(LootItem.lootTableItem(Items.TROPICAL_FISH).setWeight(2))
                                .add(LootItem.lootTableItem(ODItems.TENTACLES).setWeight(14)))
                        .build();
            }
            return null;
        });
    }

    private static void scavengingLoot(ResourceLocation key, LootTable.Builder tableBuilder, LootTableSource source) {

        if (key.equals(EntityType.SQUID.getDefaultLootTable()) || key.equals(EntityType.GLOW_SQUID.getDefaultLootTable())) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.TENTACLES)
                    .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModTags.KNIVES).build()).build()
                    )))));
        }

        if (key.equals(EntityType.ELDER_GUARDIAN.getDefaultLootTable()) ) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.ELDER_GUARDIAN_SLAB)
                    .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.KILLER, EntityPredicate.Builder.entity().equipment(
                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModTags.KNIVES).build()).build()
                    )))));
        }

        if (key.equals(EntityType.GUARDIAN.getDefaultLootTable()) ) {
            tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(ODItems.GUARDIAN)));
        }

    }
}
