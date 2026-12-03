package morph.avaritia.init;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import morph.avaritia.handler.ConfigHandler;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.extreme.ExtremeShapelessRecipe;
import morph.avaritia.recipe.extreme.IExtremeRecipe;
import morph.avaritia.util.Lumberjack;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;
import org.apache.logging.log4j.Level;

public class FoodRecipes {
   private static final String[] sacredCropNames = new String[]{
      "cropWheat",
      "cropCarrot",
      "cropBeetroot",
      "cropPotato",
      "cropApple",
      "cropMelon",
      "cropPumpkin",
      "cropCactus",
      "cropMushroomRed",
      "cropMushroomBrown",
      "cropCherry"
   };
   private static final String[] forbiddenCropNames = new String[]{
      "cropEdibleroot",
      "cropWhitemushroom",
      "CropBeet",
      "cropCotton",
      "cropPoppy",
      "cropTulipRed",
      "cropTulipWhite",
      "cropDaisy",
      "cropTulipPink",
      "cropAllium",
      "cropOrchid",
      "cropTulipOrange",
      "cropDandelion",
      "cropShroomRed",
      "cropShroomBrown",
      "cropFerranium",
      "cropAurigold",
      "cropDiamahlia",
      "cropLapender",
      "cropEmeryllis",
      "cropRedstodendron",
      "cropCuprosia",
      "cropPetinia",
      "cropPlombean",
      "cropSilverweed",
      "cropJaslumine",
      "cropNiccissus",
      "cropPlatiolus",
      "cropOsmonium",
      "cropSandPear",
      "cropCitron"
   };
   private static final String[] knownMeatEntries = new String[]{"ingotMeatRaw", "dustMeat", "rawMutton"};
   private static List<ItemStack> knownMeats = new ArrayList<>();
   private static Random randy;

