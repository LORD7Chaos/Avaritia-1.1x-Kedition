package morph.avaritia.compat;

import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public final class CompatTabs {
   public static final CreativeTabs BOTANIA = new CreativeTabs("avaritia.botania") {
      @Override
      public ItemStack createIcon() {
         return new ItemStack(ModBlocks.infinity_mana_pool);
      }

      @Override
      public void displayAllRelevantItems(NonNullList<ItemStack> items) {
         super.displayAllRelevantItems(items);
         for (String type : new String[]{"asgardandelion", "soarleander"}) {
            ItemStack flower = new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation("botania", "specialflower")));
            NBTTagCompound tag = new NBTTagCompound();
            tag.setString("type", type);
            flower.setTagCompound(tag);
            items.add(flower);
         }
      }
   };

   public static final CreativeTabs THAUMCRAFT = new CreativeTabs("avaritia.thaumcraft") {
      @Override
      public ItemStack createIcon() {
         return new ItemStack(ModItems.crystal_studded_cosmic_neutronium_caster);
      }
   };

   public static final CreativeTabs BLOOD_MAGIC = new CreativeTabs("avaritia.bloodmagic") {
      @Override
      public ItemStack createIcon() {
         return new ItemStack(ModItems.armok_orb);
      }
   };

   private CompatTabs() {
   }
}
