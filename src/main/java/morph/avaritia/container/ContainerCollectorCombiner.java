package morph.avaritia.container;

import javax.annotation.Nonnull;
import morph.avaritia.tile.TileCollectorCombiner;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerCollectorCombiner extends Container {
   private static final int INPUTS = TileCollectorCombiner.INPUTS;
   private static final int MACHINE_SLOTS = TileCollectorCombiner.INPUTS + TileCollectorCombiner.OUTPUTS;
   private final TileCollectorCombiner tile;

   public ContainerCollectorCombiner(InventoryPlayer playerInventory, TileCollectorCombiner tile) {
      this.tile = tile;
      for (int i = 0; i < INPUTS; i++) {
         this.addSlotToContainer(new SlotItemHandler(tile.inputs, i, 8 + i * 18, morph.avaritia.client.gui.GuiCollectorCombiner.HEADER + 1));
      }
      for (int i = 0; i < TileCollectorCombiner.OUTPUTS; i++) {
         this.addSlotToContainer(new OutputSlot(tile.outputs, i, 8 + i % 9 * 18, morph.avaritia.client.gui.GuiCollectorCombiner.OUTPUT_TOP + 1 + i / 9 * 18));
      }
      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, morph.avaritia.client.gui.GuiCollectorCombiner.PLAYER_TOP + 14 + row * 18));
         }
      }
      for (int col = 0; col < 9; col++) {
         this.addSlotToContainer(new Slot(playerInventory, col, 8 + col * 18, morph.avaritia.client.gui.GuiCollectorCombiner.PLAYER_TOP + 72));
      }
   }

   private static class OutputSlot extends SlotItemHandler {
      OutputSlot(net.minecraftforge.items.IItemHandler handler, int index, int x, int y) {
         super(handler, index, x, y);
      }

      @Override
      public boolean isItemValid(@Nonnull ItemStack stack) {
         return false;
      }
   }

   @Override
   public boolean canInteractWith(EntityPlayer player) {
      return this.tile.getWorld().getTileEntity(this.tile.getPos()) == this.tile && player.getDistanceSq(this.tile.getPos().getX() + 0.5D, this.tile.getPos().getY() + 0.5D, this.tile.getPos().getZ() + 0.5D) <= 64.0D;
   }

   @Override
   public ItemStack transferStackInSlot(EntityPlayer player, int index) {
      ItemStack copy = ItemStack.EMPTY;
      Slot slot = this.inventorySlots.get(index);
      if (slot != null && slot.getHasStack()) {
         ItemStack stack = slot.getStack();
         copy = stack.copy();
         int end = this.inventorySlots.size();
         if (index < MACHINE_SLOTS) {
            if (!this.mergeItemStack(stack, MACHINE_SLOTS, end, true)) {
               return ItemStack.EMPTY;
            }
         } else if (TileCollectorCombiner.levelOf(stack) != null) {
            if (!this.mergeItemStack(stack, 0, INPUTS, false)) {
               return ItemStack.EMPTY;
            }
         } else if (index < MACHINE_SLOTS + 27) {
            if (!this.mergeItemStack(stack, MACHINE_SLOTS + 27, end, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.mergeItemStack(stack, MACHINE_SLOTS, MACHINE_SLOTS + 27, false)) {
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
