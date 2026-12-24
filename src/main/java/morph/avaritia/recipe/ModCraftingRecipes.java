package morph.avaritia.recipe;

import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.util.NonNullList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class ModCraftingRecipes {
   private ModCraftingRecipes() {}

   private static Ingredient of(ItemStack stack) {
      return Ingredient.fromStacks(stack);
   }

   private static Ingredient of(Item item) {
      return Ingredient.fromStacks(new ItemStack(item));
   }

   private static void add(String name, ItemStack result, Object... recipe) {
      GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", name), null, result, recipe);
   }

   public static void register() {
      Ingredient catalyst = of(ModItems.infinity_catalyst);
      Ingredient infinityIngot = of(ModItems.infinity_ingot);
      Ingredient infinityCoal = of(ModItems.infinity_coal);
      Ingredient starfuel = of(ModItems.starfuel);
      Ingredient neutronIngot = of(ModItems.neutronium_ingot);
      Ingredient nugget = of(ModItems.neutron_nugget);
      Ingredient pile = of(ModItems.neutron_pile);
      Ingredient crystalIngot = of(ModItems.crystal_matrix_ingot);
      Ingredient lattice = of(ModItems.diamond_lattice);
      Ingredient neutronBlock = of(new ItemStack(ModBlocks.resource, 1, 0));
      Ingredient coalBlock = of(new ItemStack(Blocks.COAL_BLOCK));
      Ingredient tripleFurnace = of(new ItemStack(ModBlocks.triple_compressed_furnace));

      add("collector_combiner", new ItemStack(ModBlocks.collector_combiner),
         "CGC", "GXG", "CGC", 'C', of(new ItemStack(ModBlocks.neutron_collector)), 'G', of(ModItems.neutronium_gear), 'X', catalyst);

      ShapedOreRecipe infinityFurnaceRecipe = new ShapedOreRecipe(null, new ItemStack(ModBlocks.infinity_furnace),
         "CcC", "IFI", "CIC", 'C', catalyst, 'c', infinityCoal, 'I', infinityIngot, 'F', tripleFurnace) {
         @Override
         public NonNullList<ItemStack> getRemainingItems(InventoryCrafting inv) {
            NonNullList<ItemStack> remaining = super.getRemainingItems(inv);
            for (int i = 0; i < inv.getSizeInventory(); i++) {
               if (inv.getStackInSlot(i).getItem() == ModItems.infinity_coal) {
                  remaining.set(i, ItemStack.EMPTY);
               }
            }
            return remaining;
         }
      };
      infinityFurnaceRecipe.setRegistryName(new ResourceLocation("avaritia", "infinity_furnace"));
      ForgeRegistries.RECIPES.register(infinityFurnaceRecipe);
      add("infinity_coal", new ItemStack(ModItems.infinity_coal),
         "NSN", "SCS", "NSN", 'N', neutronIngot, 'S', starfuel, 'C', catalyst);
      add("neutronium_gear", ModItems.neutronium_gear.copy(),
         "NnN", "nBn", "NnN", 'N', neutronIngot, 'n', nugget, 'B', neutronBlock);
      add("starfuel", ModItems.starfuel.copy(),
         "KIK", "IPI", "KIK", 'K', coalBlock, 'I', crystalIngot, 'P', pile);

      add("crystal_matrix_sword", new ItemStack(ModItems.crystal_matrix_sword), " I ", " I ", " L ", 'I', crystalIngot, 'L', lattice);
      add("crystal_matrix_axe", new ItemStack(ModItems.crystal_matrix_axe), "II ", "IL ", " L ", 'I', crystalIngot, 'L', lattice);
      add("crystal_matrix_pickaxe", new ItemStack(ModItems.crystal_matrix_pickaxe), "III", " L ", " L ", 'I', crystalIngot, 'L', lattice);
      add("crystal_matrix_shovel", new ItemStack(ModItems.crystal_matrix_shovel), " I ", " L ", " L ", 'I', crystalIngot, 'L', lattice);
      add("crystal_matrix_hoe", new ItemStack(ModItems.crystal_matrix_hoe), "II ", " L ", " L ", 'I', crystalIngot, 'L', lattice);

      add("neutronium_sword", new ItemStack(ModItems.neutronium_sword), " B ", "IWI", " I ", 'B', neutronBlock, 'I', neutronIngot,
         'W', of(new ItemStack(ModItems.crystal_matrix_sword, 1, OreDictionary.WILDCARD_VALUE)));
      add("neutronium_pickaxe", new ItemStack(ModItems.neutronium_pickaxe), " B ", "IWI", " I ", 'B', neutronBlock, 'I', neutronIngot,
         'W', of(new ItemStack(ModItems.crystal_matrix_pickaxe, 1, OreDictionary.WILDCARD_VALUE)));
      add("neutronium_hoe", new ItemStack(ModItems.neutronium_hoe), " B ", "IWI", " I ", 'B', neutronBlock, 'I', neutronIngot,
         'W', of(new ItemStack(ModItems.crystal_matrix_hoe, 1, OreDictionary.WILDCARD_VALUE)));
      add("neutronium_shovel", new ItemStack(ModItems.neutronium_shovel), " B ", "IWI", " I ", 'B', neutronBlock, 'I', neutronIngot,
         'W', of(new ItemStack(ModItems.crystal_matrix_shovel, 1, OreDictionary.WILDCARD_VALUE)));
      add("neutronium_axe", new ItemStack(ModItems.neutronium_axe), " B ", "IWI", " I ", 'B', neutronBlock, 'I', neutronIngot,
         'W', of(new ItemStack(ModItems.crystal_matrix_axe, 1, OreDictionary.WILDCARD_VALUE)));
   }
}
