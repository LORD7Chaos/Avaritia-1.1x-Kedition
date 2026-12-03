package morph.avaritia.recipe.extreme;

import morph.avaritia.tile.TileDireCraftingTable;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.item.ItemStack;

public class InventoryExtremeCraftResult extends InventoryCraftResult {
   private TileDireCraftingTable craft;

   public InventoryExtremeCraftResult(TileDireCraftingTable table) {
      this.craft = table;
   }

   public ItemStack getStackInSlot(int par1) {
      return this.craft.getStackInSlot(0);
   }

   public ItemStack decrStackSize(int par1, int par2) {
      ItemStack stack = this.craft.getStackInSlot(0);
      if (!stack.isEmpty()) {
         this.craft.setInventorySlotContents(0, ItemStack.EMPTY);
         return stack;
      } else {
         return ItemStack.EMPTY;
      }
   }

   public void setInventorySlotContents(int par1, ItemStack par2ItemStack) {
      this.craft.setInventorySlotContents(0, par2ItemStack);
   }
}
