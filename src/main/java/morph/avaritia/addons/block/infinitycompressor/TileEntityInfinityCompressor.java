package morph.avaritia.addons.block.infinitycompressor;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.compressor.ICompressorRecipe;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ISidedInventory;
import net.minecraft.inventory.ItemStackHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.wrapper.SidedInvWrapper;

public class TileEntityInfinityCompressor extends TileEntity implements ITickable, ISidedInventory {
   public static final int INPUT_COLUMNS = 3;
   public static final int INPUT_ROWS = 3;
   public static final int INPUTS = INPUT_COLUMNS * INPUT_ROWS;
   public static final int OUTPUT = INPUTS;
   private static final int[] INPUT_SLOTS = new int[INPUTS];
   private static final int[] ALL_SLOTS = new int[INPUTS + 1];

   static {
      for (int i = 0; i < INPUTS; i++) {
         INPUT_SLOTS[i] = i;
         ALL_SLOTS[i] = i;
      }
      ALL_SLOTS[INPUTS] = OUTPUT;
   }

   private final NonNullList<ItemStack> inputs = NonNullList.withSize(INPUTS, ItemStack.EMPTY);
   private final List<ItemStack> overflow = new ArrayList<>();
   private ItemStack output = ItemStack.EMPTY;
   private ItemStack target = ItemStack.EMPTY;
   private int progress;
   private int cost;
   private final IItemHandler[] handlers = new IItemHandler[7];

   @Override
   public boolean shouldRefresh(World world, BlockPos pos, net.minecraft.block.state.IBlockState oldState, net.minecraft.block.state.IBlockState newState) {
      return oldState.getBlock() != newState.getBlock();
   }

   private static boolean sameResult(ItemStack a, ItemStack b) {
      return a.isItemEqual(b) && ItemStack.areItemStackTagsEqual(a, b);
   }

   private int outputSpace(ItemStack result) {
      if (this.output.isEmpty()) {
         return Math.min(64, result.getMaxStackSize());
      }
      if (!this.output.isItemEqual(result) || !ItemStack.areItemStackTagsEqual(this.output, result)) {
         return 0;
      }
      return Math.max(0, Math.min(this.output.getMaxStackSize(), this.getInventoryStackLimit()) - this.output.getCount());
   }

   private ItemStack currentResult() {
      if (!this.target.isEmpty()) {
         return this.target;
      }
      for (ItemStack stack : this.inputs) {
         if (!stack.isEmpty()) {
            ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(stack);
            if (recipe != null) {
               return recipe.getResult();
            }
         }
      }
      return ItemStack.EMPTY;
   }

   @Override
   public void update() {
      if (this.world == null || this.world.isRemote) {
         return;
      }
      boolean dirty = false;

      for (java.util.Iterator<ItemStack> it = this.overflow.iterator(); it.hasNext();) {
         ItemStack stack = it.next();
         EntityItem entity = new EntityItem(this.world, this.pos.getX() + 0.5, this.pos.getY() + 1.0, this.pos.getZ() + 0.5, stack.copy());
         if (this.world.spawnEntity(entity)) {
            it.remove();
            dirty = true;
         }
      }
      if (dirty) this.markDirty();
      if (this.target.isEmpty()) {
         for (ItemStack stack : this.inputs) {
            if (stack.isEmpty()) {
               continue;
            }
            ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(stack);
            if (recipe != null && this.outputSpace(recipe.getResult()) > 0) {
               ItemStack result = recipe.getResult().copy();
               result.setCount(1);
               this.target = result;
               this.cost = Math.max(1, recipe.getCost());
               this.progress = 0;
               dirty = true;
               break;
            }
         }
      }
      if (this.target.isEmpty()) {
         if (dirty) {
            this.markDirty();
         }
         return;
      }
      ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromResult(this.target);
      if (recipe == null) {
         this.target = ItemStack.EMPTY;
         this.cost = 0;
         this.progress = 0;
         this.markDirty();
         return;
      }
      int space = this.outputSpace(this.target);
      long maxProgress = Math.min((long)Integer.MAX_VALUE, (long)this.cost * space);
      for (int i = 0; i < INPUTS && this.progress < maxProgress; i++) {
         ItemStack stack = this.inputs.get(i);
         if (stack.isEmpty()) {
            continue;
         }
         ICompressorRecipe stackRecipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(stack);
         if (stackRecipe == null || !sameResult(stackRecipe.getResult(), this.target)) {
            continue;
         }
         int take = (int)Math.min(stack.getCount(), maxProgress - this.progress);
         if (take <= 0) {
            break;
         }
         stack.shrink(take);
         if (stack.isEmpty()) {
            this.inputs.set(i, ItemStack.EMPTY);
         }
         this.progress += take;
         dirty = true;
      }
      int produced = Math.min(this.progress / this.cost, space);
      if (produced > 0) {
         if (this.output.isEmpty()) {
            ItemStack result = this.target.copy();
            result.setCount(produced);
            this.output = result;
         } else {
            this.output.grow(produced);
         }
         this.progress -= produced * this.cost;
         if (this.progress == 0) {
            this.target = ItemStack.EMPTY;
            this.cost = 0;
         }
         dirty = true;
      }
      if (dirty) {
         this.markDirty();
      }
   }

