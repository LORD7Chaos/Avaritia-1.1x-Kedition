package morph.avaritia.tile;

import codechicken.lib.packet.PacketCustom;
import codechicken.lib.util.ItemUtils;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.compressor.ICompressorRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import net.minecraftforge.items.wrapper.SidedInvWrapper;

public class TileNeutroniumCompressor extends TileMachineBase implements ISidedInventory {
   public static int CONSUME_TICKS = 1;
   private int consumption_progress;
   private int compression_progress;
   private ItemStack target_stack = ItemStack.EMPTY;
   private int compression_target;
   private ItemStack input = ItemStack.EMPTY;
   private ItemStack output = ItemStack.EMPTY;
   private List<ItemStack> c_InputItems;
   private static final int[] top = new int[]{0};
   private static final int[] sides = new int[]{1};

   @Override
   public void doWork() {
      boolean dirty = false;
      if (this.target_stack.isEmpty()) {
         this.fullContainerSync = true;
         ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(this.input);
         this.target_stack = recipe.getResult();
         this.compression_target = recipe.getCost();
      }

      this.consumption_progress++;
      if (this.consumption_progress == CONSUME_TICKS) {
         this.consumption_progress = 0;
         this.input.shrink(1);
         if (this.input.getCount() == 0) {
            this.input = ItemStack.EMPTY;
         }

         this.compression_progress++;
         dirty = true;
      }

      if (this.compression_progress >= this.compression_target) {
         this.compression_progress = 0;
         if (this.output.isEmpty()) {
            this.output = ItemUtils.copyStack(this.target_stack, 1);
         } else {
            this.output.grow(1);
         }

         dirty = true;
         this.target_stack = ItemStack.EMPTY;
         this.fullContainerSync = true;
      }

      if (dirty) {
         this.markDirty();
      }
   }

   @Override
   protected void onWorkStopped() {
      this.consumption_progress = 0;
   }

   @Override
   protected boolean canWork() {
      if (this.input.isEmpty()) {
         return false;
      } else if (!this.target_stack.isEmpty()) {
         ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromResult(this.target_stack);
         return recipe.matches(this.input);
      } else {
         ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(this.input);
         return recipe != null
            && (
               this.output.isEmpty()
                  || recipe.getResult().isItemEqual(this.output) && this.output.getCount() < Math.min(this.output.getMaxStackSize(), this.getInventoryStackLimit())
            );
      }
   }

   @Override
   public void writeGuiData(PacketCustom packet, boolean isFullSync) {
      packet.writeVarInt(this.consumption_progress);
      packet.writeVarInt(this.compression_progress);
      if (isFullSync) {
         packet.writeBoolean(!this.target_stack.isEmpty());
         if (!this.target_stack.isEmpty()) {
            packet.writeVarInt(this.compression_target);
            packet.writeItemStack(this.target_stack);
         }

         List<Ingredient> ings = Collections.emptyList();
         if (!this.target_stack.isEmpty()) {
            ings = AvaritiaRecipeManager.getCompressorRecipeFromResult(this.target_stack).getIngredients();
         }

         List<ItemStack> inputs = ings.stream().flatMap(l -> Arrays.stream(l.getMatchingStacks())).collect(Collectors.toList());
         packet.writeInt(inputs.size());

         for (ItemStack input : inputs) {
            packet.writeItemStack(input);
         }
      }
   }

   @Override
   public void readGuiData(PacketCustom packet, boolean isFullSync) {
      this.consumption_progress = packet.readVarInt();
      this.compression_progress = packet.readVarInt();
      if (isFullSync) {
         if (packet.readBoolean()) {
            this.compression_target = packet.readVarInt();
            this.target_stack = packet.readItemStack();
         } else {
            this.target_stack = ItemStack.EMPTY;
            this.compression_target = 0;
         }

         List<ItemStack> inputs = new LinkedList<>();
         int items = packet.readInt();

         for (int i = 0; i < items; i++) {
            inputs.add(packet.readItemStack());
         }

         this.c_InputItems = inputs;
      }
   }

   public int getCompressionProgress() {
      return this.compression_progress;
   }

   public int getCompressionTarget() {
      return this.compression_target;
   }

   public int getConsumptionProgress() {
      return this.consumption_progress;
   }

   public int getConsumptionTarget() {
      return CONSUME_TICKS;
   }

   public ItemStack getTargetStack() {
      return this.target_stack;
   }

   public List<ItemStack> getInputItems() {
      return this.c_InputItems;
   }

