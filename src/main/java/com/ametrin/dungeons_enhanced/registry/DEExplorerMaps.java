package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.data.DETags;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.tags.StructureTags;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.saveddata.maps.MapDecorationTypes;
import net.minecraft.world.level.storage.loot.functions.ExplorationMapFunction;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.functions.SequenceFunction;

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
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction buriedTreasure(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(StructureTags.ON_TREASURE_MAPS))
                        .setMapDecoration(MapDecorationTypes.RED_X)
                        .setZoom((byte) 1)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }

    public static LootItemFunction woodlandMansion(HolderGetter<Structure> structures) {
        return SequenceFunction.of(List.of(
                Holder.direct(ExplorationMapFunction.makeExplorationMap(structures.getOrThrow(StructureTags.ON_WOODLAND_MANSION_MAPS))
                        .setMapDecoration(MapDecorationTypes.WOODLAND_MANSION)
                        .setSearchRadius(50)
                        .setSkipKnownStructures(false)
                        .build()),
                discardItemIfItsNot(anyValidMap())
        ));
    }
}
