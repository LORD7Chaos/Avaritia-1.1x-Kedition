package morph.avaritia.entity;

import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.MoverType;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class EntityImmortalItem extends EntityItem {
   public EntityImmortalItem(World world, Entity original, ItemStack stack) {
      this(world, original.posX, original.posY, original.posZ, stack);
      this.setPickupDelay(20);
      this.motionX = original.motionX;
      this.motionY = original.motionY;
      this.motionZ = original.motionZ;
      this.setItem(stack);
   }

   public EntityImmortalItem(World world, double x, double y, double z, ItemStack stack) {
      super(world, x, y, z);
      this.setItem(stack);
   }

   public EntityImmortalItem(World world, double x, double y, double z) {
      super(world, x, y, z);
      this.isImmuneToFire = true;
   }

   public EntityImmortalItem(World world) {
      super(world);
      this.isImmuneToFire = true;
   }

   protected void dealFireDamage(int damage) {
   }

   public boolean attackEntityFrom(DamageSource source, float damage) {
      return source.getDamageType().equals("outOfWorld");
   }

   public void onUpdate() {
      ItemStack stack = this.getItem();
      if (stack.isEmpty() || !stack.getItem().onEntityItemUpdate(this)) {
         if (this.getItem().isEmpty()) {
            this.setDead();
         } else {
            super.onUpdate();

            this.prevPosX = this.posX;
            this.prevPosY = this.posY;
            this.prevPosZ = this.posZ;
            this.motionY -= 0.04F;
            this.noClip = this.pushOutOfBlocks(
               this.posX, (this.getEntityBoundingBox().minY + this.getEntityBoundingBox().maxY) / 2.0, this.posZ
            );
            this.move(MoverType.SELF, this.motionX, this.motionY, this.motionZ);
            boolean flag = (int)this.prevPosX != (int)this.posX
               || (int)this.prevPosY != (int)this.posY
               || (int)this.prevPosZ != (int)this.posZ;
            if (flag || this.ticksExisted % 25 == 0) {
               if (this.world.getBlockState(new BlockPos(this.posX, this.posY, this.posZ)).getMaterial()
                  == Material.WATER) {
                  this.motionY = 0.2F;
                  this.motionX = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
                  this.motionZ = (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F;
               }

               if (!this.world.isRemote) {
                  this.setNoDespawn();
               }
            }

            float f = 0.98F;
            if (this.onGround) {
               f = this.world
                     .getBlockState(new BlockPos(this.posX, this.getEntityBoundingBox().minY - 1.0, this.posZ))
                     .getBlock()
                     .slipperiness
                  * 0.98F;
            }

            this.motionX *= f;
            this.motionY *= 0.98F;
            this.motionZ *= f;
            if (this.onGround) {
               this.motionY *= -0.5;
            }

            this.age++;
            ItemStack item = this.getItem();
            if (!this.world.isRemote && this.age >= this.lifespan && item.isEmpty()) {
               this.setDead();
            }

            if (!item.isEmpty() && item.getCount() <= 0) {
               this.setDead();
            }
         }
      }
   }
}
