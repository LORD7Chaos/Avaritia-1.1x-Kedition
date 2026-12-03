package morph.avaritia.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Multimap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import morph.avaritia.Avaritia;
import morph.avaritia.init.ModItems;
import morph.avaritia.util.ItemStackWrapper;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;

public class ItemFracturedOre extends Item {
   public static final String OREKEY = "ore";
   protected static List<ItemStack> emulatedOres = new ArrayList<>();
   protected static Map<String, ItemStack> nameMapping = new HashMap<>();

   public ItemFracturedOre() {
      this.setCreativeTab(Avaritia.tab);
      this.setTranslationKey("avaritia:fractured_ore");
      this.setRegistryName("fractured_ore");
      this.setHasSubtypes(true);
   }

   public ItemStack getStackForOre(ItemStack orestack, int stacksize) {
      NBTTagCompound oretag = ItemFracturedOre.NameStack.saveStackToNBT(orestack);
      ItemStack outstack = new ItemStack(this, stacksize, 0);
      NBTTagCompound stacktag = new NBTTagCompound();
      stacktag.setTag("ore", oretag);
      outstack.setTagCompound(stacktag);
      outstack.setItemDamage(this.getDamage(outstack));
      return outstack;
   }

   public String getItemStackDisplayName(ItemStack stack) {
      if (stack.hasTagCompound() && stack.getTagCompound().hasKey("ore")) {
         NBTTagCompound tag = stack.getTagCompound().getCompoundTag("ore");
         ItemFracturedOre.NameStack namestack = ItemFracturedOre.NameStack.loadFromNBT(tag);
         if (namestack != null) {
            ItemStack orestack = namestack.getStack();
            Item oreitem = orestack.getItem();
            return I18n.format("item.avaritia_fracturedore.prefix", new Object[0]) + " " + oreitem.getItemStackDisplayName(orestack);
         }
      }

      return super.getItemStackDisplayName(stack);
   }

   public int getDamage(ItemStack stack) {
      if (stack.hasTagCompound() && stack.getTagCompound().hasKey("ore")) {
         ItemFracturedOre.NameStack nstack = ItemFracturedOre.NameStack.loadFromNBT(stack.getTagCompound().getCompoundTag("ore"));
         int id = Item.getIdFromItem(nstack.getItem());
         int meta = nstack.damage;
         int out = meta + (id << 4);
         stack.setItemDamage(out);
         return out;
      } else {
         return 0;
      }
   }

   public static void parseOreDictionary() {
      String[] names = OreDictionary.getOreNames();
      ItemFracturedOre fracore = ModItems.fractured_ore;
      Multimap<String, ItemStack> toRegister = HashMultimap.create();
      Set<ItemStackWrapper> antiDupePool = new HashSet<>();

      for (String name : names) {
         if (name.startsWith("ore") && !name.startsWith("oreberry")) {
            for (ItemStack ore : OreDictionary.getOres(name)) {
               ItemStackWrapper compare = new ItemStackWrapper(ore);
               if (!antiDupePool.contains(compare)) {
                  antiDupePool.add(compare);
                  emulatedOres.add(ore.copy());
                  ItemStack frac = fracore.getStackForOre(ore, 1);
                  toRegister.put(name, frac);
               }
            }
         }
      }

      for (String name : toRegister.keySet()) {
         for (ItemStack stack : toRegister.get(name)) {
            ItemStack orestack = ItemFracturedOre.NameStack.loadFromNBT(stack.getTagCompound().getCompoundTag("ore")).getStack();
            int[] oreids = OreDictionary.getOreIDs(orestack);

            for (int oreid : oreids) {
               String oreidname = OreDictionary.getOreName(oreid);
               OreDictionary.registerOre(oreidname, stack);
            }

            ItemStack smeltingResult = FurnaceRecipes.instance().getSmeltingResult(orestack);
            if (smeltingResult != null) {
               float exp = FurnaceRecipes.instance().getSmeltingExperience(orestack);
               GameRegistry.addSmelting(stack, smeltingResult, exp);
            }
         }
      }
   }

   public static class NameStack {
      String name;
      int damage;
      NBTTagCompound tag;
      int size;

      public NameStack(ItemStack source) {
         this(source.getItem().delegate.name().getPath(), source.getMetadata(), source.getCount(), source.getTagCompound());
      }

      public NameStack(String name, int damage, int size, NBTTagCompound nbt) {
         this.name = name;
         this.damage = damage;
         this.tag = nbt;
         this.size = size;
      }

      public NBTTagCompound saveToNBT() {
         NBTTagCompound savetag = new NBTTagCompound();
         savetag.setInteger("meta", this.damage);
         if (this.tag != null) {
            savetag.setTag("nbt", this.tag);
         }

         savetag.setString("name", this.name);
         savetag.setInteger("size", this.size);
         return savetag;
      }

      public static ItemFracturedOre.NameStack loadFromNBT(NBTTagCompound tag) {
         NBTTagCompound stacktag = null;
         if (tag.hasKey("nbt")) {
            stacktag = tag.getCompoundTag("nbt");
         }

         return new ItemFracturedOre.NameStack(tag.getString("name"), tag.getInteger("meta"), tag.getInteger("size"), stacktag);
      }

      public Item getItem() {
         return Item.getByNameOrId(this.name);
      }

      public static NBTTagCompound saveStackToNBT(ItemStack stack) {
         return new ItemFracturedOre.NameStack(stack).saveToNBT();
      }

      public ItemStack getStack() {
         ItemStack stack = new ItemStack(this.getItem(), this.size, this.damage);
         if (this.tag != null) {
            stack.setTagCompound(this.tag.copy());
         }

         return stack;
      }

      @Override
      public String toString() {
         return "NameStack: " + this.size + "x " + this.name + "@" + this.damage + ", " + this.tag;
      }
   }
}
