package com.seikel.backingray.texture;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;
import java.io.InputStream;

public class TextureReader {
    public static NativeImage readTexture(
        ResourceLocation textureId
    ) throws IOException{
        try (InputStream stream = Minecraft.getInstance().getResourceManager().open(textureId)){
            return NativeImage.read(stream);
        }
    }
}
