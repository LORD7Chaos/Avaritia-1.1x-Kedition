package morph.avaritia.factory;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.gui.IGhostIngredientHandler;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class FactoryGhostHandler implements IGhostIngredientHandler<GuiRecipeFactory> {
    @Override
    public <I> List<Target<I>> getTargets(GuiRecipeFactory gui, I ingredient, boolean doStart) {
        List<Target<I>> targets = new ArrayList<>();
        if (!(ingredient instanceof ItemStack)) {
            return targets;
        }
        ContainerRecipeFactory factory = (ContainerRecipeFactory) gui.inventorySlots;
        for (int i = 0; i < factory.ghostSlots(); i++) {
            Slot slot = factory.getSlot(i);
            Rectangle area = new Rectangle(gui.getGuiLeft() + slot.xPos, gui.getGuiTop() + slot.yPos, 16, 16);
            int index = i;
            targets.add(new Target<I>() {
                @Override
                public Rectangle getArea() {
                    return area;
                }

                @Override
                public void accept(I dragged) {
                    ItemStack stack = ((ItemStack) dragged).copy();
                    stack.setCount(1);
                    factory.setGhost(index, stack);
                    FactoryPacket.sendSlot(factory.windowId, index, stack);
                }
            });
        }
        return targets;
    }

    @Override
    public void onComplete() {
    }
}
