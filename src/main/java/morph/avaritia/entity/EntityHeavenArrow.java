package morph.avaritia.entity;

import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityHeavenArrow extends EntityArrow {
   public boolean impacted = false;

   public EntityHeavenArrow(World world, double x, double y, double z) {
      super(world, x, y, z);
   }

   public EntityHeavenArrow(World world, EntityLivingBase entity) {
      super(world, entity);
   }

   public EntityHeavenArrow(World world) {
      super(world);
   }

   public void onUpdate() {
      this.rotationPitch = 0.0F;
      this.rotationYaw = 0.0F;
      super.onUpdate();
      if (!this.impacted) {
         try {
            if (this.inGround) {
               this.impacted = true;
            }
         } catch (Exception e) {
            e.printStackTrace();
         }

         if (this.impacted && !this.world.isRemote) {
            this.barrage();
         }
      }

      if (this.inGround && this.timeInGround >= 100) {
         this.setDead();
      }
   }

   public void writeEntityToNBT(NBTTagCompound tag) {
      super.writeEntityToNBT(tag);
      tag.setBoolean("impacted", this.impacted);
   }

   public void readEntityFromNBT(NBTTagCompound tag) {
      super.readEntityFromNBT(tag);
      this.impacted = tag.getBoolean("impacted");
   }

   public void barrage() {
      Random randy = this.getEntityWorld().rand;

      for (int i = 0; i < 10; i++) {
         double angle = randy.nextDouble() * 2.0 * Math.PI;
         double dist = randy.nextGaussian() * 0.5;
         double x = Math.sin(angle) * dist + this.posX;
         double z = Math.cos(angle) * dist + this.posZ;
         double y = this.posY + 25.0;
         double dangle = randy.nextDouble() * 2.0 * Math.PI;
         double ddist = randy.nextDouble() * 0.35;
         double dx = Math.sin(dangle) * ddist;
         double dz = Math.cos(dangle) * ddist;
         EntityArrow arrow = new EntityHeavenSubArrow(this.world, x, y, z);
         arrow.shootingEntity = this.shootingEntity;
         arrow.addVelocity(dx, -(randy.nextDouble() * 1.85 + 0.15), dz);
         arrow.setDamage(this.getDamage());
         arrow.setIsCritical(true);
         arrow.pickupStatus = this.pickupStatus;
         this.world.spawnEntity(arrow);
      }
   }

   protected ItemStack getArrowStack() {
      return new ItemStack(Items.ARROW);
   }
}
