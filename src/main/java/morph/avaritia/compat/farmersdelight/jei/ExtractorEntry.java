package morph.avaritia.compat.farmersdelight.jei;

import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import morph.avaritia.compat.farmersdelight.FDExtractorRecipes;

final class ExtractorEntry implements IRecipeWrapper {
    final FDExtractorRecipes.Recipe recipe;

    ExtractorEntry(FDExtractorRecipes.Recipe recipe) {
        this.recipe = recipe;
    }

    @Override
    public void getIngredients(IIngredients ingredients) {
        ingredients.setInput(VanillaTypes.ITEM, recipe.input);
        ingredients.setOutputs(VanillaTypes.ITEM, recipe.outputs);
    }
}
