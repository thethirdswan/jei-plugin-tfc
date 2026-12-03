package com.thethirdswan.jei_plugin_tfc.plugins;

import com.thethirdswan.jei_plugin_tfc.JEIPluginTFC;
import com.thethirdswan.jei_plugin_tfc.categories.SluicingCategory;
import com.thethirdswan.jei_plugin_tfc.entries.SluicingEntry;
import com.thethirdswan.jei_plugin_tfc.registries.SluicingRegistry;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.dries007.tfc.util.data.Deposit;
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
    public void registerCategories(IRecipeCategoryRegistration registration) {
        helpers = registration.getJeiHelpers();
        registration.addRecipeCategories(
                new SluicingCategory()
        );
//        SluicingRegistry.getInstance().clear();
    }

    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        runtime = jeiRuntime;
        addSluicing();
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(SLUICING_TYPE, SluicingRegistry.getInstance().getEntries());
    }

    public static void addSluicing() {
        if (runtime != null) {
            runtime.getIngredientManager().getAllItemStacks().forEach(stack -> {
                if (Deposit.get(stack) != null) {
                    SluicingRegistry.getInstance().registerSluicingEntry(new SluicingEntry(stack));
                }
            });
        }
    }
}
