package morph.avaritia.handler;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;
import morph.avaritia.item.ItemArmorInfinity;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.EntityEvent.EntityConstructing;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingEvent.LivingJumpEvent;
import net.minecraftforge.event.entity.living.LivingEvent.LivingUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedOutEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerRespawnEvent;

public class AbilityHandler {
   public static final Set<String> entitiesWithHelmets = new HashSet<>();
   public static final Set<String> entitiesWithChestplates = new HashSet<>();
   public static final Set<String> entitiesWithLeggings = new HashSet<>();
   public static final Set<String> entitiesWithBoots = new HashSet<>();
   public static final Set<String> entitiesWithFlight = new HashSet<>();

   public static boolean isPlayerWearing(EntityLivingBase entity, EntityEquipmentSlot slot, Predicate<Item> predicate) {
      ItemStack stack = entity.getItemStackFromSlot(slot);
      return !stack.isEmpty() && predicate.test(stack.getItem());
   }

   @SubscribeEvent
   public void updateAbilities(LivingUpdateEvent event) {
      if (event.getEntity() instanceof EntityPlayer) {
         EntityLivingBase entity = event.getEntityLiving();
         String key = entity.getCachedUniqueIdString() + "|" + entity.world.isRemote;
         boolean hasHelmet = isPlayerWearing(event.getEntityLiving(), EntityEquipmentSlot.HEAD, item -> item instanceof ItemArmorInfinity);
         boolean hasChestplate = isPlayerWearing(event.getEntityLiving(), EntityEquipmentSlot.CHEST, item -> item instanceof ItemArmorInfinity);
         boolean hasLeggings = isPlayerWearing(event.getEntityLiving(), EntityEquipmentSlot.LEGS, item -> item instanceof ItemArmorInfinity);
         boolean hasBoots = isPlayerWearing(event.getEntityLiving(), EntityEquipmentSlot.FEET, item -> item instanceof ItemArmorInfinity);
         if (hasHelmet) {
            entitiesWithHelmets.add(key);
            handleHelmetStateChange(entity, true);
         }

         if (!hasHelmet) {
            entitiesWithHelmets.remove(key);
            handleHelmetStateChange(entity, false);
         }

         if (hasChestplate) {
            entitiesWithChestplates.add(key);
            handleChestplateStateChange(entity, true);
         }

         if (!hasChestplate) {
            entitiesWithChestplates.remove(key);
            handleChestplateStateChange(entity, false);
         }

         if (hasLeggings) {
            entitiesWithLeggings.add(key);
            handleLeggingsStateChange(entity, true);
         }

         if (!hasLeggings) {
            entitiesWithLeggings.remove(key);
            handleLeggingsStateChange(entity, false);
         }

         if (hasBoots) {
            handleBootsStateChange(entity);
            entitiesWithBoots.add(key);
         }

         if (!hasBoots) {
            handleBootsStateChange(entity);
            entitiesWithBoots.remove(key);
         }

         if (entitiesWithHelmets.contains(key)) {
            tickHelmetAbilities(entity);
         }

         if (entitiesWithChestplates.contains(key)) {
            tickChestplateAbilities(entity);
         }

         if (entitiesWithLeggings.contains(key)) {
            tickLeggingsAbilities(entity);
         }

         if (entitiesWithBoots.contains(key)) {
            tickBootsAbilities(entity);
         }
      }
   }

   private static void stripAbilities(EntityLivingBase entity) {
      String key = entity.getCachedUniqueIdString() + "|" + entity.world.isRemote;
      if (entitiesWithHelmets.remove(key)) {
         handleHelmetStateChange(entity, false);
      }

      if (entitiesWithChestplates.remove(key)) {
         handleChestplateStateChange(entity, false);
      }

      if (entitiesWithLeggings.remove(key)) {
         handleLeggingsStateChange(entity, false);
      }

      if (entitiesWithBoots.remove(key)) {
         handleBootsStateChange(entity);
      }
   }

