package morph.avaritia.container;

import java.awt.Point;
import morph.avaritia.container.slot.OutputSlot;
import morph.avaritia.tile.TileNeutronCollector;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerNeutronCollector extends ContainerMachineBase<TileNeutronCollector> {
   public ContainerNeutronCollector(InventoryPlayer playerInventory, TileNeutronCollector machine) {
      super(machine);
      this.addSlotToContainer(new OutputSlot(machine, 2, 80, 35));
      this.bindPlayerInventory(playerInventory);
   }

   @Override
   protected Point getPlayerInvOffset() {
      return new Point(8, 84);
   }

   public ItemStack transferStackInSlot(EntityPlayer player, int slotNumber) {
      ItemStack itemstack = ItemStack.EMPTY;
      Slot slot = (Slot)this.inventorySlots.get(slotNumber);
      if (slot != null && slot.getHasStack()) {
         ItemStack itemstack1 = slot.getStack();
         itemstack = itemstack1.copy();
         if (slotNumber == 0) {
            if (!this.mergeItemStack(itemstack1, 1, 37, true)) {
               return ItemStack.EMPTY;
            }

            slot.onSlotChange(itemstack1, itemstack);
         } else if (slotNumber >= 1 && slotNumber < 28) {
            if (!this.mergeItemStack(itemstack1, 28, 37, false)) {
               return ItemStack.EMPTY;
            }
         } else if (slotNumber >= 28 && slotNumber < 37 && !this.mergeItemStack(itemstack1, 1, 28, false)) {
            return ItemStack.EMPTY;
         }

         if (itemstack1.isEmpty()) {
            slot.putStack(ItemStack.EMPTY);
         } else {
            slot.onSlotChanged();
         }

         if (itemstack1.getCount() == itemstack.getCount()) {
            return ItemStack.EMPTY;
         }

         slot.onTake(player, itemstack1);
      }

      return itemstack;
   }
}
