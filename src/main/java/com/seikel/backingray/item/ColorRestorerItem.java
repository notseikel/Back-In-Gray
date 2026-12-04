package com.seikel.backingray.item;



import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;


public class ColorRestorerItem extends Item {
    public ColorRestorerItem(Properties properties){
        super(properties);
    }

    @Override 
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        if (state.is(Blocks.GRAY_WOOL) && !level.isClientSide()){
            level.setBlockAndUpdate(pos, 
                Blocks.LIME_WOOL.defaultBlockState()
            );

            if (context.getPlayer() != null) {
                context.getPlayer().sendSystemMessage(
                    Component.literal("¡Has utilizado el Color Restorer!")
                );
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        return InteractionResult.PASS;
        
    }
}
