package morph.avaritia.tile;

import codechicken.lib.packet.PacketCustom;
import codechicken.lib.util.BlockUtils;
import codechicken.lib.util.CommonUtils;
import morph.avaritia.network.NetworkDispatcher;
import morph.avaritia.util.TimeTracker;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public abstract class TileMachineBase extends TileBase implements ITickable {
   protected boolean isActive;
   private boolean wasActive;
   protected TimeTracker offTracker = new TimeTracker();
   private boolean sendUpdatePacket;
   public boolean fullContainerSync;
   protected EnumFacing facing = EnumFacing.NORTH;

   public final void update() {
      if (!CommonUtils.isClientWorld(this.world)) {
         if (this.canWork()) {
            if (!this.isActive && !this.wasActive) {
               this.sendUpdatePacket = true;
            }

            this.isActive = true;
            this.wasActive = false;
            this.doWork();
         } else {
            if (this.isActive) {
               this.onWorkStopped();
               this.wasActive = true;
               if (this.world != null) {
                  this.offTracker.markTime(this.world);
               }
            }

            this.isActive = false;
         }

         this.updateCheck();
      }
   }

   private void updateCheck() {
      if (this.wasActive && this.offTracker.hasDelayPassed(this.world, 100)) {
         this.wasActive = false;
         this.sendUpdatePacket = true;
      }

      if (this.sendUpdatePacket) {
         this.sendUpdatePacket = false;
         NetworkDispatcher.dispatchMachineUpdate(this);
      }
   }

   public void writeUpdateData(PacketCustom packet) {
      packet.writeBoolean(this.isActive);
      packet.writeByte(this.facing.ordinal());
   }

   public void readUpdatePacket(PacketCustom packet) {
      this.isActive = packet.readBoolean();
      this.facing = EnumFacing.VALUES[packet.readUByte()];
      BlockUtils.fireBlockUpdate(this.world, this.getPos());
   }

   public abstract void writeGuiData(PacketCustom var1, boolean var2);

   public abstract void readGuiData(PacketCustom var1, boolean var2);

   public void readFromNBT(NBTTagCompound compound) {
      super.readFromNBT(compound);
      this.facing = EnumFacing.VALUES[compound.getByte("facing")];
   }

   public NBTTagCompound writeToNBT(NBTTagCompound compound) {
      compound.setByte("facing", (byte)this.facing.ordinal());
      return super.writeToNBT(compound);
   }

   @Override
   public NBTTagCompound getUpdateTag() {
      NBTTagCompound tag = super.getUpdateTag();
      tag.setBoolean("active", this.isActive);
      return tag;
   }

   public void handleUpdateTag(NBTTagCompound tag) {
      super.handleUpdateTag(tag);
      this.isActive = tag.getBoolean("active");
   }

   protected abstract boolean canWork();

   protected abstract void doWork();

   protected abstract void onWorkStopped();

   public EnumFacing getFacing() {
      return this.facing;
   }

   public void setFacing(EnumFacing facing) {
      this.facing = facing;
   }

   public boolean isActive() {
      return this.isActive;
   }
}
