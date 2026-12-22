package morph.avaritia.compat.botania;

import morph.avaritia.compat.CompatTabs;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;

public class BlockGaia extends Block {
   public BlockGaia() {
      super(Material.IRON);
      this.setRegistryName("gaia_block");
      this.setTranslationKey("avaritia.gaia_block");
      this.setSoundType(SoundType.STONE);
      this.setHarvestLevel("pickaxe", 3);
      this.setHardness(50.0F);
      this.setResistance(2000.0F);
      this.setCreativeTab(CompatTabs.BOTANIA);
   }

   public boolean isBeaconBase(IBlockAccess world, BlockPos pos, BlockPos beacon) {
      return true;
   }

   public boolean canEntityDestroy(IBlockState state, IBlockAccess world, BlockPos pos, Entity entity) {
      return false;
   }
}
