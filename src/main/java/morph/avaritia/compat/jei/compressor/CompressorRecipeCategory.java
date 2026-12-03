package morph.avaritia.compat.jei.compressor;

import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.BlankRecipeCategory;
import morph.avaritia.compat.jei.AvaritiaJEIPlugin;
import net.minecraft.client.resources.I18n;

public class CompressorRecipeCategory extends BlankRecipeCategory<CompressorRecipeWrapper> {
   private static final int INPUT_SLOT = 0;
   private static final int OUTPUT_SLOT = 1;
   private final String localizedName = I18n.format("container.neutronium_compressor", new Object[0]);

   public String getUid() {
      return "Avatitia.Compressor";
   }

   public String getTitle() {
      return this.localizedName;
   }

   public String getModName() {
      return "Avaritia";
   }

   public IDrawable getBackground() {
      return AvaritiaJEIPlugin.neutronium_compressor;
   }

   public void setRecipe(IRecipeLayout recipeLayout, CompressorRecipeWrapper recipeWrapper, IIngredients ingredients) {
      IGuiIngredientGroup stackGroup = recipeLayout.getItemStacks();
      stackGroup.init(0, true, 1, 5);
      stackGroup.init(1, false, 79, 5);
      stackGroup.set(ingredients);
   }
}
