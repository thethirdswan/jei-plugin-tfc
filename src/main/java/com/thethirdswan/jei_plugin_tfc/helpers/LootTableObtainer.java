package com.thethirdswan.jei_plugin_tfc.helpers;

import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.ReloadableServerRegistries;
import net.minecraft.server.dedicated.Settings;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootTable;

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
