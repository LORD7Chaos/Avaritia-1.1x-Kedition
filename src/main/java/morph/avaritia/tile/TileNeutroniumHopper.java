package morph.avaritia.tile;

import net.minecraft.tileentity.TileEntityHopper;

public class TileNeutroniumHopper extends TileEntityHopper {
    private boolean transferred;

    @Override public void setTransferCooldown(int ticks) {
        super.setTransferCooldown(ticks);
        if (ticks == 8) transferred = true;
    }

    @Override public void update() {
        transferred = false;
        super.update();
        if (world == null || world.isRemote || !transferred) return;
        for (int i = 1; i < 64; i++) {
            setTransferCooldown(0);
            transferred = false;
            super.update();
            if (!transferred) break;
        }
        setTransferCooldown(8);
        markDirty();
    }

    @Override public String getName() {
        return hasCustomName() ? super.getName() : "container.neutronium_hopper";
    }
}
