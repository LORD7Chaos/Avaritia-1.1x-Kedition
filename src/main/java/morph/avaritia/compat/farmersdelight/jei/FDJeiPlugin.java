package morph.avaritia.compat.farmersdelight.jei;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import morph.avaritia.compat.Compat;

@JEIPlugin
public class FDJeiPlugin implements IModPlugin {
    @Override
    public void registerCategories(IRecipeCategoryRegistration registry) {
        if (Compat.farmers) {
            FDJei.registerCategories(registry);
        }
    }
    @Override
    public void register(IModRegistry registry) {
        if (Compat.farmers) {
            FDJei.register(registry);
        }
    }
}
