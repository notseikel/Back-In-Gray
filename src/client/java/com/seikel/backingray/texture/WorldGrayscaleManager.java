package com.seikel.backingray.texture;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;

public class WorldGrayscaleManager {

    private static final String[] BLOCK_TEXTURES = {
        "stone",
        "cobblestone",
        "dirt",
        "oak_planks"
    };

    public static void applyGrayscale() {
        updateTextures(true);
    }

    public static void restoreTextures() {
        updateTextures(false);
    }

    private static void updateTextures(boolean grayscale) {

        for (String texture : BLOCK_TEXTURES) {

            ResourceLocation fileId =
                ResourceLocation.fromNamespaceAndPath(
                    "minecraft", "textures/block/" + texture + ".png"
                );

            ResourceLocation spriteId =
                ResourceLocation.fromNamespaceAndPath(
                    "minecraft", "block/" + texture
                );

            try (NativeImage image =
                    TextureReader.readTexture(fileId)) {

                if (grayscale) {
                    TextureEditor.makeGrayscale(image);
                }

                BlockTextureManager.applyTexture(
                    spriteId, image
                );

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
