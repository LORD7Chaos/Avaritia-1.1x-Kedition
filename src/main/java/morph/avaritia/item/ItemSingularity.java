package morph.avaritia.item;

import codechicken.lib.item.ItemMultiType;
import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.util.TextUtils;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemSingularity extends ItemMultiType implements IHaloRenderItem, IModelRegister {
   public ItemSingularity(CreativeTabs tab, String registryName) {
      super(tab, registryName);
   }

   @Override
   public String getTranslationKey(ItemStack stack) {
      return "item.singularity." + this.names.getOrDefault(stack.getMetadata(), "iron");
   }

   public EnumRarity getRarity(ItemStack stack) {
      return EnumRarity.UNCOMMON;
   }

   public void addInformation(ItemStack stack, @Nullable World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      int meta = stack.getMetadata();
      if (meta == 10) {
         tooltip.add(TextUtils.makeFabulous(I18n.translateToLocal("tooltip.claybalance.desc")));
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
