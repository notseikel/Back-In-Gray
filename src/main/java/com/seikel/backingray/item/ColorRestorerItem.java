package com.seikel.backingray.item;



import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class ColorRestorerItem extends Item {
    public ColorRestorerItem(Properties properties){
        super(properties);
    }

    @Override 
    public InteractionResult useOn(UseOnContext context) {
        if (!context.getLevel().isClientSide()
            && context.getPlayer() != null) {
                context.getPlayer().sendSystemMessage(
                    Component.literal("¡Has utilizado el Color Restorer!")
                );

                
            }
            return InteractionResult.SUCCESS;
    }
}
