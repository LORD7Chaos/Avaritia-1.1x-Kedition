package morph.avaritia.compat.jei.extreme;

import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import morph.avaritia.compat.jei.AvaritiaJEIPlugin;
import morph.avaritia.recipe.extreme.IExtremeRecipe;
import net.minecraft.item.ItemStack;

public class ExtremeRecipeWrapper implements IRecipeWrapper {
   protected final IExtremeRecipe recipe;

   public ExtremeRecipeWrapper(IExtremeRecipe recipe) {
      this.recipe = recipe;
   }

   public void getIngredients(IIngredients ingredients) {
      ingredients.setInputLists(ItemStack.class, this.getRecipeInputs(this.recipe));
      ingredients.setOutput(ItemStack.class, this.getRecipeOutput(this.recipe));
   }

   protected List<List<ItemStack>> getRecipeInputs(IExtremeRecipe recipe) {
      return AvaritiaJEIPlugin.jeiHelpers.getStackHelper().expandRecipeItemStackInputs(recipe.getIngredients());
   }

   protected ItemStack getRecipeOutput(IExtremeRecipe recipe) {
      return recipe.getRecipeOutput();
   }
}
