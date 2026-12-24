package com.ametrin.dungeons_enhanced.registry;

import com.ametrin.dungeons_enhanced.DungeonsEnhanced;
import com.ametrin.structures.registry.ASRegistries;
import com.ametrin.structures.spawner.EntityDataBuilder;
import com.ametrin.structures.spawner.SpawnDataBuilder;
import com.ametrin.structures.spawner.SpawnerProfile;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;


public final class DESpawnerProfiles {
    public static void bootstrap(BootstrapContext<SpawnerProfile> context) {
        context.register(key("castle/guards"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.ZOMBIE, DELootTables.Castle.EQUIPMENT_ZOMBIE_GUARD).noLightLimit(), 1)
                .build());

        context.register(key("castle/default"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.ZOMBIE, DELootTables.Castle.EQUIPMENT_ZOMBIE), 3)
                .add(createSpawnDataWithEquipment(EntityTypes.SKELETON, DELootTables.Castle.EQUIPMENT_SKELETON), 2)
                .requiredPlayerRange(10)
                .build());

        context.register(key("deep_crypt"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.SKELETON, DELootTables.DeepCrypt.EQUIPMENT_SKELETON), 1)
                .build());

        context.register(key("monster_maze/default"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.ZOMBIE, DELootTables.MonsterMaze.EQUIPMENT_ZOMBIE).noLightLimit(), 1)
                .add(createSpawnDataWithEquipment(EntityTypes.SKELETON, DELootTables.MonsterMaze.EQUIPMENT_SKELETON).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityDataBuilder.of(EntityTypes.SPIDER).passenger(EntityDataBuilder.of(EntityTypes.SKELETON).equip(EquipmentSlot.MAINHAND, Items.BOW))).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.CAVE_SPIDER).noLightLimit(), 1)
                .build());

        context.register(key("monster_maze/brewery"), SpawnerProfile.builder()
                .add(SpawnDataBuilder.of(EntityTypes.ZOMBIE).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.SKELETON).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.SPIDER).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.CAVE_SPIDER).noLightLimit(), 1)
                .build());

        context.register(key("monster_maze/church"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.ZOMBIE, DELootTables.MonsterMaze.EQUIPMENT_ZOMBIE).noLightLimit(), 3)
                .add(SpawnDataBuilder.of(EntityTypes.SKELETON).noLightLimit(), 2)
                .add(SpawnDataBuilder.of(EntityTypes.SPIDER).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.CAVE_SPIDER).noLightLimit(), 1)
                .build());

        context.register(key("monster_maze/prison"), SpawnerProfile.builder()
                .add(createSpawnDataWithEquipment(EntityTypes.ZOMBIE, DELootTables.MonsterMaze.EQUIPMENT_PRISON_ZOMBIE).noLightLimit(), 3)
                .add(SpawnDataBuilder.of(EntityTypes.SKELETON).noLightLimit(), 2)
                .add(SpawnDataBuilder.of(EntityTypes.SPIDER).noLightLimit(), 1)
                .add(SpawnDataBuilder.of(EntityTypes.CAVE_SPIDER).noLightLimit(), 1)
                .build());

        context.register(key("flying_dutchman"), SpawnerProfile.builder()
                .add(SpawnDataBuilder.of(EntityTypes.SKELETON).equipment(DELootTables.EQUIPMENT_FLYING_DUTCHMAN_SKELETONS).noLightLimit().build(), 1)
                .build());

        context.register(key("undead_desert"), SpawnerProfile.builder()
                .add(EntityTypes.HUSK, 3)
                .add(EntityTypes.PARCHED, 2)
                .build());

        context.register(key("undead_frozen"), SpawnerProfile.builder()
                .add(EntityTypes.FROSTBITE, 1)
                .add(EntityTypes.STRAY, 1)
                .maxNearbyEntities(4)
                .requiredPlayerRange(12)
                .build());
    }

    private static SpawnDataBuilder createSpawnDataWithEquipment(EntityType<?> entityType, ResourceKey<LootTable> equipmentTable) {
        return SpawnDataBuilder.of(entityType).equipment(equipmentTable);
    }

    private static ResourceKey<SpawnerProfile> key(String path) {
        return ResourceKey.create(ASRegistries.SPAWNER_PROFILE, DungeonsEnhanced.locate(path));
    }
}