package morph.avaritia.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class EntityHeavenSubArrow extends EntityArrow {
   public EntityHeavenSubArrow(World world, double x, double y, double z) {
      super(world, x, y, z);
   }

   public EntityHeavenSubArrow(World world, EntityLivingBase entity) {
      super(world, entity);
   }

   public EntityHeavenSubArrow(World world) {
      super(world);
   }

   public void onUpdate() {
      this.rotationPitch = 0.0F;
      this.rotationYaw = 0.0F;
      super.onUpdate();
      if (this.inGround && this.timeInGround >= 20) {
         this.setDead();
      }
   }

   protected ItemStack getArrowStack() {
      return new ItemStack(Items.ARROW);
   }
}
