package morph.avaritia.item.tools;

import codechicken.lib.math.MathHelper;
import codechicken.lib.raytracer.RayTracer;
import com.google.common.collect.Sets;
import java.util.Set;
import morph.avaritia.Avaritia;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.handler.AvaritiaEventHandler;
import morph.avaritia.init.ModItems;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.util.ToolHelper;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.EnumFacing.Axis;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemPickaxeInfinity extends ItemPickaxe implements ICosmicRenderItem {
   private static final ToolMaterial TOOL_MATERIAL = EnumHelper.addToolMaterial("INFINITY_PICKAXE", 32, 9999, 9999.0F, 6.0F, 200);
   public static final Set<Material> MATERIALS = Sets.newHashSet(
      new Material[]{
         Material.ROCK,
         Material.IRON,
         Material.IRON,
         Material.ANVIL,
         Material.GLASS,
         Material.GROUND,
         Material.GRASS,
         Material.GROUND,
         Material.ICE,
         Material.PACKED_ICE,
         Material.SNOW,
         Material.CLAY
      }
   );

   public ItemPickaxeInfinity() {
      super(TOOL_MATERIAL);
      this.setTranslationKey("avaritia:infinity_pickaxe");
      this.setRegistryName("infinity_pickaxe");
      this.setCreativeTab(Avaritia.tab);
   }

   public void setDamage(ItemStack stack, int damage) {
      super.setDamage(stack, 0);
   }

   @SideOnly(Side.CLIENT)
   public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> list) {
      if (this.isInCreativeTab(tab)) {
         ItemStack pick = new ItemStack(this);
         pick.addEnchantment(Enchantments.FORTUNE, 10);
         list.add(pick);
      }
   }

   public EnumRarity getRarity(ItemStack stack) {
      return ModItems.COSMIC_RARITY;
   }

   public float getDestroySpeed(ItemStack stack, IBlockState state) {
      if (stack.getTagCompound() != null && stack.getTagCompound().getBoolean("hammer")) {
         return 5.0F;
      }

      for (String type : this.getToolClasses(stack)) {
         if (state.getBlock().isToolEffective(type, state)) {
            return this.efficiency;
         }
      }

      return Math.max(super.getDestroySpeed(stack, state), 6.0F);
   }

   public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
      ItemStack stack = player.getHeldItem(hand);
      if (player.isSneaking()) {
         NBTTagCompound tags = stack.getTagCompound();
         if (tags == null) {
            tags = new NBTTagCompound();
            stack.setTagCompound(tags);
         }

         if (EnchantmentHelper.getEnchantmentLevel(Enchantments.FORTUNE, stack) < 10) {
            stack.addEnchantment(Enchantments.FORTUNE, 10);
         }

         tags.setBoolean("hammer", !tags.getBoolean("hammer"));
         player.swingArm(hand);
         return new ActionResult(EnumActionResult.SUCCESS, stack);
      } else {
         return new ActionResult(EnumActionResult.PASS, stack);
      }
   }

   public boolean hitEntity(ItemStack stack, EntityLivingBase victim, EntityLivingBase player) {
      if (stack.getTagCompound() != null
         && stack.getTagCompound().getBoolean("hammer")
         && (!(victim instanceof EntityPlayer) || !AvaritiaEventHandler.isInfinite((EntityPlayer)victim))) {
         int i = 10;
         victim.addVelocity(
            -MathHelper.sin(player.rotationYaw * (float) Math.PI / 180.0F) * i * 0.5,
            2.0,
            MathHelper.cos(player.rotationYaw * (float) Math.PI / 180.0F) * i * 0.5
         );
      }

      return true;
   }

   public boolean onBlockStartBreak(ItemStack stack, BlockPos pos, EntityPlayer player) {
      if (stack.getTagCompound() != null && stack.getTagCompound().getBoolean("hammer")) {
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
      if (MATERIALS.contains(mat)) {
         if (!state.getBlock().isAir(state, world, pos)) {
            boolean doY = sideHit.getAxis() != Axis.Y;
            int range = 8;
            BlockPos minOffset = new BlockPos(-range, doY ? -1 : -range, -range);
            BlockPos maxOffset = new BlockPos(range, doY ? range * 2 - 2 : range, range);
            ToolHelper.aoeBlocks(player, stack, world, pos, minOffset, maxOffset, null, MATERIALS, true);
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
   public boolean hasEffect(ItemStack stack) {
      return false;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public net.minecraft.client.renderer.texture.TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase player) {
      return stack.hasTagCompound() && stack.getTagCompound().getBoolean("hammer") ? AvaritiaTextures.INFINITY_HAMMER_MASK : AvaritiaTextures.INFINITY_PICKAXE_MASK;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public float getMaskOpacity(ItemStack stack, EntityLivingBase player) {
      return 1.0F;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void addInformation(ItemStack stack, @javax.annotation.Nullable World worldIn, java.util.List<String> tooltip, net.minecraft.client.util.ITooltipFlag flagIn) {
      morph.avaritia.util.ToolTips.add(tooltip, "tooltip.infinity_pickaxe.desc1", "tooltip.infinity_pickaxe.desc2", "tooltip.infinity_pickaxe.desc3");
      if (stack.hasTagCompound() && stack.getTagCompound().getBoolean("hammer")) {
         morph.avaritia.util.ToolTips.add(tooltip, "tooltip.infinity_pickaxe.hammer_on");
      }
   }
}
