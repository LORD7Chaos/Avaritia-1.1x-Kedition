package morph.avaritia.compat.farmersdelight.block;

import javax.annotation.Nonnull;
import morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.AxisAlignedBB;

public class TileInfinityBasket extends TileEntityInfinityChest {
    @Nonnull
    @Override
    public String getDefaultName() {
        return "tile.avaritia.fd.infinity_basket.name";
    }
    @Override
    public void update() {
        if (world.isRemote || world.getTotalWorldTime() % 8 != 0 || world.isBlockPowered(pos)) {
            return;
        }
        EnumFacing facing = world.getBlockState(pos).getValue(BlockInfinityStorage.FACING);
        AxisAlignedBB area = new AxisAlignedBB(pos).expand(facing.getXOffset(), facing.getYOffset(), facing.getZOffset());
        for (EntityItem entity : world.getEntitiesWithinAABB(EntityItem.class, area)) {
            if (entity.isDead || entity.getItem().isEmpty()) {
                continue;
            }
            int slot = getInfinityChestInvWrapper().findSlotFor(entity.getItem());
            if (slot >= 0 && getInfinityChestInvWrapper().insertItem(slot, entity.getItem().copy(), false).isEmpty()) {
                entity.setDead();
                markDirty();
            }
        }
    }
    @Override
    public void closeInventory(EntityPlayer player) {
    }
    @Override
    public void openInventory(EntityPlayer player) {
    }
}
