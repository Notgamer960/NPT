package com.notgamers.npt;

import com.notgamers.npt.block.ModBlocks;
import com.notgamers.npt.item.ModItems;
import com.notgamers.npt.item.ModItemsGroups;
import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotgamersPeriodicTable implements ModInitializer {
	public static final String MOD_ID = "npt";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemsGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
