package com.notgamers.npt.item;

import com.notgamers.npt.NotgamersPeriodicTable;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.*;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

import java.util.List;

public class ModItems {
    public static final Item Hydrogen = registerItem("hydrogen", new Item(new Item.Settings()));

    public static final Item Helium = registerItem("helium", new Item(new Item.Settings()));

    public static final Item Carbon = registerItem("carbon", new Item(new Item.Settings()));

    public static final Item Nitrogen = registerItem("nitrogen", new Item(new Item.Settings()));

    public static final Item Oxygen = registerItem("oxygen", new Item(new Item.Settings()));

    public static final Item Fluorine = registerItem("fluorine", new Item(new Item.Settings()));

    public static final Item Neon = registerItem("neon", new Item(new Item.Settings()));

    public static final Item Phosphorus = registerItem("phosphorus", new Item(new Item.Settings()));

    public static final Item Sulfur = registerItem("sulfur", new Item(new Item.Settings()));

    public static final Item Chlorine = registerItem("chlorine", new Item(new Item.Settings()));

    public static final Item Argon = registerItem("argon", new Item(new Item.Settings()));

    public static final Item Raw_Lithium = registerItem("raw_lithium", new Item(new Item.Settings()));
    public static final Item Raw_Beryllium = registerItem("raw_beryllium", new Item(new Item.Settings()));
    public static final Item Raw_Boron = registerItem("raw_boron", new Item(new Item.Settings()));
    public static final Item Raw_Sodium = registerItem("raw_sodium", new Item(new Item.Settings()));
    public static final Item Raw_Magnesium = registerItem("raw_magnesium", new Item(new Item.Settings()));
    public static final Item Raw_Aluminium = registerItem("raw_aluminium", new Item(new Item.Settings()));
    public static final Item Raw_Silicon = registerItem("raw_silicon", new Item(new Item.Settings()));
    public static final Item Raw_Scandium = registerItem("raw_scandium", new Item(new Item.Settings()));

    public static final Item Ingot_Lithium = registerItem("ingot_lithium", new Item(new Item.Settings()));
    public static final Item Ingot_Beryllium = registerItem("ingot_beryllium", new Item(new Item.Settings()));
    public static final Item Ingot_Boron = registerItem("ingot_boron", new Item(new Item.Settings()));
    public static final Item Ingot_Sodium = registerItem("ingot_sodium", new Item(new Item.Settings()));
    public static final Item Ingot_Magnesium = registerItem("ingot_magnesium", new Item(new Item.Settings()));
    public static final Item Ingot_Aluminium = registerItem("ingot_aluminium", new Item(new Item.Settings()));
    public static final Item Ingot_Silicon = registerItem("ingot_silicon", new Item(new Item.Settings()));
    public static final Item Ingot_Scandium = registerItem("ingot_scandium", new Item(new Item.Settings()));

    public static final Item Sword_Scandium = registerItem("sword_scandium",
            new SwordItem(ModToolMaterials.Scandium, new Item.Settings()
                    .fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterials.Scandium, 3, -1.4f))));
    public static final Item Axe_Scandium = registerItem("axe_scandium",
            new AxeItem(ModToolMaterials.Scandium, new Item.Settings()
                    .fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterials.Scandium, 5, -2.1f))));
    public static final Item Pickaxe_Scandium = registerItem("pickaxe_scandium",
            new PickaxeItem(ModToolMaterials.Scandium, new Item.Settings()
                    .fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterials.Scandium, 1, -1.8f))));
    public static final Item Shovel_Scandium = registerItem("shovel_scandium",
            new ShovelItem(ModToolMaterials.Scandium, new Item.Settings()
                    .fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterials.Scandium, 2, -2.0f))));
public static final Item Hoe_Scandium = registerItem("hoe_scandium",
            new HoeItem(ModToolMaterials.Scandium, new Item.Settings()
                    .fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterials.Scandium, -2.5f, -0.1f))));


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
