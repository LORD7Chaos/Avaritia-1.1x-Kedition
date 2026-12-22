package morph.avaritia.compat.thaumcraft;

import net.minecraft.block.Block;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IEssentiaTransport;
import thaumcraft.common.tiles.essentia.TileJarFillable;

public class TileAvaritiaJar extends TileJarFillable {
    private int ticks;

    public int capacity() {
        Block block = getBlockType();
        return block instanceof BlockAvaritiaJar ? ((BlockAvaritiaJar) block).tier.capacity : CAPACITY;
    }

    @Override
    public void readSyncNBT(NBTTagCompound tag) {
        super.readSyncNBT(tag);
        amount = tag.getInteger("Amount");
    }

    @Override
    public NBTTagCompound writeSyncNBT(NBTTagCompound tag) {
        super.writeSyncNBT(tag);
        tag.setInteger("Amount", amount);
        return tag;
    }

    @Override
    public int addToContainer(Aspect aspectToAdd, int count) {
        if (count == 0) {
            return count;
        }
        int capacity = capacity();
        if (amount < capacity && aspectToAdd == aspect || amount == 0) {
            aspect = aspectToAdd;
            int added = Math.min(count, capacity - amount);
            amount += added;
            count -= added;
        }
        syncTile(false);
        markDirty();
        return count;
    }

    @Override
    public int getSuctionAmount(EnumFacing face) {
        if (amount >= capacity()) {
            return 0;
        }
        return aspectFilter != null ? 64 : 32;
    }

    @Override
    public void update() {
        if (!world.isRemote && ++ticks % 5 == 0 && amount < capacity()) {
            drawFromAbove();
        }
    }

    private void drawFromAbove() {
        TileEntity tile = ThaumcraftApiHelper.getConnectableTile(world, pos, EnumFacing.UP);
        if (!(tile instanceof IEssentiaTransport)) {
            return;
        }
        IEssentiaTransport source = (IEssentiaTransport) tile;
        if (!source.canOutputTo(EnumFacing.DOWN)) {
            return;
        }
        Aspect wanted = null;
        if (aspectFilter != null) {
            wanted = aspectFilter;
        } else if (aspect != null && amount > 0) {
            wanted = aspect;
        } else if (source.getEssentiaAmount(EnumFacing.DOWN) > 0
                && source.getSuctionAmount(EnumFacing.DOWN) < getSuctionAmount(EnumFacing.UP)
                && getSuctionAmount(EnumFacing.UP) >= source.getMinimumSuction()) {
            wanted = source.getEssentiaType(EnumFacing.DOWN);
        }
        if (wanted != null && source.getSuctionAmount(EnumFacing.DOWN) < getSuctionAmount(EnumFacing.UP)) {
            addToContainer(wanted, source.takeEssentia(wanted, 1, EnumFacing.DOWN));
        }
    }
}
