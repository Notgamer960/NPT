package com.notgamers.npt.item;

import com.notgamers.npt.NotgamersPeriodicTable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
    public static final Item Raw_Lithium = registerItem("raw_lithium", new Item(new Item.Settings()));
    public static final Item Ingot_Lithium = registerItem("ingot_lithium", new Item(new Item.Settings()));
    public static final Item Raw_Beryllium = registerItem("raw_beryllium", new Item(new Item.Settings()));
    public static final Item Ingot_Beryllium = registerItem("ingot_beryllium", new Item(new Item.Settings()));


    public static final Item Rod_Uranium = registerItem("rod_uranium", new Item(new Item.Settings().food(ModFoodComponents.Rod_Uranium)) {
        @Override
        public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
            if(Screen.hasShiftDown()) {
                tooltip.add(Text.translatable("tooltip.npt.rod_uranium1"));
                tooltip.add(Text.translatable("tooltip.npt.rod_uranium2"));
                tooltip.add(Text.translatable("tooltip.npt.rod_uranium.troll"));
            } else {
                tooltip.add(Text.translatable("tooltip.npt.notshift"));
            }
            super.appendTooltip(stack, context, tooltip, type);
        }
    });


    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(NotgamersPeriodicTable.MOD_ID, name), item);
    }
    public static void registerModItems() {
        NotgamersPeriodicTable.LOGGER.info("Registering Mod Items for " + NotgamersPeriodicTable.MOD_ID);
    }
}
