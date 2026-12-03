package morph.avaritia.item;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import morph.avaritia.Avaritia;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.compressor.CompressorRecipe;
import morph.avaritia.util.Lumberjack;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.oredict.OreIngredient;
import org.apache.logging.log4j.Level;

public class ItemCustomSingularity extends Item implements IHaloRenderItem, IModelRegister {
   public static final String NBT_TYPE = "type";
   private static final Pattern NAME = Pattern.compile("^[a-z0-9_]+$");
   private static final Pattern HEX = Pattern.compile("^(#|0x)?[0-9a-fA-F]{6}$");
   private static final String[] RESERVED = {"iron", "gold", "lapis", "redstone", "quartz", "copper", "tin", "lead", "silver", "nickel", "clay"};
   public static final Map<String, Definition> TYPES = new LinkedHashMap<>();

   public static class Definition {
      public final String name;
      public final int background;
      public final int foreground;
      public final String ingredient;
      public final int cost;

      Definition(String name, int background, int foreground, String ingredient, int cost) {
         this.name = name;
         this.background = background;
         this.foreground = foreground;
         this.ingredient = ingredient;
         this.cost = cost;
      }
   }

   public ItemCustomSingularity() {
      this.setRegistryName("custom_singularity");
      this.setTranslationKey("avaritia:custom_singularity");
      this.setHasSubtypes(true);
      this.setCreativeTab(Avaritia.tab);
   }

   public static void loadConfig(java.io.File configDir) {
      net.minecraftforge.common.config.Configuration config = new net.minecraftforge.common.config.Configuration(new java.io.File(configDir, "avaritia_custom_singularities.cfg"));
      config.load();
      net.minecraftforge.common.config.Property list = config.get("custom_singularities", "list", new String[0],
         "Create your own singularities, one per line: name;backgroundRRGGBB;foregroundRRGGBB[;ingredient;cost]\n"
         + "name: lowercase letters, digits and _ (not one of the built-in singularities).\n"
         + "colours: hex RRGGBB, e.g. 8B5A2B.\n"
         + "ingredient (optional): an ore dictionary name or an item id (modid:item[:meta]).\n"
         + "cost (optional, default 1000): how many ingredients the Neutronium Compressor needs.\n"
         + "Example: wood;8B5A2B;D2A679;logWood;1000\n"
         + "Entries are stored in the item's NBT, so reordering them is safe.");
      loadFromConfig(java.util.Arrays.asList(list.getStringList()));
      if (config.hasChanged()) {
         config.save();
      }
   }

