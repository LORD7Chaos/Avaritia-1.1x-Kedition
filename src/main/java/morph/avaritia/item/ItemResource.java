package morph.avaritia.item;

import codechicken.lib.item.ItemMultiType;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.init.AvaritiaTextures;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemResource extends ItemMultiType implements IHaloRenderItem, IModelRegister {
   protected HashMap<Integer, EnumRarity> rarityMap = new HashMap<>();

   public ItemResource(CreativeTabs tab, String registryName) {
      super(tab, registryName);
   }

   @Override
   public String getTranslationKey(ItemStack stack) {
      return "item.resource." + this.names.getOrDefault(stack.getMetadata(), "diamond_lattice");
   }

   public ItemStack registerItem(String name, EnumRarity rarity) {
      ItemStack stack = super.registerItem(name);

      for (Entry<Integer, String> entry : this.names.entrySet()) {
         if (entry.getValue().equals(name)) {
            this.rarityMap.put(entry.getKey(), rarity);
            break;
         }
      }

      return stack;
   }

   public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      int meta = stack.getMetadata();
      if (meta != 0) {
         tooltip.add(TextFormatting.DARK_GRAY + "" + TextFormatting.ITALIC + I18n.translateToLocal("tooltip." + this.getTranslationKey(stack) + ".desc"));
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public boolean shouldDrawHalo(ItemStack stack) {
      int meta = stack.getMetadata();
      return (meta >= 2 && meta <= 6) || meta == 8 || meta == 9;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public TextureAtlasSprite getHaloTexture(ItemStack stack) {
      int meta = stack.getMetadata();
      return (meta != 2 && meta != 3 && meta != 4 && meta != 9 ? AvaritiaTextures.HALO : AvaritiaTextures.HALO_NOISE);
   }

   @SideOnly(Side.CLIENT)
   @Override
   public int getHaloSize(ItemStack stack) {
      int meta = stack.getMetadata();
      switch (meta) {
         case 5:
         case 6:
            return 10;
         default:
            return 8;
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public boolean shouldDrawPulse(ItemStack stack) {
      int meta = stack.getMetadata();
      return meta == 5 || meta == 6;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public int getHaloColour(ItemStack stack) {
      int meta = stack.getMetadata();
      if (meta == 2) {
         return 872415231;
      } else if (meta == 3) {
         return 1308622847;
      } else {
         return meta == 4 || meta == 9 ? -1711276033 : -16777216;
      }
   }

   public boolean hasCustomEntity(ItemStack stack) {
      int meta = stack.getMetadata();
      return meta == 5 || meta == 6;
   }

   public Entity createEntity(World world, Entity location, ItemStack itemstack) {
      int meta = itemstack.getMetadata();
      return meta != 5 && meta != 6 ? null : new EntityImmortalItem(world, location, itemstack);
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      super.registerModels();

      for (int meta : this.names.keySet()) {
         if (!(meta == 2 || meta == 3 || meta == 4 || meta == 5 || meta == 6 || meta == 8 || meta == 9)) continue;
         String name = (String)this.names.get(meta);
         ModelResourceLocation location = new ModelResourceLocation(this.getRegistryName(), "type=" + name);
         IBakedModel wrapped = new HaloRenderItem(TransformUtils.DEFAULT_ITEM, modelRegistry -> (IBakedModel)modelRegistry.getObject(location));
         ModelRegistryHelper.register(location, wrapped);
      }
   }

   public EnumRarity getRarity(ItemStack stack) {
      return this.rarityMap.getOrDefault(stack.getMetadata(), super.getRarity(stack));
   }
}
