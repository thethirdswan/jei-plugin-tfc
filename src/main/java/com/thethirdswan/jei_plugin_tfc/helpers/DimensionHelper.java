package com.thethirdswan.jei_plugin_tfc.helpers;

import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.dimension.DimensionType;

public class DimensionHelper {
    public static Holder<DimensionType> getType(ResourceKey<DimensionType> key) {
        return Minecraft.getInstance().level.registryAccess()
                .registryOrThrow(Registries.DIMENSION_TYPE)
                .getHolder(key)
                .orElseThrow();
    }
}
