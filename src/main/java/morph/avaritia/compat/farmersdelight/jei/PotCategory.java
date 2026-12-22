package morph.avaritia.compat.farmersdelight.jei;

import java.util.Collections;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

final class PotCategory implements IRecipeCategory<PotEntry> {
    private final IDrawable background;

    PotCategory(IGuiHelper helper) {
        background = helper.drawableBuilder(new ResourceLocation("avaritia", "textures/gui/fd/jei/extreme_cooking_pot.png"),
                0, 0, 190, 163).setTextureSize(256, 256).build();
    }

    @Override
    public String getUid() {
        return FDJei.COOKING;
    }

    @Override
    public String getTitle() {
        return I18n.format("tile.avaritia.fd.extreme_cooking_pot.name");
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
    public void setRecipe(IRecipeLayout layout, PotEntry entry, IIngredients ingredients) {
        IGuiItemStackGroup slots = layout.getItemStacks();
        int index = 0;
        for (; index < entry.inputs.size() && index < 81; index++) {
            slots.init(index, true, 1 + index % 9 * 18, 1 + index / 9 * 18);
            slots.set(index, entry.inputs.get(index));
        }
        if (!entry.container.isEmpty()) {
            slots.init(81, true, 167, 98);
            slots.set(81, Collections.singletonList(entry.container));
        }
        slots.init(83, false, 167, 73);
        slots.set(83, entry.result);
        slots.init(82, false, 167, 136);
        slots.set(82, entry.result);
    }
}
