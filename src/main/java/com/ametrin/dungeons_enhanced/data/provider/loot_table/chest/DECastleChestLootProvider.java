package com.ametrin.dungeons_enhanced.data.provider.loot_table.chest;

import com.ametrin.dungeons_enhanced.registry.DELootTables;
import com.ametrinstudios.ametrin.data.provider.loot_table.ExtendedLootSubProvider;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;

import static com.ametrinstudios.ametrin.data.LootTableProviderHelper.*;
import static net.minecraft.world.level.storage.loot.LootPool.lootPool;
import static net.minecraft.world.level.storage.loot.LootTable.lootTable;
import static net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem;
import static net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance;
import static net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders.between;


public final class DECastleChestLootProvider extends ExtendedLootSubProvider {
    public DECastleChestLootProvider(Context output) {
        super(output);
    }

    @Override
    public void run() {
        output.accept(DELootTables.Castle.ARMORY, lootTable()
                .withPool(lootPool().setRolls(between(2, 3))
                        .add(lootTableItem(Items.DIAMOND).setWeight(2))
                        .add(lootTableItem(Items.IRON_AXE).setWeight(2))
                        .add(lootTableItem(Items.IRON_SWORD).setWeight(3))
                        .add(lootTableItem(Items.SHIELD).setWeight(3))
                        .add(lootTableItem(Items.BOW).setWeight(3))
                        .add(lootTableItem(Items.CROSSBOW).setWeight(3))
                        .add(lootTableItem(Items.IRON_HELMET).setWeight(2))
                        .add(lootTableItem(Items.IRON_CHESTPLATE).setWeight(2))
                        .add(lootTableItem(Items.IRON_LEGGINGS).setWeight(2))
                        .add(lootTableItem(Items.IRON_BOOTS).setWeight(2))
                        .add(lootTableItem(Items.CHAINMAIL_HELMET).setWeight(3))
                        .add(lootTableItem(Items.CHAINMAIL_CHESTPLATE).setWeight(3))
                        .add(lootTableItem(Items.CHAINMAIL_LEGGINGS).setWeight(3))
                        .add(lootTableItem(Items.CHAINMAIL_BOOTS).setWeight(3))
                ).withPool(lootPool().setRolls(between(5, 11))
                        .add(item(Items.IRON_NUGGET, between(1, 3)).setWeight(7))
                        .add(item(Items.ARROW, between(1, 3)).setWeight(6))
                        .add(item(Items.STICK, between(1, 2)).setWeight(9))
                        .add(item(Items.STRING, between(1, 2)).setWeight(8))
                        .add(item(Items.COBBLESTONE, between(1, 2)).setWeight(7))
                        .add(lootTableItem(Items.ROTTEN_FLESH).setWeight(6))
                        .add(lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(3))
                        .add(lootTableItem(Items.IRON_INGOT).setWeight(3))
                        .add(lootTableItem(Items.IRON_CHAIN).setWeight(5))));

        output.accept(DELootTables.Castle.BEDROOM, lootTable()
                .withPool(lootPool().setRolls(between(8, 14))
                        .add(lootTableItem(Items.BOOK).setWeight(2))
                        .add(lootTableItem(Items.WRITABLE_BOOK).setWeight(2))
                        .add(lootTableItem(Items.WOOL.white()).setWeight(2))
                        .add(lootTableItem(Items.WOOL_SLAB.white()))
                        .add(lootTableItem(Items.STRING).setWeight(3))
                        .add(lootTableItem(Items.COBWEB).setWeight(3))
                        .add(lootTableItem(Items.NAME_TAG))
                        .add(lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(2))
                        .add(lootTableItem(Items.AMETHYST_SHARD))
                        .add(lootTableItem(Items.MAP).setWeight(2)))
                .withPool(lootPool().setRolls(one()).when(randomChance(0.2f))
                        .add(lootTableItem(Items.MUSIC_DISC_STRAD))
                        .add(lootTableItem(Items.MUSIC_DISC_STAL))
                        .add(lootTableItem(Items.MUSIC_DISC_MELLOHI))
                        .add(lootTableItem(Items.MUSIC_DISC_MALL))
                        .add(lootTableItem(Items.MUSIC_DISC_FAR))
                        .add(lootTableItem(Items.MUSIC_DISC_CHIRP))
                        .add(lootTableItem(Items.MUSIC_DISC_CAT))
                        .add(lootTableItem(Items.MUSIC_DISC_BLOCKS))
                        .add(lootTableItem(Items.MUSIC_DISC_WARD))
                        .add(lootTableItem(Items.MUSIC_DISC_13))
                        .add(lootTableItem(Items.MUSIC_DISC_11))
                        .add(lootTableItem(Items.MUSIC_DISC_WAIT))
                )
        );

        output.accept(DELootTables.Castle.CELLAR, lootTable()
                .withPool(lootPool().setRolls(between(8, 17))
                        .add(lootTableItem(Items.BONE).setWeight(14))
                        .add(lootTableItem(Items.ROTTEN_FLESH).setWeight(9))
                        .add(lootTableItem(Items.REDSTONE).setWeight(3))
                        .add(lootTableItem(Items.WOOL_SLAB.pick(DyeColor.RED)))
                        .add(lootTableItem(Items.CARPET.pick(DyeColor.RED)).setWeight(2))
                        .add(lootTableItem(Items.IRON_NUGGET).setWeight(20))
                        .add(lootTableItem(Items.STONE_HOE).setWeight(3))
                        .add(lootTableItem(Items.STONE_SWORD))
                        .add(lootTableItem(Items.SHEARS).setWeight(2))
                        .add(lootTableItem(Items.FLINT_AND_STEEL).setWeight(2))
                        .add(lootTableItem(Items.AMETHYST_SHARD))
                        .add(lootTableItem(Items.FLINT).setWeight(4))
                        .add(lootTableItem(Items.TNT).setWeight(3))
                        .add(lootTableItem(Items.COBWEB).setWeight(2))
                        .add(lootTableItem(Items.SPIDER_EYE).setWeight(5))
                        .add(lootTableItem(Items.LEAD))
                        .add(lootTableItem(Items.IRON_CHAIN).setWeight(6))
                        .add(lootTableItem(Items.STRING).setWeight(7)))
                .withPool(lootPool().setRolls(between(1, 3))
                        .add(lootTableItem(Items.DIAMOND))
                        .add(lootTableItem(Items.GOLD_INGOT).setWeight(3))
                        .add(lootTableItem(Items.IRON_INGOT).setWeight(4))
                        .add(lootTableItem(Items.LAPIS_LAZULI).setWeight(2))
                        .add(lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(3))));

        output.accept(DELootTables.Castle.COFFIN, lootTable()
                .withPool(lootPool().setRolls(between(8, 17))
                        .add(lootTableItem(Items.BONE).setWeight(12))
                        .add(lootTableItem(Items.ROTTEN_FLESH).setWeight(9))
                        .add(lootTableItem(Items.RED_MUSHROOM).setWeight(5))
                        .add(lootTableItem(Items.BROWN_MUSHROOM).setWeight(5))
                        .add(lootTableItem(Items.GOLDEN_SHOVEL))
                        .add(lootTableItem(Items.GOLDEN_PICKAXE).setWeight(2))
                        .add(lootTableItem(Items.GOLDEN_SWORD).setWeight(2))
                        .add(lootTableItem(Items.SPIDER_EYE).setWeight(10))
                        .add(lootTableItem(Items.EMERALD).setWeight(2))
                        .add(item(Items.GOLD_NUGGET, between(1, 3)).setWeight(6))
                        .add(lootTableItem(Items.GOLD_INGOT).setWeight(3))
                        .add(lootTableItem(Items.DIAMOND)))
                .withPool(lootPool().setRolls(one())
                        .add(lootTableItem(Items.SKELETON_SKULL).setWeight(3))
                        .add(lootTableItem(Items.ENCHANTED_GOLDEN_APPLE).setWeight(2))));

        output.accept(DELootTables.Castle.KITCHEN, lootTable()
                .withPool(lootPool().setRolls(between(10, 19))
                        .add(lootTableItem(Items.GOLDEN_CARROT).setWeight(3))
                        .add(lootTableItem(Items.GOLDEN_APPLE))
                        .add(lootTableItem(Items.BREAD).setWeight(6))
                        .add(lootTableItem(Items.WHEAT).setWeight(8))
                        .add(lootTableItem(Items.BAKED_POTATO).setWeight(7))
                        .add(lootTableItem(Items.COOKED_CHICKEN).setWeight(5))
                        .add(lootTableItem(Items.COOKED_RABBIT).setWeight(5))
                        .add(lootTableItem(Items.COOKED_BEEF).setWeight(5))
                        .add(lootTableItem(Items.COOKED_MUTTON).setWeight(5))
                        .add(item(Items.COOKED_PORKCHOP, between(1, 3)).setWeight(5))
                        .add(lootTableItem(Items.CARROT).setWeight(10))
                        .add(lootTableItem(Items.MUSHROOM_STEW).setWeight(7))
                        .add(lootTableItem(Items.APPLE).setWeight(7))
                        .add(suspiciousStew(one()).setWeight(10))
                        .add(lootTableItem(Items.ROTTEN_FLESH).setWeight(20))));

        output.accept(DELootTables.Castle.LIBRARY, lootTable()
                .withPool(lootPool().setRolls(between(7, 15))
                        .add(lootTableItem(Items.BOOK).setWeight(5))
                        .add(lootTableItem(Items.PAPER).setWeight(8))
                        .add(lootTableItem(Items.BOOKSHELF).setWeight(2))
                        .add(lootTableItem(Items.GUNPOWDER).setWeight(5))
                        .add(lootTableItem(Items.STRING).setWeight(5))
                        .add(lootTableItem(Items.COBWEB).setWeight(2))
                        .add(lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(2))
                        .add(lootTableItem(Items.SAND).setWeight(5)))
                .withPool(lootPool().setRolls(between(1, 3))
                        .add(enchantedItem(Items.BOOK, one(), enchantments, between(20, 25)))));

        output.accept(DELootTables.Castle.PRISON, lootTable()
                .withPool(lootPool().setRolls(between(10, 16))
                        .add(lootTableItem(Items.IRON_CHAIN).setWeight(2))
                        .add(lootTableItem(Items.PAPER).setWeight(2))
                        .add(lootTableItem(Items.ROTTEN_FLESH).setWeight(3))
                        .add(lootTableItem(Items.POISONOUS_POTATO).setWeight(2))
                        .add(lootTableItem(Items.STRING).setWeight(2))
                        .add(lootTableItem(Items.BONE).setWeight(3))
                        .add(lootTableItem(Items.BOWL).setWeight(2))
                        .add(suspiciousStew(one()).setWeight(2))
                        .add(lootTableItem(Items.CHAINMAIL_HELMET))
                        .add(lootTableItem(Items.CHAINMAIL_CHESTPLATE))
                        .add(lootTableItem(Items.CHAINMAIL_LEGGINGS))
                        .add(lootTableItem(Items.CHAINMAIL_BOOTS))));

        output.accept(DELootTables.Castle.QUARTERS, lootTable()
                .withPool(lootPool().setRolls(between(7, 15))
                        .add(lootTableItem(Items.WOOL.white()).setWeight(3))
                        .add(lootTableItem(Items.WOOL_SLAB.white()).setWeight(2))
                        .add(lootTableItem(Items.WOOL_STAIRS.white()))
                        .add(lootTableItem(Items.CARPET.white()).setWeight(3))
                        .add(lootTableItem(Items.PAPER).setWeight(4))
                        .add(lootTableItem(Items.STRING).setWeight(5))
                        .add(lootTableItem(Items.EMERALD).setWeight(3))
                        .add(lootTableItem(Items.NAME_TAG))
                        .add(lootTableItem(Items.BOOK).setWeight(3)))
                .withPool(lootPool().setRolls(one())
                        .add(empty(18))
                        .add(lootTableItem(Items.FIELD_MASONED_BANNER_PATTERN))));

        output.accept(DELootTables.Castle.WELL, lootTable()
                .withPool(lootPool().setRolls(between(11, 22))
                        .add(lootTableItem(Items.DIAMOND))
                        .add(lootTableItem(Items.IRON_INGOT).setWeight(8))
                        .add(lootTableItem(Items.IRON_NUGGET).setWeight(6))
                        .add(lootTableItem(Items.GOLD_INGOT).setWeight(7))
                        .add(lootTableItem(Items.GOLD_NUGGET).setWeight(5))
                        .add(lootTableItem(Items.LAPIS_LAZULI).setWeight(5))
                        .add(lootTableItem(Items.AMETHYST_SHARD).setWeight(4))
                        .add(lootTableItem(Items.REDSTONE).setWeight(6))
                        .add(lootTableItem(Items.EXPERIENCE_BOTTLE).setWeight(3))
                        .add(lootTableItem(Items.EMERALD).setWeight(3))
                        .add(lootTableItem(Items.ENDER_PEARL).setWeight(2))));

        output.accept(DELootTables.Castle.THRONE, lootTable()
                .withPool(lootPool().setRolls(between(9, 13))
                        .add(item(Items.GOLD_NUGGET, between(1, 4)).setWeight(10))
                        .add(lootTableItem(Items.GOLD_INGOT).setWeight(15))
                        .add(lootTableItem(Items.GOLD_BLOCK).setWeight(5))
                        .add(lootTableItem(Items.DIAMOND).setWeight(2))
                        .add(lootTableItem(Items.IRON_INGOT).setWeight(20))
                        .add(item(Items.IRON_NUGGET, between(2, 5)).setWeight(15))
                )
                .withPool(lootPool().setRolls(between(1, 2)).setBonusRolls(ContextFloatProviders.between(0, 1))
                        .add(enchantedItem(Items.DIAMOND_SWORD, one(), enchantments).setWeight(4))
                        .add(enchantedItem(Items.DIAMOND_AXE, one(), enchantments).setWeight(4))
                        .add(enchantedItem(Items.DIAMOND_HELMET, one(), enchantments).setWeight(4))
                        .add(enchantedItem(Items.DIAMOND_CHESTPLATE, one(), enchantments).setWeight(3))
                        .add(enchantedItem(Items.DIAMOND_LEGGINGS, one(), enchantments).setWeight(3))
                        .add(enchantedItem(Items.DIAMOND_BOOTS, one(), enchantments).setWeight(4))
                        .add(lootTableItem(Items.TOTEM_OF_UNDYING).setWeight(3))
                )
        );

        output.accept(DELootTables.Castle.BREWING_STAND, lootTable()
                .withPool(lootPool().setRolls(between(1, 3))
                        .add(potion(Potions.REGENERATION, one()))
                        .add(potion(Potions.WIND_CHARGED, one()))
                        .add(potion(Potions.HEALING, one()))
                        .add(potion(Potions.STRENGTH, one()))
                        .add(potion(Potions.FIRE_RESISTANCE, one()))
                        .add(potion(Potions.HARMING, one()))
                        .add(potion(Potions.INVISIBILITY, one()))
                        .add(potion(Potions.LEAPING, one()))
                        .add(potion(Potions.NIGHT_VISION, one()))
                        .add(potion(Potions.SLOW_FALLING, one()))
                        .add(potion(Potions.WATER, one()).setWeight(6))
                )
                .withPool(lootPool().setRolls(between(0, 1))
                        .add(item(Items.BLAZE_POWDER, between(1, 3)))
                )
        );
    }
}
