package morph.avaritia.compat.farmersdelight.block;

import com.wdcftgg.farmersdelightlegacy.common.tile.TileEntityStove;

public class TileExtremeStove extends TileEntityStove {
    private static final int SPEED = 10;
    @Override
    public void update() {
        if (world == null || world.isRemote) {
            super.update();
            return;
        }
        for (int i = 0; i < SPEED; i++) {
            super.update();
        }
    }
}
