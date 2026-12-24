package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.structures.processor.ReplaceBlockProcessor;
import net.minecraft.world.level.block.Blocks;

public final class DEProcessors {
    public static final ReplaceBlockProcessor CRACK_BLACKSTONE_10 = ReplaceBlockProcessor.replace(Blocks.POLISHED_BLACKSTONE_BRICKS).chance(0.1f).with(Blocks.CRACKED_POLISHED_BLACKSTONE_BRICKS).build();
    public static final ReplaceBlockProcessor CRACK_NETHER_BRICKS_10 = ReplaceBlockProcessor.replace(Blocks.NETHER_BRICKS).chance(0.1f).with(Blocks.CRACKED_NETHER_BRICKS).build();
    public static final ReplaceBlockProcessor AIR_TO_COBWEB_2 = ReplaceBlockProcessor.replace(Blocks.AIR).chance(0.02f).with(Blocks.COBWEB).build();

    public static ReplaceBlockProcessor mossifyCobblestone(float chance) {
        return ReplaceBlockProcessor.replace(Blocks.COBBLESTONE).chance(chance).with(Blocks.MOSSY_COBBLESTONE).build();
    }

    public static ReplaceBlockProcessor mossifyCobblestoneStairs(float chance) {
        return ReplaceBlockProcessor.replace(Blocks.COBBLESTONE_STAIRS).chance(chance).with(Blocks.MOSSY_COBBLESTONE_STAIRS).preserveState().build();
    }

    public static ReplaceBlockProcessor mossifyCobblestoneSlabs(float chance) {
        return ReplaceBlockProcessor.replace(Blocks.COBBLESTONE_SLAB).chance(chance).with(Blocks.MOSSY_COBBLESTONE_SLAB).preserveState().build();
    }

    public static ReplaceBlockProcessor mossifyCobblestoneWalls(float chance) {
        return ReplaceBlockProcessor.replace(Blocks.COBBLESTONE_WALL).chance(chance).with(Blocks.MOSSY_COBBLESTONE_WALL).preserveState().build();
    }

    public static final ReplaceBlockProcessor MOSSY_STONE_BRICKS_30 = ReplaceBlockProcessor.replace(Blocks.STONE_BRICKS).chance(0.3f).with(Blocks.MOSSY_STONE_BRICKS).preserveState().build();
    public static final ReplaceBlockProcessor MOSSY_STONE_BRICK_STAIRS_30 = ReplaceBlockProcessor.replace(Blocks.STONE_BRICK_STAIRS).chance(0.3f).with(Blocks.MOSSY_STONE_BRICK_STAIRS).preserveState().build();
    public static final ReplaceBlockProcessor MOSSY_STONE_BRICK_SLAB_30 = ReplaceBlockProcessor.replace(Blocks.STONE_BRICK_SLAB).chance(0.3f).with(Blocks.MOSSY_STONE_BRICK_SLAB).preserveState().build();
    public static final ReplaceBlockProcessor MOSSY_STONE_BRICK_WALL_30 = ReplaceBlockProcessor.replace(Blocks.STONE_BRICK_WALL).chance(0.3f).with(Blocks.MOSSY_STONE_BRICK_WALL).preserveState().build();

    public static ReplaceBlockProcessor crackStoneBricks(float chance) {
        return ReplaceBlockProcessor.replace(Blocks.STONE_BRICKS).chance(chance).with(Blocks.CRACKED_STONE_BRICKS).build();
    }

    public static final ReplaceBlockProcessor CRACK_DEEPSLATE_BRICKS_20 = ReplaceBlockProcessor.replace(Blocks.DEEPSLATE_BRICKS).chance(0.2f).with(Blocks.CRACKED_DEEPSLATE_BRICKS).build();
    public static final ReplaceBlockProcessor CRACK_DEEPSLATE_TILES_20 = ReplaceBlockProcessor.replace(Blocks.DEEPSLATE_TILES).chance(0.2f).with(Blocks.CRACKED_DEEPSLATE_TILES).build();

}