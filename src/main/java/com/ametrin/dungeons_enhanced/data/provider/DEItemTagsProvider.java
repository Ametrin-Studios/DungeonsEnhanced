package com.ametrin.dungeons_enhanced.data.provider;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import com.ametrin.dungeons_enhanced.registry.DEItems;
import com.ametrinstudios.ametrin.data.provider.ExtendedItemTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;

import java.util.concurrent.CompletableFuture;

public final class DEItemTagsProvider extends ExtendedItemTagsProvider {
    public DEItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup) {
        super(output, lookup, DungeonsEnhanced.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ItemTags.CLONABLE_MAPS)
                .add(DEItems.CASTLE_MAP.key())
                .add(DEItems.DEEP_CRYPT_MAP.key())
                .add(DEItems.DESERT_TEMPLE_MAP.key())
                .add(DEItems.ELDERS_TEMPLE_MAP.key())
                .add(DEItems.JUNGLE_MONUMENT_MAP.key())
                .add(DEItems.MONSTER_MAZE_MAP.key())
                .add(DEItems.MUSHROOM_HOUSE_MAP.key())
        ;
    }
}
