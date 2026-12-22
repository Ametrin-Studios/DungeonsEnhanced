package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.data.DETags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SequenceFunction;
import net.minecraft.world.level.storage.loot.functions.SetNameFunction;

import java.util.List;

import static net.minecraft.world.item.trading.VillagerTrades.anyValidMap;
import static net.minecraft.world.item.trading.VillagerTrades.discardItemIfItsNot;

public final class DEExplorerMaps {

    public static LootItemFunction castle(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_CASTLE_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.CASTLE), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction deepCrypt(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_DEEP_CRYPT_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(true)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.DEEP_CRYPT), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction desertTemple(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_DESERT_TEMPLE_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.DESERT_TEMPLE), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction eldersTemple(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_ELDERS_TEMPLE_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.ELDERS_TEMPLE), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction jungleMonument(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_JUNGLE_MONUMENT_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.JUNGLE_TEMPLE)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.JUNGLE_MONUMENT), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction monsterMaze(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_MONSTER_MAZE_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.MONSTER_MAZE), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction mushroomHouse(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(DETags.Structures.ON_MUSHROOM_HOUSE_EXPLORER_MAPS))
                        .setMapDecoration(MapDecorationTypes.TARGET_X)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                Holder.direct(SetNameFunction.setName(Component.translatable("filled_map.dungeons_enhanced." + DEStructureIDs.MUSHROOM_HOUSE), SetNameFunction.Target.ITEM_NAME).build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }
}
