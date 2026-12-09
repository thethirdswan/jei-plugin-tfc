package com.thethirdswan.jei_plugin_tfc.categories;

import com.thethirdswan.jei_plugin_tfc.entries.SluicingEntry;
import com.thethirdswan.jei_plugin_tfc.helpers.LootDrop;
import com.thethirdswan.jei_plugin_tfc.plugins.JEIPlugin;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.wood.Wood;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.BlockItem;
import org.jetbrains.annotations.Nullable;

import java.util.List;

import static com.thethirdswan.jei_plugin_tfc.helpers.LootTableObtainer.getLootTableDrops;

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

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, SluicingEntry recipe, IFocusGroup focuses) {
        builder.addInputSlot().addItemStack(recipe.getSource()).setStandardSlotBackground().addRichTooltipCallback(((recipeSlotView, tooltip) -> {
            if (!(recipe.getSource().getItem() instanceof BlockItem)) {
                tooltip.add(Component.translatable("jei_plugin_tfc.category.sluicing.sluicing_only").withStyle(ChatFormatting.GOLD));
            }
        }));
        List<LootDrop> drops = getLootTableDrops(recipe.getLootTable());
        for (int i = 0; i < drops.size(); i++) {
//            TODO adjust output slot placement
            int finalI = i;
            LootDrop current = drops.get(finalI);
            builder
                    .addOutputSlot(16, 16 + (16 * i))
                    .addItemStack(current.getDrop())
                    .setStandardSlotBackground()
                    .addRichTooltipCallback((recipeSlotView, tooltipBuilder) -> tooltipBuilder.add(
                            Component.translatable("jei_plugin_tfc.category.sluicing.drop_rate", current.getDropRate(), current.isSluicingOnly() ? ", sluicing-exclusive rate" : "").withStyle(ChatFormatting.GOLD))
                    );
        }
    }
}
