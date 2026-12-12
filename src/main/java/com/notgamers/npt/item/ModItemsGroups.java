package com.notgamers.npt.item;

import com.notgamers.npt.NotgamersPeriodicTable;
import com.notgamers.npt.block.ModBlocks;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemsGroups {
    public static final ItemGroup NPT_Item_Group = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(NotgamersPeriodicTable.MOD_ID, "npt_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(ModItems.Ingot_Lithium))
                    .displayName(Text.translatable("itemgroup.npt.items"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.Ingot_Lithium);
                        entries.add(ModItems.Raw_Lithium);

                        entries.add(ModItems.Raw_Scandium);
                        entries.add(ModItems.Ingot_Scandium);
                        entries.add(ModItems.Sword_Scandium);
                        entries.add(ModItems.Axe_Scandium);
                        entries.add(ModItems.Pickaxe_Scandium);
                        entries.add(ModItems.Shovel_Scandium);
                        entries.add(ModItems.Hoe_Scandium);

                        entries.add(ModItems.Raw_Beryllium);
                        entries.add(ModItems.Ingot_Beryllium);

                        entries.add(ModItems.Rod_Uranium);

                        entries.add(ModBlocks.Block_Lithium);
                        entries.add(ModBlocks.Ore_Lithium);
                        entries.add(ModBlocks.Ore_Lithium_Deepslate);

                        entries.add(ModBlocks.Ore_Scandium);
                        entries.add(ModBlocks.Ore_Scandium_Deepslate);

                        entries.add(ModBlocks.Ore_Beryllium);
                        entries.add(ModBlocks.Ore_Beryllium_Deepslate);
                    }).build());

    public static void registerItemGroups() {
        NotgamersPeriodicTable.LOGGER.info("Registering Item Groups for " + NotgamersPeriodicTable.MOD_ID);
    }
}
