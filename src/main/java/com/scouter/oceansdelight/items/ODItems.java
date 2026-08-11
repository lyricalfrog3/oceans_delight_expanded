package com.scouter.oceansdelight.items;


import com.scouter.oceansdelight.OceansDelight;
import com.scouter.oceansdelight.blocks.ODBlocks;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function;

import static com.scouter.oceansdelight.OceansDelight.prefix;


public class ODItems {
    public static final Logger LOGGER = LoggerFactory.getLogger("oceansdelight");

    public static final Item TENTACLES = registerItem("tentacles", new Item.Properties()
            .food(ODFoods.TENTACLES, ODFoods.TENTACLES_CONSUMABLE));

    public static final Item CUT_TENTACLES = registerItem("cut_tentacles", new Item.Properties()
            .food(ODFoods.CUT_TENTACLES));

    public static final Item SQUID_RINGS = registerItem("squid_rings", new Item.Properties()
            .food(ODFoods.SQUID_RINGS).craftRemainder(Items.BOWL));

    public static final Item TENTACLE_ON_A_STICK = registerItem("tentacle_on_a_stick", new Item.Properties()
            .food(ODFoods.TENTACLE_ON_A_STICK));

    public static final Item BAKED_TENTACLE_ON_A_STICK = registerItem("baked_tentacle_on_a_stick", new Item.Properties()
            .food(ODFoods.BAKED_TENTACLE_ON_A_STICK));

    public static final Item STUFFED_SQUID = registerItem("stuffed_squid", new Item.Properties()
            .food(ODFoods.STUFFED_SQUID, ODFoods.STUFFED_SQUID_CONSUMABLE));

    public static final Item COOKED_STUFFED_SQUID = registerItem("cooked_stuffed_squid", new Item.Properties()
            .food(ODFoods.COOKED_STUFFED_SQUID, ODFoods.COOKED_STUFFED_SQUID_CONSUMABLE));

    public static final Item GUARDIAN = registerItem("guardian", new Item.Properties());
    public static final Item BOWL_OF_GUARDIAN_SOUP = registerItem("bowl_of_guardian_soup", new Item.Properties().craftRemainder(Items.BOWL)
            .food(ODFoods.BOWL_OF_GUARDIAN_SOUP, ODFoods.BOWL_OF_GUARDIAN_SOUP_CONSUMABLE));
    public static final Item GUARDIAN_SOUP = registerBlockItem(ODBlocks.GUARDIAN_SOUP);
    public static final Item GUARDIAN_TAIL = registerItem("guardian_tail", new Item.Properties()
            .food(ODFoods.GUARDIAN_TAIL));

    public static final Item COOKED_GUARDIAN_TAIL = registerItem("cooked_guardian_tail", new Item.Properties()
            .food(ODFoods.COOKED_GUARDIAN_TAIL));

    public static final Item ELDER_GUARDIAN_SLAB = registerItem("elder_guardian_slab", new Item.Properties()
            .food(ODFoods.ELDER_GUARDIAN_SLAB));

    public static final Item ELDER_GUARDIAN_SLICE = registerItem("elder_guardian_slice", new Item.Properties()
            .food(ODFoods.ELDER_GUARDIAN_SLICE, ODFoods.ELDER_GUARDIAN_SLICE_CONSUMABLE));

    public static final Item COOKED_ELDER_GUARDIAN_SLICE = registerItem("cooked_elder_guardian_slice", new Item.Properties()
            .food(ODFoods.COOKED_ELDER_GUARDIAN_SLICE, ODFoods.COOKED_ELDER_GUARDIAN_SLICE_CONSUMABLE));

    public static final Item ELDER_GUARDIAN_ROLL = registerItem("elder_guardian_roll", new Item.Properties()
            .food(ODFoods.ELDER_GUARDIAN_ROLL));

    public static final Item CABBAGE_WRAPPED_ELDER_GUARDIAN = registerItem("cabbage_wrapped_elder_guardian", new Item.Properties()
            .food(ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN, ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN_CONSUMABLE));

    public static final Item FUGU_SLICE = registerItem("fugu_slice", new Item.Properties()
            .food(ODFoods.FUGU_SLICE, ODFoods.FUGU_SLICE_CONSUMABLE));

    public static final Item FUGU_ROLL = registerItem("fugu_roll", new Item.Properties()
            .food(ODFoods.FUGU_ROLL));

    public static final Item BRAISED_SEA_PICKLE = registerItem("braised_sea_pickle", new Item.Properties()
            .food(ODFoods.BRAISED_SEA_PICKLE).craftRemainder(Items.BOWL));

    public static final Item STUFFED_COD = registerItem("stuffed_cod", new Item.Properties()
            .food(ODFoods.STUFFED_COD));

    public static final Item KELP_ENCRUSTED_COD = registerItem("kelp_encrusted_cod", new Item.Properties()
            .food(ODFoods.KELP_CRUSTED_COD));

    public static final Item COOKED_STUFFED_COD = registerItem("cooked_stuffed_cod", new Item.Properties()
            .food(ODFoods.COOKED_STUFFED_COD, ODFoods.COOKED_STUFFED_COD_CONSUMABLE));

    public static final Item HONEY_FRIED_KELP = registerItem("honey_fried_kelp", new Item.Properties()
            .food(ODFoods.HONEY_FRIED_KELP, ODFoods.HONEY_FRIED_KELP_CONSUMABLE));

    public static final Item SEAGRASS_SALAD = registerItem("seagrass_salad", new Item.Properties()
            .food(ODFoods.SEAGRASS_SALAD).craftRemainder(Items.BOWL));

    public static final Item DOLPHIN_TREAT = registerItem("dolphin_treat", DolphinTreatItem::new, new Item.Properties());

    public static final Item SALT = registerItem("salt", new Item.Properties());

    public static final Item SQUID_INK_PASTA = registerItem("squid_ink_pasta", new Item.Properties().craftRemainder(Items.BOWL)
            .food(ODFoods.SQUID_INK_PASTA, ODFoods.SQUID_INK_PASTA_CONSUMABLE));

    public static final Item FISH_AND_CHIPS = registerItem("fish_and_chips", new Item.Properties()
            .food(ODFoods.FISH_AND_CHIPS, ODFoods.FISH_AND_CHIPS_CONSUMABLE));

    public static final Item TURTLE_EGG_OMELETTE = registerItem("turtle_egg_omelette", new Item.Properties()
            .food(ODFoods.TURTLE_EGG_OMELETTE, ODFoods.TURTLE_EGG_OMELETTE_CONSUMABLE));

    private static Item registerItem(String name, Item.Properties properties) {
        return registerItem(name, Item::new, properties);
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> factory, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, prefix(name));
        properties.setId(key);
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(properties));
    }

    private static Item registerBlockItem(Block block){
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, prefix(block.getDescriptionId().replace("block.oceansdelight.", "")));
        Item.Properties properties = new Item.Properties().useBlockDescriptionPrefix();
        properties.setId(key);
        return Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, properties));
    }
    public static void ITEMS(){
        LOGGER.info("Registering Items for " + OceansDelight.MODID);
    }
}
