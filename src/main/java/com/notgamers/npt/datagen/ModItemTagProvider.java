package com.notgamers.npt.datagen;

import com.notgamers.npt.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registries) {
        super(output, registries);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.Sword_Scandium);
        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.Axe_Scandium);
        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.Pickaxe_Scandium);
        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.Shovel_Scandium);
        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.Hoe_Scandium);
    }
}
