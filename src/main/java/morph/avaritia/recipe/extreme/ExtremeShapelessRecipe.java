package morph.avaritia.recipe.extreme;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.JsonUtils;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.common.crafting.JsonContext;

public class ExtremeShapelessRecipe extends ExtremeRecipeBase {
   protected ItemStack output;
   protected NonNullList<Ingredient> input;

   public ExtremeShapelessRecipe(NonNullList<Ingredient> input, ItemStack result) {
      this.input = input;
      this.output = result.copy();
   }

   @Override
   public ItemStack getRecipeOutput() {
      return this.output.copy();
   }

   @Override
   public NonNullList<Ingredient> getIngredients() {
      return this.input;
   }

   @Override
   public boolean canFit(int p_194133_1_, int p_194133_2_) {
      return p_194133_1_ * p_194133_2_ >= this.input.size();
   }

   @Override
   public boolean matches(@Nonnull InventoryCrafting var1, @Nonnull World world) {
      NonNullList<Ingredient> required = NonNullList.create();
      required.addAll(this.input);

      for (int x = 0; x < var1.getSizeInventory(); x++) {
         ItemStack slot = var1.getStackInSlot(x);
         if (!slot.isEmpty()) {
            boolean inRecipe = false;
            Iterator<Ingredient> req = required.iterator();

            label43:
            while (req.hasNext()) {
               Ingredient ing = req.next();
               if (ing.apply(slot)) {
                  ItemStack[] var9 = ing.getMatchingStacks();
                  int var10 = var9.length;
                  int var11 = 0;

                  while (true) {
                     if (var11 < var10) {
                        ItemStack stack = var9[var11];
                        if (stack.hasTagCompound() && !ItemStack.areItemStackTagsEqual(stack, slot)) {
                           var11++;
                           continue;
                        }

                        inRecipe = true;
                        req.remove();
                     }

                     if (inRecipe) {
                        break label43;
                     }
                     break;
                  }
               }
            }

            if (!inRecipe) {
               return false;
            }
         }
      }

      return required.isEmpty();
   }

   public static ExtremeShapelessRecipe fromJson(JsonContext context, JsonObject json) {
      NonNullList<Ingredient> ings = NonNullList.create();

      for (JsonElement ele : JsonUtils.getJsonArray(json, "ingredients")) {
         Ingredient i = CraftingHelper.getIngredient(ele, context);
         if (i != Ingredient.EMPTY) {
            ings.add(i);
         }
      }

      if (ings.isEmpty()) {
         throw new JsonParseException("No ingredients for shapeless recipe");
      }

      ItemStack itemstack = CraftingHelper.getItemStack(JsonUtils.getJsonObject(json, "result"), context);
      return new ExtremeShapelessRecipe(ings, itemstack);
   }
}
