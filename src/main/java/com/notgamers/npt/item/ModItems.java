package com.notgamers.npt.item;

import com.notgamers.npt.NotgamersPeriodicTable;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
    public static final Item Raw_Lithium = registerItem("raw_lithium", new Item(new Item.Settings()));
    public static final Item Ingot_Lithium = registerItem("ingot_lithium", new Item(new Item.Settings()));


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(NotgamersPeriodicTable.MOD_ID, name), item);
    }
    public static void registerModItems() {
        NotgamersPeriodicTable.LOGGER.info("Registering Mod Items for " + NotgamersPeriodicTable.MOD_ID);


        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(Raw_Lithium);
            entries.add(Ingot_Lithium);
        });
    }
}
