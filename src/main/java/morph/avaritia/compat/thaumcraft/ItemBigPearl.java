package morph.avaritia.compat.thaumcraft;

import morph.avaritia.compat.CompatTabs;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.init.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemBigPearl extends Item implements IModelRegister {
   public ItemBigPearl() {
      this.setTranslationKey("avaritia:extremely_primordial_pearl");
      this.setRegistryName("extremely_primordial_pearl");
      this.setMaxStackSize(1);
      this.setCreativeTab(CompatTabs.THAUMCRAFT);
      this.setFull3D();
   }

   public EnumRarity getRarity(ItemStack stack) {
      return EnumRarity.EPIC;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      ModelResourceLocation pearl = new ModelResourceLocation("avaritia:resource", "type=extremely_primordial_pearl");
      ModelLoader.registerItemVariants(ModItems.extremely_primordial_pearl, new ResourceLocation[]{pearl});
      ModelLoader.setCustomMeshDefinition(ModItems.extremely_primordial_pearl, stack -> pearl);
   }
}
