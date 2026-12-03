package morph.avaritia.compat.crafttweaker;

import crafttweaker.api.item.IIngredient;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.mc1120.item.MCItemStack;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;

public class CTIngredientWrapper extends Ingredient {
   private final IIngredient ingredient;

   public CTIngredientWrapper(IIngredient ingredient) {
      super(CraftTweakerMC.getItemStacks(ingredient.getItems()));
      this.ingredient = ingredient;
   }

   public boolean apply(@Nullable ItemStack stack) {
      return this.ingredient.matches(MCItemStack.createNonCopy(stack));
   }
}
