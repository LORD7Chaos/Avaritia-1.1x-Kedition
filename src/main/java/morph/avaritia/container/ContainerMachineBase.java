package morph.avaritia.container;

import java.awt.Point;
import morph.avaritia.network.NetworkDispatcher;
import morph.avaritia.tile.TileMachineBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public abstract class ContainerMachineBase<T extends TileMachineBase> extends Container {
   protected final T machineTile;
   private boolean isFirstPacket;

   public ContainerMachineBase(T machineTile) {
      this.machineTile = machineTile;
   }

   protected abstract Point getPlayerInvOffset();

   protected void bindPlayerInventory(InventoryPlayer playerInventory) {
      Point offset = this.getPlayerInvOffset();
      int xOffset = offset.x;
      int yOffset = offset.y;

      for (int row = 0; row < 3; row++) {
         for (int slot = 0; slot < 9; slot++) {
            this.addSlotToContainer(new Slot(playerInventory, slot + row * 9 + 9, xOffset + slot * 18, yOffset + row * 18));
         }
      }

      for (int slot = 0; slot < 9; slot++) {
         this.addSlotToContainer(new Slot(playerInventory, slot, xOffset + slot * 18, yOffset + 58));
      }
   }

   public T getTile() {
      return this.machineTile;
   }

   public boolean canInteractWith(EntityPlayer playerIn) {
      return !(this.machineTile instanceof IInventory) || ((IInventory)this.machineTile).isUsableByPlayer(playerIn);
   }

   public void detectAndSendChanges() {
      super.detectAndSendChanges();

      for (IContainerListener listener : this.listeners) {
         if (listener instanceof EntityPlayer) {
            NetworkDispatcher.dispatchGuiChanges((EntityPlayer)listener, this.machineTile, this.isFirstPacket | this.machineTile.fullContainerSync);
         }
      }

      this.machineTile.fullContainerSync = false;
      this.isFirstPacket = false;
   }
}
