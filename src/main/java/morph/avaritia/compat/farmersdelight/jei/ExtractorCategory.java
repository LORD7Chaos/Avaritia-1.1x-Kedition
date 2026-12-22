package morph.avaritia.compat.farmersdelight.jei;

import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

final class ExtractorCategory implements IRecipeCategory<ExtractorEntry> {
    private final IDrawable background;

    ExtractorCategory(IGuiHelper helper) {
        background = helper.createDrawable(new ResourceLocation("avaritia", "textures/gui/fd/jei/crop_extractor.png"),
                0, 0, 170, 63);
    }

    @Override
    public String getUid() {
        return FDJei.EXTRACTING;
    }

    @Override
    public String getTitle() {
        return I18n.format("tile.avaritia.fd.crop_extractor.name");
    }

    @Override
    public String getModName() {
        return "Avaritia";
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public void setRecipe(IRecipeLayout layout, ExtractorEntry entry, IIngredients ingredients) {
        IGuiItemStackGroup slots = layout.getItemStacks();
        slots.init(0, true, 35, 20);
        slots.set(0, entry.recipe.input);
        for (int i = 0; i < entry.recipe.outputs.size() && i < 4; i++) {
            slots.init(i + 1, false, 98 + i % 2 * 18, 11 + i / 2 * 18);
            slots.set(i + 1, entry.recipe.outputs.get(i));
        }
    }
}
