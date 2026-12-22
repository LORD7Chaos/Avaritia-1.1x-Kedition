package morph.avaritia.compat.farmersdelight.jei;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.item.ItemStack;

final class PotEntry implements IRecipeWrapper {
    final List<List<ItemStack>> inputs;
    final ItemStack container;
    final ItemStack result;

    PotEntry(List<List<ItemStack>> inputs, ItemStack container, ItemStack result) {
        this.inputs = inputs;
        this.container = container;
        this.result = result;
    }

    @Override
    public void getIngredients(IIngredients ingredients) {
        List<List<ItemStack>> all = new ArrayList<>(inputs);
        if (!container.isEmpty()) {
            all.add(Collections.singletonList(container));
        }
        ingredients.setInputLists(VanillaTypes.ITEM, all);
        ingredients.setOutput(VanillaTypes.ITEM, result);
    }
}
