package morph.avaritia.compat.botania;

import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3d;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import vazkii.botania.api.subtile.SubTileGenerating;
import vazkii.botania.api.subtile.RadiusDescriptor.Square;

public class SubTileSoarleander extends SubTileGenerating {
   public static LexiconEntry lexicon;
   private static final String BURN_TIME = "burnTime";
   private static final int RANGE = 3;
   private static final int START_BURN_EVENT = 0;
   int burnTime = 0;

   public void onUpdate() {
      super.onUpdate();
      if (this.burnTime > 0) {
         this.burnTime--;
      }

      if (this.getWorld().isRemote) {
         if (this.burnTime > 0 && this.supertile.getWorld().rand.nextInt(10) == 0) {
            Vec3d offset = this.getWorld().getBlockState(this.getPos()).getOffset(this.getWorld(), this.getPos()).add(new Vec3d(0.4, 0.7, 0.4));
            this.supertile
               .getWorld()
               .spawnParticle(
                  EnumParticleTypes.VILLAGER_HAPPY,
                  this.supertile.getPos().getX() + offset.x + Math.random() * 0.2,
                  this.supertile.getPos().getY() + offset.y,
                  this.supertile.getPos().getZ() + offset.z + Math.random() * 0.2,
                  0.0,
                  0.0,
                  0.0,
                  new int[0]
               );
         }
      } else {
         if (this.linkedCollector != null && this.burnTime == 0 && this.mana < this.getMaxMana()) {
            for (EntityChicken chicken : this.supertile
               .getWorld()
               .getEntitiesWithinAABB(
                  EntityChicken.class,
                  new AxisAlignedBB(this.supertile.getPos().add(-3, -3, -3), this.supertile.getPos().add(4, 4, 4))
               )) {
               if (!chicken.isDead) {
                  this.burnTime = 10000;
                  chicken.setDead();
                  this.supertile
                     .getWorld()
                     .playSound(null, this.supertile.getPos(), SoundEvents.BLOCK_FIRE_EXTINGUISH, SoundCategory.BLOCKS, 0.2F, 1.0F);
                  this.getWorld().addBlockEvent(this.getPos(), this.getWorld().getBlockState(this.getPos()).getBlock(), 0, chicken.getEntityId());
                  this.sync();
                  return;
               }
            }

            int slowdown = this.getSlowdownFactor();

            for (EntityItem item : this.supertile
               .getWorld()
               .getEntitiesWithinAABB(
                  EntityItem.class,
                  new AxisAlignedBB(this.supertile.getPos().add(-3, -3, -3), this.supertile.getPos().add(4, 4, 4))
               )) {
               if (item.age >= 59 + slowdown && !item.isDead) {
                  ItemStack stack = item.getItem();
                  if (!stack.isEmpty() && !stack.getItem().hasContainerItem(stack)) {
                     int burnTime = 0;
                     switch (stack.getItem().getRegistryName().toString()) {
                        case "minecraft:chicken":
                           burnTime = 1000;
                           break;
                        case "minecraft:cooked_chicken":
                           burnTime = 2500;
                           break;
                        case "minecraft:egg":
                           burnTime = 500;
                           break;
                        case "minecraft:feather":
                           burnTime = 250;
                     }

                     if (burnTime > 0 && stack.getCount() > 0) {
                        this.burnTime = burnTime;
                        stack.shrink(1);
                        this.supertile
                           .getWorld()
                           .playSound(null, this.supertile.getPos(), SoundEvents.BLOCK_FIRE_AMBIENT, SoundCategory.BLOCKS, 0.2F, 1.0F);
                        this.getWorld().addBlockEvent(this.getPos(), this.getWorld().getBlockState(this.getPos()).getBlock(), 0, item.getEntityId());
                        this.sync();
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public boolean receiveClientEvent(int event, int param) {
      if (event == 0) {
         Entity entity = this.getWorld().getEntityByID(param);
         if (entity != null) {
            entity.world
               .spawnParticle(EnumParticleTypes.VILLAGER_ANGRY, entity.posX, entity.posY, entity.posZ, 0.0, 0.0, 0.0, new int[0]);
         }

         return true;
      } else {
         return super.receiveClientEvent(event, param);
      }
   }

   public int getMaxMana() {
      return 1000000;
   }

   public int getColor() {
      return 1179392;
   }

   public LexiconEntry getEntry() {
      return lexicon;
   }

   public boolean canGeneratePassively() {
      return this.burnTime > 0;
   }

   public RadiusDescriptor getRadius() {
      return new Square(this.toBlockPos(), 3);
   }

   public int getDelayBetweenPassiveGeneration() {
      return 20;
   }

   public int getValueForPassiveGeneration() {
      return 100;
   }

   public void writeToPacketNBT(NBTTagCompound tagCompound) {
      super.writeToPacketNBT(tagCompound);
      tagCompound.setInteger("burnTime", this.burnTime);
   }

   public void readFromPacketNBT(NBTTagCompound tagCompound) {
      super.readFromPacketNBT(tagCompound);
      this.burnTime = tagCompound.getInteger("burnTime");
   }
}
