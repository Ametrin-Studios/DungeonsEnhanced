package com.ametrin.dungeons_enhanced.data.provider.loot_table;

import com.ametrin.dungeons_enhanced.registry.DELootTables;
import com.ametrinstudios.ametrin.data.provider.loot_table.ExtendedLootSubProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

import static com.ametrinstudios.ametrin.data.LootTableProviderHelper.item;
import static com.ametrinstudios.ametrin.data.LootTableProviderHelper.one;

public final class DEArcheologyLootProvider extends ExtendedLootSubProvider {
    public DEArcheologyLootProvider(Context output) {
        super(output);
    }

    @Override
    public void run() {
        output.accept(DELootTables.JungleMonument.ARCHEOLOGY, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(item(Items.SNIFFER_EGG))
                        .add(item(Items.DIAMOND))
                        .add(item(Items.EMERALD))
                        .add(item(Items.WILD_ARMOR_TRIM_SMITHING_TEMPLATE))
                )

        );
    }
}
