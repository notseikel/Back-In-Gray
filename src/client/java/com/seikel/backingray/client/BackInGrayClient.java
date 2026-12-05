package com.seikel.backingray.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import com.seikel.backingray.texture.TextureRequest;
import com.seikel.backingray.texture.WorldGrayscaleManager;
import com.seikel.backingray.screen.TextureEditorScreen;

import net.minecraft.resources.ResourceLocation;

public class BackInGrayClient implements ClientModInitializer {
    
    private boolean worldInitialized = false;
    
    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            if (client.level == null) {
                if(worldInitialized){
                    WorldGrayscaleManager.restoreTextures();
                    worldInitialized = false;
                }
                TextureRequest.takeRequest();

                return;
            }
            if (!worldInitialized){
                WorldGrayscaleManager.applyGrayscale();
                worldInitialized = true;
            }
            
            ResourceLocation blockId =
                TextureRequest.takeRequest();

            if (blockId == null) {
                return;
            }

            if (client.screen == null) {
                client.setScreen(
                    new TextureEditorScreen(blockId)
                );
            }
        });
    }
}