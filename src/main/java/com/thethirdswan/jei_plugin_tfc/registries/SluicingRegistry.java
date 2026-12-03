package com.thethirdswan.jei_plugin_tfc.registries;

import com.thethirdswan.jei_plugin_tfc.entries.SluicingEntry;
import net.dries007.tfc.util.data.Deposit;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SluicingRegistry {
    private Set<SluicingEntry> registry;
    private static SluicingRegistry instance;

    public static SluicingRegistry getInstance() {
        if (instance == null) {
            return instance = new SluicingRegistry();
        }
        return instance;
    }

    private SluicingRegistry() {
        this.registry = new LinkedHashSet<>();
    }

    public boolean registerSluicingEntry(SluicingEntry entry) {
        return entry != null && registry.add(entry);
    }

    public List<SluicingEntry> getEntries() {
        return new ArrayList<>(registry);
    }

    public void clearEntries() {
        registry.forEach(SluicingEntry::clearSource);
    }

    public void clear() {
        registry.clear();
    }
}
