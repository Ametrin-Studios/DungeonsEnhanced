package com.ametrin.dungeons_enhanced;

import com.ametrin.dungeons_enhanced.data.provider.*;
import com.ametrin.dungeons_enhanced.data.provider.loot_table.DEArcheologyLootProvider;
import com.ametrin.dungeons_enhanced.data.provider.loot_table.chest.*;
import com.ametrin.dungeons_enhanced.data.provider.loot_table.equipment.DECastleEquipmentLootProvider;
import com.ametrin.dungeons_enhanced.data.provider.loot_table.equipment.DEMonsterMazeEquipmentLootProvider;
import com.ametrin.dungeons_enhanced.data.provider.loot_table.equipment.DEStructureEquipmentLootProvider;
import com.ametrin.dungeons_enhanced.registry.*;
import com.ametrin.structures.registry.ASRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@Mod(DungeonsEnhanced.MOD_ID)
public final class DungeonsEnhanced {
    public static final String MOD_ID = "dungeons_enhanced";

    public DungeonsEnhanced(IEventBus modEventBus, ModContainer container) {
        modEventBus.addListener(DungeonsEnhanced::gatherData);
        modEventBus.addListener(DungeonsEnhanced::gatherDataRegistriesEntries);
        DEItems.REGISTER.register(modEventBus);
        DEPieceSources.REGISTER.register(modEventBus);
        DEProcessorTypes.REGISTER.register(modEventBus);
    }

    public static void gatherDataRegistriesEntries(GatherDataRegistryEntriesEvent event) {
        DEStructures.BOOTSTRAP.addTo(event);
        event.add(Registries.VILLAGER_TRADE, DEVillagerTrades::bootstrap)
                .add(Registries.PROCESSOR_LIST, DEProcessorLists::bootstrap)
                .add(Registries.TEMPLATE_POOL, DETemplatePools::bootstrap)
                .add(ASRegistries.FIXTURE_PRESET, DEFixturePresets::bootstrap)
                .add(ASRegistries.SPAWNER_PROFILE, DESpawnerProfiles::bootstrap)
                .add(Registries.TRIAL_SPAWNER_CONFIG, DETrialSpawnerConfigs::bootstrap)
                .lootTable(
                        new LootTableProvider.SubProviderEntry(DEStructureChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DECastleChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DEJungleMonumentChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DEMonsterMazeChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DEIcePitChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DEBlackCitadelChestLootProvider::new, LootContextParamSets.CHEST),
                        new LootTableProvider.SubProviderEntry(DEStructureEquipmentLootProvider::new, LootContextParamSets.EQUIPMENT),
                        new LootTableProvider.SubProviderEntry(DECastleEquipmentLootProvider::new, LootContextParamSets.EQUIPMENT),
                        new LootTableProvider.SubProviderEntry(DEMonsterMazeEquipmentLootProvider::new, LootContextParamSets.EQUIPMENT),
                        new LootTableProvider.SubProviderEntry(DEArcheologyLootProvider::new, LootContextParamSets.ARCHAEOLOGY)
                )
                .advancement(DEAdvancementProvider::new)
        ;
    }

    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider(DEModelProvider::new);
        event.createProvider(DEItemTagsProvider::new);
        event.createProvider(DEBiomeTagsProvider::new);
        event.createProvider(DEVillagerTradesTagsProvider::new);
        event.createProvider(DEStructureTagsProvider::new);
        event.createProvider(DEDataMapProvider::new);
//        event.addProvider(new StructureTemplateUpdater(event.getInputs()));
    }

    public static Identifier locate(String path) {
        return Identifier.fromNamespaceAndPath(DungeonsEnhanced.MOD_ID, path);
    }
}