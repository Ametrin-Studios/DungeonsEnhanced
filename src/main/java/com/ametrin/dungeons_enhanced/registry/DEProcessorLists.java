package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import com.ametrin.dungeons_enhanced.world.structure.processor.DEPaleMonsterMazeProcessor;
import com.ametrin.structures.processor.RemoveUnsupportedProcessor;
import com.ametrin.structures.processor.ReplaceBlockProcessor;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;

import java.util.List;

import static com.ametrin.dungeons_enhanced.registry.DEBlockVariantsProcessors.conditionalCrackStoneBrickVariants;
import static com.ametrin.dungeons_enhanced.registry.DEProcessors.*;

public final class DEProcessorLists {
    public static final ResourceKey<StructureProcessorList> AIR_TO_COBWEB = resourceKey("air_to_cobweb");
    public static final ResourceKey<StructureProcessorList> BLACK_CITADEL = resourceKey("black_citadel/default");
    public static final ResourceKey<StructureProcessorList> CATACOMBS = resourceKey("catacombs");
    public static final ResourceKey<StructureProcessorList> DUNGEON_VARIANT_STONE = resourceKey("dungeon_variant/stone");
    public static final ResourceKey<StructureProcessorList> DUNGEON_VARIANT_DEEPSLATE = resourceKey("dungeon_variant/deepslate");
    public static final ResourceKey<StructureProcessorList> ICE_PIT = resourceKey("ice_pit");
    public static final ResourceKey<StructureProcessorList> JUNGLE_MONUMENT_DEFAULT = resourceKey("jungle_monument/default");
    public static final ResourceKey<StructureProcessorList> JUNGLE_MONUMENT_AXOLOTL = resourceKey("jungle_monument/axolotl");
    public static final ResourceKey<StructureProcessorList> MONSTER_MAZE_DARK = resourceKey("monster_maze/dark");
    public static final ResourceKey<StructureProcessorList> MONSTER_MAZE_PALE = resourceKey("monster_maze/pale");

    public static void bootstrap(BootstrapContext<StructureProcessorList> context) {
        context.register(AIR_TO_COBWEB, listOf(AIR_TO_COBWEB_2));
        context.register(BLACK_CITADEL, listOf(CRACK_BLACKSTONE_10, CRACK_NETHER_BRICKS_10));
        context.register(CATACOMBS, listOf(mossifyCobblestone(0.4f), mossifyCobblestoneStairs(0.4f), mossifyCobblestoneSlabs(0.4f), mossifyCobblestoneWalls(0.4f)));

        context.register(DUNGEON_VARIANT_STONE, listOf(mossifyCobblestone(0.4f), mossifyCobblestoneStairs(0.4f), mossifyCobblestoneSlabs(0.4f), crackStoneBricks(0.1f), MOSSY_STONE_BRICKS_30));
        context.register(DUNGEON_VARIANT_DEEPSLATE, listOf(CRACK_DEEPSLATE_BRICKS_20, CRACK_DEEPSLATE_TILES_20));

        context.register(ICE_PIT, listOf(
                conditionalCrackStoneBrickVariants(0.1f),
                ReplaceBlockProcessor.replace(Blocks.STONE_BRICKS).chance(0.2f)
                        .with(4, Blocks.CRACKED_STONE_BRICKS)
                        .with(2, Blocks.PACKED_ICE_BRICKS)
                        .with(2, Blocks.PACKED_ICE)
                        .with(1, Blocks.BLUE_ICE)
                        .with(1, Blocks.SNOW_BRICKS)
                        .build()
        ));

        context.register(JUNGLE_MONUMENT_DEFAULT, listOf(mossifyCobblestone(0.4f), mossifyCobblestoneStairs(0.4f), mossifyCobblestoneSlabs(0.4f), mossifyCobblestoneWalls(0.4f)));

        context.register(JUNGLE_MONUMENT_AXOLOTL, listOf(
                ReplaceBlockProcessor.replace(Blocks.MOSSY_STONE_BRICKS).chance(0.05f).with(Blocks.CRACKED_STONE_BRICKS).build(),
                ReplaceBlockProcessor.replace(Blocks.MOSSY_STONE_BRICKS).chance(0.1f).with(Blocks.STONE_BRICKS).build(),
                ReplaceBlockProcessor.replace(Blocks.COBBLESTONE).chance(0.1f).with(Blocks.TUFF).build(),
                ReplaceBlockProcessor.replace(Blocks.COBBLESTONE_STAIRS).chance(0.1f).with(Blocks.TUFF_STAIRS).preserveState().build(),
                ReplaceBlockProcessor.replace(Blocks.COBBLESTONE_SLAB).chance(0.1f).with(Blocks.TUFF_SLAB).preserveState().build(),

                mossifyCobblestone(0.4f), mossifyCobblestoneStairs(0.4f), mossifyCobblestoneSlabs(0.4f), mossifyCobblestoneWalls(0.4f)
        ));

        context.register(MONSTER_MAZE_DARK, listOf(crackStoneBricks(0.1f), conditionalCrackStoneBrickVariants(0.1f), MOSSY_STONE_BRICKS_30, MOSSY_STONE_BRICK_STAIRS_30, MOSSY_STONE_BRICK_SLAB_30, MOSSY_STONE_BRICK_WALL_30));
        context.register(MONSTER_MAZE_PALE, listOf(DEPaleMonsterMazeProcessor.INSTANCE, RemoveUnsupportedProcessor.INSTANCE, crackStoneBricks(0.2f), conditionalCrackStoneBrickVariants(0.2f)));
    }

    private static StructureProcessorList listOf(StructureProcessor... processors) {
        return new StructureProcessorList(List.of(processors));
    }

    static ResourceKey<StructureProcessorList> resourceKey(String path) {
        return ResourceKey.create(Registries.PROCESSOR_LIST, DungeonsEnhanced.locate(path));
    }
}
