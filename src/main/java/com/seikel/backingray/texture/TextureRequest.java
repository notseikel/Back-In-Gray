package com.seikel.backingray.texture;

import net.minecraft.resources.ResourceLocation;

public class TextureRequest {

    private static ResourceLocation pendingBlock;

    public static synchronized void request(ResourceLocation blockId) {
        pendingBlock = blockId;
    }

    public static synchronized ResourceLocation takeRequest() {

        ResourceLocation blockId = pendingBlock;

        pendingBlock = null;

        return blockId;
    }
}