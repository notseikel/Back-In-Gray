package com.seikel.backingray.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import com.mojang.blaze3d.platform.NativeImage;
import com.seikel.backingray.texture.TextureReader;
import com.seikel.backingray.texture.TextureEditor;
import com.seikel.backingray.texture.BlockTextureManager;

import net.minecraft.resources.ResourceLocation;

import java.io.IOException;

public class BackInGrayClient implements ClientModInitializer {
	private boolean textureApplied = false;
    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.level == null || textureApplied) {
                return;
            }
            ResourceLocation fileId =
                ResourceLocation.fromNamespaceAndPath(
                    "minecraft",
                    "textures/block/oak_planks.png"
                );
			
			ResourceLocation spriteId = 
				ResourceLocation.fromNamespaceAndPath("minecraft", 
				"block/oak_planks"
			);

            try (NativeImage image =
                    TextureReader.readTexture(fileId)) {

                TextureEditor.paintTest(image);
				
				BlockTextureManager.applyTexture(spriteId, image);
				System.out.println("Textura personalizada aplicada");
            } catch (IOException e) {

                e.printStackTrace();

            }
        });
    }
}
