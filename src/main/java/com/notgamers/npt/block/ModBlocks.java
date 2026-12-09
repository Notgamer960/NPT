package com.notgamers.npt.block;

import com.notgamers.npt.NotgamersPeriodicTable;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.ExperienceDroppingBlock;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

public class ModBlocks {

    public static final Block Ore_Lithium = registerBlock("ore_lithium",
            new ExperienceDroppingBlock(UniformIntProvider.create(2,5),
                    AbstractBlock.Settings.create()
                    .strength(3f, 6f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.STONE)));

    public static final Block Ore_Lithium_Deepslate = registerBlock("ore_lithium_deepslate",
            new ExperienceDroppingBlock(UniformIntProvider.create(2,5),
                    AbstractBlock.Settings.create()
                    .strength(4f, 9f)
                    .requiresTool()
                    .sounds(BlockSoundGroup.DEEPSLATE)));


    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(NotgamersPeriodicTable.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(NotgamersPeriodicTable.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }


    public static void registerModBlocks() {
        NotgamersPeriodicTable.LOGGER.info("Registering Mod Blocks for" + NotgamersPeriodicTable.MOD_ID);
    }
}
