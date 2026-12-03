package morph.avaritia.container;

import morph.avaritia.init.ModBlocks;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.extreme.InventoryExtremeCraftResult;
import morph.avaritia.recipe.extreme.InventoryExtremeCrafting;
import morph.avaritia.tile.TileDireCraftingTable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ContainerExtremeCrafting extends Container {
   public InventoryCrafting craftMatrix;
   public InventoryExtremeCraftResult craftResult;
   protected World worldObj;
   protected BlockPos pos;

   public ContainerExtremeCrafting(InventoryPlayer player, World world, BlockPos pos, TileDireCraftingTable table) {
      this.worldObj = world;
      this.pos = pos;
      this.craftMatrix = new InventoryExtremeCrafting(this, table);
      this.craftResult = new InventoryExtremeCraftResult(table);
      this.addSlotToContainer(new SlotExtremeCrafting(player.player, this.craftMatrix, this.craftResult, 0, 210, 80));

      for (int wy = 0; wy < 9; wy++) {
         for (int ex = 0; ex < 9; ex++) {
            this.addSlotToContainer(new Slot(this.craftMatrix, ex + wy * 9, 12 + ex * 18, 8 + wy * 18));
         }
      }

      for (int var7 = 0; var7 < 3; var7++) {
         for (int ex = 0; ex < 9; ex++) {
            this.addSlotToContainer(new Slot(player, ex + var7 * 9 + 9, 39 + ex * 18, 174 + var7 * 18));
         }
      }

      for (int ex = 0; ex < 9; ex++) {
         this.addSlotToContainer(new Slot(player, ex, 39 + ex * 18, 232));
      }

      this.onCraftMatrixChanged(this.craftMatrix);
   }

   public void onCraftMatrixChanged(IInventory matrix) {
      this.craftResult.setInventorySlotContents(0, AvaritiaRecipeManager.getExtremeCraftingResult(this.craftMatrix, this.worldObj));
   }

   public void onContainerClosed(EntityPlayer player) {
      super.onContainerClosed(player);
   }

   public boolean canInteractWith(EntityPlayer player) {
      return this.worldObj.getBlockState(this.pos) == ModBlocks.extremeCraftingTable.getDefaultState() && player.getDistanceSq(this.pos) <= 64.0;
   }

   public ItemStack transferStackInSlot(EntityPlayer player, int slotNumber) {
      ItemStack itemstack = ItemStack.EMPTY;
      Slot slot = (Slot)this.inventorySlots.get(slotNumber);
      if (slot != null && slot.getHasStack()) {
         ItemStack itemstack1 = slot.getStack();
         itemstack = itemstack1.copy();
         if (slotNumber == 0) {
            if (!this.mergeItemStack(itemstack1, 82, 118, true)) {
               return ItemStack.EMPTY;
            }

            slot.onSlotChange(itemstack1, itemstack);
         } else if (slotNumber >= 82 && slotNumber < 109) {
            if (!this.mergeItemStack(itemstack1, 109, 118, false)) {
               return ItemStack.EMPTY;
            }
         } else if (slotNumber >= 109 && slotNumber < 118) {
            if (!this.mergeItemStack(itemstack1, 82, 109, false)) {
               return ItemStack.EMPTY;
            }
         } else if (!this.mergeItemStack(itemstack1, 82, 118, false)) {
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
