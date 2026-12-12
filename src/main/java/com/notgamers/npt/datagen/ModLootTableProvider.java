package com.notgamers.npt.datagen;

import com.notgamers.npt.block.ModBlocks;
import com.notgamers.npt.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.Item;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LeafEntry;
import net.minecraft.loot.function.ApplyBonusLootFunction;
import net.minecraft.loot.function.SetCountLootFunction;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;

import java.util.concurrent.CompletableFuture;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.Block_Lithium);
        addDrop(ModBlocks.Ore_Lithium, multipleOreDrops(ModBlocks.Ore_Lithium, ModItems.Raw_Lithium, 2,4));
        addDrop(ModBlocks.Ore_Lithium_Deepslate, multipleOreDrops(ModBlocks.Ore_Lithium_Deepslate, ModItems.Raw_Lithium, 2,4));

        addDrop(ModBlocks.Ore_Scandium, oreDrops(ModBlocks.Ore_Scandium, ModItems.Raw_Scandium));
        addDrop(ModBlocks.Ore_Scandium_Deepslate, oreDrops(ModBlocks.Ore_Scandium_Deepslate, ModItems.Raw_Scandium));

        addDrop(ModBlocks.Ore_Beryllium, oreDrops(ModBlocks.Ore_Beryllium, ModItems.Raw_Beryllium));
        addDrop(ModBlocks.Ore_Beryllium_Deepslate, oreDrops(ModBlocks.Ore_Beryllium_Deepslate, ModItems.Raw_Beryllium));
    }



    public LootTable.Builder multipleOreDrops(Block drop, Item item, float minDrops, float maxDrops) {
        RegistryWrapper.Impl<Enchantment> impl = this.registryLookup.getWrapperOrThrow(RegistryKeys.ENCHANTMENT);
        return this.dropsWithSilkTouch(drop, this.applyExplosionDecay(drop, ((LeafEntry.Builder<?>)
                ItemEntry.builder(item).apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(minDrops,maxDrops))))
                .apply(ApplyBonusLootFunction.oreDrops(impl.getOrThrow(Enchantments.FORTUNE)))));
    }
}
