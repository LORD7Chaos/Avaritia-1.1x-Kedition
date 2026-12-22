package morph.avaritia.compat.farmersdelight.block;

import javax.annotation.Nonnull;
import morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest;
import net.minecraft.entity.player.EntityPlayer;

public class TileInfinityCabinet extends TileEntityInfinityChest {
    @Override
    public void closeInventory(EntityPlayer player) {
        if (!player.isSpectator()) {
            numPlayersUsing = Math.max(0, numPlayersUsing - 1);
            world.addBlockEvent(pos, getBlockType(), 1, numPlayersUsing);
        }
    }
    @Override
    public boolean receiveClientEvent(int id, int type) {
        boolean handled = super.receiveClientEvent(id, type);
        if (handled && world != null && world.isRemote) {
            world.markBlockRangeForRenderUpdate(pos, pos);
        }
        return handled;
    }
    @Nonnull
    @Override
    public String getDefaultName() {
        return "tile.avaritia.fd.infinity_cabinet.name";
    }
    @Override
    public void update() {
    }
}
