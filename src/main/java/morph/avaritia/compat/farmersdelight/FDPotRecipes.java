package morph.avaritia.compat.farmersdelight;

import com.wdcftgg.farmersdelightlegacy.common.recipe.CookingPotRecipe;
import com.wdcftgg.farmersdelightlegacy.common.recipe.manager.CookingPotRecipeManager;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.common.util.RecipeMatcher;

public final class FDPotRecipes {
    public static final int DEFAULT_TIME = 200;
    private static final List<Match> RECIPES = new ArrayList<>();
    private FDPotRecipes() {
    }
    public static void add(ItemStack result, ItemStack container, float experience, List<Ingredient> ingredients) {
        RECIPES.add(new Match(result, container, experience, DEFAULT_TIME, ingredients));
    }
    public static List<Match> all() {
        return RECIPES;
    }
    public static Match find(List<ItemStack> inputs) {
        for (Match recipe : RECIPES) {
            if (recipe.ingredients.size() == inputs.size()
                    && RecipeMatcher.findMatches(inputs, recipe.ingredients) != null) {
                return recipe;
            }
        }
        CookingPotRecipe fallback = CookingPotRecipeManager.findRecipe(inputs);
        return fallback == null ? null : new Match(fallback.getResultStack().copy(), fallback.getOutputContainer(),
                fallback.getExperience(), fallback.getCookTime(), null);
    }
    public static final class Match {
        public final ItemStack result;
        public final ItemStack container;
        public final float experience;
        public final int cookTime;
        public final List<Ingredient> ingredients;
        private Match(ItemStack result, ItemStack container, float experience, int cookTime,
                      List<Ingredient> ingredients) {
            this.result = result;
            this.container = container;
            this.experience = experience;
            this.cookTime = cookTime;
            this.ingredients = ingredients;
        }
    }
}
