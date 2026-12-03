package morph.avaritia.client.render.item;

import codechicken.lib.render.item.IItemRenderer;
import com.google.common.collect.ImmutableList;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.model.IModelState;

public abstract class PerspectiveAwareItemRenderer implements IItemRenderer, IEntityItemTickCallback {
   @Nullable
   protected EntityLivingBase renderEntity;
   protected World world;
   protected ItemStack renderStack = ItemStack.EMPTY;
   protected BlockPos entityPos;
   private final IModelState state;

   protected PerspectiveAwareItemRenderer(IModelState state) {
      this.state = state;
   }

   @Override
   public java.util.List<net.minecraft.client.renderer.block.model.BakedQuad> getQuads(
         @Nullable net.minecraft.block.state.IBlockState state,
         @Nullable net.minecraft.util.EnumFacing side,
         long rand) {
      return java.util.Collections.emptyList();
   }

   @Override
   public TextureAtlasSprite getParticleTexture() {
      return Minecraft.getMinecraft().getTextureMapBlocks().getMissingSprite();
   }

   @Override
   public boolean isBuiltInRenderer() {
      return true;
   }

   public boolean isAmbientOcclusion() {
      return true;
   }

   public boolean isGui3d() {
      return false;
   }

   public ItemOverrideList getOverrides() {
      return new PerspectiveAwareItemRenderer.EntityCachingOverrideList((entity, world) -> {
         this.renderEntity = entity;
         this.world = world;
         if (entity != null) {
            this.entityPos = entity.getPosition();
         }
      });
   }

   public IModelState getTransforms() {
      return this.state;
   }

   @Override
   public void onEntityTick(EntityItem item) {
      this.entityPos = item.getPosition();
   }

   private static class EntityCachingOverrideList extends ItemOverrideList {
      private PerspectiveAwareItemRenderer.IEntityCallback callback;

      public EntityCachingOverrideList(PerspectiveAwareItemRenderer.IEntityCallback callback) {
         super(ImmutableList.of());
         this.callback = callback;
      }

      public IBakedModel handleItemState(IBakedModel originalModel, ItemStack stack, World world, EntityLivingBase entity) {
         ((PerspectiveAwareItemRenderer)originalModel).renderStack = stack;
         this.callback.onEntityStuffs(entity, world);
         return super.handleItemState(originalModel, stack, world, entity);
      }
   }

   private interface IEntityCallback {
      void onEntityStuffs(EntityLivingBase var1, World var2);
   }
}
