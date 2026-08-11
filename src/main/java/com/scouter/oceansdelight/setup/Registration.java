package com.scouter.oceansdelight.setup;

import com.mojang.logging.LogUtils;
import com.scouter.oceansdelight.advancement.DolphinFedTrigger;
import com.scouter.oceansdelight.blocks.ODBlocks;
import com.scouter.oceansdelight.creativetabs.ODTabs;
import com.scouter.oceansdelight.items.ODItems;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import org.slf4j.Logger;

import static com.scouter.oceansdelight.OceansDelight.prefix;


public class Registration {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DolphinFedTrigger DOLPHIN_FED = Registry.register(BuiltInRegistries.TRIGGER_TYPES, prefix("dolphin_fed"), new DolphinFedTrigger());

    public static void init(){

        ODItems.ITEMS();
        ODBlocks.BLOCKS();
        ODTabs.TABS();


    }

}
