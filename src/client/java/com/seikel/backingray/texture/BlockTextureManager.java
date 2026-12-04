package com.seikel.backingray.texture;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;

public class BlockTextureManager {

    public static void applyTexture(
        ResourceLocation textureId,
        NativeImage image
    ) {

        Minecraft client = Minecraft.getInstance();

        TextureAtlas atlas = client.getModelManager()
            .getAtlas(ResourceLocation.fromNamespaceAndPath(
                "minecraft",
                "textures/atlas/blocks.png"
            ));

        TextureAtlasSprite sprite = atlas.getSprite(textureId);

        System.out.println("Textura solicitada: " + textureId);
        System.out.println("Sprite encontrado: " + sprite.contents().name());
        System.out.println("Atlas ID: " + atlas.getId());
        System.out.println("Posicion X: " + sprite.getX());
        System.out.println("Posicion Y: " + sprite.getY());

        if (!sprite.contents().name().equals(textureId)) {
            System.out.println("ERROR: Sprite incorrecto");
            return;
        }

        RenderSystem.bindTexture(atlas.getId());

        image.upload(
            0,
            sprite.getX(),
            sprite.getY(),
            0,
            0,
            image.getWidth(),
            image.getHeight(),
            false,
            false
        );

        System.out.println("Pixeles enviados al atlas");
    }
}
