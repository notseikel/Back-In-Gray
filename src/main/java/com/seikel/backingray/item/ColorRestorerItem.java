package com.seikel.backingray.item;



import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.Block;


public class ColorRestorerItem extends Item {
    public ColorRestorerItem(Properties properties){
        super(properties);
    }

    private static final Block[] COLORES = {
        Blocks.WHITE_WOOL,
        Blocks.ORANGE_WOOL,
        Blocks.MAGENTA_WOOL,
        Blocks.LIGHT_BLUE_WOOL,
        Blocks.YELLOW_WOOL,
        Blocks.LIME_WOOL,
        Blocks.PINK_WOOL,
        Blocks.LIGHT_GRAY_WOOL,
        Blocks.CYAN_WOOL,
        Blocks.PURPLE_WOOL,
        Blocks.BLUE_WOOL,
        Blocks.BROWN_WOOL,
        Blocks.GREEN_WOOL,
        Blocks.RED_WOOL,
        Blocks.BLACK_WOOL
    };
    
    

    @Override 
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        int indice = level.getRandom().nextInt(COLORES.length);
        Block colorElegido = COLORES[indice];
        
        if (state.is(Blocks.GRAY_WOOL) && !level.isClientSide()){
            level.setBlockAndUpdate(pos, 
                colorElegido.defaultBlockState()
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
