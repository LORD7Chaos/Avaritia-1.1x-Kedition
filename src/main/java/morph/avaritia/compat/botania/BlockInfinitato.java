package morph.avaritia.compat.botania;

import morph.avaritia.compat.CompatTabs;
import javax.annotation.Nonnull;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import vazkii.botania.api.lexicon.ILexiconable;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.core.helper.InventoryHelper;

public class BlockInfinitato extends BlockContainer implements ILexiconable {
   private static float f = 0.25F;
   private static final AxisAlignedBB AABB = new AxisAlignedBB(f, 0.0, f, 1.0F - f, f * 3.0F, 1.0F - f);
   public static LexiconEntry lexiconEntry;

   public BlockInfinitato() {
      super(Material.GROUND);
      this.setRegistryName("infinitato");
      this.setTranslationKey("avaritia.infinitato");
      this.setHardness(0.25F);
      this.setCreativeTab(CompatTabs.BOTANIA);
   }

   public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
      return AABB;
   }

   public BlockStateContainer createBlockState() {
      return new BlockStateContainer(this, new IProperty[]{BotaniaStateProps.CARDINALS});
   }

   public int getMetaFromState(IBlockState state) {
      switch ((EnumFacing)state.getValue(BotaniaStateProps.CARDINALS)) {
         case NORTH:
            return 0;
         case WEST:
            return 3;
         case EAST:
            return 1;
         case SOUTH:
         default:
            return 2;
      }
   }

   public IBlockState getStateFromMeta(int meta) {
      EnumFacing side;
      switch (meta) {
         case 0:
            side = EnumFacing.NORTH;
            break;
         case 1:
            side = EnumFacing.EAST;
            break;
         case 2:
         default:
            side = EnumFacing.SOUTH;
            break;
         case 3:
            side = EnumFacing.WEST;
      }

      return this.getDefaultState().withProperty(BotaniaStateProps.CARDINALS, side);
   }

   public boolean onBlockActivated(
      World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ
   ) {
      TileEntity tile = world.getTileEntity(pos);
      if (tile instanceof TileInfinitato) {
         ((TileInfinitato)tile).interact(player, hand, player.getHeldItemMainhand(), facing);
         world.spawnParticle(
            EnumParticleTypes.HEART,
            pos.getX() + AABB.minX + Math.random() * (AABB.maxX - AABB.minX),
            pos.getY() + AABB.maxY,
            pos.getZ() + AABB.minZ + Math.random() * (AABB.maxZ - AABB.minZ),
            0.0,
            0.0,
            0.0,
            new int[0]
         );
         world.spawnParticle(
            EnumParticleTypes.HEART,
            pos.getX() + AABB.minX + Math.random() * (AABB.maxX - AABB.minX),
            pos.getY() + AABB.maxY,
            pos.getZ() + AABB.minZ + Math.random() * (AABB.maxZ - AABB.minZ),
            0.0,
            0.0,
            0.0,
            new int[0]
         );
         world.spawnParticle(
            EnumParticleTypes.HEART,
            pos.getX() + AABB.minX + Math.random() * (AABB.maxX - AABB.minX),
            pos.getY() + AABB.maxY,
            pos.getZ() + AABB.minZ + Math.random() * (AABB.maxZ - AABB.minZ),
            0.0,
            0.0,
            0.0,
            new int[0]
         );
      }

      return true;
   }

   public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, EntityLivingBase entity, ItemStack stack) {
      world.setBlockState(pos, state.withProperty(BotaniaStateProps.CARDINALS, entity.getHorizontalFacing().getOpposite()));
      if (stack.hasDisplayName()) {
         TileEntity tile = world.getTileEntity(pos);
         if (tile != null) {
            ((TileInfinitato)tile).name = stack.getDisplayName();
         }
      }
   }

   public boolean removedByPlayer(@Nonnull IBlockState state, World world, @Nonnull BlockPos pos, @Nonnull EntityPlayer player, boolean willHarvest) {
      if (willHarvest) {
         this.onBlockHarvested(world, pos, state, player);
         return true;
      } else {
         return super.removedByPlayer(state, world, pos, player, willHarvest);
      }
   }

   public void harvestBlock(@Nonnull World world, EntityPlayer player, @Nonnull BlockPos pos, @Nonnull IBlockState state, TileEntity te, ItemStack stack) {
      super.harvestBlock(world, player, pos, state, te, stack);
      world.setBlockToAir(pos);
   }

   public void breakBlock(@Nonnull World world, @Nonnull BlockPos pos, @Nonnull IBlockState state) {
      TileInfinitato inv = (TileInfinitato)world.getTileEntity(pos);
      InventoryHelper.dropInventory(inv, world, state, pos);
      super.breakBlock(world, pos, state);
   }

   public void getDrops(NonNullList<ItemStack> list, IBlockAccess world, BlockPos pos, @Nonnull IBlockState state, int fortune) {
      TileEntity tile = world.getTileEntity(pos);
      if (tile != null) {
         ItemStack stack = new ItemStack(this);
         String name = ((TileInfinitato)tile).name;
         if (!name.isEmpty()) {
            stack.setStackDisplayName(name);
         }

         list.add(stack);
      }
   }

   public boolean isOpaqueCube(IBlockState state) {
      return false;
   }

   public boolean isFullCube(IBlockState state) {
      return false;
   }

   public boolean isNormalCube(IBlockState state) {
      return false;
   }

   public EnumBlockRenderType getRenderType(IBlockState state) {
      return EnumBlockRenderType.ENTITYBLOCK_ANIMATED;
   }

   public boolean hasTileEntity(IBlockState state) {
      return true;
   }

   public TileEntity createNewTileEntity(World world, int meta) {
      return new TileInfinitato();
   }

   public LexiconEntry getEntry(World world, BlockPos blockPos, EntityPlayer entityPlayer, ItemStack itemStack) {
      return lexiconEntry;
   }
}
