package morph.avaritia.entity;

import codechicken.lib.vec.Cuboid6;
import codechicken.lib.vec.Vector3;
import com.google.common.base.Predicate;
import java.util.List;
import java.util.Random;
import morph.avaritia.init.ModSounds;
import morph.avaritia.proxy.Proxy;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import net.minecraftforge.event.world.BlockEvent.BreakEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class EntityGapingVoid extends Entity {
   public static final DataParameter<Integer> AGE_PARAMETER = EntityDataManager.createKey(EntityGapingVoid.class, DataSerializers.VARINT);
   private static Random randy = new Random();
   public static final int maxLifetime = 186;
   public static double collapse = 0.95;
   public static double suckRange = 20.0;
   public static final Predicate<Entity> SUCK_PREDICATE = input -> {
      if (input instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)input;
         if (p.capabilities.isCreativeMode && p.capabilities.isFlying) {
            return false;
         }
      }

      return true;
   };
   public static final Predicate<Entity> OMNOM_PREDICATE = input -> {
      if (!(input instanceof EntityLivingBase)) {
         return false;
      }

      if (input instanceof EntityPlayer) {
         EntityPlayer p = (EntityPlayer)input;
         if (p.capabilities.isCreativeMode) {
            return false;
         }
      } else if (input instanceof EntityImmortalItem) {
         return false;
      }

      return true;
   };
   private FakePlayer fakePlayer;

   public EntityGapingVoid(World world) {
      super(world);
      this.isImmuneToFire = true;
      this.setSize(0.1F, 0.1F);
      this.ignoreFrustumCheck = true;
      if (world instanceof WorldServer) {
         this.fakePlayer = FakePlayerFactory.get((WorldServer)world, Proxy.avaritiaFakePlayer);
      }
   }

   protected void entityInit() {
      this.dataManager.register(AGE_PARAMETER, 0);
   }

   public void onUpdate() {
      super.onUpdate();
      int age = this.getAge();
      if (age >= 186) {
         this.world.newExplosion(this, this.posX, this.posY, this.posZ, 6.0F, true, true);
         this.setDead();
      } else {
         if (age == 0) {
            this.world
               .playSound(this.posX, this.posY, this.posZ, ModSounds.GAPING_VOID, SoundCategory.HOSTILE, 8.0F, 1.0F, true);
         }

         this.setAge(age + 1);
      }

      if (!this.world.isRemote) {
         if (this.fakePlayer == null) {
            this.setDead();
         } else {
            Vector3 pos = Vector3.fromEntity(this);
            double particlespeed = 4.5;
            double size = getVoidScale(age) * 0.5 - 0.2;

            for (int i = 0; i < 50; i++) {
               Vector3 particlePos = new Vector3(0.0, 0.0, size);
               particlePos.rotate(randy.nextFloat() * 180.0F, new Vector3(0.0, 1.0, 0.0));
               particlePos.rotate(randy.nextFloat() * 360.0F, new Vector3(1.0, 0.0, 0.0));
               Vector3 velocity = particlePos.copy().normalize();
               velocity.multiply(particlespeed);
               particlePos.add(pos);
               this.world
                  .spawnParticle(EnumParticleTypes.PORTAL, particlePos.x, particlePos.y, particlePos.z, velocity.x, velocity.y, velocity.z, new int[0]);
            }

            Cuboid6 cuboid = new Cuboid6().add(pos);
            cuboid.expand(suckRange);
            List<Entity> sucked = this.world.getEntitiesWithinAABB(Entity.class, cuboid.aabb(), SUCK_PREDICATE);
            double radius = getVoidScale(age) * 0.5;

            for (Entity suckee : sucked) {
               if (suckee != this) {
                  double dx = this.posX - suckee.posX;
                  double dy = this.posY - suckee.posY;
                  double dz = this.posZ - suckee.posZ;
                  double lensquared = dx * dx + dy * dy + dz * dz;
                  double len = Math.sqrt(lensquared);
                  double lenn = len / suckRange;
                  if (len <= suckRange) {
                     double strength = (1.0 - lenn) * (1.0 - lenn);
                     double power = 0.075 * radius;
                     suckee.motionX += dx / len * strength * power;
                     suckee.motionY += dy / len * strength * power;
                     suckee.motionZ += dz / len * strength * power;
                  }
               }
            }

            double nomrange = radius * 0.95;
            cuboid = new Cuboid6().add(pos);
            cuboid.expand(nomrange);

            for (Entity nommee : this.world.getEntitiesWithinAABB(EntityLivingBase.class, cuboid.aabb(), OMNOM_PREDICATE)) {
               if (nommee != this) {
                  Vector3 nomedPos = Vector3.fromEntity(nommee);
                  Vector3 diff = pos.copy().subtract(nomedPos);
                  double len = diff.mag();
                  if (len <= nomrange) {
                     nommee.attackEntityFrom(DamageSource.OUT_OF_WORLD, 3.0F);
                  }
               }
            }

            if (age % 10 == 0) {
               Vector3 posFloor = pos.copy().floor();
               int blockrange = (int)Math.round(nomrange);

               for (int y = -blockrange; y <= blockrange; y++) {
                  for (int z = -blockrange; z <= blockrange; z++) {
                     for (int x = -blockrange; x <= blockrange; x++) {
                        Vector3 pos2 = new Vector3(x, y, z);
                        Vector3 rPos = posFloor.copy().add(pos2);
                        BlockPos blockPos = rPos.pos();
                        if (blockPos.getY() >= 0 && blockPos.getY() <= 255) {
                           double dist = pos2.mag();
                           if (dist <= nomrange && !this.world.isAirBlock(blockPos)) {
                              IBlockState state = this.world.getBlockState(blockPos);
                              BreakEvent event = new BreakEvent(this.world, blockPos, state, this.fakePlayer);
                              MinecraftForge.EVENT_BUS.post(event);
                              if (!event.isCanceled()) {
                                 float resist = state.getBlock().getExplosionResistance(this);
                                 if (resist <= 10.0) {
                                    state.getBlock().dropBlockAsItemWithChance(this.world, blockPos, state, 0.9F, 0);
                                    this.world.setBlockToAir(blockPos);
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void setAge(int age) {
      this.dataManager.set(AGE_PARAMETER, age);
   }

   public int getAge() {
      return (Integer)this.dataManager.get(AGE_PARAMETER);
   }

   protected void readEntityFromNBT(NBTTagCompound tag) {
      this.setAge(tag.getInteger("age"));
      if (this.world instanceof WorldServer) {
         this.fakePlayer = FakePlayerFactory.get((WorldServer)this.world, Proxy.avaritiaFakePlayer);
      }
   }

   protected void writeEntityToNBT(NBTTagCompound tag) {
      tag.setInteger("age", this.getAge());
   }

   public static double getVoidScale(double age) {
      double life = age / 186.0;
      double curve;
      if (life < collapse) {
         curve = 0.005 + ease(1.0 - (collapse - life) / collapse) * 0.995;
      } else {
         curve = ease(1.0 - (life - collapse) / (1.0 - collapse));
      }

      return 10.0 * curve;
   }

   private static double ease(double in) {
      double t = in - 1.0;
      return Math.sqrt(1.0 - t * t);
   }

   public boolean canBeCollidedWith() {
      return false;
   }

   @SideOnly(Side.CLIENT)
   public boolean isInRangeToRenderDist(double distance) {
      return true;
   }
}
