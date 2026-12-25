package morph.avaritia.compat.jei.extreme;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import mezz.jei.api.gui.IGuiIngredient;
import mezz.jei.api.gui.IRecipeLayout;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import morph.avaritia.container.ContainerExtremeCrafting;
import morph.avaritia.network.ExtremeTransferPacket;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ExtremeTransferHandler implements IRecipeTransferHandler<ContainerExtremeCrafting> {
    private final IRecipeTransferHandlerHelper helper;

    public ExtremeTransferHandler(IRecipeTransferHandlerHelper helper) {
        this.helper = helper;
    }

    @Override
    public Class<ContainerExtremeCrafting> getContainerClass() {
        return ContainerExtremeCrafting.class;
    }

    @Nullable
    @Override
    public IRecipeTransferError transferRecipe(ContainerExtremeCrafting container, IRecipeLayout layout,
            EntityPlayer player, boolean maxTransfer, boolean doTransfer) {
        List<ItemStack> sources = new ArrayList<>();
        for (int i = 1; i < container.inventorySlots.size(); i++) {
            ItemStack stack = container.getSlot(i).getStack();
            if (!stack.isEmpty()) {
                sources.add(stack);
            }
        }

        Map<Integer, List<ItemStack>> required = new LinkedHashMap<>();
        for (Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry
                : layout.getItemStacks().getGuiIngredients().entrySet()) {
            if (entry.getValue().isInput() && !entry.getValue().getAllIngredients().isEmpty()) {
                required.put(entry.getKey(), entry.getValue().getAllIngredients());
            }
        }

        List<List<Integer>> users = new ArrayList<>();
        for (int i = 0; i < sources.size(); i++) {
            users.add(new ArrayList<>());
        }
        List<Integer> missing = new ArrayList<>();
        for (int slot : required.keySet()) {
            if (!assign(slot, required, sources, users, new boolean[sources.size()])) {
                missing.add(slot);
            }
        }
        if (!missing.isEmpty()) {
            return helper.createUserErrorForSlots(I18n.format("jei.tooltip.error.recipe.transfer.missing"), missing);
        }

        if (doTransfer) {
            Map<Integer, ItemStack> targets = new LinkedHashMap<>();
            for (int i = 0; i < sources.size(); i++) {
                for (int slot : users.get(i)) {
                    ItemStack one = sources.get(i).copy();
                    one.setCount(1);
                    targets.put(slot - 1, one);
                }
            }
            ExtremeTransferPacket.send(container.windowId, maxTransfer, targets);
        }
        return null;
    }

    private static boolean assign(int slot, Map<Integer, List<ItemStack>> required, List<ItemStack> sources,
            List<List<Integer>> users, boolean[] visited) {
        for (int i = 0; i < sources.size(); i++) {
            if (visited[i] || !accepts(required.get(slot), sources.get(i))) {
                continue;
            }
            visited[i] = true;
            List<Integer> assigned = users.get(i);
            if (assigned.size() < sources.get(i).getCount()) {
                assigned.add(slot);
                return true;
            }
            for (int j = 0; j < assigned.size(); j++) {
                if (assign(assigned.get(j), required, sources, users, visited)) {
                    assigned.set(j, slot);
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean accepts(List<ItemStack> options, ItemStack stack) {
        for (ItemStack option : options) {
            if (option != null && ExtremeTransferPacket.same(stack, option)) {
                return true;
            }
        }
        return false;
    }
}
