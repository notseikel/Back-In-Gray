package com.seikel.backingray.client;

import net.fabricmc.api.ClientModInitializer;
import com.mojang.blaze3d.platform.NativeImage;
import com.seikel.backingray.texture.TextureReader;
import com.seikel.backingray.texture.TextureEditor;
import net.minecraft.resources.ResourceLocation;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import java.nio.file.Path;
import java.io.IOException;

public class BackInGrayClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ClientLifecycleEvents.CLIENT_STARTED.register(client -> {

            ResourceLocation textureId =
                ResourceLocation.fromNamespaceAndPath(
                    "minecraft",
                    "textures/block/oak_planks.png"
                );

            try (NativeImage image =
                    TextureReader.readTexture(textureId)) {

                System.out.println("Ancho: " + image.getWidth());
                System.out.println("Alto: " + image.getHeight());

                TextureEditor.makeGrayscale(image);

                image.writeToFile(Path.of("gray_planks.png"));

                System.out.println("Textura gris creada!!!");

            } catch (IOException e) {

                e.printStackTrace();

            }
        });
    }
}
