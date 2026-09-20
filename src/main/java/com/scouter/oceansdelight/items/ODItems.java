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



    public static final Item TENTACLES = registerItem("tentacles", props -> new Item(props
            .food(ODFoods.TENTACLES, ODFoods.TENTACLES_CONSUMABLE)));

    public static final Item CUT_TENTACLES = registerItem("cut_tentacles", props -> new Item(props
            .food(ODFoods.CUT_TENTACLES)));

    public static final Item SQUID_RINGS = registerItem("squid_rings", props -> new Item(props
            .food(ODFoods.SQUID_RINGS).craftRemainder(Items.BOWL)));

    public static final Item TENTACLE_ON_A_STICK = registerItem("tentacle_on_a_stick", props -> new Item(props
            .food(ODFoods.TENTACLE_ON_A_STICK)));

    public static final Item BAKED_TENTACLE_ON_A_STICK = registerItem("baked_tentacle_on_a_stick", props -> new Item(props
            .food(ODFoods.BAKED_TENTACLE_ON_A_STICK)));

    public static final Item STUFFED_SQUID = registerItem("stuffed_squid", props -> new Item(props
            .food(ODFoods.STUFFED_SQUID, ODFoods.STUFFED_SQUID_CONSUMABLE)));

    public static final Item COOKED_STUFFED_SQUID = registerItem("cooked_stuffed_squid", props -> new Item(props
            .food(ODFoods.COOKED_STUFFED_SQUID, ODFoods.COOKED_STUFFED_SQUID_CONSUMABLE)));

    public static final Item GUARDIAN = registerItem("guardian", Item::new);
    public static final Item BOWL_OF_GUARDIAN_SOUP = registerItem("bowl_of_guardian_soup", props -> new Item(props
            .food(ODFoods.BOWL_OF_GUARDIAN_SOUP, ODFoods.BOWL_OF_GUARDIAN_SOUP_CONSUMABLE).craftRemainder(Items.BOWL)));
    public static final Item GUARDIAN_SOUP = registerBlockItem("guardian_soup", ODBlocks.GUARDIAN_SOUP);
    public static final Item GUARDIAN_TAIL = registerItem("guardian_tail", props -> new Item(props
            .food(ODFoods.GUARDIAN_TAIL)));

    public static final Item COOKED_GUARDIAN_TAIL = registerItem("cooked_guardian_tail", props -> new Item(props
            .food(ODFoods.COOKED_GUARDIAN_TAIL)));

    public static final Item ELDER_GUARDIAN_SLAB = registerItem("elder_guardian_slab", props -> new Item(props
            .food(ODFoods.ELDER_GUARDIAN_SLAB)));

    public static final Item ELDER_GUARDIAN_SLICE = registerItem("elder_guardian_slice", props -> new Item(props
            .food(ODFoods.ELDER_GUARDIAN_SLICE, ODFoods.ELDER_GUARDIAN_SLICE_CONSUMABLE)));

    public static final Item COOKED_ELDER_GUARDIAN_SLICE = registerItem("cooked_elder_guardian_slice", props -> new Item(props
            .food(ODFoods.COOKED_ELDER_GUARDIAN_SLICE, ODFoods.FAST_FOOD_CONSUMABLE)));

    public static final Item ELDER_GUARDIAN_ROLL = registerItem("elder_guardian_roll", props -> new Item(props
            .food(ODFoods.ELDER_GUARDIAN_ROLL)));

    public static final Item CABBAGE_WRAPPED_ELDER_GUARDIAN = registerItem("cabbage_wrapped_elder_guardian", props -> new Item(props
            .food(ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN, ODFoods.CABBAGE_WRAPPED_ELDER_GUARDIAN_CONSUMABLE)));

    public static final Item FUGU_SLICE = registerItem("fugu_slice", props -> new Item(props
            .food(ODFoods.FUGU_SLICE, ODFoods.FAST_FOOD_CONSUMABLE)));

    public static final Item FUGU_ROLL = registerItem("fugu_roll", props -> new Item(props
            .food(ODFoods.FUGU_ROLL)));

    public static final Item BRAISED_SEA_PICKLE = registerItem("braised_sea_pickle", props -> new Item(props
            .food(ODFoods.BRAISED_SEA_PICKLE).craftRemainder(Items.BOWL)));

    public static final Item STUFFED_COD = registerItem("stuffed_cod", props -> new Item(props
            .food(ODFoods.STUFFED_COD)));

    public static final Item KELP_ENCRUSTED_COD = registerItem("kelp_encrusted_cod", props -> new Item(props
            .food(ODFoods.KELP_CRUSTED_COD)));

    public static final Item COOKED_STUFFED_COD = registerItem("cooked_stuffed_cod", props -> new Item(props
            .food(ODFoods.COOKED_STUFFED_COD, ODFoods.COOKED_STUFFED_COD_CONSUMABLE)));

    public static final Item HONEY_FRIED_KELP = registerItem("honey_fried_kelp", props -> new Item(props
            .food(ODFoods.HONEY_FRIED_KELP, ODFoods.FAST_FOOD_CONSUMABLE)));

    public static final Item SEAGRASS_SALAD = registerItem("seagrass_salad", props -> new Item(props
            .food(ODFoods.SEAGRASS_SALAD).craftRemainder(Items.BOWL)));

    public static final Item DOLPHIN_TREAT = registerItem("dolphin_treat", DolphinTreatItem::new);

    public static final Item SALT = registerItem("salt", Item::new);

    public static final Item FISH_AND_CHIPS = registerItem("fish_and_chips", props -> new Item(props
            .food(ODFoods.FISH_AND_CHIPS, ODFoods.FISH_AND_CHIPS_CONSUMABLE)));

    public static final Item TURTLE_EGG_OMELETTE = registerItem("turtle_egg_omelette", props -> new Item(props
            .food(ODFoods.TURTLE_EGG_OMELETTE, ODFoods.TURTLE_EGG_OMELETTE_CONSUMABLE)));

    private static Item registerItem(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, prefix(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    private static Item registerBlockItem(String name, Block block) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, prefix(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new BlockItem(block, new Item.Properties().setId(key)));
    }

    public static void ITEMS(){
        LOGGER.info("Registering Items for " + OceansDelight.MODID);
    }
}
