package morph.avaritia.factory;

import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.minecraft.CraftTweakerMC;
import java.io.IOException;
import morph.avaritia.compat.crafttweaker.Compressor;
import morph.avaritia.compat.crafttweaker.ExtremeCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextComponentTranslation;
import org.apache.logging.log4j.LogManager;

final class RecipeFactoryActions {
    private RecipeFactoryActions() {
    }

    static void run(ContainerRecipeFactory container, EntityPlayer player, boolean create) {
        if (!player.capabilities.isCreativeMode && !player.canUseCommand(2, "")) {
            say(player, "denied");
            return;
        }
        ItemStack output = container.getOutput().copy();
        String key = output.getItem().getRegistryName() + "@" + output.getMetadata();
        String type = container.compressor ? "Compressor" : "ExtremeCrafting";
        try {
            if (create) {
                String name = "factory_" + output.getItem().getRegistryName().toString().replace(':', '_')
                        + "_" + Long.toString(System.currentTimeMillis(), 36);
                RecipeScript.add(container.compressor ? compressor(container, name, output) : table(container, name, output), key);
                say(player, "created", output.getDisplayName());
            } else {
                ItemStack single = output.copy();
                single.setCount(1);
                IItemStack stack = CraftTweakerMC.getIItemStack(single);
                if (container.compressor) {
                    Compressor.remove(stack);
                } else {
                    ExtremeCrafting.remove(stack);
                }
                RecipeScript.remove("mods.avaritia." + type + ".remove(" + stack.toCommandString() + ");", key);
                say(player, "removed", output.getDisplayName());
            }
        } catch (IOException | RuntimeException e) {
            LogManager.getLogger("Avaritia").error("Recipe factory failed", e);
            say(player, "failed");
        }
    }

    private static String compressor(ContainerRecipeFactory container, String name, ItemStack output) {
        IItemStack result = CraftTweakerMC.getIItemStack(output);
        IItemStack input = CraftTweakerMC.getIItemStack(container.getInput(0));
        Compressor.add(name, result, container.getAmount(), input, true);
        return "mods.avaritia.Compressor.add(\"" + name + "\", " + result.toCommandString() + ", " + container.getAmount()
                + ", " + input.toCommandString() + ", true);";
    }

    private static String table(ContainerRecipeFactory container, String name, ItemStack output) {
        int left = 9;
        int top = 9;
        int right = 0;
        int bottom = 0;
        for (int i = 0; i < 81; i++) {
            if (!container.getInput(i).isEmpty()) {
                left = Math.min(left, i % 9);
                right = Math.max(right, i % 9);
                top = Math.min(top, i / 9);
                bottom = Math.max(bottom, i / 9);
            }
        }
        int shiftX = (9 - (right - left + 1)) / 2 - left;
        int shiftY = (9 - (bottom - top + 1)) / 2 - top;
        IItemStack result = CraftTweakerMC.getIItemStack(output);
        IIngredient[][] grid = new IIngredient[9][9];
        StringBuilder rows = new StringBuilder();
        for (int y = 0; y < 9; y++) {
            rows.append(y == 0 ? "[" : ", [");
            for (int x = 0; x < 9; x++) {
                int fromX = x - shiftX;
                int fromY = y - shiftY;
                boolean used = fromX >= left && fromX <= right && fromY >= top && fromY <= bottom;
                ItemStack stack = used ? container.getInput(fromX + fromY * 9) : ItemStack.EMPTY;
                IItemStack item = stack.isEmpty() ? null : CraftTweakerMC.getIItemStack(stack);
                grid[y][x] = item;
                rows.append(x == 0 ? "" : ", ").append(item == null ? "null" : item.toCommandString());
            }
            rows.append(']');
        }
        ExtremeCrafting.addShaped(name, result, grid);
        return "mods.avaritia.ExtremeCrafting.addShaped(\"" + name + "\", " + result.toCommandString() + ", [" + rows + "]);";
    }

    private static void say(EntityPlayer player, String message, Object... args) {
        player.sendMessage(new TextComponentTranslation("chat.avaritia.recipe_factory." + message, args));
    }
}
