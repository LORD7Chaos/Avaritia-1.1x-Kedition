package morph.avaritia.tile;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import morph.avaritia.init.DenseCollectorConfig;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public class TileCollectorCombiner extends TileEntity implements ITickable {
   public static final int INPUTS = 9;
   public static final int OUTPUTS = 36;

   public enum Level {
      BASIC, COMPRESSED, DOUBLE, TRIPLE;

      public int period() {
         return this == BASIC ? TileNeutronCollector.PRODUCTION_TICKS : Math.max(1, DenseCollectorConfig.production_ticks);
      }

      public ItemStack product(int count) {
         ItemStack stack;
         switch (this) {
            case BASIC: stack = ModItems.neutron_pile.copy(); break;
            case COMPRESSED: stack = ModItems.neutron_nugget.copy(); break;
            case DOUBLE: stack = ModItems.neutronium_ingot.copy(); break;
            default: stack = new ItemStack(ModBlocks.resource, 1, 0); break;
         }
         stack.setCount(count);
         return stack;
      }
   }

   @Nullable
   public static Level levelOf(ItemStack stack) {
      if (stack.isEmpty()) {
         return null;
      }
      Block block = Block.getBlockFromItem(stack.getItem());
      if (block == ModBlocks.neutron_collector) return Level.BASIC;
      if (block == ModBlocks.compressed_neutron_collector) return Level.COMPRESSED;
      if (block == ModBlocks.double_compressed_neutron_collector) return Level.DOUBLE;
      if (block == ModBlocks.triple_compressed_neutron_collector) return Level.TRIPLE;
      return null;
   }

   public final ItemStackHandler inputs = new ItemStackHandler(INPUTS) {
      @Override
      public boolean isItemValid(int slot, @Nonnull ItemStack stack) {
         return levelOf(stack) != null;
      }

      @Nonnull
      @Override
      public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
         return levelOf(stack) == null ? stack : super.insertItem(slot, stack, simulate);
      }

      @Override
      protected void onContentsChanged(int slot) {
         TileCollectorCombiner.this.markDirty();
      }
   };

   public final ItemStackHandler outputs = new ItemStackHandler(OUTPUTS) {
      @Nonnull
      @Override
      public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
         return stack;
      }

      @Override
      protected void onContentsChanged(int slot) {
         TileCollectorCombiner.this.markDirty();
      }
   };

   private final int[] progress = new int[INPUTS];
   private final int[] pending = new int[INPUTS];
   private final IItemHandler external = new IItemHandler() {
      @Override
      public int getSlots() {
         return INPUTS + OUTPUTS;
      }

      @Nonnull
      @Override
      public ItemStack getStackInSlot(int slot) {
         return slot < INPUTS ? inputs.getStackInSlot(slot) : outputs.getStackInSlot(slot - INPUTS);
      }

      @Nonnull
      @Override
      public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
         return slot < INPUTS ? inputs.insertItem(slot, stack, simulate) : stack;
      }

      @Nonnull
      @Override
      public ItemStack extractItem(int slot, int amount, boolean simulate) {
         return slot < INPUTS ? ItemStack.EMPTY : outputs.extractItem(slot - INPUTS, amount, simulate);
      }

      @Override
      public int getSlotLimit(int slot) {
         return 64;
      }
   };

   private ItemStack insertOutput(ItemStack stack) {
      ItemStack rest = stack.copy();
      for (int pass = 0; pass < 2 && !rest.isEmpty(); pass++) {
         for (int i = 0; i < OUTPUTS && !rest.isEmpty(); i++) {
            ItemStack in = this.outputs.getStackInSlot(i);
            if (pass == 0 && (in.isEmpty() || !ItemStack.areItemsEqual(in, rest) || !ItemStack.areItemStackTagsEqual(in, rest))) {
               continue;
            }
            if (pass == 1 && !in.isEmpty()) {
               continue;
            }
            int limit = Math.min(64, rest.getMaxStackSize());
            int space = limit - in.getCount();
            if (space <= 0) {
               continue;
            }
            int moved = Math.min(space, rest.getCount());
            if (in.isEmpty()) {
               ItemStack placed = rest.copy();
               placed.setCount(moved);
               this.outputs.setStackInSlot(i, placed);
            } else {
               in.grow(moved);
               this.outputs.setStackInSlot(i, in);
            }
            rest.shrink(moved);
         }
      }
      return rest;
   }

   @Override
   public void update() {
      if (this.world == null || this.world.isRemote) {
         return;
      }
      boolean changed = false;
      for (int i = 0; i < INPUTS; i++) {
         ItemStack stack = this.inputs.getStackInSlot(i);
         Level level = levelOf(stack);
         if (level == null) {
            this.progress[i] = 0;
            this.pending[i] = 0;
            continue;
         }
         if (this.pending[i] > 0) {
            ItemStack waiting = level.product(this.pending[i]);
            ItemStack rest = this.insertOutput(waiting);
            if (rest.getCount() != this.pending[i]) {
               this.pending[i] = rest.getCount();
               changed = true;
            }
            if (this.pending[i] > 0) {
               continue;
            }
         }
         if (++this.progress[i] >= level.period()) {
            this.progress[i] = 0;
            ItemStack rest = this.insertOutput(level.product(stack.getCount()));
            this.pending[i] = rest.getCount();
            changed = true;
         }
      }
      if (changed) {
         this.markDirty();
      }
   }

   public void dropContents(World world, BlockPos pos) {
      for (int i = 0; i < INPUTS; i++) {
         InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), this.inputs.getStackInSlot(i));
      }
      for (int i = 0; i < OUTPUTS; i++) {
         InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), this.outputs.getStackInSlot(i));
      }
   }

   @Override
   public boolean hasCapability(Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
   }

   @SuppressWarnings("unchecked")
   @Nullable
   @Override
   public <T> T getCapability(Capability<T> capability, @Nullable EnumFacing facing) {
      if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
         return (T)this.external;
      }
      return super.getCapability(capability, facing);
   }

   @Override
   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      this.inputs.deserializeNBT(tag.getCompoundTag("Inputs"));
      this.outputs.deserializeNBT(tag.getCompoundTag("Outputs"));
      int[] savedProgress = tag.getIntArray("Progress");
      int[] savedPending = tag.getIntArray("Pending");
      for (int i = 0; i < INPUTS; i++) {
         this.progress[i] = i < savedProgress.length ? savedProgress[i] : 0;
         this.pending[i] = i < savedPending.length ? savedPending[i] : 0;
      }
   }

   @Override
   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      super.writeToNBT(tag);
      tag.setTag("Inputs", this.inputs.serializeNBT());
      tag.setTag("Outputs", this.outputs.serializeNBT());
      tag.setIntArray("Progress", this.progress);
      tag.setIntArray("Pending", this.pending);
      return tag;
   }

   @Override
   public boolean shouldRefresh(World world, BlockPos pos, net.minecraft.block.state.IBlockState oldState, net.minecraft.block.state.IBlockState newState) {
      return oldState.getBlock() != newState.getBlock();
   }
}
