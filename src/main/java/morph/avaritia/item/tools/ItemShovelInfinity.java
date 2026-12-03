package morph.avaritia.item.tools;

import codechicken.lib.raytracer.RayTracer;
import morph.avaritia.Avaritia;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.init.ModItems;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.util.ToolHelper;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemShovelInfinity extends ItemSpade implements ICosmicRenderItem {
   private static final ToolMaterial TOOL_MATERIAL = EnumHelper.addToolMaterial("INFINITY_SHOVEL", 32, 9999, 9999.0F, 7.0F, 200);

   public ItemShovelInfinity() {
      super(TOOL_MATERIAL);
      this.setTranslationKey("avaritia:infinity_shovel");
      this.setRegistryName("infinity_shovel");
      this.setCreativeTab(Avaritia.tab);
   }

   public void setDamage(ItemStack stack, int damage) {
      super.setDamage(stack, 0);
   }

   public EnumRarity getRarity(ItemStack stack) {
      return ModItems.COSMIC_RARITY;
   }

   public float getDestroySpeed(ItemStack stack, IBlockState state) {
      if (stack.getTagCompound() != null && stack.getTagCompound().getBoolean("destroyer")) {
         return 5.0F;
      }

      for (String type : this.getToolClasses(stack)) {
         if (state.getBlock().isToolEffective(type, state)) {
            return this.efficiency;
         }
      }

      return Math.max(super.getDestroySpeed(stack, state), 1.0F);
   }

   public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
      ItemStack stack = player.getHeldItem(hand);
      if (player.isSneaking()) {
         NBTTagCompound tags = stack.getTagCompound();
         if (tags == null) {
            tags = new NBTTagCompound();
            stack.setTagCompound(tags);
         }

         tags.setBoolean("destroyer", !tags.getBoolean("destroyer"));
         player.swingArm(hand);
      }

      return new ActionResult(EnumActionResult.SUCCESS, stack);
   }

   public boolean onBlockStartBreak(ItemStack stack, BlockPos pos, EntityPlayer player) {
      if (stack.getTagCompound() != null && stack.getTagCompound().getBoolean("destroyer")) {
         RayTraceResult traceResult = RayTracer.retrace(player, 10.0, true);
         if (traceResult != null) {
            this.breakOtherBlock(player, stack, pos, traceResult.sideHit);
         }
      }

      return false;
   }

   public void breakOtherBlock(EntityPlayer player, ItemStack stack, BlockPos pos, EnumFacing sideHit) {
      World world = player.world;
      IBlockState state = world.getBlockState(pos);
      Material mat = state.getMaterial();
      if (ItemPickaxeInfinity.MATERIALS.contains(mat)) {
         if (!state.getBlock().isAir(state, world, pos)) {
            boolean doY = sideHit.getAxis() != Axis.Y;
            int range = 8;
            BlockPos min = new BlockPos(-range, doY ? -1 : -range, -range);
            BlockPos max = new BlockPos(range, doY ? range * 2 - 2 : range, range);
            ToolHelper.aoeBlocks(player, stack, world, pos, min, max, null, ItemPickaxeInfinity.MATERIALS, false);
         }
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
      return stack.hasTagCompound() && stack.getTagCompound().getBoolean("destroyer") ? AvaritiaTextures.INFINITY_DESTROYER_MASK : AvaritiaTextures.INFINITY_SHOVEL_MASK;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public float getMaskOpacity(ItemStack stack, EntityLivingBase player) {
      return 1.0F;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void addInformation(ItemStack stack, @javax.annotation.Nullable World worldIn, java.util.List<String> tooltip, net.minecraft.client.util.ITooltipFlag flagIn) {
      morph.avaritia.util.ToolTips.add(tooltip, "tooltip.infinity_shovel.desc1", "tooltip.infinity_shovel.desc2");
      if (stack.hasTagCompound() && stack.getTagCompound().getBoolean("destroyer")) {
         morph.avaritia.util.ToolTips.add(tooltip, "tooltip.infinity_shovel.destroyer_on");
      }
   }
}
