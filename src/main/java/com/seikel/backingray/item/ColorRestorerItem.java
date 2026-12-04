package com.seikel.backingray.item;



import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import com.seikel.backingray.texture.TextureRequest;

public class ColorRestorerItem extends Item {
    public ColorRestorerItem(Properties properties){
        super(properties);
    }
    private boolean consumeFragment(Player player){
        for (int i = 0;
             i < player.getInventory().getContainerSize(); i++){
 
                ItemStack stack = player.getInventory().getItem(i);
                
                
            if (stack.is(ModItems.COLOR_FRAGMENT)){
                stack.shrink(1);
                return true;
            }
            
        }
        return false;
    }
    private boolean isSupportedBlock(Block block) {
        return block == Blocks.STONE || block == Blocks.DIRT
        || block == Blocks.COBBLESTONE || block == Blocks.OAK_PLANKS;
    }
    
    

    @Override 
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        Block block = level.getBlockState(pos).getBlock();
        
        if (player == null){
            return InteractionResult.PASS;
        }

        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResult.FAIL;
        }
        if (!isSupportedBlock(block)){
            return InteractionResult.PASS;
        }

        if (!level.isClientSide()) {
            if (!consumeFragment(player)){
                player.sendSystemMessage(
                    Component.literal("¡Necesitas un Color Fragment!")
                );
                return InteractionResult.FAIL;
            }

            player.getCooldowns().addCooldown(this, 20);

            ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
            TextureRequest.request(id);
            player.sendSystemMessage(Component.literal("Editando: " + id));
        }
                    return InteractionResult.sidedSuccess(level.isClientSide());
        };     

    }
    


