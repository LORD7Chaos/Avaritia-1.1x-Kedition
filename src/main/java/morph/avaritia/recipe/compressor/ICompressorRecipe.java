package morph.avaritia.recipe.compressor;

import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface ICompressorRecipe extends IForgeRegistryEntry<ICompressorRecipe> {
   ItemStack getResult();

   int getCost();

   List<Ingredient> getIngredients();

   default boolean matches(ItemStack stack) {
      for (Ingredient ing : this.getIngredients()) {
         if (ing.apply(stack)) {
            return true;
         }
      }

      return false;
   }
}
