package com.ametrin.dungeons_enhanced.data.provider.loot_table.chest;

import com.ametrin.dungeons_enhanced.registry.DELootTables;
import com.ametrinstudios.ametrin.data.provider.loot_table.ExtendedLootSubProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;

import static com.ametrinstudios.ametrin.data.LootTableProviderHelper.*;
import static net.minecraft.world.level.storage.loot.entries.TagEntry.expandTag;
import static net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction.enchantWithLevels;
import static net.minecraft.world.level.storage.loot.functions.SetItemCountFunction.setCount;
import static net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance;
import static net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders.between;


public final class DEMonsterMazeChestLootProvider extends ExtendedLootSubProvider {

    public DEMonsterMazeChestLootProvider(Context output) {
        super(output);
    }

    @Override
    public void run() {
        output.accept(DELootTables.MonsterMaze.BREWERY, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(10, 15))
                        .add(item(Items.REDSTONE).setWeight(2))
                        .add(item(Items.SUGAR).setWeight(2))
                        .add(item(Items.GLOWSTONE_DUST).setWeight(2))
                        .add(item(Items.SPIDER_EYE).setWeight(2))
                        .add(item(Items.POISONOUS_POTATO))
                        .add(item(Items.RABBIT_FOOT))
                        .add(item(Items.EXPERIENCE_BOTTLE))
                        .add(item(Items.BROWN_MUSHROOM).setWeight(2))
                        .add(item(Items.AMETHYST_SHARD).setWeight(2))
                        .add(item(Items.GLISTERING_MELON_SLICE))
                        .add(item(Items.PHANTOM_MEMBRANE))
                        .add(item(Items.GOLDEN_CARROT).setWeight(2))
                        .add(item(Items.FERMENTED_SPIDER_EYE).setWeight(2))
                        .add(item(Items.GUNPOWDER).setWeight(2))
                        .add(item(Items.TURTLE_SCUTE).setWeight(2))
                )
                .withPool(LootPool.lootPool().setRolls(between(0, 1))
                        .add(expandTag(items.getOrThrow(ItemTags.CANDLES)).apply(setCount(between(1, 2))))
                )
                .withPool(LootPool.lootPool().setRolls(between(0, 1))
                        .add(potion(Potions.HEALING, one()))
                        .add(potion(Potions.INVISIBILITY, one()))
                        .add(potion(Potions.LEAPING, one()))
                        .add(potion(Potions.NIGHT_VISION, one()))
                        .add(potion(Potions.REGENERATION, one()))
                        .add(potion(Potions.SLOW_FALLING, one()))
                        .add(potion(Potions.STRENGTH, one()))
                        .add(potion(Potions.WATER_BREATHING, one()))
                        .add(potion(Potions.FIRE_RESISTANCE, one()))
                        .add(potion(Potions.OOZING, one()))
                )
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(empty(14))
                        .add(item(Items.BREWER_POTTERY_SHERD))
                )
        );

        output.accept(DELootTables.MonsterMaze.CHURCH, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(5, 7))
                        .add(item(Items.DIAMOND, between(1, 2)))
                        .add(item(Items.BONE, between(1, 3)).setWeight(4))
                        .add(item(Items.PUMPKIN_SEEDS, between(2, 4)).setWeight(6))
                        .add(item(Items.BOOK, between(1, 3)).setWeight(2))
                        .add(item(Items.ROTTEN_FLESH, between(1, 3)).setWeight(4))
                        .add(item(Items.EGG, between(1, 3)).setWeight(3))
                        .add(item(Items.SUGAR, between(1, 3)).setWeight(4))
                        .add(item(Items.SUGAR_CANE, between(1, 2)).setWeight(2))
                        .add(item(Items.GOLD_NUGGET, between(4, 10)).setWeight(4))
                        .add(item(Items.GOLD_BLOCK))
                        .add(item(Items.PUMPKIN).setWeight(2))
                        .add(enchantedItem(Items.BOOK, one(), enchantments, between(6, 14)))
                        .add(item(Items.GOLD_INGOT, between(2, 3)).setWeight(4))
                )
        );

        output.accept(DELootTables.MonsterMaze.PRISON, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(6, 10))
                        .add(item(Items.PAPER).setWeight(2))
                        .add(item(Items.IRON_CHAIN).setWeight(2))
                        .add(item(Items.ROTTEN_FLESH).setWeight(3))
                        .add(item(Items.POTATO).setWeight(2))
                        .add(item(Items.POISONOUS_POTATO).setWeight(2))
                        .add(item(Items.STRING).setWeight(2))
                        .add(item(Items.BONE).setWeight(3))
                        .add(item(Items.MAP))
                        .add(item(Items.LEAD))
                        .add(item(Items.MUSHROOM_STEW))
                        .add(item(Items.CANDLE))
                        .add(suspiciousStew(one()).setWeight(2))
                        .add(item(Items.BOWL))
                        .add(potion(Potions.WEAKNESS, one()).when(randomChance(0.5f)))
                        .add(potion(Potions.STRENGTH, one()).when(randomChance(0.5f)))
                )
                .withPool(LootPool.lootPool().setRolls(between(0, 1))
                        .add(enchantedItem(Items.STONE_PICKAXE, one(), enchantments, between(5, 10)).setWeight(5))
                        .add(enchantedItem(Items.GOLDEN_PICKAXE, one(), enchantments, between(4, 9)).setWeight(6))
                        .add(enchantedItem(Items.COPPER_PICKAXE, one(), enchantments, between(3, 8)).setWeight(2))
                        .add(enchantedItem(Items.IRON_PICKAXE, one(), enchantments, between(3, 8)).setWeight(2))
                        .add(enchantedItem(Items.DIAMOND_PICKAXE, one(), enchantments, between(2, 7)))
                )
                .withPool(LootPool.lootPool().setRolls(between(0, 2))
                        .add(potion(Potions.HEALING, one()))
                        .add(potion(Potions.INVISIBILITY, one()))
                        .add(potion(Potions.LEAPING, one()))
                        .add(potion(Potions.NIGHT_VISION, one()))
                        .add(potion(Potions.REGENERATION, one()))
                        .add(potion(Potions.SLOW_FALLING, one()))
                        .add(potion(Potions.STRENGTH, one()))
                        .add(potion(Potions.WATER_BREATHING, one()))
                        .add(potion(Potions.FIRE_RESISTANCE, one()))
                        .add(empty(5))
                )
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(empty(31))
                        .add(item(Items.WAYFINDER_ARMOR_TRIM_SMITHING_TEMPLATE))
                )
        );

        output.accept(DELootTables.MonsterMaze.TREASURE, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(4, 9))
                        .add(item(Items.BONE, between(2, 4)).setWeight(3))
                        .add(item(Items.ROTTEN_FLESH, between(1, 2)).setWeight(4))
                        .add(item(Items.STRING, between(1, 2)).setWeight(3))
                        .add(item(Items.COBWEB, between(1, 2)).setWeight(2))
                        .add(item(Items.SLIME_BALL, between(1, 2)).setWeight(2))
                        .add(item(Items.CLOCK))
                        .add(item(Items.COMPASS))
                        .add(item(Items.MAP).setWeight(2))
                        .add(item(Items.EMERALD, between(1, 2)).setWeight(2))
                        .add(item(Items.IRON_NUGGET, between(2, 5)).setWeight(2))
                        .add(item(Items.GOLD_NUGGET, between(2, 5)).setWeight(2))
                )
                .withPool(LootPool.lootPool().setRolls(between(4, 6))
                        .add(item(Items.GOLD_INGOT, between(2, 4)).setWeight(2))
                        .add(item(Items.EXPERIENCE_BOTTLE).setWeight(3))
                        .add(item(Items.DIAMOND).setWeight(2))
                        .add(item(Items.GOLD_BLOCK).setWeight(2))
                        .add(item(Items.BOOK).setWeight(2).apply(enchantWithLevels(enchantments, between(10, 22)).when(randomChance(0.7f))))
                        .add(item(Items.BOW).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                        .add(item(Items.CROSSBOW).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                        .add(item(Items.DIAMOND_HELMET).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                        .add(item(Items.DIAMOND_CHESTPLATE).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                        .add(item(Items.DIAMOND_LEGGINGS).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                        .add(item(Items.DIAMOND_BOOTS).apply(enchantWithLevels(enchantments, between(12, 16)).when(randomChance(0.7f))))
                )
                .withPool(LootPool.lootPool().setRolls(one()).when(randomChance(0.4f))
                        .add(item(Items.MUSIC_DISC_11))
                        .add(item(Items.MUSIC_DISC_BLOCKS))
                        .add(item(Items.MUSIC_DISC_CAT))
                        .add(item(Items.MUSIC_DISC_CHIRP))
                        .add(item(Items.MUSIC_DISC_FAR))
                        .add(item(Items.MUSIC_DISC_MALL))
                        .add(item(Items.MUSIC_DISC_MELLOHI))
                        .add(item(Items.MUSIC_DISC_STAL))
                        .add(item(Items.MUSIC_DISC_STRAD))
                        .add(item(Items.MUSIC_DISC_PRECIPICE))
                        .add(item(Items.MUSIC_DISC_WAIT))
                        .add(item(Items.MUSIC_DISC_WARD))
                )
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(empty(30))
                        .add(item(Items.VEX_ARMOR_TRIM_SMITHING_TEMPLATE).setWeight(2))
                        .add(item(Items.SHAPER_ARMOR_TRIM_SMITHING_TEMPLATE))
                        .add(item(Items.HOST_ARMOR_TRIM_SMITHING_TEMPLATE))
                )
        );
    }
}
