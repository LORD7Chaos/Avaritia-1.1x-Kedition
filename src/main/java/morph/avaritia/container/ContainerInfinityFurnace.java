package morph.avaritia.container;

import morph.avaritia.tile.TileInfinityFurnace;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.SlotFurnaceOutput;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;

public class ContainerInfinityFurnace extends Container {
   private final TileInfinityFurnace tile;
   private int lastWork;

   public ContainerInfinityFurnace(InventoryPlayer playerInventory, TileInfinityFurnace tile) {
      this.tile = tile;
      this.addSlotToContainer(new Slot(tile, TileInfinityFurnace.INPUT, 56, 17));
      this.addSlotToContainer(new SlotFurnaceOutput(playerInventory.player, tile, TileInfinityFurnace.OUTPUT, 116, 35));
      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
         }
      }
      for (int col = 0; col < 9; col++) {
         this.addSlotToContainer(new Slot(playerInventory, col, 8 + col * 18, 142));
      }
   }

   @Override
   public void addListener(IContainerListener listener) {
      super.addListener(listener);
      listener.sendAllWindowProperties(this, this.tile);
   }

   @Override
   public void detectAndSendChanges() {
      super.detectAndSendChanges();
      int work = this.tile.getField(0);
      if (work != this.lastWork) {
         for (IContainerListener listener : this.listeners) {
            listener.sendWindowProperty(this, 0, work);
         }
         this.lastWork = work;
      }
   }

   @Override
   public void updateProgressBar(int id, int data) {
      this.tile.setField(id, data);
   }

   @Override
   public boolean canInteractWith(EntityPlayer player) {
      return this.tile.isUsableByPlayer(player);
   }

   @Override
   public ItemStack transferStackInSlot(EntityPlayer player, int index) {
      ItemStack copy = ItemStack.EMPTY;
      Slot slot = this.inventorySlots.get(index);
      if (slot != null && slot.getHasStack()) {
         ItemStack stack = slot.getStack();
         copy = stack.copy();
         if (index == TileInfinityFurnace.OUTPUT) {
            if (!this.mergeItemStack(stack, 2, 38, true)) {
               return ItemStack.EMPTY;
            }
            slot.onSlotChange(stack, copy);
         } else if (index != TileInfinityFurnace.INPUT) {
            if (!FurnaceRecipes.instance().getSmeltingResult(stack).isEmpty()) {
               if (!this.mergeItemStack(stack, 0, 1, false)) {
                  return ItemStack.EMPTY;
               }
            } else if (index < 29) {
               if (!this.mergeItemStack(stack, 29, 38, false)) {
                  return ItemStack.EMPTY;
               }
            } else if (!this.mergeItemStack(stack, 2, 29, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.mergeItemStack(stack, 2, 38, false)) {
            return ItemStack.EMPTY;
         }
         if (stack.isEmpty()) {
            slot.putStack(ItemStack.EMPTY);
         } else {
            slot.onSlotChanged();
         }
         if (stack.getCount() == copy.getCount()) {
            return ItemStack.EMPTY;
         }
         slot.onTake(player, stack);
      }
      return copy;
   }
}
