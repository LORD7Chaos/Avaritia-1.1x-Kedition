package morph.avaritia.tile;

import codechicken.lib.util.ArrayUtils;
import codechicken.lib.util.BlockUtils;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;

public class TileDireCraftingTable extends TileBase implements IInventory, ISidedInventory {
   private ItemStack result = ItemStack.EMPTY;
   private ItemStack[] matrix = new ItemStack[81];

   public TileDireCraftingTable() {
      ArrayUtils.fillArray(this.matrix, ItemStack.EMPTY);
   }

   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      this.result = new ItemStack(tag.getCompoundTag("Result"));

      for (int x = 0; x < this.matrix.length; x++) {
         if (tag.hasKey("Craft" + x)) {
            this.matrix[x] = new ItemStack(tag.getCompoundTag("Craft" + x));
         }
      }
   }

   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      if (!this.result.isEmpty()) {
         NBTTagCompound produce = new NBTTagCompound();
         this.result.writeToNBT(produce);
         tag.setTag("Result", produce);
      } else {
         tag.removeTag("Result");
      }

      for (int x = 0; x < this.matrix.length; x++) {
         if (!this.matrix[x].isEmpty()) {
            NBTTagCompound craft = new NBTTagCompound();
            this.matrix[x].writeToNBT(craft);
            tag.setTag("Craft" + x, craft);
         } else {
            tag.removeTag("Craft" + x);
         }
      }

      return super.writeToNBT(tag);
   }

   public int getSizeInventory() {
      return 82;
   }

   public boolean isEmpty() {
      return ArrayUtils.count(this.matrix, stack -> !stack.isEmpty()) <= 0 && this.result.isEmpty();
   }

   public ItemStack getStackInSlot(int slot) {
      if (slot == 0) {
         return this.result;
      } else {
         return slot <= this.matrix.length ? this.matrix[slot - 1] : ItemStack.EMPTY;
      }
   }

   public ItemStack decrStackSize(int slot, int decrement) {
      if (slot != 0) {
         if (slot > this.matrix.length || this.matrix[slot - 1] == ItemStack.EMPTY) {
            return ItemStack.EMPTY;
         }

         if (this.matrix[slot - 1].getCount() <= decrement) {
            ItemStack ingredient = this.matrix[slot - 1];
            this.matrix[slot - 1] = ItemStack.EMPTY;
            return ingredient;
         }

         ItemStack split = this.matrix[slot - 1].splitStack(decrement);
         if (this.matrix[slot - 1].getCount() <= 0) {
            this.matrix[slot - 1] = ItemStack.EMPTY;
         }

         return split;
      } else {
         if (this.result.isEmpty()) {
            return ItemStack.EMPTY;
         }

         for (int x = 1; x <= this.matrix.length; x++) {
            this.decrStackSize(x, 1);
         }

         if (this.result.getCount() <= decrement) {
            ItemStack craft = this.result;
            this.result = ItemStack.EMPTY;
            return craft;
         }

         ItemStack split = this.result.splitStack(decrement);
         if (this.result.getCount() <= 0) {
            this.result = ItemStack.EMPTY;
         }

         return split;
      }
   }

   public ItemStack removeStackFromSlot(int slot) {
      if (slot != 0) {
         if (slot <= this.matrix.length && !this.matrix[slot - 1].isEmpty()) {
            ItemStack ingredient = this.matrix[slot - 1];
            this.matrix[slot - 1] = ItemStack.EMPTY;
            return ingredient;
         } else {
            return ItemStack.EMPTY;
         }
      } else {
         if (this.result.isEmpty()) {
            return ItemStack.EMPTY;
         }

         for (int x = 1; x <= this.matrix.length; x++) {
            this.decrStackSize(x, 1);
         }

         ItemStack craft = this.result;
         this.result = ItemStack.EMPTY;
         return craft;
      }
   }

   public void openInventory(EntityPlayer player) {
   }

   public void closeInventory(EntityPlayer player) {
   }

   public boolean isUsableByPlayer(EntityPlayer player) {
      return this.world.getTileEntity(this.pos) == this && BlockUtils.isEntityInRange(this.pos, player, 64);
   }

   public boolean isItemValidForSlot(int slot, ItemStack stack) {
      return false;
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public void setInventorySlotContents(int slot, ItemStack stack) {
      if (slot == 0) {
         this.result = stack;
      } else if (slot <= this.matrix.length) {
         this.matrix[slot - 1] = stack;
      }
   }

   public String getName() {
      return "container.dire";
   }

   public boolean hasCustomName() {
      return false;
   }

   public ITextComponent getDisplayName() {
      return (ITextComponent)(this.hasCustomName()
         ? new TextComponentString(this.getName())
         : new TextComponentTranslation(this.getName(), new Object[0]));
   }

   public int[] getSlotsForFace(EnumFacing face) {
      return new int[0];
   }

   public boolean canInsertItem(int slot, ItemStack item, EnumFacing face) {
      return false;
   }

   public boolean canExtractItem(int slot, ItemStack item, EnumFacing face) {
      return false;
   }

   public int getFieldCount() {
      return 0;
   }

   public void setField(int id, int value) {
   }

   public int getField(int id) {
      return 0;
   }

   public void clear() {
      this.result = ItemStack.EMPTY;

      for (int x = 0; x < this.matrix.length; x++) {
         this.matrix[x] = ItemStack.EMPTY;
      }
   }
}
