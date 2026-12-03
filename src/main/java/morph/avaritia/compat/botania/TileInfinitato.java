package morph.avaritia.compat.botania;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.common.block.tile.TileTinyPotato;
import vazkii.botania.common.core.handler.ModSounds;

public class TileInfinitato extends TileTinyPotato {
   private static final String TAG_NAME = "name";
   public int jumpTicks = 0;
   public String name = "";
   private int nextDoIt = 0;

   public void interact(EntityPlayer player, EnumHand hand, ItemStack stack, EnumFacing side) {
      this.jump();
      if (this.name.equalsIgnoreCase("shia labeouf") && !this.world.isRemote && this.nextDoIt == 0) {
         this.nextDoIt = 40;
         this.world.playSound(player, player.getPosition(), ModSounds.doit, SoundCategory.BLOCKS, 2.5F, 0.7F);
      }

      double radius = 10.5;
      int time = 3600;

      for (EntityLivingBase ent : this.world
         .getEntitiesWithinAABB(
            EntityLivingBase.class,
            new AxisAlignedBB(
               this.getPos().getX() - radius,
               this.getPos().getY() - radius,
               this.getPos().getZ() - radius,
               this.getPos().getX() + radius,
               this.getPos().getY() + radius,
               this.getPos().getZ() + radius
            )
         )) {
         double dx = ent.posX - this.getPos().getX();
         double dy = ent.posY - this.getPos().getY();
         double dz = ent.posZ - this.getPos().getZ();
         double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
         if (dist <= radius) {
            ent.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, time, 1));
            ent.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.NAUSEA, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, time, 1));
            ent.addPotionEffect(new PotionEffect(MobEffects.ABSORPTION, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, time, 1));
            ent.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, time, 1));
            ent.addPotionEffect(new PotionEffect(MobEffects.FIRE_RESISTANCE, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.WATER_BREATHING, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.LUCK, time, 0));
            ent.addPotionEffect(new PotionEffect(MobEffects.HEALTH_BOOST, time, 4));
            ent.addPotionEffect(new PotionEffect(MobEffects.SATURATION, time, 4));
         }
      }
   }

   public void jump() {
      if (this.jumpTicks == 0) {
         this.jumpTicks = 40;
      }
   }

   public void update() {
      if (this.jumpTicks > 0) {
         this.jumpTicks--;
         if (this.jumpTicks == 20 || this.jumpTicks == 0) {
            this.world
               .newExplosion(
                  null,
                  this.getPos().getX() + 0.5,
                  this.getPos().getY(),
                  this.getPos().getZ() + 0.5,
                  0.0F,
                  true,
                  false
               );
         }
      }

      if (this.nextDoIt > 0) {
         this.nextDoIt--;
      }
   }

   public void writePacketNBT(NBTTagCompound cmp) {
      cmp.setString("name", this.name);
   }

   public void readPacketNBT(NBTTagCompound cmp) {
      this.name = cmp.getString("name");
   }

   public int getSizeInventory() {
      return 6;
   }
}
