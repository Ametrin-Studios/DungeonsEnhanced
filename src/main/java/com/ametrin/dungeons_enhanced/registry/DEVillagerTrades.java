package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;

public interface DEVillagerTrades {
    ResourceKey<VillagerTrade> ELDERS_EXPLORER_MAP_TRADE = resourceKey("cartographer/2/emerald_and_compass_elders_explorer_map");
    ResourceKey<VillagerTrade> CASTLE_EXPLORER_MAP_TRADE = resourceKey("cartographer/3/emerald_and_compass_castle_explorer_map");
    ResourceKey<VillagerTrade> MONSTER_MAZE_EXPLORER_MAP_TRADE = resourceKey("cartographer/4/emerald_and_compass_monster_maze_explorer_map");
    ResourceKey<VillagerTrade> DESERT_EXPLORER_MAP_TRADE = resourceKey("cartographer/5/emerald_and_compass_desert_explorer_map");

    static Holder<VillagerTrade> bootstrap(BootstrapContext<VillagerTrade> context) {
        var structures = context.lookup(Registries.STRUCTURE);

        context.register(ELDERS_EXPLORER_MAP_TRADE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 13),
                new TradeCost(Items.COMPASS, 1),
                new ItemStackTemplate(DEItems.ELDERS_TEMPLE_MAP.get()),
                12,
                10,
                0.2F
        ).addModifiers(Holder.direct(DEExplorerMaps.eldersTemple(structures))).build());

        context.register(CASTLE_EXPLORER_MAP_TRADE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 13),
                new TradeCost(Items.COMPASS, 1),
                new ItemStackTemplate(DEItems.CASTLE_MAP.get()),
                12,
                10,
                0.2F
        ).addModifiers(Holder.direct(DEExplorerMaps.castle(structures))).build());

        context.register(MONSTER_MAZE_EXPLORER_MAP_TRADE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 15),
                new TradeCost(Items.COMPASS, 1),
                new ItemStackTemplate(DEItems.MONSTER_MAZE_MAP.get()),
                12,
                10,
                0.2F
        ).addModifiers(Holder.direct(DEExplorerMaps.monsterMaze(structures))).build());

        context.register(DESERT_EXPLORER_MAP_TRADE, VillagerTrade.builder(
                new TradeCost(Items.EMERALD, 14),
                new TradeCost(Items.COMPASS, 1),
                new ItemStackTemplate(DEItems.DESERT_TEMPLE_MAP.get()),
                12,
                10,
                0.2F
        ).addModifiers(Holder.direct(DEExplorerMaps.desertTemple(structures))).build());

        return null;
    }

    static ResourceKey<VillagerTrade> resourceKey(String path) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, DungeonsEnhanced.locate(path));
    }
}
