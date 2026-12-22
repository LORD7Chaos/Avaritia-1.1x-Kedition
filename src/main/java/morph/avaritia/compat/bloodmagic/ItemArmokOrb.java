package morph.avaritia.compat.bloodmagic;

import morph.avaritia.compat.CompatTabs;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.item.ItemBindableBase;
import WayofTime.bloodmagic.orb.BloodOrb;
import WayofTime.bloodmagic.orb.IBloodOrb;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.util.helper.TextHelper;
import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.init.ModItems;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemArmokOrb extends ItemBindableBase implements IBloodOrb, IModelRegister {
   public ItemArmokOrb() {
      this.setMaxStackSize(1);
      this.setMaxDamage(0);
      this.setCreativeTab(CompatTabs.BLOOD_MAGIC);
      this.setTranslationKey("avaritia:armok_orb");
      this.setRegistryName("armok_orb");
   }

   @SideOnly(Side.CLIENT)
   public void addInformation(ItemStack stack, World world, List<String> tooltip, ITooltipFlag flag) {
      tooltip.add(TextHelper.localizeEffect("tooltip.armok.desc", new Object[0]));
      if (flag.isAdvanced() && !stack.isEmpty()) {
         tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.orb.owner", new Object[]{stack.getItem().getRegistryName().toString()}));
      }

      super.addInformation(stack, world, tooltip, flag);
   }

   public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
      ItemStack stack = player.getHeldItem(hand);
      if (stack.isEmpty()) {
         return ActionResult.newResult(EnumActionResult.FAIL, stack);
      }

      if (world == null) {
         return super.onItemRightClick(world, player, hand);
      }

      if (PlayerHelper.isFakePlayer(player)) {
         return super.onItemRightClick(world, player, hand);
      }

      if (!stack.hasTagCompound()) {
         return super.onItemRightClick(world, player, hand);
      }

      Binding binding = this.getBinding(stack);
      if (binding == null) {
         return super.onItemRightClick(world, player, hand);
      }

      if (world.isRemote) {
         return super.onItemRightClick(world, player, hand);
      }

      SoulNetwork ownerNetwork = NetworkHelper.getSoulNetwork(binding);
      if (binding.getOwnerId().equals(player.getGameProfile().getId())) {
         ownerNetwork.setOrbTier(666);
      }

      return super.onItemRightClick(world, player, hand);
   }

   public EnumRarity getRarity(ItemStack itemstack) {
      return ModItems.COSMIC_RARITY;
   }

   public boolean hasContainerItem() {
      return true;
   }

   public ItemStack getContainerItem(ItemStack stack) {
      return stack.copy();
   }

   public boolean hasContainerItem(ItemStack stack) {
      return true;
   }

   public void onUpdate(ItemStack stack, World world, Entity entity, int itemSlot, boolean isSelected) {
      if (!world.isRemote && entity instanceof EntityPlayer) {
         NBTTagCompound itemTag = stack.getTagCompound();
         Binding binding = this.getBinding(stack);
         if (itemTag == null || binding == null) {
            return;
         }

         SoulNetwork ownerNetwork = NetworkHelper.getSoulNetwork(binding);
         ownerNetwork.setCurrentEssence(this.getMaxEssence());
      }
   }

   public int getMaxEssence() {
      return 1000000000;
   }

   @Nullable
   public BloodOrb getOrb(ItemStack stack) {
      return new BloodOrb("bloodmagic:armok", ConfigHandler.general.enableTierSixEvenThoughThereIsNoContent ? 6 : 5, 1000000000, 1000000000);
   }

   @Override
   public void registerModels() {
      ModelResourceLocation orb = new ModelResourceLocation("avaritia:resource", "type=armok_orb");
      ModelLoader.registerItemVariants(ModItems.armok_orb, new ResourceLocation[]{orb});
      ModelLoader.setCustomMeshDefinition(ModItems.armok_orb, stack -> orb);
   }
}
