package morph.avaritia.client.render.item;

import codechicken.lib.math.MathHelper;
import codechicken.lib.model.bakery.CCBakeryModel;
import codechicken.lib.util.ItemNBTUtils;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class InfinityBowModelWrapper extends CCBakeryModel {
   private final ItemOverrideList superList = ItemOverrideList.NONE;
   private final ItemOverrideList wrappedList = new InfinityBowModelWrapper.WrappedBowOverrideList();

   public ItemOverrideList getOverrides() {
      return this.wrappedList;
   }

   public static int getBowFrame(EntityLivingBase entity) {
      ItemStack inuse = entity.getActiveItemStack();
      int time = entity.getItemInUseCount();
      if (!inuse.isEmpty()) {
         int max = inuse.getMaxItemUseDuration();
         double pull = (double)(max - time) / max;
         int frame = Math.max(0, (int)Math.ceil(pull * 3.0) - 1);
         return MathHelper.clip(frame, 0, 2);
      } else {
         return -1;
      }
   }

   private class WrappedBowOverrideList extends ItemOverrideList {
      public WrappedBowOverrideList() {
         super(ImmutableList.of());
      }

      public IBakedModel handleItemState(IBakedModel originalModel, ItemStack stack, World world, EntityLivingBase entity) {
         if (entity != null) {
            stack = stack.copy();
            ItemNBTUtils.setInteger(stack, "frame", InfinityBowModelWrapper.getBowFrame(entity));
         }

         return InfinityBowModelWrapper.this.superList.handleItemState(originalModel, stack, world, entity);
      }
   }
}
