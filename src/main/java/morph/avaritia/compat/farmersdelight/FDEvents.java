package morph.avaritia.compat.farmersdelight;

import java.util.List;
import morph.avaritia.compat.farmersdelight.item.ItemFDSkillet;
import morph.avaritia.init.ModItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class FDEvents {

    @SubscribeEvent
    public void onLivingUpdate(LivingEvent.LivingUpdateEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        boolean flying = entity instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.isFlying;

        if (!flying && entity.isPotionActive(PotionFD.overweight) && entity.motionY > 0) {
            entity.motionY = 0;
        }
        if (!flying && entity.isPotionActive(PotionFD.lowGravity)) {
            if (entity.motionY < -0.1D) {
                entity.motionY *= 0.7D;
            }
            entity.fallDistance = 0;
        }
        if (entity.world.isRemote) {
            return;
        }
        PotionEffect endest = entity.getActivePotionEffect(PotionFD.endest);
        if (endest != null) {
            pullMonsters(entity, 16 + 2 * endest.getAmplifier());
        }
        if (entity.ticksExisted % 10 == 0 && entity.isPotionActive(PotionFD.flowerFragrance)) {
            for (EntityLiving mob : entity.world.getEntitiesWithinAABB(EntityLiving.class,
                    entity.getEntityBoundingBox().grow(10))) {
                if (mob != entity) {
                    mob.getNavigator().tryMoveToEntityLiving(entity, 1.0D);
                }
            }
        }
        skilletTrail(entity);
    }

    private static void pullMonsters(EntityLivingBase holder, double range) {
        List<EntityLivingBase> nearby = holder.world.getEntitiesWithinAABB(EntityLivingBase.class,
                holder.getEntityBoundingBox().grow(range));
        for (EntityLivingBase target : nearby) {
            if (target == holder || !(target instanceof IMob) || target instanceof EntityDragon
                    || target instanceof EntityWither || !target.isEntityAlive()) {
                continue;
            }
            double dx = holder.posX - target.posX;
            double dy = holder.posY - target.posY;
            double dz = holder.posZ - target.posZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance <= 2.5D) {
                target.attackEntityFrom(DamageSource.OUT_OF_WORLD, Float.MAX_VALUE);
            } else {
                target.motionX += dx / distance * 0.08D;
                target.motionY += dy / distance * 0.08D;
                target.motionZ += dz / distance * 0.08D;
                target.velocityChanged = true;
            }
        }
    }

    private static void skilletTrail(EntityLivingBase entity) {
        int ticks = entity.getEntityData().getInteger(ItemFDSkillet.TRAIL_TAG);
        if (ticks > 0 && entity.world instanceof WorldServer) {
            ((WorldServer) entity.world).spawnParticle(EnumParticleTypes.FLAME, entity.posX,
                    entity.posY + entity.height / 2, entity.posZ, 6, 0.2, 0.2, 0.2, 0.02);
            entity.getEntityData().setInteger(ItemFDSkillet.TRAIL_TAG, ticks - 1);
        }
    }

    @SubscribeEvent
    public void onJump(LivingEvent.LivingJumpEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.isPotionActive(PotionFD.overweight)) {
            entity.motionY = 0;
            if (!entity.world.isRemote) {
                entity.attackEntityFrom(DamageSource.FALL, 1.0F);
            }
        } else if (entity.isPotionActive(PotionFD.lowGravity)) {
            entity.motionY += 0.2D;
        }
    }

    @SubscribeEvent
    public void onFall(LivingFallEvent event) {
        if (event.getEntityLiving().isPotionActive(PotionFD.lowGravity)) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onHurt(LivingHurtEvent event) {
        if (event.getSource().getTrueSource() instanceof EntityLivingBase) {
            EntityLivingBase attacker = (EntityLivingBase) event.getSource().getTrueSource();
            if (attacker != event.getEntityLiving() && attacker.isPotionActive(PotionFD.flowerFragrance)) {
                event.getEntityLiving().addPotionEffect(new PotionEffect(MobEffects.WITHER, 100, 1));
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public void onDeath(LivingDeathEvent event) {
        EntityLivingBase entity = event.getEntityLiving();
        if (entity.world.isRemote || !entity.isPotionActive(PotionFD.flowerFragrance)
                || event.getSource() == DamageSource.OUT_OF_WORLD) {
            return;
        }
        EntityLivingBase sacrifice = null;
        for (EntityLivingBase other : entity.world.getEntitiesWithinAABB(EntityLivingBase.class,
                entity.getEntityBoundingBox().grow(10))) {
            if (other == entity || !other.isEntityAlive() || other instanceof EntityPlayer
                    || other instanceof EntityDragon || other instanceof EntityWither) {
                continue;
            }
            if (sacrifice == null || other instanceof IMob) {
                sacrifice = other;
                if (other instanceof IMob) {
                    break;
                }
            }
        }
        if (sacrifice == null) {
            return;
        }
        sacrifice.attackEntityFrom(DamageSource.OUT_OF_WORLD, Float.MAX_VALUE);
        event.setCanceled(true);
        entity.setHealth(entity.getMaxHealth() * 0.3F);
        entity.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 900, 1));
        entity.addPotionEffect(new PotionEffect(MobEffects.ABSORPTION, 100, 1));
        if (entity instanceof EntityPlayer) {
            ((EntityPlayer) entity).sendStatusMessage(
                    new TextComponentTranslation("message.avaritia.fd.flower_fragrance"), true);
        }
    }
    @SubscribeEvent
    public void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        EntityPlayer player = event.getEntityPlayer();
        ItemStack stack = event.getItemStack();
        if (!player.isSneaking() || stack.getItem() != ModItems.ultimate_stew || event.getFace() == null) {
            return;
        }
        World world = event.getWorld();
        BlockPos pos = event.getPos();
        EnumFacing face = event.getFace();
        if (!world.getBlockState(pos).getBlock().isReplaceable(world, pos)) {
            pos = pos.offset(face);
        }
        if (!player.canPlayerEdit(pos, face, stack)
                || !world.mayPlace(FDContent.ultimateStewBlock, pos, false, face, player)) {
            return;
        }
        IBlockState state = FDContent.ultimateStewBlock.getDefaultState();
        world.setBlockState(pos, state, 3);
        world.playSound(null, pos, SoundEvents.BLOCK_METAL_PLACE, SoundCategory.BLOCKS, 1.0F, 0.8F);
        if (!player.capabilities.isCreativeMode) {
            stack.shrink(1);
        }
        event.setCanceled(true);
        event.setCancellationResult(net.minecraft.util.EnumActionResult.SUCCESS);
    }
}
