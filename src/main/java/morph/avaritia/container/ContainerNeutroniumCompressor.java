package morph.avaritia.container;

import java.awt.Point;
import morph.avaritia.container.slot.OutputSlot;
import morph.avaritia.container.slot.ScrollingFakeSlot;
import morph.avaritia.container.slot.StaticFakeSlot;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.tile.TileNeutroniumCompressor;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerNeutroniumCompressor extends ContainerMachineBase<TileNeutroniumCompressor> {
   public OutputSlot outputSlot;

   public ContainerNeutroniumCompressor(InventoryPlayer playerInventory, TileNeutroniumCompressor machine) {
      super(machine);
      this.addSlotToContainer(new Slot(machine, 0, 39, 35));
      this.addSlotToContainer(this.outputSlot = new OutputSlot(machine, 1, 117, 35));
      this.bindPlayerInventory(playerInventory);
      this.addSlotToContainer(new StaticFakeSlot(147, 35, this.machineTile::getTargetStack));
      this.addSlotToContainer(new ScrollingFakeSlot(13, 35, this.machineTile::getInputItems));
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
         if (slotNumber == 1) {
            if (!this.mergeItemStack(itemstack1, 2, 38, true)) {
               return ItemStack.EMPTY;
            }

            slot.onSlotChange(itemstack1, itemstack);
         } else if (slotNumber != 0) {
            if (AvaritiaRecipeManager.getCompressorRecipeFromInput(itemstack1) != null) {
               if (!this.mergeItemStack(itemstack1, 0, 1, false)) {
                  return ItemStack.EMPTY;
               }
            } else if (slotNumber >= 2 && slotNumber < 29) {
               if (!this.mergeItemStack(itemstack1, 29, 38, false)) {
                  return ItemStack.EMPTY;
               }
            } else if (slotNumber >= 29 && slotNumber < 38 && !this.mergeItemStack(itemstack1, 2, 29, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.mergeItemStack(itemstack1, 2, 38, false)) {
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
