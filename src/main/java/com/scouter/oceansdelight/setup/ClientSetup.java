package com.scouter.oceansdelight.setup;

import com.scouter.oceansdelight.blocks.ODBlocks;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;

public class ClientSetup implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        RenderLayerRegistration();
    }


    public static void RenderLayerRegistration(){
        BlockRenderLayerMap.putBlock(ODBlocks.GUARDIAN_SOUP, ChunkSectionLayer.CUTOUT);
    }
    public static void init(){

    }
}
