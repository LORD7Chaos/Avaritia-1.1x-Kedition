package morph.avaritia.client.render.item;

import codechicken.lib.colour.Colour;
import java.util.Random;
import morph.avaritia.api.IHaloRenderItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms.TransformType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.model.IModelState;

public class HaloRenderItem extends WrappedItemRenderer {
   private Random randy = new Random();

   public HaloRenderItem(IModelState state, IBakedModel model) {
      super(state, model);
   }

   public HaloRenderItem(IModelState state, WrappedItemRenderer.IWrappedModelGetter getter) {
      super(state, getter);
   }

   @Override
   public java.util.List<net.minecraft.client.renderer.block.model.BakedQuad> getQuads(
         net.minecraft.block.state.IBlockState state, net.minecraft.util.EnumFacing side, long rand) {
      java.util.List<net.minecraft.client.renderer.block.model.BakedQuad> base = super.getQuads(state, side, rand);
      if (side != null || renderStack == null || renderStack.isEmpty()
            || !(renderStack.getItem() instanceof IHaloRenderItem)) return base;
      IHaloRenderItem halo = (IHaloRenderItem)renderStack.getItem();
      boolean pulse = halo.shouldDrawPulse(renderStack);
      boolean drawHalo = halo.shouldDrawHalo(renderStack);
      if (!pulse && !drawHalo) return base;
      java.util.List<net.minecraft.client.renderer.block.model.BakedQuad> result = new java.util.ArrayList<>();
      if (drawHalo) {
         TextureAtlasSprite sprite = halo.getHaloTexture(renderStack);
         if (sprite != null) {
            float spread = halo.getHaloSize(renderStack) / 16.0F;
            int argb = halo.getHaloColour(renderStack);
            int abgr = (argb & 0xFF00FF00) | ((argb & 0x00FF0000) >>> 16)
                  | ((argb & 0x000000FF) << 16);
            float[][] corners = {{1.0F + spread, 1.0F + spread}, {-spread, 1.0F + spread},
                                 {-spread, -spread}, {1.0F + spread, -spread}};
            float[][] uv = {{sprite.getMaxU(), sprite.getMinV()}, {sprite.getMinU(), sprite.getMinV()},
                            {sprite.getMinU(), sprite.getMaxV()}, {sprite.getMaxU(), sprite.getMaxV()}};
            int[] vertices = new int[28];
            for (int i = 0; i < 4; i++) {
               int j = i * 7;
               vertices[j] = Float.floatToRawIntBits(corners[i][0]);
               vertices[j + 1] = Float.floatToRawIntBits(corners[i][1]);
               vertices[j + 2] = Float.floatToRawIntBits(-0.002F);
               vertices[j + 3] = abgr;
               vertices[j + 4] = Float.floatToRawIntBits(uv[i][0]);
               vertices[j + 5] = Float.floatToRawIntBits(uv[i][1]);
            }
            result.add(new net.minecraft.client.renderer.block.model.BakedQuad(vertices, -1,
                  net.minecraft.util.EnumFacing.SOUTH, sprite, false,
                  net.minecraft.client.renderer.vertex.DefaultVertexFormats.ITEM));
         }
      }
      if (pulse) {
         double scale = this.randy.nextDouble() * 0.15 + 0.95;
         double trans = (1.0 - scale) / 2.0;
         for (net.minecraft.client.renderer.block.model.BakedQuad quad : base) {
            int[] data = quad.getVertexData().clone();
            int stride = data.length / 4;
            for (int v = 0; v < 4; v++) {
               int index = v * stride;
               float x = Float.intBitsToFloat(data[index]);
               float y = Float.intBitsToFloat(data[index + 1]);
               data[index] = Float.floatToRawIntBits((float)(trans + x * scale));
               data[index + 1] = Float.floatToRawIntBits((float)(trans + y * scale));
            }
            result.add(new net.minecraft.client.renderer.block.model.BakedQuad(data, quad.getTintIndex(),
                  quad.getFace(), quad.getSprite(), quad.shouldApplyDiffuseLighting(), quad.getFormat()));
         }
      } else {
         result.addAll(base);
      }
      return result;
   }

   public void renderItem(ItemStack stack, TransformType transformType) {
      RenderItem renderItem = Minecraft.getMinecraft().getRenderItem();
      if (this.wrapped == null || this.wrapped == this) return;
      Tessellator tess = Tessellator.getInstance();
      BufferBuilder buffer = tess.getBuffer();
      if (stack.getItem() instanceof IHaloRenderItem && transformType == TransformType.GUI) {
         IHaloRenderItem hri = (IHaloRenderItem)stack.getItem();
         GlStateManager.pushMatrix();
         GlStateManager.enableBlend();
         GlStateManager.disableRescaleNormal();
         GlStateManager.disableDepth();
         GlStateManager.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
         GlStateManager.disableAlpha();
         if (hri.shouldDrawHalo(stack)) {
            Colour.glColourARGB(hri.getHaloColour(stack));
            TextureAtlasSprite sprite = hri.getHaloTexture(stack);
            double spread = hri.getHaloSize(stack) / 16.0;
            double min = 0.0 - spread;
            double max = 1.0 + spread;
            float minU = sprite.getMinU();
            float maxU = sprite.getMaxU();
            float minV = sprite.getMinV();
            float maxV = sprite.getMaxV();
            buffer.begin(7, DefaultVertexFormats.POSITION_TEX);
            buffer.pos(max, max, 0.0).tex(maxU, minV).endVertex();
            buffer.pos(min, max, 0.0).tex(minU, minV).endVertex();
            buffer.pos(min, min, 0.0).tex(minU, maxV).endVertex();
            buffer.pos(max, min, 0.0).tex(maxU, maxV).endVertex();
            tess.draw();
         }

         if (hri.shouldDrawPulse(stack)) {
            GlStateManager.pushMatrix();
            double scale = this.randy.nextDouble() * 0.15 + 0.95;
            double trans = (1.0 - scale) / 2.0;
            GlStateManager.translate(trans, trans, 0.0);
            GlStateManager.scale(scale, scale, 1.0001);
            renderModel(this.wrapped, stack, 0.6F);
            GlStateManager.popMatrix();
         }

         renderModel(this.wrapped, stack);
         GlStateManager.enableAlpha();
         GlStateManager.enableDepth();
         GlStateManager.enableRescaleNormal();
         GlStateManager.disableBlend();
         GlStateManager.popMatrix();
      } else {
         renderModel(this.wrapped, stack);
      }
   }
}
