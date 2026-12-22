package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.MapItem;
import net.minecraft.world.item.component.MapDecorations;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class DEItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(DungeonsEnhanced.MOD_ID);

    public static final DeferredItem<MapItem> CASTLE_MAP = registerMap(DEStructureIDs.CASTLE);
    public static final DeferredItem<MapItem> DEEP_CRYPT_MAP = registerMap(DEStructureIDs.DEEP_CRYPT);
    public static final DeferredItem<MapItem> DESERT_TEMPLE_MAP = registerMap(DEStructureIDs.DESERT_TEMPLE);
    public static final DeferredItem<MapItem> ELDERS_TEMPLE_MAP = registerMap(DEStructureIDs.ELDERS_TEMPLE);
    public static final DeferredItem<MapItem> JUNGLE_MONUMENT_MAP = registerMap(DEStructureIDs.JUNGLE_MONUMENT);
    public static final DeferredItem<MapItem> MONSTER_MAZE_MAP = registerMap(DEStructureIDs.MONSTER_MAZE);
    public static final DeferredItem<MapItem> MUSHROOM_HOUSE_MAP = registerMap(DEStructureIDs.MUSHROOM_HOUSE);

    private static DeferredItem<MapItem> registerMap(String structure) {
        return REGISTER.registerItem(structure + "_map", properties -> new MapItem(properties
                .component(DataComponents.MAP_DECORATIONS, MapDecorations.EMPTY)
                .overrideDescription("filled_map.dungeons_enhanced." + structure)
        ));
    }
}
