package com.thethirdswan.jei_plugin_tfc.plugins;

import com.thethirdswan.jei_plugin_tfc.JEIPluginTFC;
import com.thethirdswan.jei_plugin_tfc.categories.SluicingCategory;
import com.thethirdswan.jei_plugin_tfc.entries.SluicingEntry;
import com.thethirdswan.jei_plugin_tfc.registries.SluicingRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.dries007.tfc.common.items.TFCItems;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

@JeiPlugin
public class JEIPlugin implements IModPlugin {
    public static final ResourceLocation SLUICING = ResourceLocation.fromNamespaceAndPath(JEIPluginTFC.MODID, "sluicing");
    public static final RecipeType<SluicingEntry> SLUICING_TYPE = new RecipeType<>(SLUICING, SluicingEntry.class);
    public static final Map<ResourceLocation, RecipeType<?>> TYPES = new HashMap<>();

    private static IJeiRuntime runtime;
    public static IJeiHelpers helpers;

    static {
        TYPES.put(SLUICING, SLUICING_TYPE);
    }

    @Override
    public ResourceLocation getPluginUid() {
        return ResourceLocation.fromNamespaceAndPath(JEIPluginTFC.MODID, "tfc");
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(SLUICING_TYPE, consumer -> {
            consumer.addItemStack(TFCItems.EMPTY_PAN.asItem().getDefaultInstance());
            TFCBlocks.WOODS.values().forEach(blockTypeMap -> {
                consumer.addItemStack(blockTypeMap.get(Wood.BlockType.SLUICE).asItem().getDefaultInstance());
            });
        });
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        helpers = registration.getJeiHelpers();
        registration.addRecipeCategories(
                new SluicingCategory()
        );
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(SLUICING_TYPE, SluicingRegistry.getInstance().getEntries());
    }
}