   public ItemStack getTarget() {
      return this.target;
   }

   public int getProgress() {
      return this.progress;
   }

   public int getCost() {
      return this.cost;
   }

   public List<ItemStack> getCandidates() {
      List<ItemStack> candidates = new ArrayList<>();
      if (this.target.isEmpty()) {
         return candidates;
      }
      ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromResult(this.target);
      if (recipe == null) {
         return candidates;
      }
      for (Ingredient ingredient : recipe.getIngredients()) {
         for (ItemStack stack : ingredient.getMatchingStacks()) {
            candidates.add(stack);
         }
      }
      return candidates;
   }

   @Override
   public int getSizeInventory() {
      return INPUTS + 1;
   }

   @Override
   public boolean isEmpty() {
      if (!this.output.isEmpty()) {
         return false;
      }
      for (ItemStack stack : this.inputs) {
         if (!stack.isEmpty()) {
            return false;
         }
      }
      return true;
   }

   @Override
   public ItemStack getStackInSlot(int slot) {
      if (slot == OUTPUT) {
         return this.output;
      }
      return slot < 0 || slot >= INPUTS ? ItemStack.EMPTY : this.inputs.get(slot);
   }

   @Override
   public ItemStack decrStackSize(int slot, int count) {
      ItemStack result;
      if (slot == OUTPUT) {
         if (this.output.isEmpty() || count <= 0) {
            return ItemStack.EMPTY;
         }
         result = this.output.splitStack(count);
         if (this.output.isEmpty()) {
            this.output = ItemStack.EMPTY;
         }
      } else if (slot < 0 || slot >= INPUTS) {
         return ItemStack.EMPTY;
      } else {
         result = ItemStackHelper.getAndSplit(this.inputs, slot, count);
      }
      if (!result.isEmpty()) {
         this.markDirty();
      }
      return result;
   }

   @Override
   public ItemStack removeStackFromSlot(int slot) {
      if (slot == OUTPUT) {
         ItemStack stack = this.output;
         this.output = ItemStack.EMPTY;
         return stack;
      }
      return slot < 0 || slot >= INPUTS ? ItemStack.EMPTY : ItemStackHelper.getAndRemove(this.inputs, slot);
   }

