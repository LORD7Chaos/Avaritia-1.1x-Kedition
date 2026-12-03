package morph.avaritia.block;

import codechicken.lib.util.ItemUtils;
import codechicken.lib.util.RotationUtils;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.init.AvaritiaProps;
import morph.avaritia.tile.TileNeutroniumCompressor;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockNeutroniumCompressor extends BlockContainer implements IModelRegister {
   public BlockNeutroniumCompressor() {
      super(Material.IRON);
      this.setSoundType(SoundType.STONE);
      this.setHardness(20.0F);
      this.setTranslationKey("avaritia:neutronium_compressor");
      this.setRegistryName("neutronium_compressor");
      this.setHarvestLevel("pickaxe", 3);
      this.setCreativeTab(Avaritia.tab);
      this.setDefaultState(this.getDefaultState().withProperty(AvaritiaProps.HORIZONTAL_FACING, EnumFacing.NORTH).withProperty(AvaritiaProps.ACTIVE, false));
   }

   protected BlockStateContainer createBlockState() {
      return new BlockStateContainer(this, new IProperty[]{AvaritiaProps.HORIZONTAL_FACING, AvaritiaProps.ACTIVE});
   }

   public int getMetaFromState(IBlockState state) {
      return 0;
   }

   public IBlockState getActualState(IBlockState state, IBlockAccess worldIn, BlockPos pos) {
      TileEntity tileEntity = worldIn.getTileEntity(pos);
      if (tileEntity instanceof TileNeutroniumCompressor) {
         TileNeutroniumCompressor compressor = (TileNeutroniumCompressor)tileEntity;
         state = state.withProperty(AvaritiaProps.HORIZONTAL_FACING, compressor.getFacing());
         state = state.withProperty(AvaritiaProps.ACTIVE, compressor.isActive());
      }

      return super.getActualState(state, worldIn, pos);
   }

   public boolean onBlockActivated(
      World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ
   ) {
      if (world.isRemote) {
         return true;
      }

      player.openGui(Avaritia.instance, 3, world, pos.getX(), pos.getY(), pos.getZ());
      return true;
   }

   public TileEntity createNewTileEntity(World world, int meta) {
      return new TileNeutroniumCompressor();
   }

   public void onBlockPlacedBy(World world, BlockPos pos, IBlockState state, EntityLivingBase player, ItemStack stack) {
      TileEntity tile = world.getTileEntity(pos);
      if (tile instanceof TileNeutroniumCompressor) {
         TileNeutroniumCompressor machine = (TileNeutroniumCompressor)tile;
         machine.setFacing(RotationUtils.getPlacedRotationHorizontal(player));
      }
   }

   public void breakBlock(World world, BlockPos pos, IBlockState state) {
      TileNeutroniumCompressor compressor = (TileNeutroniumCompressor)world.getTileEntity(pos);
      if (compressor != null) {
         ItemUtils.dropInventory(world, pos, compressor);
      }

      super.breakBlock(world, pos, state);
   }

   public EnumBlockRenderType getRenderType(IBlockState state) {
      return EnumBlockRenderType.MODEL;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      final ResourceLocation location = new ResourceLocation("avaritia:machine");
      ModelLoader.setCustomStateMapper(this, new StateMapperBase() {
         protected ModelResourceLocation getModelResourceLocation(IBlockState state) {
            String modelLoc = "type=neutronium_compressor";
            modelLoc = modelLoc + ",facing=" + ((EnumFacing)state.getValue(AvaritiaProps.HORIZONTAL_FACING)).getName();
            modelLoc = modelLoc + ",active=" + ((Boolean)state.getValue(AvaritiaProps.ACTIVE)).toString().toLowerCase();
            return new ModelResourceLocation(location, modelLoc);
         }
      });
      ModelResourceLocation invLoc = new ModelResourceLocation(location, "type=neutronium_compressor,facing=north,active=true");
      ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0, invLoc);
      ModelLoader.setCustomMeshDefinition(Item.getItemFromBlock(this), stack -> invLoc);
   }
}
