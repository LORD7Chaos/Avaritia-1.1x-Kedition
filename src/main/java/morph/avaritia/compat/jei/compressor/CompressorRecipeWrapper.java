package morph.avaritia.compat.jei.compressor;

import java.util.List;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawableAnimated.StartDirection;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeWrapper;
import morph.avaritia.compat.jei.AvaritiaJEIPlugin;
import morph.avaritia.recipe.compressor.ICompressorRecipe;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;

public class CompressorRecipeWrapper implements IRecipeWrapper {
   private static final int TEXT_Y_OFF = 19;
   public final ICompressorRecipe recipe;
   private final IDrawableAnimated singularity;

   public CompressorRecipeWrapper(ICompressorRecipe recipe) {
      this.recipe = recipe;
      IGuiHelper helper = AvaritiaJEIPlugin.jeiHelpers.getGuiHelper();
      this.singularity = helper.createAnimatedDrawable(AvaritiaJEIPlugin.static_singularity, Math.max(recipe.getCost() / 16, 1), StartDirection.BOTTOM, false);
   }

   public void getIngredients(IIngredients ingredients) {
      ingredients.setInputLists(ItemStack.class, this.getRecipeInputs(this.recipe));
      ingredients.setOutput(ItemStack.class, this.recipe.getResult());
   }

   protected List<List<ItemStack>> getRecipeInputs(ICompressorRecipe recipe) {
      return AvaritiaJEIPlugin.jeiHelpers.getStackHelper().expandRecipeItemStackInputs(recipe.getIngredients());
   }

   public void drawInfo(Minecraft minecraft, int recipeWidth, int recipeHeight, int mouseX, int mouseY) {
      this.singularity.draw(minecraft, 53, 6);
      String thing = "Input Amount: " + this.recipe.getCost();
      minecraft.fontRenderer.drawString(thing, recipeWidth / 2 - minecraft.fontRenderer.getStringWidth(thing) / 2, 31, 4210752);
   }
}
