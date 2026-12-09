package com.thethirdswan.jei_plugin_tfc.helpers;

import net.dries007.tfc.util.loot.IsSluiceCondition;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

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

    public float getDropRate() {
        if (getConditions().isEmpty()) return 100;
        LootItemRandomChanceCondition rate = (LootItemRandomChanceCondition) getConditions().getFirst();
        return rate.chance().getFloat(null) * 100;
    }

    public boolean isSluicingOnly() {
        AtomicBoolean isItSluicing = new AtomicBoolean(false);
        getConditions().forEach(condition -> {
            if (condition instanceof IsSluiceCondition) isItSluicing.set(true);
        });
        return isItSluicing.get();
    }
}
