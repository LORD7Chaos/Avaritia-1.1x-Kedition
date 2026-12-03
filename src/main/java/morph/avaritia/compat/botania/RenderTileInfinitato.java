package morph.avaritia.compat.botania;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms.TransformType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.Loader;
import vazkii.botania.client.core.helper.IconHelper;
import vazkii.botania.common.block.tile.TileTinyPotato;

public class RenderTileInfinitato extends TileEntitySpecialRenderer<TileTinyPotato> {
   public static boolean drawHalo = true;
   private static final ResourceLocation texture = new ResourceLocation("avaritia", "textures/blocks/infinitato.png");
   public static final ResourceLocation halo = new ResourceLocation("avaritia", "textures/items/halo128.png");
   private static final ModelInfinitato model = new ModelInfinitato();

   public void render(TileTinyPotato var1, double x, double y, double z, float partialTicks, int destroyStage, float unused) {
      TileInfinitato potato = (TileInfinitato)var1;
      Tessellator tessellator = Tessellator.getInstance();
      BufferBuilder worldrenderer = tessellator.getBuffer();
      GlStateManager.pushMatrix();
      GlStateManager.enableRescaleNormal();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.translate(x, y, z);
      Minecraft mc = Minecraft.getMinecraft();
      GlStateManager.translate(0.5F, 1.5F, 0.5F);
      GlStateManager.scale(1.0F, -1.0F, -1.0F);
      int meta = potato.getWorld() == null ? 3 : potato.getBlockMetadata();
      if (drawHalo) {
         mc.renderEngine.bindTexture(halo);
         GlStateManager.pushMatrix();
         double xdiff = potato.getPos().getX() + 0.5 - mc.getRenderManager().viewerPosX;
         double ydiff = potato.getPos().getY() + 0.4 - mc.getRenderManager().viewerPosY;
         double zdiff = potato.getPos().getZ() + 0.5 - mc.getRenderManager().viewerPosZ;
         double len = Math.sqrt(xdiff * xdiff + ydiff * ydiff + zdiff * zdiff);
         xdiff /= len;
         ydiff /= len;
         zdiff /= len;
         GlStateManager.translate(-xdiff, ydiff, zdiff);
         GlStateManager.scale(1.0F, -1.0F, -1.0F);
         GlStateManager.translate(0.0F, -1.15F, 0.0F);
         GlStateManager.rotate(-mc.getRenderManager().playerViewY, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(mc.getRenderManager().playerViewX, 1.0F, 0.0F, 0.0F);
         float f = 1.6F;
         float f1 = 0.016666668F * f;
         GlStateManager.scale(f1, f1, f1);
         GlStateManager.enableLighting();
         GlStateManager.depthMask(false);
         GlStateManager.enableBlend();
         GlStateManager.enableAlpha();
         OpenGlHelper.glBlendFunc(770, 771, 1, 0);
         worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
         int i = 60;
         worldrenderer.color(0.0F, 0.0F, 0.0F, 1.0F);
         worldrenderer.pos(-i, -i, 0.0).tex(0.0, 0.0).endVertex();
         worldrenderer.pos(-i, i, 0.0).tex(1.0, 0.0).endVertex();
         worldrenderer.pos(i, i, 0.0).tex(1.0, 1.0).endVertex();
         worldrenderer.pos(i, -i, 0.0).tex(0.0, 1.0).endVertex();
         tessellator.draw();
         GlStateManager.depthMask(true);
         GlStateManager.enableLighting();
         GlStateManager.disableBlend();
         GlStateManager.enableAlpha();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.popMatrix();
      }

      float rotY = meta * 90.0F - 180.0F;
      GlStateManager.rotate(rotY, 0.0F, 1.0F, 0.0F);
      float jump = potato.jumpTicks * 0.5F;
      if (jump > 0.0F) {
         jump += partialTicks * 0.5F;
      }

      float up = (float)(-Math.abs(Math.sin(jump / 10.0F * Math.PI))) * 0.2F;
      float rotZ = (float)Math.sin(jump / 10.0F * Math.PI) * 2.0F;
      GlStateManager.translate(0.0F, up, 0.0F);
      GlStateManager.rotate(rotZ, 0.0F, 0.0F, 1.0F);
      mc.renderEngine.bindTexture(texture);
      model.render();
      GlStateManager.pushMatrix();
      String name = potato.name.toLowerCase();
      mc.renderEngine.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
      float scale = 0.25F;
      GlStateManager.translate(0.0F, 1.0F, 0.0F);
      GlStateManager.scale(scale, scale, scale);
      if (name.equals("armstrong")) {
         GlStateManager.scale(1.75F, 1.75F, 1.25F);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-0.5F, -0.55F, -0.8F);
         this.renderIcon(MiscellaneousIcons.INSTANCE.armstrong);
      } else if (name.startsWith("moo") && name.endsWith("oon")) {
         GlStateManager.scale(2.5F, 2.5F, 1.25F);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-0.5F, -0.6F, -0.8F);
         this.renderIcon(MiscellaneousIcons.INSTANCE.moon);
      } else if (name.equals("egbert")) {
         GlStateManager.scale(1.25F, 1.25F, 1.25F);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-0.5F, -1.4F, -0.8F);
         this.renderIcon(MiscellaneousIcons.INSTANCE.egbert);
      } else if (name.equals("popetato")) {
         GlStateManager.scale(1.75F, 1.75F, 1.25F);
         GlStateManager.rotate(180.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-0.5F, 0.0F, -0.8F);
         this.renderIcon(MiscellaneousIcons.INSTANCE.francis);
      } else if (name.startsWith("foxtato") && Loader.isModLoaded("tails")) {
         InfiniteFoxes.renderInfinitatoFluff(partialTicks);
      }

      GlStateManager.popMatrix();
      GlStateManager.rotate(-rotZ, 0.0F, 0.0F, 1.0F);
      GlStateManager.rotate(-rotY, 0.0F, 1.0F, 0.0F);
      GlStateManager.color(1.0F, 1.0F, 1.0F);
      GlStateManager.scale(1.0F, -1.0F, -1.0F);
      RayTraceResult pos = mc.objectMouseOver;
      if (!potato.name.isEmpty() && pos != null && pos.getBlockPos().equals(potato.getPos())) {
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0F, -0.4F, 0.0F);
         GlStateManager.rotate(-mc.getRenderManager().playerViewY, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(mc.getRenderManager().playerViewX, 1.0F, 0.0F, 0.0F);
         float f = 1.6F;
         float f1 = 0.016666668F * f;
         GlStateManager.scale(-f1, -f1, f1);
         GlStateManager.disableLighting();
         GlStateManager.depthMask(false);
         GlStateManager.enableBlend();
         GlStateManager.tryBlendFuncSeparate(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA, SourceFactor.ONE, DestFactor.ZERO);
         GlStateManager.disableTexture2D();
         worldrenderer.begin(7, DefaultVertexFormats.POSITION_COLOR);
         int i = mc.fontRenderer.getStringWidth(potato.name) / 2;
         worldrenderer.pos(-i - 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         worldrenderer.pos(-i - 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         worldrenderer.pos(i + 1, 8.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         worldrenderer.pos(i + 1, -1.0, 0.0).color(0.0F, 0.0F, 0.0F, 0.25F).endVertex();
         tessellator.draw();
         GlStateManager.enableTexture2D();
         GlStateManager.depthMask(true);
         mc.fontRenderer.drawString(potato.name, -mc.fontRenderer.getStringWidth(potato.name) / 2, 0, 16777215);
         GlStateManager.enableLighting();
         GlStateManager.disableBlend();
         GlStateManager.popMatrix();
      }

      GlStateManager.popMatrix();
   }

   private void renderIcon(TextureAtlasSprite icon) {
      float f = icon.getMinU();
      float f1 = icon.getMaxU();
      float f2 = icon.getMinV();
      float f3 = icon.getMaxV();
      IconHelper.renderIconIn3D(Tessellator.getInstance(), f1, f2, f, f3, icon.getIconWidth(), icon.getIconHeight(), 0.0625F);
   }

   private void renderItem(ItemStack stack) {
      Minecraft.getMinecraft().getRenderItem().renderItem(stack, TransformType.HEAD);
   }

   private void renderBlock(Block block) {
      Minecraft.getMinecraft().renderEngine.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
      Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(block.getDefaultState(), 1.0F);
   }
}
