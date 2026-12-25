package morph.avaritia.compat.jei;

import mezz.jei.api.IGuiHelper;
import mezz.jei.api.IJeiHelpers;
import mezz.jei.api.IJeiRuntime;
import mezz.jei.api.IRecipeRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.VanillaRecipeCategoryUid;
import mezz.jei.ingredients.Ingredients;
import mezz.jei.plugins.vanilla.furnace.FuelRecipe;
import net.minecraft.client.resources.I18n;
import java.lang.reflect.Field;
import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.IModRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import morph.avaritia.client.gui.GUIExtremeCrafting;
import morph.avaritia.client.gui.GUINeutroniumCompressor;
import morph.avaritia.compat.jei.compressor.CompressorRecipeCategory;
import morph.avaritia.compat.jei.compressor.CompressorRecipeWrapper;
import morph.avaritia.compat.jei.extreme.ExtremeCraftingCategory;
import morph.avaritia.compat.jei.extreme.ExtremeRecipeWrapper;
import morph.avaritia.container.ContainerExtremeCrafting;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.compressor.ICompressorRecipe;
import morph.avaritia.recipe.extreme.ExtremeShapedRecipe;
import morph.avaritia.recipe.extreme.ExtremeShapelessRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

@JEIPlugin
public class AvaritiaJEIPlugin implements IModPlugin {
   public static final String EXTREME_CRAFTING = "Avatitia.Extreme";
   public static final String NEUTRONIUM_COMPRESSOR = "Avatitia.Compressor";
   public static IJeiHelpers jeiHelpers;
   public static IDrawableStatic extreme_crafting;
   public static IDrawableStatic neutronium_compressor;
   public static IDrawableStatic static_singularity;

   public void registerCategories(IRecipeCategoryRegistration registry) {
      registry.addRecipeCategories(new IRecipeCategory[]{new ExtremeCraftingCategory(registry.getJeiHelpers().getGuiHelper())});
      registry.addRecipeCategories(new IRecipeCategory[]{new CompressorRecipeCategory()});
   }

   @Override
   public void registerItemSubtypes(mezz.jei.api.ISubtypeRegistry subtypeRegistry) {
      subtypeRegistry.registerSubtypeInterpreter(ModItems.custom_singularity, stack -> morph.avaritia.item.ItemCustomSingularity.getType(stack));
   }

   public void register(IModRegistry registry) {
      jeiHelpers = registry.getJeiHelpers();
      IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
      setupDrawables(guiHelper);
      for (net.minecraft.block.Block furnace : new net.minecraft.block.Block[]{morph.avaritia.init.ModBlocks.compressed_furnace, morph.avaritia.init.ModBlocks.double_compressed_furnace, morph.avaritia.init.ModBlocks.triple_compressed_furnace}) {
         registry.addRecipeCatalyst(new net.minecraft.item.ItemStack(furnace), mezz.jei.api.recipe.VanillaRecipeCategoryUid.SMELTING, mezz.jei.api.recipe.VanillaRecipeCategoryUid.FUEL);
      }
      registry.addRecipes(AvaritiaRecipeManager.EXTREME_RECIPES.values(), "Avatitia.Extreme");
      registry.handleRecipes(ExtremeShapedRecipe.class, ExtremeRecipeWrapper::new, "Avatitia.Extreme");
      registry.handleRecipes(ExtremeShapelessRecipe.class, ExtremeRecipeWrapper::new, "Avatitia.Extreme");
      registry.addRecipeCatalyst(new ItemStack(ModBlocks.extremeCraftingTable), new String[]{"Avatitia.Extreme"});
      registry.getRecipeTransferRegistry().addRecipeTransferHandler(
            new morph.avaritia.compat.jei.extreme.ExtremeTransferHandler(jeiHelpers.recipeTransferHandlerHelper()), "Avatitia.Extreme");
      registry.addGhostIngredientHandler(morph.avaritia.factory.GuiRecipeFactory.class, new morph.avaritia.factory.FactoryGhostHandler());
      registry.addRecipeClickArea(GUIExtremeCrafting.class, 175, 79, 28, 26, new String[]{"Avatitia.Extreme"});
      registry.addRecipes(AvaritiaRecipeManager.COMPRESSOR_RECIPES.values(), "Avatitia.Compressor");
      registry.handleRecipes(ICompressorRecipe.class, CompressorRecipeWrapper::new, "Avatitia.Compressor");
      registry.addRecipeClickArea(GUINeutroniumCompressor.class, 62, 35, 22, 15, new String[]{"Avatitia.Compressor"});
      registry.addRecipeCatalyst(new ItemStack(ModBlocks.neutronium_compressor), new String[]{"Avatitia.Compressor"});
      if (morph.avaritia.compat.Compat.botan) {
         for (net.minecraft.block.Block pool : new net.minecraft.block.Block[]{ModBlocks.crystal_matrix_mana_pool, ModBlocks.neutronium_mana_pool, ModBlocks.infinity_mana_pool}) {
            registry.addRecipeCatalyst(new ItemStack(pool), "botania.manaPool");
         }
      }
   }

   @Override
   public void onRuntimeAvailable(IJeiRuntime runtime) {
      if (ModItems.infinity_coal == null) return;
      IRecipeRegistry registry = runtime.getRecipeRegistry();
      IRecipeCategory<?> category = registry.getRecipeCategory(VanillaRecipeCategoryUid.FUEL);
      if (category == null) return;

      IFocus<ItemStack> focus = registry.createFocus(IFocus.Mode.INPUT, new ItemStack(ModItems.infinity_coal));
      try {
         Field field = FuelRecipe.class.getDeclaredField("smeltCountString");
         field.setAccessible(true);
         for (IRecipeWrapper wrapper : registry.getRecipeWrappers(category, focus)) {
            if (!(wrapper instanceof FuelRecipe)) continue;
            Ingredients ingredients = new Ingredients();
            wrapper.getIngredients(ingredients);
            List<List<ItemStack>> inputs = ingredients.getInputs(VanillaTypes.ITEM);
            if (inputs.size() != 1 || inputs.get(0).isEmpty()) continue;
            if (inputs.get(0).stream().allMatch(stack -> !stack.isEmpty() && stack.getItem() == ModItems.infinity_coal)) {
               field.set(wrapper, I18n.format("avaritia.jei.fuel.infinite"));
            }
         }
      } catch (ReflectiveOperationException | RuntimeException e) {
         java.util.logging.Logger.getLogger("Avaritia").log(java.util.logging.Level.WARNING,
               "Could not update the Infinity Coal fuel recipe in JEI", e);
      }
   }

   private static void setupDrawables(IGuiHelper helper) {
      ResourceLocation location = new ResourceLocation("avaritia:textures/gui/extreme_jei.png");
      extreme_crafting = helper.createDrawable(location, 0, 0, 189, 163);
      location = new ResourceLocation("avaritia:textures/gui/compressor.png");
      neutronium_compressor = helper.createDrawable(location, 37, 29, 102, 41);
      static_singularity = helper.createDrawable(location, 176, 16, 16, 16);
   }
}
