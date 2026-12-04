package com.seikel.backingray.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import com.mojang.blaze3d.platform.NativeImage;
import com.seikel.backingray.texture.TextureReader;
import com.seikel.backingray.texture.TextureRequest;
import com.seikel.backingray.texture.TextureEditor;
import com.seikel.backingray.texture.BlockTextureManager;

import net.minecraft.resources.ResourceLocation;

import java.io.IOException;

public class BackInGrayClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
			if (client.level == null) {
                TextureRequest.takeRequest();
                return;
            }

			ResourceLocation blockId = TextureRequest.takeRequest();
			if (blockId == null) {
                return;
            }
            ResourceLocation fileId =
                ResourceLocation.fromNamespaceAndPath(
                    blockId.getNamespace(),
                    "textures/block/" + blockId.getPath() + ".png"
                );
			
			ResourceLocation spriteId =
                ResourceLocation.fromNamespaceAndPath(
                    blockId.getNamespace(),
                    "block/" + blockId.getPath()
                );

            try (NativeImage image =
                    TextureReader.readTexture(fileId)) {

                TextureEditor.paintTest(image);
				
				BlockTextureManager.applyTexture(spriteId, image);
            } catch (IOException e) {

                e.printStackTrace();

            }
        });
    }
}
