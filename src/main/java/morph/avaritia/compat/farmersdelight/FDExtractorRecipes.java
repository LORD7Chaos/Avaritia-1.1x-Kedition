package morph.avaritia.compat.farmersdelight;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class FDExtractorRecipes {
    public static final int TIME = 200;
    private static final List<Recipe> RECIPES = new ArrayList<>();

    private FDExtractorRecipes() {
    }

    public static void add(Item input, ItemStack... outputs) {
        RECIPES.add(new Recipe(new ItemStack(input), Arrays.asList(outputs)));
    }

    public static Recipe find(ItemStack input) {
        for (Recipe recipe : RECIPES) {
            if (!input.isEmpty() && input.getItem() == recipe.input.getItem()) {
                return recipe;
            }
        }
        return null;
    }

    public static List<Recipe> all() {
        return RECIPES;
    }

    public static final class Recipe {
        public final ItemStack input;
        public final List<ItemStack> outputs;

        private Recipe(ItemStack input, List<ItemStack> outputs) {
            this.input = input;
            this.outputs = outputs;
        }
    }
}
