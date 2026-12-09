package com.thethirdswan.jei_plugin_tfc.helpers;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.List;

public class LootDrop {
    private final ItemStack drop;
    private final List<LootItemCondition> conditions;
    private final List<LootItemFunction> extraCondition;

    public LootDrop(ItemStack drop, List<LootItemCondition> conditions, List<LootItemFunction> extraCondition) {
        this.drop = drop;
        this.conditions = conditions;
        this.extraCondition = extraCondition;
    }

    public ItemStack getDrop() {
        return drop;
    }
    public List<LootItemCondition> getConditions() {
        return conditions;
    }
    public List<LootItemFunction> getFunctions() {
        return extraCondition;
    }
}
