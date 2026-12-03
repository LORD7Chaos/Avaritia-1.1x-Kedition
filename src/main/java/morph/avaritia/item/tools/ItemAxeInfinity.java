package morph.avaritia.item.tools;

import codechicken.lib.raytracer.RayTracer;
import java.util.HashSet;
import morph.avaritia.Avaritia;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.handler.AvaritiaEventHandler;
import morph.avaritia.init.ModItems;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.util.ToolHelper;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemAxeInfinity extends ItemAxe implements ICosmicRenderItem {
   private static final ToolMaterial opAxe = EnumHelper.addToolMaterial("INFINITY_PICKAXE", 32, 9999, 9999.0F, 20.0F, 200);

   public ItemAxeInfinity() {
      super(opAxe, 20.0F, -3.0F);
      this.setTranslationKey("avaritia:infinity_axe");
      this.setRegistryName("infinity_axe");
      this.setCreativeTab(Avaritia.tab);
      MinecraftForge.EVENT_BUS.register(this);
   }

   public void setDamage(ItemStack stack, int damage) {
      super.setDamage(stack, 0);
   }

   public EnumRarity getRarity(ItemStack stack) {
      return ModItems.COSMIC_RARITY;
   }

   public float getDestroySpeed(ItemStack stack, IBlockState state) {
      return !(super.getDestroySpeed(stack, state) > 1.0F) && state.getMaterial() != Material.WOOD
         ? Math.max(super.getDestroySpeed(stack, state), 6.0F)
         : this.efficiency;
   }

   public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
      ItemStack stack = player.getHeldItem(hand);
      if (player.isSneaking()) {
         player.swingArm(hand);
         int range = 13;
         BlockPos min = new BlockPos(-range, -3, -range);
         BlockPos max = new BlockPos(range, range * 2 - 3, range);
         ToolHelper.aoeBlocks(player, stack, world, player.getPosition(), min, max, null, ToolHelper.materialsAxe, false);
      }

      return new ActionResult(EnumActionResult.SUCCESS, stack);
   }

   public boolean onBlockStartBreak(ItemStack stack, BlockPos pos, EntityPlayer player) {
      RayTraceResult traceResult = RayTracer.retrace(player, 10.0, true);
      if (traceResult != null) {
         this.breakOtherBlock(player, stack, pos, traceResult.sideHit);
      }

      return false;
   }

   public void breakOtherBlock(EntityPlayer player, ItemStack stack, BlockPos pos, EnumFacing sideHit) {
      if (!player.isSneaking()) {
         AvaritiaEventHandler.startCrawlerTask(player.world, player, stack, pos, 32, false, true, new HashSet<>());
      }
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
   public net.minecraft.client.renderer.texture.TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase player) {
      return AvaritiaTextures.INFINITY_AXE_MASK;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public float getMaskOpacity(ItemStack stack, EntityLivingBase player) {
      return 1.0F;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void addInformation(ItemStack stack, @javax.annotation.Nullable World worldIn, java.util.List<String> tooltip, net.minecraft.client.util.ITooltipFlag flagIn) {
      morph.avaritia.util.ToolTips.add(tooltip, "tooltip.infinity_axe.desc1", "tooltip.infinity_axe.desc2");
   }
}
