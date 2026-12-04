package com.seikel.backingray.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;


public class ModItems {

    public static final Item COLOR_RESTORER = Registry.register(
        BuiltInRegistries.ITEM,
        ResourceLocation.fromNamespaceAndPath(
            "back-in-gray", "color_restorer"
        ),
        new ColorRestorerItem(new Item.Properties().stacksTo(1))
    );
    public static final Item COLOR_FRAGMENT = Registry.register(
        BuiltInRegistries.ITEM,
        ResourceLocation.fromNamespaceAndPath(
            "back-in-gray", "color_fragment"
        ),
        new Item(new Item.Properties().stacksTo(64))
    );
    public static void registerModItems() {
        System.out.println("Si sirven los obejtos de back in grayyyyyy");
    ItemGroupEvents.modifyEntriesEvent(
        CreativeModeTabs.TOOLS_AND_UTILITIES
    ).register(entries -> {
        entries.accept(COLOR_RESTORER);
    });

    ItemGroupEvents.modifyEntriesEvent(
        CreativeModeTabs.INGREDIENTS
    ).register(entries -> {
        entries.accept(COLOR_FRAGMENT);
    });
    }
}
