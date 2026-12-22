package morph.avaritia.compat.farmersdelight.block;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import morph.avaritia.compat.farmersdelight.FDExtractorRecipes;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.items.ItemStackHandler;

public class TileCropExtractor extends TileEntity implements ITickable {
    public static final int INPUT = 0;
    public static final int SLOTS = 5;
    private final ItemStackHandler inventory = new ItemStackHandler(SLOTS) {
        @Override
        protected void onContentsChanged(int slot) {
            markDirty();
        }
    };
    public int progress;
    public int progressTotal = FDExtractorRecipes.TIME;
    public ItemStackHandler getInventory() {
        return inventory;
    }
    @Override
    public void update() {
        if (world.isRemote) {
            return;
        }
        FDExtractorRecipes.Recipe recipe = FDExtractorRecipes.find(inventory.getStackInSlot(INPUT));
        if (recipe == null || !store(recipe, true)) {
            progress = 0;
            return;
        }
        if (++progress >= progressTotal) {
            store(recipe, false);
            inventory.extractItem(INPUT, 1, false);
            progress = 0;
        }
        markDirty();
    }
    private boolean store(FDExtractorRecipes.Recipe recipe, boolean simulate) {
        ItemStackHandler target = inventory;
        if (simulate) {
            target = new ItemStackHandler(SLOTS);
            for (int i = 1; i < SLOTS; i++) {
                target.setStackInSlot(i, inventory.getStackInSlot(i).copy());
            }
        }
        for (ItemStack output : recipe.outputs) {
            ItemStack rest = output.copy();
            for (int pass = 0; pass < 2 && !rest.isEmpty(); pass++) {
                for (int i = 1; i < SLOTS && !rest.isEmpty(); i++) {
                    ItemStack present = target.getStackInSlot(i);
                    if (pass == 1 ? present.isEmpty() : ItemHandlerHelper.canItemStacksStack(present, rest)) {
                        rest = target.insertItem(i, rest, false);
                    }
                }
            }
            if (!rest.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setTag("Inventory", inventory.serializeNBT());
        tag.setInteger("Progress", progress);
        return tag;
    }
    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        inventory.deserializeNBT(tag.getCompoundTag("Inventory"));
        progress = tag.getInteger("Progress");
    }
    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }
    @Override
    public boolean hasCapability(@Nonnull Capability<?> capability, @Nullable EnumFacing facing) {
        return capability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY || super.hasCapability(capability, facing);
    }
    @Override
    public <T> T getCapability(@Nonnull Capability<T> capability, @Nullable EnumFacing facing) {
        if (capability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
            return super.getCapability(capability, facing);
        }
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(new net.minecraftforge.items.wrapper.RangedWrapper(
                inventory, facing == EnumFacing.DOWN ? 1 : 0, facing == EnumFacing.DOWN || facing == null ? SLOTS : 1));
    }
}
