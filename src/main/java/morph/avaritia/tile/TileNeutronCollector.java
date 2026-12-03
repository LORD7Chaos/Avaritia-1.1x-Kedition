package morph.avaritia.tile;

import codechicken.lib.packet.PacketCustom;
import codechicken.lib.util.BlockUtils;
import codechicken.lib.util.ItemUtils;
import javax.annotation.Nullable;
import morph.avaritia.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;

public class TileNeutronCollector extends TileMachineBase implements IInventory {
   public static final int PRODUCTION_TICKS = 7111;
   private ItemStack neutrons = ItemStack.EMPTY;
   private int progress;

   @Override
   public void doWork() {
      if (++this.progress >= 7111) {
         if (this.neutrons.isEmpty()) {
            this.neutrons = ItemUtils.copyStack(ModItems.neutron_pile, 1);
         } else if (ItemUtils.areStacksSameType(this.neutrons, ModItems.neutron_pile) && this.neutrons.getCount() < 64) {
            this.neutrons.grow(1);
         }

         this.progress = 0;
         this.markDirty();
      }
   }

   @Override
   protected void onWorkStopped() {
      this.progress = 0;
   }

   @Override
   protected boolean canWork() {
      return this.neutrons.isEmpty() || this.neutrons.getCount() < 64;
   }

   public int getProgress() {
      return this.progress;
   }

   @Override
   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      if (tag.hasKey("Neutrons")) {
         this.neutrons = new ItemStack(tag.getCompoundTag("Neutrons"));
      }

      this.progress = tag.getInteger("Progress");
   }

   @Override
   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      tag.setInteger("Progress", this.progress);
      if (this.neutrons != null) {
         NBTTagCompound produce = new NBTTagCompound();
         this.neutrons.writeToNBT(produce);
         tag.setTag("Neutrons", produce);
      } else {
         tag.removeTag("Neutrons");
      }

      return super.writeToNBT(tag);
   }

   @Override
   public void writeGuiData(PacketCustom packet, boolean isFullSync) {
      packet.writeVarInt(this.progress);
   }

   @Override
   public void readGuiData(PacketCustom packet, boolean isFullSync) {
      this.progress = packet.readVarInt();
   }

   public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
   }

   @Nullable
   public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side) {
      return (T)(capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY
         ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(new InvWrapper(this))
         : super.getCapability(capability, side));
   }

   public int getSizeInventory() {
      return 1;
   }

   public boolean isEmpty() {
      return this.neutrons.isEmpty();
   }

   public ItemStack getStackInSlot(int slot) {
      return this.neutrons;
   }

   public ItemStack decrStackSize(int slot, int decrement) {
      if (this.neutrons.isEmpty()) {
         return ItemStack.EMPTY;
      }

      if (decrement < this.neutrons.getCount()) {
         ItemStack take = this.neutrons.splitStack(decrement);
         if (this.neutrons.getCount() <= 0) {
            this.neutrons = ItemStack.EMPTY;
         }

         return take;
      } else {
         ItemStack take = this.neutrons;
         this.neutrons = ItemStack.EMPTY;
         return take;
      }
   }

   public void openInventory(EntityPlayer player) {
   }

   public void closeInventory(EntityPlayer player) {
   }

   public boolean isUsableByPlayer(EntityPlayer player) {
      return this.world.getTileEntity(this.getPos()) == this && BlockUtils.isEntityInRange(this.getPos(), player, 64);
   }

   public boolean isItemValidForSlot(int slot, ItemStack stack) {
      return false;
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public void setInventorySlotContents(int slot, ItemStack stack) {
      this.neutrons = stack;
   }

   public String getName() {
      return "container.neutron";
   }

   public boolean hasCustomName() {
      return false;
   }

   public ItemStack removeStackFromSlot(int slot) {
      return ItemStack.EMPTY;
   }

   public int getField(int id) {
      return 0;
   }

   public void setField(int id, int value) {
   }

   public int getFieldCount() {
      return 2;
   }

   public void clear() {
   }
}
