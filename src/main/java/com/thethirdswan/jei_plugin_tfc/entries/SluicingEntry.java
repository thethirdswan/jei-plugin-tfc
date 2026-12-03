package com.thethirdswan.jei_plugin_tfc.entries;

import com.thethirdswan.jei_plugin_tfc.helpers.LootTableObtainer;
import net.dries007.tfc.util.data.Deposit;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootTable;

public class SluicingEntry {
    private ItemStack source;
    private final LootTable loot_table;

    public SluicingEntry(ItemStack source) {
        this.source = source;
        this.loot_table = LootTableObtainer.getFetcher().getLootTable(Deposit.get(source).lootTable());
    }

    public ItemStack getSource() {
        return source;
    }

    public LootTable getLootTable() {
        return loot_table;
    }

    public void clearSource() {
        this.source = null;
    }
}
