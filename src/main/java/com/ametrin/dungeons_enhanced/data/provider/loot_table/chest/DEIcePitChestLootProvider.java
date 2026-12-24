package com.ametrin.dungeons_enhanced.data.provider.loot_table.chest;

import com.ametrin.dungeons_enhanced.registry.DELootTables;
import com.ametrinstudios.ametrin.data.provider.loot_table.ExtendedLootSubProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.providers.number.floats.ContextFloatProviders;

import static com.ametrinstudios.ametrin.data.LootTableProviderHelper.*;
import static net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem;
import static net.minecraft.world.level.storage.loot.functions.EnchantWithLevelsFunction.enchantWithLevels;
import static net.minecraft.world.level.storage.loot.functions.SetItemCountFunction.setCount;
import static net.minecraft.world.level.storage.loot.functions.SetItemDamageFunction.setDamage;
import static net.minecraft.world.level.storage.loot.functions.SetPotionFunction.setPotion;
import static net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance;
import static net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders.between;

public final class DEIcePitChestLootProvider extends ExtendedLootSubProvider {
    public DEIcePitChestLootProvider(Context output) {
        super(output);
    }

    @Override
    public void run() {
        output.accept(DELootTables.IcePit.ARMORY, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(5, 8)).setBonusRolls(ContextFloatProviders.between(1, 2))
                        .add(lootTableItem(Items.ARROW).apply(setCount(between(6, 12))).setWeight(5))
                        .add(lootTableItem(Items.IRON_INGOT).apply(setCount(between(2, 4))).setWeight(2))
                        .add(lootTableItem(Items.LEATHER).apply(setCount(between(3, 7))).setWeight(6))
                        .add(lootTableItem(Items.IRON_NUGGET).apply(setCount(between(4, 9))).setWeight(5))
                        .add(lootTableItem(Items.STRING).apply(setCount(between(1, 6))).setWeight(6))
                        .add(lootTableItem(Items.IRON_CHAIN).setWeight(6))
                        .add(lootTableItem(Items.IRON_HORSE_ARMOR))
                        .add(lootTableItem(Items.GOLDEN_APPLE))
                        .add(lootTableItem(Items.TIPPED_ARROW).apply(setCount(between(3, 7))).apply(setPotion(Potions.SLOWNESS)).setWeight(2))
                        .add(lootTableItem(Items.TIPPED_ARROW).apply(setCount(between(3, 7))).apply(setPotion(Potions.FREEZING)).setWeight(2))
                        .add(lootTableItem(Items.ICE_BALL).apply(setCount(between(2, 4))))
                )
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(empty(11))
                        .add(lootTableItem(Items.BLADE_POTTERY_SHERD))
                )
                .withPool(LootPool.lootPool().setRolls(between(1, 3))
                        .apply(setDamage(ContextFloatProviders.between(0.5f, 1)).when(randomChance(0.8f)))
                        .apply(enchantWithLevels(enchantments, between(5, 12)).when(randomChance(0.5f)))
                        .add(lootTableItem(Items.IRON_SWORD))
                        .add(lootTableItem(Items.IRON_SPEAR))
                        .add(lootTableItem(Items.CHAINMAIL_HELMET))
                        .add(lootTableItem(Items.CHAINMAIL_CHESTPLATE))
                        .add(lootTableItem(Items.CHAINMAIL_LEGGINGS))
                        .add(lootTableItem(Items.CHAINMAIL_BOOTS))
                        .add(lootTableItem(Items.SHIELD))
                        .add(lootTableItem(Items.BOW))
                        .add(lootTableItem(Items.STONE_SWORD))
                )
        );

        output.accept(DELootTables.IcePit.BED, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(2, 3))
                        .add(enchantedItem(Items.BOOK, one(), enchantments, between(5, 15)))
                )
                .withPool(LootPool.lootPool().setRolls(between(3, 4)).setBonusRolls(ContextFloatProviders.between(1, 2))
                        .add(lootTableItem(Items.BOOK).apply(setCount(between(2, 3))).setWeight(2))
                        .add(lootTableItem(Items.PAPER).apply(setCount(between(3, 5))).setWeight(5))
                        .add(lootTableItem(Items.SNOWBALL).apply(setCount(between(4, 6))).setWeight(6))
                        .add(lootTableItem(Items.SOUL_TORCH).apply(setCount(between(2, 3))).setWeight(3))
                )
                .withPool(LootPool.lootPool().setRolls(between(3, 6))
                        .add(lootTableItem(Items.WOOL.white()))
                        .add(lootTableItem(Items.WOOL_SLAB.white()))
                        .add(lootTableItem(Items.WOOL.brown()))
                        .add(lootTableItem(Items.WOOL_SLAB.brown()))
                        .add(lootTableItem(Items.WOOL.lightBlue()))
                        .add(lootTableItem(Items.WOOL_SLAB.lightBlue()))
                        .add(lootTableItem(Items.WOOL.lightGray()))
                        .add(lootTableItem(Items.WOOL_SLAB.lightGray()))
                        .add(lootTableItem(Items.WOOL.gray()))
                        .add(lootTableItem(Items.WOOL_SLAB.gray()))
                )
                .withPool(LootPool.lootPool().setRolls(one()).when(randomChance(0.3f))
                        .add(lootTableItem(Items.MUSIC_DISC_FLURRY))
                )
        );

        output.accept(DELootTables.IcePit.FOOD, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(5, 6)).setBonusRolls(ContextFloatProviders.between(1, 3))
                        .add(lootTableItem(Items.POTATO).apply(setCount(between(2, 4))).setWeight(2))
                        .add(lootTableItem(Items.BREAD).apply(setCount(between(2, 3))))
                        .add(lootTableItem(Items.BEETROOT).apply(setCount(between(4, 6))).setWeight(4))
                        .add(lootTableItem(Items.BEETROOT_SEEDS).apply(setCount(between(3, 7))).setWeight(3))
                        .add(lootTableItem(Items.PUMPKIN_PIE).apply(setCount(between(1, 2))).setWeight(2))
                        .add(lootTableItem(Items.PUMPKIN_SEEDS).apply(setCount(between(2, 5))).setWeight(4))
                        .add(lootTableItem(Items.STICK).apply(setCount(between(1, 3))).setWeight(6))
                        .add(lootTableItem(Items.ROTTEN_FLESH).apply(setCount(between(5, 8))).setWeight(8))
                        .add(lootTableItem(Items.COD).apply(setCount(between(3, 4))).setWeight(5))
                        .add(lootTableItem(Items.SALMON).apply(setCount(between(3, 4))).setWeight(5))
                        .add(lootTableItem(Items.BOWL).setWeight(2))
                )
        );

        output.accept(DELootTables.IcePit.GARDEN, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(7, 9)).setBonusRolls(ContextFloatProviders.exactly(1))
                        .add(lootTableItem(Items.PUMPKIN_SEEDS).apply(setCount(between(3, 5))).setWeight(7))
                        .add(lootTableItem(Items.PUMPKIN).apply(setCount(between(2, 3))).setWeight(2))
                        .add(lootTableItem(Items.SPRUCE_SAPLING).apply(setCount(between(2, 5))).setWeight(5))
                        .add(lootTableItem(Items.FERN).apply(setCount(between(3, 5))).setWeight(7))
                        .add(lootTableItem(Items.BEETROOT_SEEDS).apply(setCount(between(3, 4))).setWeight(5))
                        .add(lootTableItem(Items.BEETROOT).setWeight(4))
                        .add(lootTableItem(Items.BEETROOT_SOUP).apply(setCount(between(1, 2))))
                        .add(lootTableItem(Items.VINE).setWeight(3))
                        .add(lootTableItem(Items.LARGE_FERN))
                        .add(lootTableItem(Items.SPRUCE_LEAVES).setWeight(2))
                        .add(lootTableItem(Items.STICK).setWeight(5))
                )
        );

        output.accept(DELootTables.IcePit.HALL, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(between(1, 2))
                        .add(lootTableItem(Items.NAME_TAG))
                        .add(lootTableItem(Items.LEATHER).apply(setCount(between(1, 5))))
                        .add(lootTableItem(Items.DIAMOND))
                )
                .withPool(LootPool.lootPool().setRolls(one())
                        .add(empty(17))
                        .add(lootTableItem(Items.MOURNER_POTTERY_SHERD))
                        .add(lootTableItem(Items.PLENTY_POTTERY_SHERD))
                        .add(lootTableItem(Items.ARMS_UP_POTTERY_SHERD))
                )
                .withPool(LootPool.lootPool().setRolls(between(2, 4))
                        .add(lootTableItem(Items.PACKED_ICE).apply(setCount(between(2, 6))))
                        .add(lootTableItem(Items.SOUL_TORCH).apply(setCount(between(2, 3))).setWeight(2))
                        .add(lootTableItem(Items.BONE).apply(setCount(between(3, 5))).setWeight(2))
                        .add(lootTableItem(Items.STRING).apply(setCount(between(3, 6))).setWeight(4))
                        .add(lootTableItem(Items.ARROW).apply(setCount(between(2, 3))).setWeight(3))
                        .add(lootTableItem(Items.SNOWBALL).apply(setCount(between(4, 5))).setWeight(4))
                        .add(lootTableItem(Items.ICE_BALL).apply(setCount(between(1, 2))).setWeight(2))
                        .add(lootTableItem(Items.ICE).apply(setCount(between(3, 4))).setWeight(4))
                        .add(lootTableItem(Items.FLINT).setWeight(2))
                        .add(lootTableItem(Items.ICE_CRYSTAL))
                        .add(lootTableItem(Items.CHISELED_PACKED_ICE))
                )
        );
    }
}
