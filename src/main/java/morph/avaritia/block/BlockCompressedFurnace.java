package morph.avaritia.block;

import java.util.Random;
import javax.annotation.Nullable;
import morph.avaritia.Avaritia;
import morph.avaritia.tile.TileCompressedFurnace;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockCompressedFurnace extends BlockContainer {
   public static final PropertyDirection FACING = PropertyDirection.create("facing", EnumFacing.Plane.HORIZONTAL);
   public static final PropertyBool LIT = PropertyBool.create("lit");
   public static final int GUI_ID_BASE = 30;
   public final int tier;

   public BlockCompressedFurnace(int tier, String name) {
      super(Material.ROCK);
      this.tier = tier;
      this.setRegistryName(name);
      this.setTranslationKey("avaritia:" + name);
      this.setHardness(3.5F);
      this.setSoundType(SoundType.STONE);
      this.setCreativeTab(Avaritia.tab);
      this.setDefaultState(this.blockState.getBaseState().withProperty(FACING, EnumFacing.NORTH).withProperty(LIT, false));
   }

   public static int shade(Block block) {
      int tier = block instanceof BlockCompressedFurnace ? ((BlockCompressedFurnace)block).tier : 0;
      switch (tier) {
         case 1: return 0xAAAAAA;
         case 2: return 0x777777;
         case 3: return 0x444444;
         default: return 0xFFFFFF;
      }
   }

   @Override
   public EnumBlockRenderType getRenderType(IBlockState state) {
      return EnumBlockRenderType.MODEL;
   }

   @Override
   protected BlockStateContainer createBlockState() {
      return new BlockStateContainer(this, FACING, LIT);
   }

   @Override
   public IBlockState getStateFromMeta(int meta) {
      return this.getDefaultState().withProperty(FACING, EnumFacing.byHorizontalIndex(meta & 3)).withProperty(LIT, (meta & 4) != 0);
   }

   @Override
   public int getMetaFromState(IBlockState state) {
      return state.getValue(FACING).getHorizontalIndex() | (state.getValue(LIT) ? 4 : 0);
   }

   @Override
   public IBlockState getStateForPlacement(World world, BlockPos pos, EnumFacing facing, float hitX, float hitY, float hitZ, int meta, EntityLivingBase placer, EnumHand hand) {
      return this.getDefaultState().withProperty(FACING, placer.getHorizontalFacing().getOpposite()).withProperty(LIT, false);
   }

   @Override
   public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, EntityLivingBase placer, ItemStack stack) {
      world.setBlockState(pos, state.withProperty(FACING, placer.getHorizontalFacing().getOpposite()), 2);
      if (stack.hasDisplayName()) {
         TileEntity tile = world.getTileEntity(pos);
         if (tile instanceof TileCompressedFurnace) {
            ((TileCompressedFurnace)tile).setCustomInventoryName(stack.getDisplayName());
         }
      }
   }

   @Nullable
   @Override
   public TileEntity createNewTileEntity(World world, int meta) {
      return new TileCompressedFurnace();
   }

   @Override
   public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing facing, float hitX, float hitY, float hitZ) {
      if (!world.isRemote) {
         player.openGui(Avaritia.instance, GUI_ID_BASE + this.tier, world, pos.getX(), pos.getY(), pos.getZ());
      }
      return true;
   }

   @Override
   public void breakBlock(World world, BlockPos pos, IBlockState state) {
      TileEntity tile = world.getTileEntity(pos);
      if (tile instanceof TileCompressedFurnace) {
         InventoryHelper.dropInventoryItems(world, pos, (TileCompressedFurnace)tile);
         world.updateComparatorOutputLevel(pos, this);
      }
      super.breakBlock(world, pos, state);
   }

   @Override
   public int getLightValue(IBlockState state) {
      return state.getValue(LIT) ? 13 : 0;
   }

   @Override
   public boolean hasComparatorInputOverride(IBlockState state) {
      return true;
   }

   @Override
   public int getComparatorInputOverride(IBlockState state, World world, BlockPos pos) {
      return net.minecraft.inventory.Container.calcRedstone(world.getTileEntity(pos));
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void randomDisplayTick(IBlockState state, World world, BlockPos pos, Random rand) {
      if (state.getValue(LIT)) {
         EnumFacing facing = state.getValue(FACING);
         double x = pos.getX() + 0.5D;
         double y = pos.getY() + rand.nextDouble() * 6.0D / 16.0D;
         double z = pos.getZ() + 0.5D;
         if (rand.nextDouble() < 0.1D) {
            world.playSound(x, pos.getY(), z, SoundEvents.BLOCK_FURNACE_FIRE_CRACKLE, SoundCategory.BLOCKS, 1.0F, 1.0F, false);
         }
         double side = rand.nextDouble() * 0.6D - 0.3D;
         double front = 0.52D;
         switch (facing) {
            case WEST:
               world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, x - front, y, z + side, 0.0D, 0.0D, 0.0D);
               world.spawnParticle(EnumParticleTypes.FLAME, x - front, y, z + side, 0.0D, 0.0D, 0.0D);
               break;
            case EAST:
               world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, x + front, y, z + side, 0.0D, 0.0D, 0.0D);
               world.spawnParticle(EnumParticleTypes.FLAME, x + front, y, z + side, 0.0D, 0.0D, 0.0D);
               break;
            case NORTH:
               world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, x + side, y, z - front, 0.0D, 0.0D, 0.0D);
               world.spawnParticle(EnumParticleTypes.FLAME, x + side, y, z - front, 0.0D, 0.0D, 0.0D);
               break;
            default:
               world.spawnParticle(EnumParticleTypes.SMOKE_NORMAL, x + side, y, z + front, 0.0D, 0.0D, 0.0D);
               world.spawnParticle(EnumParticleTypes.FLAME, x + side, y, z + front, 0.0D, 0.0D, 0.0D);
               break;
         }
      }
   }

   public static void registerRecipes() {
      net.minecraft.item.crafting.Ingredient vanilla = net.minecraft.item.crafting.Ingredient.fromItem(net.minecraft.item.Item.getItemFromBlock(net.minecraft.init.Blocks.FURNACE));
      net.minecraftforge.fml.common.registry.GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation("avaritia", "compressed_furnace"), null, new ItemStack(morph.avaritia.init.ModBlocks.compressed_furnace), "FFF", "FFF", "FFF", 'F', vanilla);
      net.minecraftforge.fml.common.registry.GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation("avaritia", "double_compressed_furnace"), null, new ItemStack(morph.avaritia.init.ModBlocks.double_compressed_furnace), "FFF", "FFF", "FFF", 'F', net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(morph.avaritia.init.ModBlocks.compressed_furnace)));
      net.minecraftforge.fml.common.registry.GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation("avaritia", "triple_compressed_furnace"), null, new ItemStack(morph.avaritia.init.ModBlocks.triple_compressed_furnace), "FFF", "FFF", "FFF", 'F', net.minecraft.item.crafting.Ingredient.fromStacks(new ItemStack(morph.avaritia.init.ModBlocks.double_compressed_furnace)));
   }
}
