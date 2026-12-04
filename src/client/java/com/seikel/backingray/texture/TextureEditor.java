package com.seikel.backingray.texture;

import com.mojang.blaze3d.platform.NativeImage;

public class TextureEditor {
    public static void makeGrayscale(NativeImage image) {
        for (int y=0; y<image.getHeight(); y++){
            for( int x=0; x<image.getWidth(); x++){
                int pixel = image.getPixelRGBA(x, y);
                int red = pixel & 255;
                int green = (pixel >> 8) & 255;
                int blue = (pixel >> 16) & 255;
                int alpha = (pixel >>> 24) & 255;

                int gray = (int) (
                    red * 0.299 +
                    green * 0.587 +
                    blue * 0.114
                );

                 int newPixel = (alpha << 24)
                    | (gray << 16)
                    | (gray << 8)
                    | gray;

                image.setPixelRGBA(x, y, newPixel);
            } 
        }
    }
    public static void paintTest(NativeImage image){
        for (int y=0; y<image.getHeight(); y++) {
            for (int x=0; x<image.getWidth(); x++) {
                if ((x / 4 + y / 4) % 2 == 0) {
                    image.setPixelRGBA(x, y, 0xFF00FF00);
                } else {
                    image.setPixelRGBA(x, y, 0xFF202020);
                }
            }
        }
    }
}
