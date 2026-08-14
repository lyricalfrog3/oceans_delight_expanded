package com.scouter.oceansdelight.setup;

import com.mojang.logging.LogUtils;
import com.scouter.oceansdelight.advancement.DolphinFedTrigger;
import com.scouter.oceansdelight.blocks.ODBlocks;
import com.scouter.oceansdelight.creativetabs.ODTabs;
import com.scouter.oceansdelight.items.ODItems;
import net.minecraft.advancements.CriteriaTriggers;
import org.slf4j.Logger;


public class Registration {
    private static final Logger LOGGER = LogUtils.getLogger();

    public static final DolphinFedTrigger DOLPHIN_FED = CriteriaTriggers.register(new DolphinFedTrigger());

    public static void init(){

        ODItems.ITEMS();
        ODBlocks.BLOCKS();
        ODTabs.TABS();


    }

}
