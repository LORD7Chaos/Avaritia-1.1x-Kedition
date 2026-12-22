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
         EntityPlayer player = (EntityPlayer)event.getEntity();
         String key = key(player);
         update(entitiesWithHelmets, key, isWearingInfinity(player, EntityEquipmentSlot.HEAD));
         boolean chestplate = isWearingInfinity(player, EntityEquipmentSlot.CHEST);
         update(entitiesWithChestplates, key, chestplate);
         handleChestplateStateChange(player, key, chestplate);
         update(entitiesWithLeggings, key, isWearingInfinity(player, EntityEquipmentSlot.LEGS));
         boolean boots = isWearingInfinity(player, EntityEquipmentSlot.FEET);
         handleBootsStateChange(player, key, boots);
         if (boots) {
            tickBootsAbilities(player);
         }
      }
   }

   private static String key(EntityLivingBase entity) {
      return entity.getCachedUniqueIdString() + "|" + entity.world.isRemote;
   }

   private static boolean isWearingInfinity(EntityLivingBase entity, EntityEquipmentSlot slot) {
      return entity.getItemStackFromSlot(slot).getItem() instanceof ItemArmorInfinity;
   }

   private static void update(Set<String> set, String key, boolean wearing) {
      if (wearing) {
         set.add(key);
      } else {
         set.remove(key);
      }
   }

   private static void stripAbilities(EntityLivingBase entity) {
      String key = key(entity);
      entitiesWithHelmets.remove(key);
      if (entitiesWithChestplates.remove(key)) {
         handleChestplateStateChange(entity, key, false);
      }

      entitiesWithLeggings.remove(key);
      if (entitiesWithBoots.remove(key)) {
         handleBootsStateChange(entity, key, isWearingInfinity(entity, EntityEquipmentSlot.FEET));
      }
   }

   private static void handleChestplateStateChange(EntityLivingBase entity, String key, boolean wearing) {
      if (entity instanceof EntityPlayer) {
         EntityPlayer player = (EntityPlayer)entity;
         if (wearing) {
            player.capabilities.allowFlying = true;
            entitiesWithFlight.add(key);
         } else if (!player.isSpectator() && !player.capabilities.isCreativeMode && entitiesWithFlight.contains(key)) {
            player.capabilities.allowFlying = false;
            player.capabilities.isFlying = false;
            entitiesWithFlight.remove(key);
         }
      }
   }

   private static void handleBootsStateChange(EntityLivingBase entity, String key, boolean wearing) {
      if (wearing) {
         entity.stepHeight = 1.0625F;
         entitiesWithBoots.add(key);
      } else if (entitiesWithBoots.remove(key)) {
         entity.stepHeight = 0.5F;
      }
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
      if (entitiesWithBoots.contains(key(entity))) {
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
   public void onEntityDeath(LivingDeathEvent event) {
      stripAbilities(event.getEntityLiving());
   }
}
