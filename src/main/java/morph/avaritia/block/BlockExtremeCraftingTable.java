package morph.avaritia.block;

import javax.annotation.Nullable;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.tile.TileDireCraftingTable;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockExtremeCraftingTable extends BlockContainer implements IModelRegister {
   public BlockExtremeCraftingTable() {
      super(Material.IRON);
      this.setHardness(50.0F);
      this.setResistance(2000.0F);
      this.setTranslationKey("avaritia:extreme_crafting_table");
      this.setHarvestLevel("pickaxe", 3);
      this.setSoundType(SoundType.METAL);
      this.setCreativeTab(Avaritia.tab);
      this.setRegistryName("extreme_crafting_table");
   }

   public boolean onBlockActivated(
      World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ
   ) {
      if (world.isRemote) {
         return true;
      }

      player.openGui(Avaritia.instance, 1, world, pos.getX(), pos.getY(), pos.getZ());
      return true;
   }

   public TileEntity createNewTileEntity(World world, int meta) {
      return new TileDireCraftingTable();
   }

   public EnumBlockRenderType getRenderType(IBlockState state) {
      return EnumBlockRenderType.MODEL;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      final ModelResourceLocation loc = new ModelResourceLocation("avaritia:crafting", "type=extreme");
      ModelLoader.setCustomStateMapper(this, new StateMapperBase() {
         protected ModelResourceLocation getModelResourceLocation(IBlockState state) {
            return loc;
         }
      });
      ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0, loc);
   }

   public void harvestBlock(World worldIn, EntityPlayer player, BlockPos pos, IBlockState state, @Nullable TileEntity te, @Nullable ItemStack stack) {
      player.addStat(StatList.getCraftStats(Item.getItemFromBlock(this)));
      player.addExhaustion(0.025F);
      stack = this.getItemBlockWithNBT(te);
      spawnAsEntity(worldIn, pos, stack);
   }

   private ItemStack getItemBlockWithNBT(@Nullable TileEntity te) {
      ItemStack stack = new ItemStack(this);
      NBTTagCompound nbttagcompound = new NBTTagCompound();
      if (te != null) {
         te.writeToNBT(nbttagcompound);
         stack.setTagInfo("BlockEntityTag", nbttagcompound);
      }

      return stack;
   }
}
