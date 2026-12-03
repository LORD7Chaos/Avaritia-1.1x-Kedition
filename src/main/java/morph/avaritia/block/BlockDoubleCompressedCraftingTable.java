package morph.avaritia.block;

import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockDoubleCompressedCraftingTable extends Block implements IModelRegister {
   public BlockDoubleCompressedCraftingTable() {
      super(Material.WOOD);
      this.setHardness(20.0F);
      this.setTranslationKey("avaritia:double_compressed_crafting_table");
      this.setSoundType(SoundType.WOOD);
      this.setHarvestLevel("axe", 1);
      this.setCreativeTab(Avaritia.tab);
      this.setRegistryName("double_compressed_crafting_table");
   }

   public boolean onBlockActivated(
      World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand, EnumFacing side, float hitX, float hitY, float hitZ
   ) {
      if (world.isRemote) {
         return true;
      }

      player.openGui(Avaritia.instance, 0, world, pos.getX(), pos.getY(), pos.getZ());
      return true;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      final ModelResourceLocation loc = new ModelResourceLocation("avaritia:crafting", "type=double_compressed");
      ModelLoader.setCustomStateMapper(this, new StateMapperBase() {
         protected ModelResourceLocation getModelResourceLocation(IBlockState state) {
            return loc;
         }
      });
      ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0, loc);
   }
}
