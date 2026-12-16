package com.scouter.oceansdelight.blocks;

import com.scouter.oceansdelight.OceansDelight;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.scouter.oceansdelight.OceansDelight.prefix;

public class ODBlocks {
    public static final Logger LOGGER = LoggerFactory.getLogger("oceansdelight");
    public static final Block GUARDIAN_SOUP = registerBlock("guardian_soup",
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .strength(0.5F, 6.0F).noOcclusion()
                    .sound(BlockSoundSets.LANTERN));

    private static Block registerBlock(String name, BlockBehaviour.Properties properties){
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, prefix(name));
        properties.setId(key);
        return Registry.register(BuiltInRegistries.BLOCK, key, new GuardianSoupBlock(properties));
    }

    public static void BLOCKS(){
        LOGGER.info("Registering Blocks for " + OceansDelight.MODID);
    }
}
