package morph.avaritia.compat;

import morph.avaritia.handler.ConfigHandler;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class Compat {
   public static boolean tweak = Loader.isModLoaded("crafftteaker");
   public static boolean ae2 = Loader.isModLoaded("appliedenergistics2") && ConfigHandler.ae2;
   public static boolean thaumic = Loader.isModLoaded("thaumcraft") && ConfigHandler.thaumic;
   public static boolean farmers = Loader.isModLoaded("farmersdelight") && ConfigHandler.farmersDelight;
   public static boolean spartan = Loader.isModLoaded("spartanweaponry") && ConfigHandler.spartanWeaponry;
   public static boolean thermal = Loader.isModLoaded("thermalexpansion") && Loader.isModLoaded("mixinbooter")
         && ConfigHandler.thermalExpansion;
   public static boolean enderio = Loader.isModLoaded("enderio") && ConfigHandler.enderIO;
   public static boolean botan = Loader.isModLoaded("botania") && ConfigHandler.botan;
   public static boolean blood = Loader.isModLoaded("bloodmagic") && ConfigHandler.blood;
   public static boolean forestry = Loader.isModLoaded("forestry") && ConfigHandler.forestry;
   public static boolean te = Loader.isModLoaded("thermalexpansion") && ConfigHandler.te;

   public static void compatifyPreInit() {
   }

   public static Block getBlock(String mod, String block) throws Compat.ItemNotFoundException {
      Block target = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(mod, block));
      if (target == null) {
         throw new Compat.ItemNotFoundException(mod, block);
      } else {
         return target;
      }
   }

   public static Item getItem(String mod, String item) throws Compat.ItemNotFoundException {
      Item target = (Item)ForgeRegistries.ITEMS.getValue(new ResourceLocation(mod, item));
      if (target == null) {
         throw new Compat.ItemNotFoundException(mod, item);
      } else {
         return target;
      }
   }

   public static class ItemNotFoundException extends Exception {
      public ItemNotFoundException(String mod, String item) {
         super("Unable to find " + item + " in mod " + mod + "! Are you using the correct version of the mod?");
      }
   }
}
