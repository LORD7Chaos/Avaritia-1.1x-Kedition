package morph.avaritia.api;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IHaloRenderItem {
   @SideOnly(Side.CLIENT)
   boolean shouldDrawHalo(ItemStack var1);

   @SideOnly(Side.CLIENT)
   TextureAtlasSprite getHaloTexture(ItemStack var1);

   @SideOnly(Side.CLIENT)
   int getHaloColour(ItemStack var1);

   @SideOnly(Side.CLIENT)
   int getHaloSize(ItemStack var1);

   @SideOnly(Side.CLIENT)
   boolean shouldDrawPulse(ItemStack var1);
}
