package com.notgamers.npt.util;

import com.notgamers.npt.NotgamersPeriodicTable;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> Needs_Scandium_Tool = createTag("needs_scandium_tool");
        public static final TagKey<Block> Incorrect_For_Scandium_Tool = createTag("incorrect_for_scandium_tool");


        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(NotgamersPeriodicTable.MOD_ID, name));
        }
    }

    public static class Items {

        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(NotgamersPeriodicTable.MOD_ID, name));
        }
    }
}
