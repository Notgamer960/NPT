package com.notgamers.npt.datagen;

import com.notgamers.npt.block.ModBlocks;
import com.notgamers.npt.util.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.PICKAXE_MINEABLE)
                .add(ModBlocks.Block_Lithium)
                .add(ModBlocks.Ore_Lithium)
                .add(ModBlocks.Ore_Lithium_Deepslate)

                .add(ModBlocks.Ore_Scandium)
                .add(ModBlocks.Ore_Scandium_Deepslate)

                .add(ModBlocks.Ore_Beryllium)
                .add(ModBlocks.Ore_Beryllium_Deepslate);
        getOrCreateTagBuilder(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.Ore_Lithium)
                .add(ModBlocks.Ore_Lithium_Deepslate)

                .add(ModBlocks.Ore_Beryllium)
                .add(ModBlocks.Ore_Beryllium_Deepslate);

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.Ore_Scandium)
                .add(ModBlocks.Ore_Scandium_Deepslate);

        getOrCreateTagBuilder(ModTags.Blocks.Needs_Scandium_Tool)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .removeTag(ModTags.Blocks.Needs_Scandium_Tool);
    }
}
