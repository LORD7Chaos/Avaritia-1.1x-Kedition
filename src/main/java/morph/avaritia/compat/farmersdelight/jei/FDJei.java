package morph.avaritia.compat.farmersdelight.jei;

import com.wdcftgg.farmersdelightlegacy.common.recipe.CookingPotRecipe;
import com.wdcftgg.farmersdelightlegacy.common.recipe.manager.CookingPotRecipeManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import morph.avaritia.compat.farmersdelight.FDContent;
import morph.avaritia.compat.farmersdelight.FDExtractorRecipes;
import morph.avaritia.compat.farmersdelight.FDPotRecipes;
import morph.avaritia.compat.farmersdelight.gui.GuiCropExtractor;
import morph.avaritia.compat.farmersdelight.gui.GuiExtremeCookingPot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

final class FDJei {
    static final String COOKING = "avaritia.fd.extreme_cooking";
    static final String EXTRACTING = "avaritia.fd.crop_extractor";

    private FDJei() {
    }

    static void registerCategories(IRecipeCategoryRegistration registry) {
        registry.addRecipeCategories(
                new PotCategory(registry.getJeiHelpers().getGuiHelper()),
                new ExtractorCategory(registry.getJeiHelpers().getGuiHelper()));
    }

    static void register(IModRegistry registry) {
        List<PotEntry> cooking = new ArrayList<>();
        for (FDPotRecipes.Match recipe : FDPotRecipes.all()) {
            List<List<ItemStack>> inputs = new ArrayList<>();
            for (Ingredient ingredient : recipe.ingredients) {
                inputs.add(Arrays.asList(ingredient.getMatchingStacks()));
            }
            cooking.add(new PotEntry(inputs, recipe.container, recipe.result));
        }
        for (CookingPotRecipe recipe : CookingPotRecipeManager.getRecipes()) {
            List<List<ItemStack>> inputs = new ArrayList<>();
            for (CookingPotRecipe.IngredientEntry ingredient : recipe.getIngredients()) {
                inputs.add(ingredient.getDisplayStacks());
            }
            cooking.add(new PotEntry(inputs, recipe.getOutputContainer(), recipe.getResultStack()));
        }
        registry.addRecipes(cooking, COOKING);

        List<ExtractorEntry> extracting = new ArrayList<>();
        for (FDExtractorRecipes.Recipe recipe : FDExtractorRecipes.all()) {
            extracting.add(new ExtractorEntry(recipe));
        }
        registry.addRecipes(extracting, EXTRACTING);

        registry.addRecipeCatalyst(new ItemStack(FDContent.extremeCookingPot), COOKING);
        registry.addRecipeCatalyst(new ItemStack(FDContent.cropExtractor), EXTRACTING);
        registry.addRecipeClickArea(GuiExtremeCookingPot.class, 172, 90, 24, 17, COOKING);
        registry.addRecipeClickArea(GuiCropExtractor.class, 72, 38, 25, 17, EXTRACTING);
    }
}
