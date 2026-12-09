package com.thethirdswan.jei_plugin_tfc.helpers;

import com.thethirdswan.jei_plugin_tfc.JEIPluginTFC;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.DynamicLoot;
import net.minecraft.world.level.storage.loot.entries.LootItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LootTableObtainer {
    private static Fetcher fetcher;

    public static Fetcher getFetcher() {
        Level level = LevelHelper.getServerLevel().orElseGet(LevelHelper::getLevel);
        if (level.getServer() == null) {
            if (fetcher == null) {
                fetcher = new Fetcher();
                return fetcher;
            }
            return fetcher;
        }
        return new Fetcher(level.getServer().reloadableRegistries());
    }

    public static List<LootDrop> getLootTableDrops(LootTable table) {
        List<LootDrop> drops = new ArrayList<>();
        final Fetcher fetcher = getFetcher();
        getLootTablePools(table).forEach(pool -> {
            pool.entries.stream()
                    .filter(poolEntry -> poolEntry instanceof LootItem).map(itemEntry -> (LootItem) itemEntry)
                    .map(itemEntry -> {
                        JEIPluginTFC.LOGGER.info("item: {}", itemEntry.item.value());
                        return new LootDrop(itemEntry.item.value().getDefaultInstance(), itemEntry.conditions, itemEntry.functions);
                    })
                    .forEach(drops::add);
            pool.entries.stream()
                    .filter(poolEntry -> poolEntry instanceof AlternativesEntry).map(itemEntry -> (AlternativesEntry) itemEntry)
                    .forEach(itemEntry ->
                            itemEntry.children.stream()
                                    .filter(poolEntry -> poolEntry instanceof LootItem).map(itemInnerEntry -> (LootItem) itemInnerEntry)
                                    .map(itemInnerEntry -> new LootDrop(itemInnerEntry.item.value().getDefaultInstance(), itemInnerEntry.conditions, itemInnerEntry.functions))
                                    .forEach(drops::add)
                    );
            pool.entries.stream()
                    .filter(poolEntry -> poolEntry instanceof DynamicLoot).map(dynaLoot -> (DynamicLoot) dynaLoot)
                    .map(dynaLoot -> getLootTableDrops(fetcher.getLootTable(ResourceKey.create(Registries.LOOT_TABLE, dynaLoot.name)))).forEach(drops::addAll);
        });
        drops.removeIf(Objects::isNull);
        return drops;
    }

    public static List<LootPool> getLootTablePools(LootTable table) {
        return table.pools;
    }

    public static class Fetcher {
        private final ReloadableServerRegistries.Holder serverRegistries;

        public Fetcher(ReloadableServerRegistries.Holder serverRegistries) {
            this.serverRegistries = serverRegistries;
        }

        public Fetcher() {
            this.serverRegistries = null;
        }

        public LootTable getLootTable(ResourceKey<LootTable> key) {
            if (serverRegistries == null) {
                return LootTable.EMPTY;
            }
            return serverRegistries.getLootTable(key);
        }
    }
}
