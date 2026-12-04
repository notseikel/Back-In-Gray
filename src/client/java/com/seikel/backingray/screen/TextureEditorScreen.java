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
    private enum Tool {
        PENCIL,
        BRUSH,
        ERASER
    }
    private Tool selectedTool = Tool.PENCIL;

    private final ResourceLocation blockId;

    private final int[] pixels = new int[256];
    private final int[] originalPixels = new int[256];

    private static final int TEXTURE_SIZE = 16;
    private static final int pixelSize = 8;
    private static final int CANVAS_SIZE = TEXTURE_SIZE * pixelSize;

    private int canvasX;
    private int canvasY;

    private int red = 0;
    private int green = 255;
    private int blue = 0;
    private int selectedColor = 0xFF00FF00;
    
    private void updateSelectedColor() {

    selectedColor = 0xFF000000
        | (blue << 16)
        | (green << 8)
        | red;
    }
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

        canvasX = (width - 260) / 2;
        canvasY = (height - CANVAS_SIZE) / 2;

        int toolsX = canvasX + CANVAS_SIZE + 12;
        
        addRenderableWidget(
            Button.builder(
                Component.literal("Pencil"),
                button -> selectedTool = Tool.PENCIL
            ).bounds(
                toolsX, canvasY, 120, 20
            ).build()
        );

        addRenderableWidget(
            Button.builder(
                Component.literal("Brush"),
                button -> selectedTool = Tool.BRUSH
            ).bounds(
                toolsX, canvasY + 24, 120, 20
            ).build()
        );
        addRenderableWidget(
            Button.builder(
                Component.literal("Eraser"),
                button -> selectedTool = Tool.ERASER
            ).bounds(
                toolsX, canvasY + 48, 120, 20
            ).build()
        );
         addRenderableWidget(
            new ColorSlider(
                toolsX, canvasY + 76,
                120, 16,
                "R", red,
                value -> {
                    red = value;
                    updateSelectedColor();
                }
            )
        );
        addRenderableWidget(
            new ColorSlider(
                toolsX, canvasY + 94,
                120, 16,
                "G", green,
                value -> {
                    green = value;
                    updateSelectedColor();
                }
            )
        );
        addRenderableWidget(
            new ColorSlider(
                toolsX, canvasY + 112,
                120, 16,
                "B", blue,
                value -> {
                    blue = value;
                    updateSelectedColor();
                }
            )
        );
        addRenderableWidget(
            Button.builder(
                Component.literal("Restablecer"),
                button -> resetTexture()
            ).bounds(
                canvasX, canvasY + CANVAS_SIZE + 12,
                128, 20
            ).build()
        );
        addRenderableWidget(
            Button.builder(
                Component.literal("Guardar"),
                button -> saveTexture()
            ).bounds(
                toolsX, canvasY + CANVAS_SIZE + 12,
                120, 20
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
            canvasY - 40,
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
        int toolsX = canvasX + CANVAS_SIZE + 12;

        graphics.fill(
            toolsX,
            canvasY - 24,
            toolsX + 20,
            canvasY - 4,
            abgrToArgb(selectedColor)
        );

        graphics.drawString(
            font, 
            String.format("#%02X%02X%02X", red, green, blue), 
            toolsX + 26,
            canvasY - 18,
            0xFFFFFF
        );
        graphics.drawString(font,
             "Tool: " + selectedTool.name(),
              canvasX, 
              canvasY - 12,
              0xFFFFFF
        );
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

        switch (selectedTool) {
            case PENCIL:
                setPixel(x, y, selectedColor);
                break;
            case BRUSH:
                for (int dy = -1; dy <= 1; dy++) {
                     for (int dx = -1; dx <= 1; dx++){
                        setPixel(
                            x + dx,
                            y + dy,
                            selectedColor
                        );
                     }
                }
                break;
            case ERASER:
                setPixel(
                    x, y, originalPixels[y * 16 + x]
                );
                break;
        }
        return true;
    }
    private void setPixel(int x, int y, int color){
        if (x < 0 || x >= TEXTURE_SIZE
            || y < 0 || y >= TEXTURE_SIZE) {

            return;
        }

        pixels[y * TEXTURE_SIZE + x] = color;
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
