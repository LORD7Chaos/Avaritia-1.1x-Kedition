package morph.avaritia.item;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.List;
import morph.avaritia.Avaritia;
import morph.avaritia.client.render.entity.ModelArmorInfinity;
import morph.avaritia.init.ModItems;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.util.ModHelper;
import morph.avaritia.util.TextUtils;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor.ArmorMaterial;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.common.Optional.Interface;
import net.minecraftforge.fml.common.Optional.InterfaceList;
import net.minecraftforge.fml.common.Optional.Method;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.items.IGoggles;
import thaumcraft.api.items.IVisDiscountGear;

@EventBusSubscriber(modid = "avaritia")
@InterfaceList(
   {
         @Interface(iface = "thaumcraft.api.items.IVisDiscountGear", modid = "thaumcraft"),
         @Interface(iface = "thaumcraft.api.items.IGoggles", modid = "thaumcraft")
   }
)
public class ItemArmorInfinity extends ItemArmor implements IVisDiscountGear, IGoggles, ICosmicRenderItem {
   public static final ArmorMaterial infinite_armor = EnumHelper.addArmorMaterial(
      "avaritia_infinity", "", 9999, new int[]{6, 16, 12, 6}, 1000, SoundEvents.ITEM_ARMOR_EQUIP_GENERIC, 1.0F
   );
   public final EntityEquipmentSlot slot;

   public ItemArmorInfinity(EntityEquipmentSlot slot) {
      super(infinite_armor, 0, slot);
      this.slot = slot;
      this.setCreativeTab(Avaritia.tab);
   }

   public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
      return "avaritia:textures/models/infinity_armor.png";
   }

   public void setDamage(ItemStack stack, int damage) {
      super.setDamage(stack, 0);
   }

   public void onArmorTick(World world, EntityPlayer player, ItemStack itemStack) {
      if (this.armorType == EntityEquipmentSlot.HEAD) {
         player.setAir(300);
         player.getFoodStats().addStats(20, 20.0F);
         PotionEffect nv = player.getActivePotionEffect(MobEffects.NIGHT_VISION);
         if (nv == null) {
            nv = new PotionEffect(MobEffects.NIGHT_VISION, 300, 0, false, false);
            player.addPotionEffect(nv);
         }

         nv.duration = 300;
      } else if (this.armorType == EntityEquipmentSlot.CHEST) {
         player.capabilities.allowFlying = true;
         List<PotionEffect> effects = Lists.newArrayList(player.getActivePotionEffects());

         for (PotionEffect potion : Collections2.filter(effects, potionx -> potionx.getPotion().isBadEffect())) {
            if (!ModHelper.isHoldingCleaver(player) || !potion.getPotion().equals(MobEffects.SPEED)) {
               player.removePotionEffect(potion.getPotion());
            }
         }
      } else if (this.armorType == EntityEquipmentSlot.LEGS && player.isBurning()) {
         player.extinguish();
      }
   }

   @Method(modid = "thaumcraft")
   public int getVisDiscount(ItemStack itemStack, EntityPlayer entityPlayer) {
      return 20;
   }

   public EnumRarity getRarity(ItemStack stack) {
      return ModItems.COSMIC_RARITY;
   }

   @SideOnly(Side.CLIENT)
   public ModelBiped getArmorModel(EntityLivingBase entityLiving, ItemStack itemstack, EntityEquipmentSlot armorSlot, ModelBiped _deafult) {
      ModelArmorInfinity model = armorSlot == EntityEquipmentSlot.LEGS ? ModelArmorInfinity.legModel : ModelArmorInfinity.armorModel;
      model.update(entityLiving, itemstack, armorSlot);
      return model;
   }

   @SideOnly(Side.CLIENT)
   public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      if (this.slot == EntityEquipmentSlot.FEET) {
         tooltip.add("");
         tooltip.add(
            TextFormatting.BLUE + "+" + TextFormatting.ITALIC + TextUtils.makeSANIC("SANIC") + TextFormatting.RESET + "" + TextFormatting.BLUE + "% Speed"
         );
      }

      super.addInformation(stack, worldIn, tooltip, flagIn);
   }

   @SideOnly(Side.CLIENT)
   public boolean hasEffect(ItemStack par1ItemStack) {
      return false;
   }

   @Method(modid = "thaumcraft")
   public boolean showIngamePopups(ItemStack itemStack, EntityLivingBase entityLivingBase) {
      return true;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public net.minecraft.client.renderer.texture.TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase player) {
      switch (this.armorType) {
         case HEAD:
            return AvaritiaTextures.INFINITY_HELMET_MASK;
         case CHEST:
            return AvaritiaTextures.INFINITY_CHESTPLATE_MASK;
         case LEGS:
            return AvaritiaTextures.INFINITY_LEGS_MASK;
         default:
            return AvaritiaTextures.INFINITY_BOOTS_MASK;
      }
   }

   @SideOnly(Side.CLIENT)
   @Override
   public float getMaskOpacity(ItemStack stack, EntityLivingBase player) {
      return 1.0F;
   }
}
