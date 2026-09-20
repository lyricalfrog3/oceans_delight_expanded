package com.scouter.oceansdelight.blocks;

import com.scouter.oceansdelight.OceansDelight;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function;

import static com.scouter.oceansdelight.OceansDelight.prefix;

public class ODBlocks {
    public static final Logger LOGGER = LoggerFactory.getLogger("oceansdelight");
    public static final Block GUARDIAN_SOUP = registerBlock("guardian_soup", GuardianSoupBlock::new);

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> factory) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, prefix(name));
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                .setId(key)
                .strength(0.5F, 6.0F)
                .noOcclusion()
                .sound(SoundType.LANTERN);
        return Registry.register(BuiltInRegistries.BLOCK, key, factory.apply(properties));
    }

    public static void BLOCKS(){
        LOGGER.info("Registering Blocks for " + OceansDelight.MODID);
    }
}
