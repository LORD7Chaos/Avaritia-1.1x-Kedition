package morph.avaritia.addons.block.infinitycompressor;

import morph.avaritia.container.slot.OutputSlot;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerInfinityCompressor extends Container {
   public static final int COLUMNS = TileEntityInfinityCompressor.INPUT_COLUMNS;
   public static final int ROWS = TileEntityInfinityCompressor.INPUT_ROWS;
   public static final int INPUTS = TileEntityInfinityCompressor.INPUTS;
   public static final int OUTPUT = TileEntityInfinityCompressor.OUTPUT;
   public static final int LINE_Y = 35;
   public static final int GRID_TOP = 16;
   public static final int PLAYER_TOP = 83;
   public static final int Y_SIZE = 166;
   private static final int PLAYER_START = INPUTS + 1;
   private static final int PLAYER_END = PLAYER_START + 36;

   private final TileEntityInfinityCompressor tile;
   private final InventoryBasic display = new InventoryBasic("display", false, 1);
   public final int[] values = new int[2];
   private final int[] sent = {-1, -1};

   public ContainerInfinityCompressor(TileEntityInfinityCompressor tile, InventoryPlayer playerInventory) {
      this.tile = tile;
      for (int row = 0; row < ROWS; row++) {
         for (int col = 0; col < COLUMNS; col++) {
            this.addSlotToContainer(new InputSlot(tile, col + row * COLUMNS, 8 + col * 18, GRID_TOP + 1 + row * 18));
         }
      }
      this.addSlotToContainer(new OutputSlot(tile, OUTPUT, 126, LINE_Y));
      for (int row = 0; row < 3; row++) {
         for (int col = 0; col < 9; col++) {
            this.addSlotToContainer(new Slot(playerInventory, col + row * 9 + 9, 8 + col * 18, PLAYER_TOP + 1 + row * 18));
         }
      }
      for (int col = 0; col < 9; col++) {
         this.addSlotToContainer(new Slot(playerInventory, col, 8 + col * 18, PLAYER_TOP + 59));
      }
      this.addSlotToContainer(new DisplaySlot(this.display, 0, 151, LINE_Y));
   }

   private static class InputSlot extends Slot {
      InputSlot(IInventory inventory, int index, int x, int y) {
         super(inventory, index, x, y);
      }

      @Override
      public boolean isItemValid(ItemStack stack) {
         return this.inventory.isItemValidForSlot(this.getSlotIndex(), stack);
      }
   }

   private static class DisplaySlot extends Slot {
      DisplaySlot(IInventory inventory, int index, int x, int y) {
         super(inventory, index, x, y);
      }

      @Override
      public boolean isItemValid(ItemStack stack) {
         return false;
      }

      @Override
      public boolean canTakeStack(EntityPlayer player) {
         return false;
      }
   }

   @Override
   public void detectAndSendChanges() {
      if (this.tile.getWorld() != null && !this.tile.getWorld().isRemote) {
         ItemStack target = this.tile.getTarget();
         this.display.setInventorySlotContents(0, target.isEmpty() ? ItemStack.EMPTY : target.copy());
         this.values[0] = this.tile.getProgress();
         this.values[1] = this.tile.getCost();
      }
      super.detectAndSendChanges();
      for (int k = 0; k < this.values.length; k++) {
         if (this.values[k] != this.sent[k]) {
            for (IContainerListener listener : this.listeners) {
               listener.sendWindowProperty(this, k * 2, this.values[k] & 0xFFFF);
               listener.sendWindowProperty(this, k * 2 + 1, this.values[k] >>> 16 & 0xFFFF);
            }
            this.sent[k] = this.values[k];
         }
      }
   }

   @Override
   public void addListener(IContainerListener listener) {
      super.addListener(listener);
      this.sent[0] = -1;
      this.sent[1] = -1;
   }

   @Override
   public void updateProgressBar(int id, int data) {
      int k = id / 2;
      if (k < 0 || k >= this.values.length) {
         return;
      }
      if (id % 2 == 0) {
         this.values[k] = this.values[k] & 0xFFFF0000 | data & 0xFFFF;
      } else {
         this.values[k] = this.values[k] & 0xFFFF | (data & 0xFFFF) << 16;
      }
   }

   @Override
   public boolean canInteractWith(EntityPlayer player) {
      return this.tile.isUsableByPlayer(player);
   }

   @Override
   public ItemStack transferStackInSlot(EntityPlayer player, int index) {
      if (index >= PLAYER_END) {
         return ItemStack.EMPTY;
      }
      ItemStack copy = ItemStack.EMPTY;
      Slot slot = this.inventorySlots.get(index);
      if (slot != null && slot.getHasStack()) {
         ItemStack stack = slot.getStack();
         copy = stack.copy();
         if (index < PLAYER_START) {
            if (!this.mergeItemStack(stack, PLAYER_START, PLAYER_END, true)) {
               return ItemStack.EMPTY;
            }
            slot.onSlotChange(stack, copy);
         } else if (AvaritiaRecipeManager.getCompressorRecipeFromInput(stack) != null) {
            if (!this.mergeItemStack(stack, 0, INPUTS, false)) {
               return ItemStack.EMPTY;
            }
         } else if (index < PLAYER_START + 27) {
            if (!this.mergeItemStack(stack, PLAYER_START + 27, PLAYER_END, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.mergeItemStack(stack, PLAYER_START, PLAYER_START + 27, false)) {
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
