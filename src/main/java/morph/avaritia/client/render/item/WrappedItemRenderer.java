package morph.avaritia.client.render.item;

import codechicken.lib.model.ModelRegistryHelper;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.common.model.IModelState;

public abstract class WrappedItemRenderer extends PerspectiveAwareItemRenderer {
   protected IBakedModel wrapped;

   public WrappedItemRenderer(IModelState state, IBakedModel model) {
      super(state);
      this.wrapped = model;
   }

   public WrappedItemRenderer(IModelState state, WrappedItemRenderer.IWrappedModelGetter getter) {
      super(state);
      ModelRegistryHelper.registerPreBakeCallback(modelRegistry -> this.wrapped = getter.getWrappedModel(modelRegistry));
   }

   @Override
   public java.util.List<BakedQuad> getQuads(net.minecraft.block.state.IBlockState state, EnumFacing side, long rand) {
      if (wrapped == null || wrapped == this) return java.util.Collections.emptyList();
      return wrapped.getQuads(state, side, rand);
   }

   @Override
   public net.minecraft.client.renderer.texture.TextureAtlasSprite getParticleTexture() {
      if (wrapped != null && wrapped != this) return wrapped.getParticleTexture();
      return super.getParticleTexture();
   }

   public static void renderModel(IBakedModel model, ItemStack stack) {
      renderModel(model, stack, 1.0F);
   }

   public static void renderModel(IBakedModel model, ItemStack stack, float alphaOverride) {
      ItemColors itemColorProvider = Minecraft.getMinecraft().getItemColors();
      Tessellator tess = Tessellator.getInstance();
      BufferBuilder buffer = tess.getBuffer();
      if (model == null) return;
      buffer.begin(7, DefaultVertexFormats.ITEM);
      List<BakedQuad> quads = new LinkedList<>();

      for (EnumFacing face : EnumFacing.VALUES) {
         quads.addAll(model.getQuads(null, face, 0L));
      }

      quads.addAll(model.getQuads(null, null, 0L));
      int alpha = (int)(alphaOverride * 255.0F) & 0xFF;

      for (BakedQuad quad : quads) {
         int colour = -1;
         if (quad.hasTintIndex()) {
            colour = itemColorProvider.colorMultiplier(stack, quad.getTintIndex());
            if (EntityRenderer.anaglyphEnable) {
               colour = TextureUtil.anaglyphColor(colour);
            }
         }

         colour |= alpha << 24;
         LightUtil.renderQuadColor(buffer, quad, colour);
      }

      tess.draw();
   }

   public interface IWrappedModelGetter {
      IBakedModel getWrappedModel(IRegistry<ModelResourceLocation, IBakedModel> var1);
   }
}
