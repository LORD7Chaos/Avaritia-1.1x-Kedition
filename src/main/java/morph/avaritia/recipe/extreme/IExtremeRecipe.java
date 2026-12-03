package morph.avaritia.recipe.extreme;

import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.registries.IForgeRegistryEntry;

public interface IExtremeRecipe extends IForgeRegistryEntry<IExtremeRecipe> {
   boolean matches(InventoryCrafting var1, World var2);

   default ItemStack getCraftingResult(InventoryCrafting inventory) {
      return this.getRecipeOutput();
   }

   boolean canFit(int var1, int var2);

   ItemStack getRecipeOutput();

   default NonNullList<ItemStack> getRemainingItems(InventoryCrafting inv) {
      return ForgeHooks.defaultRecipeGetRemainingItems(inv);
   }

   default NonNullList<Ingredient> getIngredients() {
      return NonNullList.create();
   }

   default boolean isShapedRecipe() {
      return false;
   }

   default int getWidth() {
      throw new UnsupportedOperationException();
   }

   default int getHeight() {
      throw new UnsupportedOperationException();
   }
}
