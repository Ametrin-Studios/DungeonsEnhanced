package com.ametrin.dungeons_enhanced.data.provider;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import com.ametrin.dungeons_enhanced.data.DETags;
import com.ametrin.dungeons_enhanced.registry.DEStructures;
import com.ametrinstudios.ametrin.data.provider.ExtendedAdvancementSubProvider;
import com.ametrinstudios.ametrin.util.BannerBuilder;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BannerPatterns;
import net.minecraft.world.level.levelgen.structure.Structure;

public final class DEAdvancementProvider extends ExtendedAdvancementSubProvider {

    public DEAdvancementProvider(BootstrapContext<Advancement> output) {
        super(output, DungeonsEnhanced.MOD_ID);
    }

    @Override
    public void generate() {
        var bannerLookup = output.lookup(Registries.BANNER_PATTERN);
        var structures = output.lookup(Registries.STRUCTURE);

        var root = builder("root")
                .background(Identifier.withDefaultNamespace("block/mossy_cobblestone"))
                .hideToast().hideInChat()
                .displayItem(Items.MAP)
                .orCriteria()
                .onEnterAnyStructure("entered_dungeon_enhanced_structure", DEStructures.BOOTSTRAP.structures().map(id -> (Holder<Structure>)structures.getOrThrow(id)).toList())
                .save(output);

        builder("hidden_under_roots")
                .parent(root)
                .displayItem(Items.JACK_O_LANTERN)
                .onEnterStructure(structures.getOrThrow(DETags.Structures.MONSTER_MAZE))
                .save(output);

        builder("thats_a_dungeon")
                .parent(root)
                .displayItem(Items.LIGHTNING_ROD.weathering().unaffected())
                .onEnterStructure(structures.getOrThrow(DEStructures.CATACOMBS.structure()))
                .save(output);

        builder("traps_and_curses")
                .parent(root)
                .displayItem(Items.TNT)
                .onEnterStructure(structures.getOrThrow(DEStructures.DESERT_TEMPLE.structure()))
                .save(output);

        builder("ancient_civilizations")
                .parent(root)
                .displayItem(Items.BAMBOO)
                .onEnterStructure(structures.getOrThrow(DEStructures.JUNGLE_MONUMENT.structure()))
                .save(output);

        builder("wars_and_kingdoms")
                .parent(root)
                .displayItem(Items.STONE_BRICKS)
                .onEnterStructure(structures.getOrThrow(DETags.Structures.CASTLE))
                .save(output);

        builder("rarest_structure")
                .parent(root)
                .displayItem(Items.RED_MUSHROOM)
                .onEnterStructure(structures.getOrThrow(DEStructures.MUSHROOM_HOUSE.structure()))
                .save(output);

        builder("chilled_halls")
                .parent(root)
                .displayItem(Items.BONE)
                .onEnterStructure(structures.getOrThrow(DEStructures.ICE_PIT.structure()))
                .save(output);

        builder("ahoy")
                .parent(root)
                .displayItem(Items.SKELETON_SKULL)
                .onEnterStructure(structures.getOrThrow(DEStructures.PIRATE_SHIP.structure()))
                .save(output);

        builder("flying_dutchman")
                .parent(root)
                .displayItem(Items.COPPER_LANTERN.weathering().oxidized())
                .onEnterStructure(structures.getOrThrow(DEStructures.FLYING_DUTCHMAN.structure()))
                .save(output);

        builder("sunken_depths")
                .parent(root)
                .displayItem(Items.CONDUIT)
                .onEnterStructure(structures.getOrThrow(DEStructures.ELDERS_TEMPLE.structure()))
                .save(output);

        builder("spooky_scary_citadel")
                .parent(root)
                .displayItem(new BannerBuilder(Items.BANNER.pick(DyeColor.RED), bannerLookup)
                        .addPattern(BannerPatterns.BRICKS, DyeColor.BLACK)
                        .addPattern(BannerPatterns.GRADIENT_UP, DyeColor.RED)
                        .addPattern(BannerPatterns.SKULL, DyeColor.BLACK)
                        .addPattern(BannerPatterns.BORDER, DyeColor.BLACK)
                        .build())
                .onEnterStructure(structures.getOrThrow(DEStructures.BLACK_CITADEL.structure()))
                .save(output);

        var sevenWorldWonders = builder("seven_world_wonders")
                .parent(root)
                .displayItem(Items.SPYGLASS)
                .type(AdvancementType.GOAL)
                .onEnterStructure(structures.getOrThrow(DETags.Structures.CASTLE))
                .onEnterStructure(structures.getOrThrow(DEStructures.DESERT_TEMPLE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.ICE_PIT.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.JUNGLE_MONUMENT.structure()))
                .onEnterStructure(structures.getOrThrow(DETags.Structures.MONSTER_MAZE))
                .onEnterStructure(structures.getOrThrow(DEStructures.ELDERS_TEMPLE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.BLACK_CITADEL.structure()))
                .save(output);

        builder("ambitious_explorer")
                .parent(sevenWorldWonders)
                .displayItem(Items.FILLED_MAP)
                .type(AdvancementType.CHALLENGE)
                .onEnterStructure(structures.getOrThrow(DETags.Structures.CASTLE))
                .onEnterStructure(structures.getOrThrow(DEStructures.DEEP_CRYPT.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.DESERT_TEMPLE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.DESERT_TOMB.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.DRUID_CIRCLE.structure()))
                .onEnterStructure(structures.getOrThrow(DETags.Structures.DUNGEON_VARIANT))
                .onEnterStructure(structures.getOrThrow(DEStructures.ELDERS_TEMPLE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.FISHING_SHIP.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.FLYING_DUTCHMAN.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.ICE_PIT.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.JUNGLE_MONUMENT.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.CATACOMBS.structure()))
                .onEnterStructure(structures.getOrThrow(DETags.Structures.MONSTER_MAZE))
                .onEnterStructure(structures.getOrThrow(DEStructures.MUSHROOM_HOUSE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.PILLAGER_CAMP.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.PIRATE_SHIP.structure()))
                .onEnterStructure(structures.getOrThrow(DETags.Structures.RUINED_BUILDING))
                .onEnterStructure(structures.getOrThrow(DEStructures.STABLES.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.SUNKEN_SHRINE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.TALL_WITCH_HUT.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.TREE_HOUSE.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.TOWER_OF_THE_UNDEAD.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.WATCH_TOWER.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.WITCH_TOWER.structure()))
                .onEnterStructure(structures.getOrThrow(DEStructures.BLACK_CITADEL.structure()))
                .save(output);
    }
}
