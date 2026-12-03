package morph.avaritia.block;

import morph.avaritia.Avaritia;
import morph.avaritia.tile.TileNeutroniumHopper;
import net.minecraft.block.BlockHopper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

public class BlockNeutroniumHopper extends BlockHopper {
    public BlockNeutroniumHopper() {
        setRegistryName("avaritia", "neutronium_hopper");
        setTranslationKey("avaritia:neutronium_hopper");
        setCreativeTab(Avaritia.tab);
    }

    @Override public TileEntity createNewTileEntity(World world, int meta) {
        return new TileNeutroniumHopper();
    }
}
