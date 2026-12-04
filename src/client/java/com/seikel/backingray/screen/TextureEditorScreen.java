package com.seikel.backingray.screen;

import com.mojang.blaze3d.platform.NativeImage;
import com.seikel.backingray.texture.TextureReader;
import com.seikel.backingray.texture.TextureEditor;
import com.seikel.backingray.texture.BlockTextureManager;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.io.IOException;

public class TextureEditorScreen extends Screen {
    
    private final ResourceLocation blockId;

    private final int[] pixels = new int[256];
    private final int[] originalPixels = new int[256];

    private static final int TEXTURE_SIZE = 16;
    private static final int pixelSize = 8;
    private static final int CANVAS_SIZE = TEXTURE_SIZE * pixelSize;

    private int canvasX;
    private int canvasY;

    private int selectedColor = 0xFF00FF00;

    public TextureEditorScreen(ResourceLocation blockId){
        super(Component.literal("Color Restorer"));
        this.blockId = blockId;

        loadTexture();
    }
    private void loadTexture() {
    ResourceLocation fileId = ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(),
         "textures/block/" + blockId.getPath() + ".png");
    
    try (NativeImage image =TextureReader.readTexture(fileId)){
        TextureEditor.makeGrayscale(image);
        for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {

                    int pixel = image.getPixelRGBA(x, y);

                    pixels[y * 16 + x] = pixel;
                    originalPixels[y * 16 + x] = pixel;
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException(
                "No se pudo leer la textura", e
            );
        }
    }

    @Override
    protected void init() {

        canvasX = (width - CANVAS_SIZE) / 2;
        canvasY = (height - CANVAS_SIZE) / 2;

        addRenderableWidget(
            Button.builder(
                Component.literal("Restablecer"),
                button -> resetTexture()
            ).bounds(
                width / 2 - 102,
                canvasY + 140,
                100,
                20
            ).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Guardar"),
                button -> saveTexture()
            ).bounds(
                width / 2 + 2,
                canvasY + 140,
                100,
                20
            ).build()
        );
    }

    @Override
    public void render(
        GuiGraphics graphics,
        int mouseX,
        int mouseY,
        float partialTick
    ) {

        renderBackground(
            graphics, mouseX, mouseY, partialTick
        );

        graphics.drawCenteredString(
            font,
            "Color Restorer",
            width / 2,
            canvasY - 25,
            0xFFFFFF
        );

        for (int y = 0; y < 16; y++) {
            for (int x = 0; x < 16; x++) {

                int color = pixels[y * 16 + x];

                graphics.fill(
                    canvasX + x * pixelSize,
                    canvasY + y * pixelSize,
                    canvasX + (x + 1) * pixelSize,
                    canvasY + (y + 1) * pixelSize,
                    abgrToArgb(color)
                );
            }
        }

        super.render(
            graphics, mouseX, mouseY, partialTick
        );
    }

    private boolean paintPixel(
        double mouseX,
        double mouseY
    ) {

        if (mouseX < canvasX
            || mouseY < canvasY
            || mouseX >= canvasX + CANVAS_SIZE
            || mouseY >= canvasY + CANVAS_SIZE) {

            return false;
        }

        int x = (int) (mouseX - canvasX) / pixelSize;
        int y = (int) (mouseY - canvasY) / pixelSize;

        pixels[y * 16 + x] = selectedColor;

        return true;
    }

    @Override
    public boolean mouseClicked(
        double mouseX,
        double mouseY,
        int button
    ) {

        if (button == 0 && paintPixel(mouseX, mouseY)) {
            return true;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(
        double mouseX,
        double mouseY,
        int button,
        double dragX,
        double dragY
    ) {

        if (button == 0 && paintPixel(mouseX, mouseY)) {
            return true;
        }

        return super.mouseDragged(
            mouseX, mouseY, button, dragX, dragY
        );
    }

    private void resetTexture() {

        System.arraycopy(
            originalPixels, 0,
            pixels, 0,
            256
        );
    }

    private void saveTexture() {

        ResourceLocation spriteId =
            ResourceLocation.fromNamespaceAndPath(
                blockId.getNamespace(),
                "block/" + blockId.getPath()
            );

        try (NativeImage image =
                new NativeImage(16, 16, false)) {

            for (int y = 0; y < 16; y++) {
                for (int x = 0; x < 16; x++) {

                    image.setPixelRGBA(
                        x, y, pixels[y * 16 + x]
                    );
                }
            }

            BlockTextureManager.applyTexture(
                spriteId, image
            );
        }

        onClose();
    }

    private int abgrToArgb(int color) {

        return (color & 0xFF00FF00)
            | ((color & 0xFF) << 16)
            | ((color >>> 16) & 0xFF);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
} 
