package morph.avaritia.client.render.item;

import codechicken.lib.model.ItemQuadBakery;
import codechicken.lib.model.bakedmodels.ModelProperties;
import codechicken.lib.model.bakedmodels.PerspectiveAwareBakedModel;
import codechicken.lib.util.ResourceUtils;
import codechicken.lib.util.TransformUtils;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.List;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.item.tools.ItemBowInfinity;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.client.render.shader.CosmicShaderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.GlStateManager.DestFactor;
import net.minecraft.client.renderer.GlStateManager.SourceFactor;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms.TransformType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.model.IModelState;

public class CosmicItemRender extends WrappedItemRenderer {
   private static final HashMap<TextureAtlasSprite, IBakedModel> spriteQuadCache = new HashMap<>();

   public CosmicItemRender(IModelState state, IBakedModel wrapped) {
      super(state, wrapped);
   }

   public CosmicItemRender(IModelState state, WrappedItemRenderer.IWrappedModelGetter getter) {
      super(state, getter);
   }

   @Override
   public java.util.List<BakedQuad> getQuads(net.minecraft.block.state.IBlockState state,
         net.minecraft.util.EnumFacing side, long rand) {
      if (renderStack != null && !renderStack.isEmpty() && renderStack.getItem() instanceof ItemBowInfinity) {
         TextureAtlasSprite sprite = AvaritiaTextures.INFINITY_BOW_IDLE;
         if (sprite != null) return computeModel(sprite).getQuads(state, side, rand);
      }
      return super.getQuads(state, side, rand);
   }

   public void renderItem(ItemStack item, TransformType transformType) {
      this.processLightLevel(transformType);
      if (transformType == TransformType.GUI) {
         this.renderInventory(item, this.renderEntity);
      } else {
         this.renderSimple(item, this.renderEntity);
      }
   }

   protected void renderSimple(ItemStack stack, EntityLivingBase player) {
      GlStateManager.pushMatrix();
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      World world = player != null ? player.world : null;
      IBakedModel model = this.wrapped.getOverrides().handleItemState(this.wrapped, stack, world, player);
      renderModel(resolveDisplayModel(stack, player, model), stack);
      if (stack.getItem() instanceof ICosmicRenderItem && ((ICosmicRenderItem)stack.getItem()).getMaskTexture(stack, player) != null) {
         ICosmicRenderItem cri = (ICosmicRenderItem)stack.getItem();
         GlStateManager.disableAlpha();
         GlStateManager.depthFunc(514);
         TextureAtlasSprite cosmicSprite = cri.getMaskTexture(stack, player);
         IBakedModel cosmicModel = spriteQuadCache.computeIfAbsent(cosmicSprite, CosmicItemRender::computeModel);
         CosmicShaderHelper.cosmicOpacity = cri.getMaskOpacity(stack, player);
         CosmicShaderHelper.useShader();
         renderModel(cosmicModel, stack);
         CosmicShaderHelper.releaseShader();
         GlStateManager.depthFunc(515);
         GlStateManager.enableAlpha();
      }

      GlStateManager.disableBlend();
      GlStateManager.popMatrix();
   }

   protected void renderInventory(ItemStack stack, EntityLivingBase player) {
      GlStateManager.pushMatrix();
      GlStateManager.enableBlend();
      GlStateManager.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
      GlStateManager.disableAlpha();
      GlStateManager.disableDepth();
      GlStateManager.disableRescaleNormal();
      World world = player != null ? player.world : null;
      IBakedModel model = this.wrapped.getOverrides().handleItemState(this.wrapped, stack, world, player);
      renderModel(resolveDisplayModel(stack, player, model), stack);
      if (stack.getItem() instanceof ICosmicRenderItem && ((ICosmicRenderItem)stack.getItem()).getMaskTexture(stack, player) != null) {
         ICosmicRenderItem cri = (ICosmicRenderItem)stack.getItem();
         GlStateManager.pushMatrix();
         GlStateManager.enableBlend();
         GlStateManager.blendFunc(SourceFactor.SRC_ALPHA, DestFactor.ONE_MINUS_SRC_ALPHA);
         GlStateManager.disableAlpha();
         GlStateManager.disableDepth();
         GlStateManager.disableRescaleNormal();
         TextureAtlasSprite sprite = cri.getMaskTexture(stack, player);
         IBakedModel cosmicModel = spriteQuadCache.computeIfAbsent(sprite, CosmicItemRender::computeModel);
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         CosmicShaderHelper.cosmicOpacity = cri.getMaskOpacity(stack, player);
         CosmicShaderHelper.inventoryRender = true;
         CosmicShaderHelper.useShader();
         renderModel(cosmicModel, stack);
         CosmicShaderHelper.releaseShader();
         CosmicShaderHelper.inventoryRender = false;
         GlStateManager.popMatrix();
      }

      GlStateManager.enableAlpha();
      GlStateManager.enableRescaleNormal();
      GlStateManager.enableDepth();
      GlStateManager.disableBlend();
      GlStateManager.popMatrix();
   }

   private IBakedModel resolveDisplayModel(ItemStack stack, EntityLivingBase player, IBakedModel model) {
      if (!(stack.getItem() instanceof ItemBowInfinity)) return model;
      int frame = -1;
      if (player != null && !player.getActiveItemStack().isEmpty()
            && player.getActiveItemStack().getItem() == stack.getItem()) {
         frame = InfinityBowModelWrapper.getBowFrame(player);
      }
      TextureAtlasSprite sprite = frame < 0 ? AvaritiaTextures.INFINITY_BOW_IDLE : AvaritiaTextures.INFINITY_BOW_PULL[Math.min(frame, 2)];
      return sprite == null ? model : spriteQuadCache.computeIfAbsent(sprite, CosmicItemRender::computeModel);
   }

   private static IBakedModel computeModel(TextureAtlasSprite sprite) {
      List<BakedQuad> quads = ItemQuadBakery.bakeItem(ImmutableList.of(sprite));
      return new PerspectiveAwareBakedModel(quads, TransformUtils.DEFAULT_ITEM, new ModelProperties(true, false));
   }

   protected void processLightLevel(TransformType transformType) {
      switch (transformType) {
         case GROUND:
            if (this.entityPos != null) {
               CosmicShaderHelper.setLightFromLocation(this.world, this.entityPos);
               return;
            }
            break;
         case THIRD_PERSON_LEFT_HAND:
         case THIRD_PERSON_RIGHT_HAND:
         case FIRST_PERSON_LEFT_HAND:
         case FIRST_PERSON_RIGHT_HAND:
         case HEAD:
            if (this.renderEntity != null) {
               CosmicShaderHelper.setLightFromLocation(this.world, this.entityPos);
               return;
            }
            break;
         case GUI:
            CosmicShaderHelper.setLightLevel(1.2F);
            return;
      }

      CosmicShaderHelper.setLightLevel(1.0F);
   }

   static {
      ResourceUtils.registerReloadListener(resourceManager -> spriteQuadCache.clear());
   }
}