   public static void initFoodRecipes() {
      if (ConfigHandler.boringFood) {
         List<Ingredient> ings = new ArrayList<>();
         ings.add(Ingredient.fromStacks(new ItemStack[]{new ItemStack(Items.POTIONITEM, 1)}));
         ings.add(Ingredient.fromItem(Items.CARROT));
         ings.add(Ingredient.fromItem(Items.POTATO));
         ings.add(Ingredient.fromItem(Items.BEETROOT));
         ings.add(Ingredient.fromItem(Items.BONE));
         ings.add(Ingredient.fromItem(Items.SUGAR));
         ings.add(Ingredient.fromStacks(new ItemStack[]{new ItemStack(Blocks.MELON_BLOCK)}));
         ings.add(Ingredient.fromStacks(new ItemStack[]{new ItemStack(Blocks.CACTUS)}));
         ings.add(Ingredient.fromStacks(new ItemStack[]{new ItemStack(Blocks.RED_MUSHROOM)}));
         ings.add(Ingredient.fromStacks(new ItemStack[]{new ItemStack(Blocks.BROWN_MUSHROOM)}));
         NonNullList<Ingredient> n_ings = NonNullList.create();
         n_ings.addAll(ings);
         IExtremeRecipe recipe = new ExtremeShapelessRecipe(n_ings, new ItemStack(ModItems.ultimate_stew, 1));
         recipe.setRegistryName(new ResourceLocation("avaritia", "ultimate_stew"));
         AvaritiaRecipeManager.EXTREME_RECIPES.put(recipe.getRegistryName(), recipe);
         ings.clear();
         ings.add(Ingredient.fromItem(Items.PORKCHOP));
         ings.add(Ingredient.fromItem(Items.PORKCHOP));
         ings.add(Ingredient.fromItem(Items.POTATO));
         ings.add(Ingredient.fromItem(Items.POTATO));
         ings.add(Ingredient.fromItem(Items.BEEF));
         ings.add(Ingredient.fromItem(Items.BEEF));
         ings.add(Ingredient.fromItem(Items.MUTTON));
         ings.add(Ingredient.fromItem(Items.MUTTON));
         ings.add(Ingredient.fromItem(Items.CHICKEN));
         ings.add(Ingredient.fromItem(Items.CHICKEN));
         n_ings = NonNullList.create();
         n_ings.addAll(ings);
         recipe = new ExtremeShapelessRecipe(n_ings, new ItemStack(ModItems.cosmic_meatballs, 1));
         recipe.setRegistryName(new ResourceLocation("avaritia", "cosmic_meatballs"));
         AvaritiaRecipeManager.EXTREME_RECIPES.put(recipe.getRegistryName(), recipe);
      } else {
         String[] oreNames = OreDictionary.getOreNames();
         List<String> rawCrops = new ArrayList<>();
         List<String> crops = new ArrayList<>();
         List<String> rawMeats = new ArrayList<>();
         List<String> meats = new ArrayList<>();

         for (String oreName : oreNames) {
            if (oreName.startsWith("crop") && !isBannedCrop(oreName) && !oreName.startsWith("cropBotania")) {
               rawCrops.add(oreName);
            }
         }

         for (String crop : sacredCropNames) {
            if (rawCrops.contains(crop)) {
               rawCrops.remove(crop);
               crops.add(crop);
            }
         }

         List<FoodRecipes.FoodInfo> cropSortingList = new ArrayList<>();
         randy = new Random(12345L);

         for (String rawCrop : rawCrops) {
            List<ItemStack> ores = OreDictionary.getOres(rawCrop);
            if (ores.size() > 0) {
               cropSortingList.add(new FoodRecipes.FoodInfo(rawCrop, ores.size()));
            }
         }

         cropSortingList.sort((a, b) -> {
            if (a.count != b.count) {
               return b.count > a.count ? 1 : -1;
            } else {
               return a.orename.compareTo(b.orename);
            }
         });
         Collections.shuffle(cropSortingList, randy);
         cropSortingList.sort((a, b) -> {
            if (a.count != b.count) {
               return b.count > a.count ? 1 : -1;
            } else {
               return 0;
            }
         });
         if (cropSortingList.size() > 80 - crops.size()) {
            int shouldHave = 80 - crops.size();
            cropSortingList = cropSortingList.subList(0, shouldHave);
         }

         for (FoodRecipes.FoodInfo aCropSortingList : cropSortingList) {
            crops.add(aCropSortingList.orename);
         }

         int croptypes = crops.size();
         int cropmultiplier = 1;

         while (croptypes * cropmultiplier < 8) {
            cropmultiplier++;
         }

         int makesstew = (int)Math.round(croptypes * cropmultiplier / 9.0);
         NonNullList<Ingredient> stewInputs = NonNullList.create();
         stewInputs.add(Ingredient.fromStacks(new ItemStack[]{ModItems.neutron_pile}));

         for (String crop : crops) {
            for (int j = 0; j < cropmultiplier; j++) {
               stewInputs.add(new OreIngredient(crop));
            }
         }

         IExtremeRecipe stew_recipe = new ExtremeShapelessRecipe(stewInputs, new ItemStack(ModItems.ultimate_stew, makesstew));
         stew_recipe.setRegistryName(new ResourceLocation("avaritia", "ultimate_stew"));
         AvaritiaRecipeManager.EXTREME_RECIPES.put(stew_recipe.getRegistryName(), stew_recipe);
         List<FoodRecipes.FoodInfo> meatSortingList = new ArrayList<>();
         randy = new Random(54321L);

         for (String knownMeatEntry : knownMeatEntries) {
            if (OreDictionary.doesOreNameExist(knownMeatEntry)) {
               List<ItemStack> meatstacks = OreDictionary.getOres(knownMeatEntry);
               if (!meatstacks.isEmpty()) {
                  rawMeats.add(knownMeatEntry);
                  meatSortingList.add(new FoodRecipes.FoodInfo(knownMeatEntry, meatstacks.size()));
               }
            }
         }

         Lumberjack.log(Level.INFO, "rawMeats: " + rawMeats);
         Lumberjack.log(Level.INFO, "knownMeats: " + knownMeats);
         meatSortingList.sort((a, b) -> {
            if (a.count != b.count) {
               return b.count > a.count ? 1 : -1;
            } else {
               return a.orename.compareTo(b.orename);
            }
         });
         meatSortingList.sort((a, b) -> {
            if (a.count != b.count) {
               return b.count > a.count ? 1 : -1;
            } else {
               return randy.nextBoolean() ? 1 : -1;
            }
         });
         if (meatSortingList.size() > 80 - meats.size() - knownMeats.size()) {
            int shouldHave = 80 - meats.size() - knownMeats.size();
            meatSortingList = meatSortingList.subList(0, shouldHave);
         }

         for (FoodRecipes.FoodInfo aMeatSortingList : meatSortingList) {
            meats.add(aMeatSortingList.orename);
         }

         int meattypes = meats.size() + knownMeats.size();
         int meatmultiplier = 1;

         while (meattypes * meatmultiplier < 8) {
            meatmultiplier++;
         }

         int makesmeatballs = (int)Math.round(meattypes * meatmultiplier / 9.0);
         NonNullList<Ingredient> meatballInputs = NonNullList.create();
         meatballInputs.add(Ingredient.fromStacks(new ItemStack[]{ModItems.neutron_pile}));

         for (ItemStack knownMeat : knownMeats) {
            for (int j = 0; j < meatmultiplier; j++) {
               meatballInputs.add(Ingredient.fromStacks(new ItemStack[]{knownMeat}));
            }
         }

         for (String meat : meats) {
            for (int j = 0; j < meatmultiplier; j++) {
               meatballInputs.add(new OreIngredient(meat));
            }
         }

         IExtremeRecipe metaball_recipe = new ExtremeShapelessRecipe(meatballInputs, new ItemStack(ModItems.cosmic_meatballs, makesmeatballs));
         metaball_recipe.setRegistryName(new ResourceLocation("avaritia", "cosmic_meatballs"));
         AvaritiaRecipeManager.EXTREME_RECIPES.put(metaball_recipe.getRegistryName(), metaball_recipe);
      }
   }

   private static boolean isBannedCrop(String crop) {
      for (String ban : forbiddenCropNames) {
         if (ban.equals(crop)) {
            return true;
         }
      }

      return false;
   }

   static {
      knownMeats.add(new ItemStack(Items.PORKCHOP));
      knownMeats.add(new ItemStack(Items.POTATO));
      knownMeats.add(new ItemStack(Items.BEEF));
      knownMeats.add(new ItemStack(Items.MUTTON));
      knownMeats.add(new ItemStack(Items.CHICKEN));
      OreDictionary.registerOre("cropCactus", new ItemStack(Blocks.CACTUS));
      OreDictionary.registerOre("cropMushroomRed", new ItemStack(Blocks.RED_MUSHROOM));
      OreDictionary.registerOre("cropMushroomBrown", new ItemStack(Blocks.BROWN_MUSHROOM));
   }

   private static class FoodInfo {
      public final String orename;
      public final int count;

      public FoodInfo(String orename, int count) {
         this.orename = orename;
         this.count = count;
      }

      @Override
      public String toString() {
         return this.orename + ": " + this.count;
      }
   }
}
