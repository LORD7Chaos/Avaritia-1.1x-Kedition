package morph.avaritia.item.tools;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import morph.avaritia.Avaritia;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.CosmicItemRender;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.handler.AvaritiaEventHandler;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.init.ModItems;
import morph.avaritia.util.DamageSourceInfinitySword;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemSwordInfinity extends ItemSword implements ICosmicRenderItem, IModelRegister {
   private static final ToolMaterial TOOL_MATERIAL = EnumHelper.addToolMaterial("INFINITY_SWORD", 32, 9999, 9999.0F, -3.0F, 200);

   public ItemSwordInfinity() {
      super(TOOL_MATERIAL);
      this.setTranslationKey("avaritia:infinity_sword");
      this.setRegistryName("infinity_sword");
      this.setCreativeTab(Avaritia.tab);
   }

   public boolean canDisableShield(ItemStack stack, ItemStack shield, EntityLivingBase entity, EntityLivingBase attacker) {
      return true;
   }

   public boolean hitEntity(ItemStack stack, EntityLivingBase victim, EntityLivingBase player) {
      if (player.world.isRemote) {
         return true;
      }

      if (victim instanceof EntityPlayer) {
         EntityPlayer pvp = (EntityPlayer)victim;
         if (AvaritiaEventHandler.isInfinite(pvp)) {
            victim.attackEntityFrom(new DamageSourceInfinitySword(player).setDamageBypassesArmor(), 4.0F);
            return true;
         }

         if (pvp.getHeldItem(EnumHand.MAIN_HAND).getItem() == ModItems.infinity_sword && pvp.isHandActive()) {
            return true;
         }
      }

      victim.recentlyHit = 60;
      victim.getCombatTracker().trackDamage(new DamageSourceInfinitySword(player), victim.getHealth(), victim.getHealth());
      victim.setHealth(0.0F);
      victim.onDeath(new EntityDamageSource("infinity", player));
      return true;
   }

   public boolean onLeftClickEntity(ItemStack stack, EntityPlayer player, Entity entity) {
      if (!entity.world.isRemote && entity instanceof EntityPlayer) {
         EntityPlayer victim = (EntityPlayer)entity;
         if (victim.capabilities.isCreativeMode && !victim.isDead && victim.getHealth() > 0.0F && !AvaritiaEventHandler.isInfinite(victim)) {
            victim.getCombatTracker().trackDamage(new DamageSourceInfinitySword(player), victim.getHealth(), victim.getHealth());
            victim.setHealth(0.0F);
            victim.onDeath(new EntityDamageSource("infinity", player));
            return true;
         }
      }

      return false;
   }

   public EnumRarity getRarity(ItemStack stack) {
      return ModItems.COSMIC_RARITY;
   }

   public void setDamage(ItemStack stack, int damage) {
      super.setDamage(stack, 0);
   }

   @SideOnly(Side.CLIENT)
   @Override
   public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase player) {
      return AvaritiaTextures.INFINITY_SWORD_MASK;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public float getMaskOpacity(ItemStack stack, EntityLivingBase player) {
      return 1.0F;
   }

   public boolean hasCustomEntity(ItemStack stack) {
      return true;
   }

   public Entity createEntity(World world, Entity location, ItemStack itemstack) {
      return new EntityImmortalItem(world, location, itemstack);
   }

   @SideOnly(Side.CLIENT)
   public boolean hasEffect(ItemStack par1ItemStack) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      ModelResourceLocation sword = new ModelResourceLocation("avaritia:tools", "type=infinity_sword");
      ModelLoader.registerItemVariants(ModItems.infinity_sword, new ResourceLocation[]{sword});
      IBakedModel wrapped = new CosmicItemRender(TransformUtils.DEFAULT_TOOL, modelRegistry -> (IBakedModel)modelRegistry.getObject(sword));
      ModelRegistryHelper.register(sword, wrapped);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_sword, stack -> sword);
   }

   public static final int LOOTING_LEVEL = 10;

   @Override
   public void onCreated(ItemStack stack, net.minecraft.world.World world, EntityPlayer player) {
      ensureLooting(stack);
   }

   @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
   @Override
   public void getSubItems(net.minecraft.creativetab.CreativeTabs tab, net.minecraft.util.NonNullList<ItemStack> list) {
      if (this.isInCreativeTab(tab)) {
         ItemStack sword = new ItemStack(this);
         ensureLooting(sword);
         list.add(sword);
      }
   }

   public static void ensureLooting(ItemStack stack) {
      if (net.minecraft.enchantment.EnchantmentHelper.getEnchantmentLevel(net.minecraft.init.Enchantments.LOOTING, stack) < LOOTING_LEVEL) {
         stack.addEnchantment(net.minecraft.init.Enchantments.LOOTING, LOOTING_LEVEL);
      }
   }
}
