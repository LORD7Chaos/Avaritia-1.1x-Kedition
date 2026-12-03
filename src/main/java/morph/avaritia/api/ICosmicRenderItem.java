package morph.avaritia.api;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface ICosmicRenderItem {
   @SideOnly(Side.CLIENT)
   TextureAtlasSprite getMaskTexture(ItemStack var1, @Nullable EntityLivingBase var2);

   @SideOnly(Side.CLIENT)
   float getMaskOpacity(ItemStack var1, @Nullable EntityLivingBase var2);
}
