package com.notgamers.npt.datagen;

import com.notgamers.npt.block.ModBlocks;
import com.notgamers.npt.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Block_Lithium);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Lithium);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Lithium_Deepslate);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Scandium);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Scandium_Deepslate);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Beryllium);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Ore_Beryllium_Deepslate);

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.Raw_Lithium, Models.GENERATED);
        itemModelGenerator.register(ModItems.Raw_Beryllium, Models.GENERATED);
        itemModelGenerator.register(ModItems.Raw_Scandium, Models.GENERATED);
        itemModelGenerator.register(ModItems.Ingot_Lithium, Models.GENERATED);
        itemModelGenerator.register(ModItems.Ingot_Beryllium, Models.GENERATED);
        itemModelGenerator.register(ModItems.Ingot_Scandium, Models.GENERATED);


        itemModelGenerator.register(ModItems.Sword_Scandium, Models.HANDHELD);
        itemModelGenerator.register(ModItems.Axe_Scandium, Models.HANDHELD);
        itemModelGenerator.register(ModItems.Pickaxe_Scandium, Models.HANDHELD);
        itemModelGenerator.register(ModItems.Shovel_Scandium, Models.HANDHELD);
        itemModelGenerator.register(ModItems.Hoe_Scandium, Models.HANDHELD);

    }
}
