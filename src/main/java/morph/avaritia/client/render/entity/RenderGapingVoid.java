package morph.avaritia.client.render.entity;

import codechicken.lib.render.CCModel;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.OBJParser;
import codechicken.lib.render.pipeline.IVertexOperation;
import codechicken.lib.texture.TextureUtils;
import morph.avaritia.entity.EntityGapingVoid;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ResourceLocation;

public class RenderGapingVoid extends Render<EntityGapingVoid> {
   private ResourceLocation fill = new ResourceLocation("avaritia", "textures/entity/void.png");
   private ResourceLocation halo = new ResourceLocation("avaritia", "textures/entity/voidhalo.png");
   private CCModel model = (CCModel)OBJParser.parseModels(new ResourceLocation("avaritia", "model/hemisphere.obj")).get("model");

   public RenderGapingVoid(RenderManager manager) {
      super(manager);
   }

   public void doRender(EntityGapingVoid ent, double x, double y, double z, float entityYaw, float partialTicks) {
      Minecraft mc = Minecraft.getMinecraft();
      Tessellator tess = Tessellator.getInstance();
      BufferBuilder buffer = tess.getBuffer();
      CCRenderState ccrs = CCRenderState.instance();
      TextureUtils.changeTexture(this.halo);
      double age = ent.getAge() + partialTicks;
      this.setColour(age, 1.0);
      double scale = EntityGapingVoid.getVoidScale(age);
      double fullfadedist = 0.6 * scale;
      double fadedist = fullfadedist + 1.5;
      double halocoord = 0.58 * scale;
      double haloscaledist = 2.2 * scale;
      double dx = ent.posX - this.renderManager.renderPosX;
      double dy = ent.posY - this.renderManager.renderPosY;
      double dz = ent.posZ - this.renderManager.renderPosZ;
      double xzlen = Math.sqrt(dx * dx + dz * dz);
      double len = Math.sqrt(dx * dx + dy * dy + dz * dz);
      if (len <= haloscaledist) {
         double close = (haloscaledist - len) / haloscaledist;
         halocoord *= 1.0 + close * close * close * close * 1.5;
      }

      double yang = Math.atan2(xzlen, dy) * (180.0 / Math.PI);
      double xang = Math.atan2(dx, dz) * (180.0 / Math.PI);
      GlStateManager.disableLighting();
      mc.entityRenderer.disableLightmap();
      GlStateManager.pushMatrix();
      GlStateManager.translate(x, y, z);
      GlStateManager.rotate((float)xang, 0.0F, 1.0F, 0.0F);
      GlStateManager.rotate((float)(yang + 90.0), 1.0F, 0.0F, 0.0F);
      GlStateManager.pushMatrix();
      GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.enableAlpha();
      GlStateManager.enableBlend();
      GlStateManager.depthMask(false);
      buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
      buffer.pos(-halocoord, 0.0, -halocoord).tex(0.0, 0.0).endVertex();
      buffer.pos(-halocoord, 0.0, halocoord).tex(0.0, 1.0).endVertex();
      buffer.pos(halocoord, 0.0, halocoord).tex(1.0, 1.0).endVertex();
      buffer.pos(halocoord, 0.0, -halocoord).tex(1.0, 0.0).endVertex();
      tess.draw();
      GlStateManager.depthMask(true);
      GlStateManager.disableBlend();
      GlStateManager.enableAlpha();
      GlStateManager.popMatrix();
      TextureUtils.changeTexture(this.fill);
      GlStateManager.scale(scale, scale, scale);
      GlStateManager.disableCull();
      ccrs.startDrawing(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
      this.model.render(ccrs, new IVertexOperation[0]);
      ccrs.draw();
      GlStateManager.enableCull();
      GlStateManager.popMatrix();
      if (len <= fadedist) {
         double alpha = 1.0;
         if (len >= fullfadedist) {
            alpha = 1.0 - (len - fullfadedist) / (fadedist - fullfadedist);
            alpha = alpha * alpha * (3.0 - 2.0 * alpha);
         }

         this.setColour(age, alpha);
         GlStateManager.pushMatrix();
         GlStateManager.enableAlpha();
         GlStateManager.enableBlend();
         GlStateManager.rotate(180.0F - this.renderManager.playerViewY, 0.0F, 1.0F, 0.0F);
         GlStateManager.rotate(-this.renderManager.playerViewX, 1.0F, 0.0F, 0.0F);
         double d = 0.0;
         buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
         buffer.pos(-100.0, 100.0, d).tex(0.0, 0.0).endVertex();
         buffer.pos(-100.0, -100.0, d).tex(0.0, 1.0).endVertex();
         buffer.pos(100.0, -100.0, d).tex(1.0, 1.0).endVertex();
         buffer.pos(100.0, 100.0, d).tex(1.0, 0.0).endVertex();
         tess.draw();
         GlStateManager.disableBlend();
         GlStateManager.enableAlpha();
         GlStateManager.popMatrix();
      }

      mc.entityRenderer.enableLightmap();
      GlStateManager.enableLighting();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   protected ResourceLocation getEntityTexture(EntityGapingVoid ent) {
      return this.fill;
   }

   private void setColour(double age, double alpha) {
      double life = age / 186.0;
      double f = Math.max(0.0, (life - EntityGapingVoid.collapse) / (1.0 - EntityGapingVoid.collapse));
      f = Math.max(f, 1.0 - life * 30.0);
      GlStateManager.color((float)f, (float)f, (float)f, (float)alpha);
   }
}