   private static void handleHelmetStateChange(EntityLivingBase entity, boolean isNew) {
   }

   private static void handleChestplateStateChange(EntityLivingBase entity, boolean isNew) {
      String key = entity.getCachedUniqueIdString() + "|" + entity.world.isRemote;
      if (entity instanceof EntityPlayer) {
         EntityPlayer player = (EntityPlayer)entity;
         if (isNew) {
            player.capabilities.allowFlying = true;
            entitiesWithFlight.add(key);
         } else if (!player.isSpectator() && !player.capabilities.isCreativeMode && entitiesWithFlight.contains(key)) {
            player.capabilities.allowFlying = false;
            player.capabilities.isFlying = false;
            entitiesWithFlight.remove(key);
         }
      }
   }

   private static void handleLeggingsStateChange(EntityLivingBase entity, boolean isNew) {
   }

   private static void handleBootsStateChange(EntityLivingBase entity) {
      String temp_key = entity.getCachedUniqueIdString() + "|" + entity.world.isRemote;
      boolean hasBoots = isPlayerWearing(entity, EntityEquipmentSlot.FEET, item -> item instanceof ItemArmorInfinity);
      if (hasBoots) {
         entity.stepHeight = 1.0625F;
         if (!entitiesWithBoots.contains(temp_key)) {
            entitiesWithBoots.add(temp_key);
         }
      } else if (entitiesWithBoots.contains(temp_key)) {
         entity.stepHeight = 0.5F;
         entitiesWithBoots.remove(temp_key);
      }
   }

   private static void tickHelmetAbilities(EntityLivingBase entity) {
   }

   private static void tickChestplateAbilities(EntityLivingBase entity) {
   }

   private static void tickLeggingsAbilities(EntityLivingBase entity) {
   }

   private static void tickBootsAbilities(EntityLivingBase entity) {
      boolean flying = entity instanceof EntityPlayer && ((EntityPlayer)entity).capabilities.isFlying;
      boolean swimming = entity.isInWater();
      if (entity.onGround || flying || swimming) {
         boolean sneaking = entity.isSneaking();
         float speed = 0.15F * (flying ? 1.1F : 1.0F) * (sneaking ? 0.1F : 1.0F);
         if (entity.moveForward > 0.0F) {
            entity.moveRelative(0.0F, 0.0F, 1.0F, speed);
         } else if (entity.moveForward < 0.0F) {
            entity.moveRelative(0.0F, 0.0F, 1.0F, -speed * 0.3F);
         }

         if (entity.moveStrafing != 0.0F) {
            entity.moveRelative(1.0F, 0.0F, 0.0F, speed * 0.5F * Math.signum(entity.moveStrafing));
         }
      }
   }

   @SubscribeEvent
   public void jumpBoost(LivingJumpEvent event) {
      EntityLivingBase entity = event.getEntityLiving();
      if (entitiesWithBoots.contains(entity.getCachedUniqueIdString() + "|" + entity.world.isRemote)) {
         entity.motionY += 0.4F;
      }
   }

   @SubscribeEvent
   public void onPlayerDemensionChange(PlayerChangedDimensionEvent event) {
      stripAbilities(event.player);
   }

   @SubscribeEvent
   public void onPlayerRespawn(PlayerRespawnEvent event) {
      stripAbilities(event.player);
   }

   @SubscribeEvent
   public void onPlayerLoggedOut(PlayerLoggedOutEvent event) {
      stripAbilities(event.player);
   }

   @SubscribeEvent
   public void onPlayerLoggedIn(PlayerLoggedInEvent event) {
      stripAbilities(event.player);
   }

   @SubscribeEvent
   public void entityContstructedEvent(EntityConstructing event) {
      if (event.getEntity() instanceof EntityLivingBase) {
      }
   }

   @SubscribeEvent
   public void onEntityDeath(LivingDeathEvent event) {
      stripAbilities(event.getEntityLiving());
   }
}
