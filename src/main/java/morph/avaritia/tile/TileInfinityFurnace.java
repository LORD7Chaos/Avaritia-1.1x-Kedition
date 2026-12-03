package morph.avaritia.tile;

import javax.annotation.Nullable;
import morph.avaritia.block.BlockInfinityFurnace;
import morph.avaritia.container.ContainerInfinityFurnace;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityLockable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.SidedInvWrapper;

public class TileInfinityFurnace extends TileEntityLockable implements ITickable, ISidedInventory {
   public static final int INPUT = 0;
   public static final int OUTPUT = 1;
   private static final int[] SLOTS_INPUT = {INPUT};
   private static final int[] SLOTS_OUTPUT = {OUTPUT};

   private NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
   private String customName;
   private int workTicks;

   private final IItemHandler handlerUp = new SidedInvWrapper(this, EnumFacing.UP);
   private final IItemHandler handlerDown = new SidedInvWrapper(this, EnumFacing.DOWN);
   private final IItemHandler handlerSide = new SidedInvWrapper(this, EnumFacing.NORTH);

   @Override
   public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
      return oldState.getBlock() != newState.getBlock();
   }

   @Override
   public void update() {
      if (this.world == null || this.world.isRemote) {
         return;
      }
      boolean worked = false;
      ItemStack input = this.items.get(INPUT);
      if (!input.isEmpty()) {
         ItemStack result = FurnaceRecipes.instance().getSmeltingResult(input);
         if (!result.isEmpty()) {
            ItemStack output = this.items.get(OUTPUT);
            int total = output.getCount() + result.getCount();
            if (output.isEmpty() || output.isItemEqual(result) && total <= output.getMaxStackSize() && total <= this.getInventoryStackLimit()) {
               if (output.isEmpty()) {
                  this.items.set(OUTPUT, result.copy());
               } else {
                  output.grow(result.getCount());
               }
               input.shrink(1);
               if (input.isEmpty()) {
                  this.items.set(INPUT, ItemStack.EMPTY);
               }
               worked = true;
               this.markDirty();
            }
         }
      }
      this.workTicks = worked ? 4 : Math.max(0, this.workTicks - 1);
      IBlockState state = this.world.getBlockState(this.pos);
      boolean lit = this.workTicks > 0;
      if (state.getBlock() instanceof BlockInfinityFurnace && state.getValue(BlockInfinityFurnace.LIT) != lit) {
         this.world.setBlockState(this.pos, state.withProperty(BlockInfinityFurnace.LIT, lit), 2);
      }
   }

   public void dropContents(World world, BlockPos pos) {
      InventoryHelper.dropInventoryItems(world, pos, this);
   }

   @Override
   public int getSizeInventory() {
      return this.items.size();
   }

   @Override
   public boolean isEmpty() {
      for (ItemStack stack : this.items) {
         if (!stack.isEmpty()) {
            return false;
         }
      }
      return true;
   }

   @Override
   public ItemStack getStackInSlot(int index) {
      return this.items.get(index);
   }

   @Override
   public ItemStack decrStackSize(int index, int count) {
      ItemStack stack = ItemStackHelper.getAndSplit(this.items, index, count);
      if (!stack.isEmpty()) {
         this.markDirty();
      }
      return stack;
   }

   @Override
   public ItemStack removeStackFromSlot(int index) {
      return ItemStackHelper.getAndRemove(this.items, index);
   }

   @Override
   public void setInventorySlotContents(int index, ItemStack stack) {
      this.items.set(index, stack);
      if (stack.getCount() > this.getInventoryStackLimit()) {
         stack.setCount(this.getInventoryStackLimit());
      }
      this.markDirty();
   }

   @Override
   public int getInventoryStackLimit() {
      return 64;
   }

   @Override
   public boolean isUsableByPlayer(EntityPlayer player) {
      return this.world.getTileEntity(this.pos) == this && player.getDistanceSq(this.pos.getX() + 0.5D, this.pos.getY() + 0.5D, this.pos.getZ() + 0.5D) <= 64.0D;
   }

   @Override
   public void openInventory(EntityPlayer player) {
   }

   @Override
   public void closeInventory(EntityPlayer player) {
   }

   @Override
   public boolean isItemValidForSlot(int index, ItemStack stack) {
      return index == INPUT && !FurnaceRecipes.instance().getSmeltingResult(stack).isEmpty();
   }

   @Override
   public int getField(int id) {
      return id == 0 ? this.workTicks : 0;
   }

   @Override
   public void setField(int id, int value) {
      if (id == 0) {
         this.workTicks = value;
      }
   }

   @Override
   public int getFieldCount() {
      return 1;
   }

   @Override
   public void clear() {
      this.items.clear();
   }

   @Override
   public String getName() {
      return this.hasCustomName() ? this.customName : "container.infinity_furnace";
   }

   @Override
   public boolean hasCustomName() {
      return this.customName != null && !this.customName.isEmpty();
   }

   public void setCustomInventoryName(String name) {
      this.customName = name;
   }

   @Override
   public int[] getSlotsForFace(EnumFacing side) {
      return side == EnumFacing.DOWN ? SLOTS_OUTPUT : SLOTS_INPUT;
   }

   @Override
   public boolean canInsertItem(int index, ItemStack stack, EnumFacing direction) {
      return this.isItemValidForSlot(index, stack);
   }

   @Override
   public boolean canExtractItem(int index, ItemStack stack, EnumFacing direction) {
      return index == OUTPUT;
   }

   @Override
   public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
   }

   @SuppressWarnings("unchecked")
   @Override
   @Nullable
   public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
      if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
         if (facing == EnumFacing.DOWN) {
            return (T)this.handlerDown;
         }
         return (T)(facing == EnumFacing.UP ? this.handlerUp : this.handlerSide);
      }
      return super.getCapability(capability, facing);
   }

   @Override
   public String getGuiID() {
      return "avaritia:infinity_furnace";
   }

   @Override
   public Container createContainer(InventoryPlayer playerInventory, EntityPlayer player) {
      return new ContainerInfinityFurnace(playerInventory, this);
   }

   @Override
   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      this.items = NonNullList.withSize(2, ItemStack.EMPTY);
      ItemStackHelper.loadAllItems(tag, this.items);
      this.customName = tag.hasKey("CustomName", 8) ? tag.getString("CustomName") : null;
   }

   @Override
   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      super.writeToNBT(tag);
      ItemStackHelper.saveAllItems(tag, this.items);
      if (this.hasCustomName()) {
         tag.setString("CustomName", this.customName);
      }
      return tag;
   }
}