   @Override
   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      this.input = new ItemStack(tag.getCompoundTag("input"));
      this.output = new ItemStack(tag.getCompoundTag("output"));
      this.consumption_progress = tag.getInteger("consumption_progress");
      this.compression_progress = tag.getInteger("compression_progress");
      this.target_stack = new ItemStack(tag.getCompoundTag("target"));
      if (!this.target_stack.isEmpty()) {
         this.compression_target = AvaritiaRecipeManager.getCompressorRecipeFromResult(this.target_stack).getCost();
      }

      this.fullContainerSync = true;
   }

   @Override
   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      if (!this.input.isEmpty()) {
         NBTTagCompound inputTag = new NBTTagCompound();
         this.input.writeToNBT(inputTag);
         tag.setTag("input", inputTag);
      }

      if (!this.output.isEmpty()) {
         NBTTagCompound outputTag = new NBTTagCompound();
         this.output.writeToNBT(outputTag);
         tag.setTag("output", outputTag);
      }

      if (!this.target_stack.isEmpty()) {
         NBTTagCompound targetTag = new NBTTagCompound();
         this.target_stack.writeToNBT(targetTag);
         tag.setTag("target", targetTag);
      }

      tag.setInteger("consumption_progress", this.consumption_progress);
      tag.setInteger("compression_progress", this.compression_progress);
      return super.writeToNBT(tag);
   }

   public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
   }

   @Nullable
   public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing side) {
      if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
         return (T)(side != null
            ? CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(new SidedInvWrapper(this, side))
            : CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(new InvWrapper(this)));
      } else {
         return (T)super.getCapability(capability, side);
      }
   }

   public int getSizeInventory() {
      return 2;
   }

   public boolean isEmpty() {
      return this.input.isEmpty() && this.output.isEmpty();
   }

   public ItemStack getStackInSlot(int slot) {
      return slot == 0 ? this.input : this.output;
   }

   public ItemStack decrStackSize(int slot, int decrement) {
      if (slot == 0) {
         if (this.input.isEmpty()) {
            return ItemStack.EMPTY;
         }

         if (decrement < this.input.getCount()) {
            ItemStack take = this.input.splitStack(decrement);
            if (this.input.getCount() <= 0) {
               this.input = ItemStack.EMPTY;
            }

            return take;
         } else {
            ItemStack take = this.input;
            this.input = ItemStack.EMPTY;
            return take;
         }
      } else if (slot == 1) {
         if (this.output.isEmpty()) {
            return ItemStack.EMPTY;
         }

         if (decrement < this.output.getCount()) {
            ItemStack take = this.output.splitStack(decrement);
            if (this.output.getCount() <= 0) {
               this.output = ItemStack.EMPTY;
            }

            return take;
         } else {
            ItemStack take = this.output;
            this.output = ItemStack.EMPTY;
            return take;
         }
      } else {
         return ItemStack.EMPTY;
      }
   }

   public boolean isUsableByPlayer(EntityPlayer player) {
      return this.world.getTileEntity(this.getPos()) == this
         && player.getDistanceSq(
               this.getPos().getX() + 0.5, this.getPos().getY() + 0.5, this.getPos().getZ() + 0.5
            )
            <= 64.0;
   }

   public boolean isItemValidForSlot(int slot, ItemStack stack) {
      if (stack.isEmpty()) {
         return false;
      }

      if (slot == 0) {
         if (this.target_stack.isEmpty()) {
            return true;
         }

         if (AvaritiaRecipeManager.hasCompressorRecipe(stack)
            && AvaritiaRecipeManager.getCompressorRecipeFromInput(stack).getResult().isItemEqual(this.target_stack)) {
            return true;
         }
      }

      return false;
   }

   public void setInventorySlotContents(int slot, ItemStack stack) {
      if (slot == 0) {
         this.input = stack;
      } else if (slot == 1) {
         this.output = stack;
      }
   }

   public int[] getSlotsForFace(EnumFacing side) {
      return side == EnumFacing.UP ? top : sides;
   }

   public boolean canInsertItem(int slot, ItemStack stack, EnumFacing side) {
      return this.isItemValidForSlot(slot, stack);
   }

   public boolean canExtractItem(int slot, ItemStack stack, EnumFacing side) {
      return slot == 1 && side != EnumFacing.UP;
   }

   public ItemStack removeStackFromSlot(int index) {
      return ItemStack.EMPTY;
   }

   public int getInventoryStackLimit() {
      return 64;
   }

   public String getName() {
      return "container.neutronium_compressor";
   }

   public boolean hasCustomName() {
      return false;
   }

   public void openInventory(EntityPlayer player) {
   }

   public void closeInventory(EntityPlayer player) {
   }

   public int getField(int id) {
      return 0;
   }

   public void setField(int id, int value) {
   }

   public int getFieldCount() {
      return 0;
   }

   public void clear() {
   }
}
