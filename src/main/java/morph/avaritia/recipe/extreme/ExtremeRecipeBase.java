package morph.avaritia.recipe.extreme;

import net.minecraftforge.registries.IForgeRegistryEntry.Impl;

public abstract class ExtremeRecipeBase extends Impl<IExtremeRecipe> implements IExtremeRecipe {
   @Override
   public boolean canFit(int width, int height) {
      return width >= 9 && height >= 9;
   }
}
