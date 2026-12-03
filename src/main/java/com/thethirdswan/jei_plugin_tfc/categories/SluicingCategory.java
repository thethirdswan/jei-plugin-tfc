package com.thethirdswan.jei_plugin_tfc.categories;

import com.thethirdswan.jei_plugin_tfc.entries.SluicingEntry;
import com.thethirdswan.jei_plugin_tfc.helpers.LevelHelper;
import com.thethirdswan.jei_plugin_tfc.plugins.JEIPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.ingredients.ITypedIngredient;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSet;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class SluicingCategory implements IRecipeCategory<SluicingEntry> {
    @Override
    public RecipeType<SluicingEntry> getRecipeType() {
        return JEIPlugin.SLUICING_TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("jei_plugin_tfc.category.sluicing");
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return JEIPlugin.helpers.getGuiHelper().createDrawableItemStack(TFCBlocks.WOODS.get(Wood.ACACIA).get(Wood.BlockType.SLUICE).asItem().getDefaultInstance());
    }

    @Override
    public int getWidth() {
        return 80;
    }

    @Override
    public int getHeight() {
        return 116;
    }

//    TODO only runs after a second world join?
    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SluicingEntry recipe, IFocusGroup focuses) {
        LootParams.Builder lootParamBuilder = new LootParams.Builder((ServerLevel) LevelHelper.getServerLevel().orElse(LevelHelper.getLevel()));
        builder.addInputSlot().addItemStack(recipe.getSource());
//        TODO get proper list of items and its chances, clues have been provided
        List<ItemStack> outputs = recipe.getLootTable().getRandomItems(lootParamBuilder.create(LootContextParamSet.builder().build()));
        for (int i = 0; i < outputs.size(); i++) {
            builder.addOutputSlot(32 + (32 * i), 32).addItemStack(outputs.get(i));
        }
    }
}