   @Override
   public void setInventorySlotContents(int slot, ItemStack stack) {
      if (stack.getCount() > this.getInventoryStackLimit()) {
         stack.setCount(this.getInventoryStackLimit());
      }
      if (slot == OUTPUT) {
         this.output = stack;
      } else if (slot >= 0 && slot < INPUTS) {
         this.inputs.set(slot, stack);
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
   public boolean isItemValidForSlot(int slot, ItemStack stack) {
      if (slot < 0 || slot >= INPUTS || stack.isEmpty()) {
         return false;
      }
      ICompressorRecipe recipe = AvaritiaRecipeManager.getCompressorRecipeFromInput(stack);
      if (recipe == null) {
         return false;
      }
      ItemStack current = this.currentResult();
      return current.isEmpty() || sameResult(recipe.getResult(), current);
   }

   @Override
   public int getField(int id) {
      return 0;
   }

   @Override
   public void setField(int id, int value) {
   }

   @Override
   public int getFieldCount() {
      return 0;
   }

   @Override
   public void clear() {
      this.inputs.clear();
      this.overflow.clear();
      this.output = ItemStack.EMPTY;
      this.target = ItemStack.EMPTY;
      this.progress = 0;
      this.cost = 0;
   }

   @Override
   public String getName() {
      return "container.infinity_compressor";
   }

   @Override
   public boolean hasCustomName() {
      return false;
   }

   @Override
   public int[] getSlotsForFace(EnumFacing side) {
      return ALL_SLOTS;
   }

   @Override
   public boolean canInsertItem(int slot, ItemStack stack, EnumFacing side) {
      return slot < INPUTS && this.isItemValidForSlot(slot, stack);
   }

   @Override
   public boolean canExtractItem(int slot, ItemStack stack, EnumFacing side) {
      return slot == OUTPUT;
   }

   @Override
   public boolean hasCapability(@Nonnull Capability<?> capability, @Nullable EnumFacing facing) {
      return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
   }

   @SuppressWarnings("unchecked")
   @Nullable
   @Override
   public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing facing) {
      if (capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
         int index = facing == null ? 6 : facing.getIndex();
         if (this.handlers[index] == null) {
            this.handlers[index] = new SidedInvWrapper(this, facing == null ? EnumFacing.UP : facing);
         }
         return (T)this.handlers[index];
      }
      return super.getCapability(capability, facing);
   }

   public NBTTagCompound writeCustomNBT(NBTTagCompound tag) {
      boolean any = !this.overflow.isEmpty() || !this.output.isEmpty() || !this.target.isEmpty() || this.progress > 0;
      for (ItemStack stack : this.inputs) {
         any |= !stack.isEmpty();
      }
      if (any) {
         ItemStackHelper.saveAllItems(tag, this.inputs);
         NBTTagList extra = new NBTTagList();
         for (ItemStack stack : this.overflow) extra.appendTag(stack.writeToNBT(new NBTTagCompound()));
         tag.setTag("overflow", extra);
         tag.setTag("output", this.output.writeToNBT(new NBTTagCompound()));
         tag.setTag("target", this.target.writeToNBT(new NBTTagCompound()));
         tag.setInteger("progress", this.progress);
         tag.setInteger("cost", this.cost);
      }
      return tag;
   }

   public void readCustomNBT(NBTTagCompound tag) {
      this.inputs.clear();
      this.overflow.clear();
      NBTTagList items = tag.getTagList("Items", 10);
      for (int i = 0; i < items.tagCount(); i++) {
         NBTTagCompound entry = items.getCompoundTagAt(i);
         int slot = entry.getByte("Slot") & 255;
         ItemStack stack = new ItemStack(entry);
         if (stack.isEmpty()) continue;
         if (slot < INPUTS && this.inputs.get(slot).isEmpty()) this.inputs.set(slot, stack);
         else this.overflow.add(stack);
      }
      NBTTagList extra = tag.getTagList("overflow", 10);
      for (int i = 0; i < extra.tagCount(); i++) {
         ItemStack stack = new ItemStack(extra.getCompoundTagAt(i));
         if (!stack.isEmpty()) this.overflow.add(stack);
      }
      this.output = new ItemStack(tag.getCompoundTag("output"));
      this.target = new ItemStack(tag.getCompoundTag("target"));
      this.progress = tag.getInteger("progress");
      this.cost = tag.getInteger("cost");
   }

   @Override
   public void readFromNBT(NBTTagCompound tag) {
      super.readFromNBT(tag);
      this.readCustomNBT(tag);
   }

   @Override
   public NBTTagCompound writeToNBT(NBTTagCompound tag) {
      super.writeToNBT(tag);
      return this.writeCustomNBT(tag);
   }
}
