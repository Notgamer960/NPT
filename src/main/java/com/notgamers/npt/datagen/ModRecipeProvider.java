package com.notgamers.npt.datagen;

import com.notgamers.npt.block.ModBlocks;
import com.notgamers.npt.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        List<ItemConvertible> Ingot_Lithium_Smeltable = List.of(ModItems.Raw_Lithium, ModBlocks.Ore_Lithium
        ,ModBlocks.Ore_Lithium_Deepslate);
        List<ItemConvertible> Ingot_Beryllium_Smeltable = List.of(ModItems.Raw_Beryllium, ModBlocks.Ore_Beryllium
                ,ModBlocks.Ore_Beryllium_Deepslate);
        List<ItemConvertible> Ingot_Scandium_Smeltable = List.of(ModItems.Raw_Scandium, ModBlocks.Ore_Scandium
                ,ModBlocks.Ore_Scandium_Deepslate);

        offerSmelting(exporter, Ingot_Lithium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Lithium, 0.25f, 200, "raw_lithium");
        offerBlasting(exporter, Ingot_Lithium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Lithium, 0.25f, 100, "raw_lithium");
        offerSmelting(exporter, Ingot_Beryllium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Beryllium, 0.25f, 200, "raw_beryllium");
        offerBlasting(exporter, Ingot_Beryllium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Beryllium, 0.25f, 100, "raw_beryllium");
        offerSmelting(exporter, Ingot_Scandium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Scandium, 0.25f, 200, "raw_scandium");
        offerBlasting(exporter, Ingot_Scandium_Smeltable, RecipeCategory.MISC,ModItems.Ingot_Scandium, 0.25f, 100, "raw_scandium");

        offerReversibleCompactingRecipes(exporter,RecipeCategory.BUILDING_BLOCKS, ModItems.Ingot_Lithium, RecipeCategory.DECORATIONS, ModBlocks.Block_Lithium);
    }


}
