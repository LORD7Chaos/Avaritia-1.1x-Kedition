package morph.avaritia.compat.farmersdelight.gui;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;

public abstract class ContainerFDBase extends Container {
    private final TileEntity tile;
    private final int[] synced;
    protected int machineSlots;
    protected ContainerFDBase(TileEntity tile, int fields) {
        this.tile = tile;
        this.synced = new int[fields];
    }
    protected void addPlayerSlots(InventoryPlayer inventory, int x, int y, int hotbarY) {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new Slot(inventory, 9 + row * 9 + column, x + column * 18, y + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlotToContainer(new Slot(inventory, column, x + column * 18, hotbarY));
        }
    }
    protected abstract int readField(int id);
    protected abstract void writeField(int id, int value);
    protected abstract boolean insertFromPlayer(ItemStack stack);

    @Override
    public void addListener(IContainerListener listener) {
        super.addListener(listener);
        for (int i = 0; i < synced.length; i++) {
            listener.sendWindowProperty(this, i, readField(i));
        }
    }

    @Override
    public void detectAndSendChanges() {
        super.detectAndSendChanges();
        for (int i = 0; i < synced.length; i++) {
            int value = readField(i);
            if (value != synced[i]) {
                synced[i] = value;
                for (IContainerListener listener : listeners) {
                    listener.sendWindowProperty(this, i, value);
                }
            }
        }
    }

    @Override
    public void updateProgressBar(int id, int data) {
        writeField(id, data);
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return !tile.isInvalid() && tile.getWorld().getTileEntity(tile.getPos()) == tile
                && player.getDistanceSqToCenter(tile.getPos()) <= 64.0D;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        Slot slot = inventorySlots.get(index);
        if (slot == null || !slot.getHasStack()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getStack();
        ItemStack original = stack.copy();
        boolean moved = index < machineSlots
                ? mergeItemStack(stack, machineSlots, inventorySlots.size(), true)
                : insertFromPlayer(stack);
        if (!moved) {
            return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) {
            slot.putStack(ItemStack.EMPTY);
        } else {
            slot.onSlotChanged();
        }
        if (stack.getCount() == original.getCount()) {
            return ItemStack.EMPTY;
        }
        slot.onTake(player, stack);
        return original;
    }
}
