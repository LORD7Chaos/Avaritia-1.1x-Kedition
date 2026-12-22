package morph.avaritia.compat.spartanweaponry;

import com.oblivioussp.spartanweaponry.init.ItemRegistrySW;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.ExtremeCraftingManager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;

final class SWRecipes {
    private SWRecipes() {
    }

    static void register() {
        ItemStack handle = new ItemStack(ItemRegistrySW.material, 1, 0);
        ItemStack pole = new ItemStack(ItemRegistrySW.material, 1, 1);
        weapon("dagger", new Object[] {"i", "h"},
                'h', handle);
        weapon("longsword", new Object[] {" i ", " i ", "ihi"},
                'h', handle);
        weapon("katana", new Object[] {"  i", " i ", "h  "},
                'h', handle);
        weapon("scythe", new Object[] {"ii ", "  i", " p "},
                'p', pole);
        weapon("saber", new Object[] {" i", " i", "ih"},
                'h', handle);
        weapon("rapier", new Object[] {"  i", "ii ", "hi "},
                'h', handle);
        weapon("greatsword", new Object[] {" i ", "iii", "ihi"},
                'h', handle);
        weapon("hammer", new Object[] {"iii", "iii", " h "},
                'h', handle);
        weapon("warhammer", new Object[] {" i", "ii", " h"},
                'h', handle);
        weapon("spear", new Object[] {"i", "p"},
                'p', pole);
        weapon("halberd", new Object[] {" i", "ii", "ip"},
                'p', pole);
        weapon("pike", new Object[] {"i", "p", "p"},
                'p', pole);
        weapon("lance", new Object[] {"i", "p", "h"},
                'h', handle, 'p', pole);
        weapon("longbow", new Object[] {"hwi", "w s", "iss"},
                'h', handle, 's', "string", 'w', "stickWood");
        weapon("crossbow", new Object[] {"bsi", "sw ", "i h"},
                'h', handle, 's', "string", 'w', "logWood", 'b', Items.BOW);
        weapon("throwing_knife", new Object[] {"hi"},
                'h', handle);
        weapon("throwing_axe", new Object[] {"hi", " i"},
                'h', handle);
        weapon("javelin", new Object[] {"pi"},
                'p', pole);
        weapon("boomerang", new Object[] {"iww", "w  ", "w  "},
                'w', "plankWood");
        weapon("battleaxe", new Object[] {"iii", "isi", " h "},
                'h', handle, 's', "stickWood");
        weapon("mace", new Object[] {" ii", " si", "h  "},
                'h', handle, 's', "stickWood");
        weapon("glaive", new Object[] {" i", " i", "ip"},
                'p', pole);
        weapon("quarterstaff", new Object[] {"  i", " p ", "i  "},
                'p', pole);
        weapon("parrying_dagger", new Object[] {" i", "ih"},
                'h', handle);
        weapon("caestus", new Object[] {"i", "c"},
                'c', base("caestus"));
        weapon("club", new Object[] {"i", "c"},
                'c', base("club_wood"));
    }

    private static ItemStack base(String name) {
        Item item = Item.getByNameOrId("spartanweaponry:" + name);
        return item == null ? ItemStack.EMPTY : new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE);
    }

    private static void weapon(String weapon, Object[] pattern, Object... keys) {
        Item crystal = SWContent.get(weapon, SWContent.CRYSTAL);
        if (crystal == null) {
            return;
        }
        for (Object key : keys) {
            if (key instanceof ItemStack && ((ItemStack) key).isEmpty()) {
                return;
            }
        }
        Item neutronium = SWContent.get(weapon, SWContent.NEUTRONIUM);
        Item infinity = SWContent.get(weapon, SWContent.INFINITY);
        List<Object> shaped = new ArrayList<>(Arrays.asList(pattern));
        shaped.addAll(Arrays.asList(keys));
        shaped.add('i');
        shaped.add(ModItems.crystal_matrix_ingot);
        add(crystal, shaped.toArray());
        add(neutronium, " B ", "IWI", " I ",
                'B', new ItemStack(ModBlocks.resource, 1, 0),
                'I', ModItems.neutronium_ingot,
                'W', any(crystal));
        ExtremeCraftingManager.addRecipe("sw_" + weapon + "_infinity", new ItemStack(infinity),
                "         ",
                " GnIBInG ",
                " nLNCNLn ",
                " INCXCNI ",
                " BCXWXCB ",
                " INCXCNI ",
                " nLNCNLn ",
                " GnIBInG ",
                "         ",
                'G', ModItems.neutronium_gear,
                'n', ModItems.neutron_nugget,
                'I', ModItems.infinity_ingot,
                'B', new ItemStack(ModBlocks.resource, 1, 0),
                'L', ModItems.diamond_lattice,
                'N', ModItems.neutronium_ingot,
                'C', ModItems.crystal_matrix_ingot,
                'X', ModItems.infinity_catalyst,
                'W', any(neutronium));
    }
    private static ItemStack any(Item item) {
        return new ItemStack(item, 1, OreDictionary.WILDCARD_VALUE);
    }
    private static void add(Item result, Object... recipe) {
        GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", "sw_" + result.getRegistryName().getPath()),
                null, new ItemStack(result), recipe);
    }
}
