package com.ametrin.dungeons_enhanced.data.provider;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import com.ametrin.dungeons_enhanced.registry.DEItems;
import com.ametrinstudios.ametrin.data.provider.ExtendedModelProvider;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public final class DEModelProvider extends ExtendedModelProvider {
    public DEModelProvider(PackOutput output) {
        super(output, DungeonsEnhanced.MOD_ID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        filledMap(itemModels, DEItems.CASTLE_MAP.get());
        filledMap(itemModels, DEItems.DEEP_CRYPT_MAP.get());
        filledMap(itemModels, DEItems.DESERT_TEMPLE_MAP.get());
        filledMap(itemModels, DEItems.ELDERS_TEMPLE_MAP.get());
        filledMap(itemModels, DEItems.JUNGLE_MONUMENT_MAP.get());
        filledMap(itemModels, DEItems.MONSTER_MAZE_MAP.get());
        filledMap(itemModels, DEItems.MUSHROOM_HOUSE_MAP.get());
    }

    // TODO: replace with generateFlatItem once the maps have their own textures
    private static void filledMap(ItemModelGenerators itemModels, Item item) {
        itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(Items.FILLED_MAP)));
    }
}
