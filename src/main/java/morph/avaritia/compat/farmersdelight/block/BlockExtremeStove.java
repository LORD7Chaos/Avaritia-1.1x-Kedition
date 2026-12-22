package morph.avaritia.compat.farmersdelight.block;

import com.wdcftgg.farmersdelightlegacy.common.block.BlockStove;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockExtremeStove extends BlockStove {
    public BlockExtremeStove() {
        setHardness(5.0F);
        setResistance(2000.0F);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileExtremeStove();
    }
}
