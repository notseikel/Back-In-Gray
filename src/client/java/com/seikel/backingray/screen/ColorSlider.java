package com.seikel.backingray.screen;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

import java.util.function.IntConsumer;

public class ColorSlider extends AbstractSliderButton{
    private final String channel;
    private final IntConsumer onChange;

    public ColorSlider(
        int x,
        int y,
        int width,
        int height,
        String channel,
        int initialValue,
        IntConsumer onChange
    ) {
        super(x, y, width, height, Component.empty(), initialValue / 255.0);
        this.channel = channel;
        this.onChange = onChange;
        updateMessage();
    }
    @Override 
    protected void updateMessage(){
        int amount = (int) Math.round(value * 255);

        setMessage(
            Component.literal(
                channel + ": " + amount
            )
        );
    }
    @Override 
    protected void applyValue(){
        int amount = (int) Math.round(value * 255);
        onChange.accept(amount);
    }
}