   public static void loadFromConfig(List<String> entries) {
      TYPES.clear();
      if (entries == null) {
         return;
      }
      for (String raw : entries) {
         if (raw == null || raw.trim().isEmpty()) {
            continue;
         }
         String[] parts = raw.split(";");
         for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
         }
         if (parts.length < 3) {
            Lumberjack.log(Level.WARN, "Custom singularity \"" + raw + "\" ignored: expected name;background;foreground[;ingredient;cost]");
            continue;
         }
         String name = parts[0].toLowerCase(Locale.ROOT);
         if (!NAME.matcher(name).matches()) {
            Lumberjack.log(Level.WARN, "Custom singularity \"" + raw + "\" ignored: the name may only contain a-z, 0-9 and _");
            continue;
         }
         boolean reserved = false;
         for (String r : RESERVED) {
            reserved |= r.equals(name);
         }
         if (reserved || TYPES.containsKey(name)) {
            Lumberjack.log(Level.WARN, "Custom singularity \"" + raw + "\" ignored: the name \"" + name + "\" is already used");
            continue;
         }
         if (!HEX.matcher(parts[1]).matches() || !HEX.matcher(parts[2]).matches()) {
            Lumberjack.log(Level.WARN, "Custom singularity \"" + raw + "\" ignored: colours must be hex RRGGBB values");
            continue;
         }
         String ingredient = parts.length > 3 && !parts[3].isEmpty() ? parts[3] : null;
         int cost = 1000;
         if (parts.length > 4) {
            try {
               cost = Math.max(1, Integer.parseInt(parts[4]));
            } catch (NumberFormatException e) {
               Lumberjack.log(Level.WARN, "Custom singularity \"" + raw + "\": invalid cost, using 1000");
            }
         }
         TYPES.put(name, new Definition(name, parseHex(parts[1]), parseHex(parts[2]), ingredient, cost));
      }
      if (!TYPES.isEmpty()) {
         Lumberjack.log(Level.INFO, "Loaded " + TYPES.size() + " custom singularities: " + TYPES.keySet());
      }
   }

   private static int parseHex(String s) {
      if (s.startsWith("#")) {
         s = s.substring(1);
      } else if (s.startsWith("0x") || s.startsWith("0X")) {
         s = s.substring(2);
      }
      return Integer.parseInt(s, 16) & 0xFFFFFF;
   }

   public static void registerRecipes(Item item) {
      for (Definition def : TYPES.values()) {
         if (def.ingredient == null) {
            continue;
         }
         Ingredient ingredient = resolveIngredient(def.ingredient);
         if (ingredient == null) {
            Lumberjack.log(Level.WARN, "Custom singularity \"" + def.name + "\": unknown ingredient \"" + def.ingredient + "\", no recipe created");
            continue;
         }
         CompressorRecipe recipe = new CompressorRecipe(getStack(def.name), def.cost, true, NonNullList.from(Ingredient.EMPTY, ingredient));
         ResourceLocation id = new ResourceLocation("avaritia", "custom_singularity_" + def.name);
         recipe.setRegistryName(id);
         AvaritiaRecipeManager.COMPRESSOR_RECIPES.put(id, recipe);
      }
   }

   @Nullable
   private static Ingredient resolveIngredient(String spec) {
      if (spec.indexOf(':') < 0) {
         return new OreIngredient(spec);
      }
      String[] p = spec.split(":");
      Item item = Item.REGISTRY.getObject(new ResourceLocation(p[0], p[1]));
      if (item == null) {
         return null;
      }
      int meta = 0;
      if (p.length > 2) {
         try {
            meta = Integer.parseInt(p[2]);
         } catch (NumberFormatException ignored) {
            return null;
         }
      }
      return Ingredient.fromStacks(new ItemStack(item, 1, meta));
   }

   public static ItemStack getStack(String type) {
      ItemStack stack = new ItemStack(morph.avaritia.init.ModItems.custom_singularity);
      NBTTagCompound tag = new NBTTagCompound();
      tag.setString(NBT_TYPE, type);
      stack.setTagCompound(tag);
      return stack;
   }

   public static String getType(ItemStack stack) {
      NBTTagCompound tag = stack.getTagCompound();
      return tag != null ? tag.getString(NBT_TYPE) : "";
   }

   @Nullable
   private static Definition getDefinition(ItemStack stack) {
      return TYPES.get(getType(stack));
   }

   public static int getColour(ItemStack stack, int tintIndex) {
      Definition def = getDefinition(stack);
      if (def == null) {
         return 0xFF00FF;
      }
      return tintIndex == 0 ? def.background : def.foreground;
   }

   @Override
   public String getItemStackDisplayName(ItemStack stack) {
      String type = getType(stack);
      String key = "item.custom_singularity." + type + ".name";
      if (I18n.canTranslate(key)) {
         return I18n.translateToLocal(key);
      }
      StringBuilder name = new StringBuilder();
      for (String word : type.split("_")) {
         if (word.isEmpty()) {
            continue;
         }
         name.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(' ');
      }
      return name.length() == 0 ? I18n.translateToLocal("item.custom_singularity.unknown.name") : name + I18n.translateToLocal("item.custom_singularity.suffix");
   }

   @Override
   public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
      if (this.isInCreativeTab(tab)) {
         for (String type : TYPES.keySet()) {
            items.add(getStack(type));
         }
      }
   }

   @Override
   public EnumRarity getRarity(ItemStack stack) {
      return EnumRarity.UNCOMMON;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      if (getDefinition(stack) == null) {
         tooltip.add(TextFormatting.RED + I18n.translateToLocal("tooltip.custom_singularity.removed"));
      } else {
         tooltip.add(TextFormatting.GRAY + "" + TextFormatting.ITALIC + I18n.translateToLocal("tooltip.custom_singularity.desc"));
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public boolean shouldDrawHalo(ItemStack stack) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public TextureAtlasSprite getHaloTexture(ItemStack stack) {
      return AvaritiaTextures.HALO;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public int getHaloSize(ItemStack stack) {
      return 4;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public int getHaloColour(ItemStack stack) {
      return -16777216;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public boolean shouldDrawPulse(ItemStack stack) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      ModelResourceLocation location = new ModelResourceLocation("avaritia:singularity", "type=singularity");
      ModelLoader.registerItemVariants(this, new ResourceLocation[]{location});
      IBakedModel wrappedModel = new HaloRenderItem(TransformUtils.DEFAULT_ITEM, modelRegistry -> (IBakedModel)modelRegistry.getObject(location));
      ModelRegistryHelper.register(location, wrappedModel);
      ModelLoader.setCustomMeshDefinition(this, stack -> location);
   }
}
