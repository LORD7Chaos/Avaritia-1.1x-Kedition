package morph.avaritia.compat.farmersdelight.block;

import com.wdcftgg.farmersdelightlegacy.common.util.HeatSourceHelper;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import morph.avaritia.compat.farmersdelight.FDContent;
import morph.avaritia.compat.farmersdelight.FDPotRecipes;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryHelper;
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
import net.minecraftforge.items.wrapper.RangedWrapper;

public class TileExtremeCookingPot extends TileEntity implements ITickable {
    public static final int INPUTS = 81;
    public static final int MEAL = 81;
    public static final int CONTAINER = 82;
    public static final int OUTPUT = 83;
    public static final String ITEM_TAG = "AvaritiaPot";
    private final ItemStackHandler inventory = new ItemStackHandler(84) {
        @Override
        protected void onContentsChanged(int slot) {
            if (slot < INPUTS) {
                recipeDirty = true;
            }
            markDirty();
        }
    };
    private ItemStack mealContainer = ItemStack.EMPTY;
    private float storedExperience;
    private boolean recipeDirty = true;
    private FDPotRecipes.Match match;
    public int cookTime;
    public int cookTimeTotal;
    public boolean heated;
    public ItemStackHandler getInventory() {
        return inventory;
    }
    @Override
    public void update() {
        if (world.isRemote) {
            return;
        }
        heated = HeatSourceHelper.isCookwareHeated(world, pos);
        if (recipeDirty) {
            recipeDirty = false;
            List<ItemStack> inputs = new ArrayList<>();
            for (int i = 0; i < INPUTS; i++) {
                if (!inventory.getStackInSlot(i).isEmpty()) {
                    inputs.add(inventory.getStackInSlot(i));
                }
            }
            match = inputs.isEmpty() ? null : FDPotRecipes.find(inputs);
        }
        if (match != null && heated && fits(match.result)) {
            cookTimeTotal = match.cookTime;
            if (++cookTime >= cookTimeTotal) {
                cook();
                cookTime = 0;
            }
            markDirty();
        } else if (match == null || !heated) {
            cookTime = Math.max(0, cookTime - 2);
        }
        serveMeal();
    }
    private boolean fits(ItemStack result) {
        ItemStack meal = inventory.getStackInSlot(MEAL);
        return meal.isEmpty() || ItemStack.areItemsEqual(meal, result) && ItemStack.areItemStackTagsEqual(meal, result)
                && meal.getCount() + result.getCount() <= meal.getMaxStackSize();
    }
    private void cook() {
        ItemStack meal = inventory.getStackInSlot(MEAL);
        ItemStack result = match.result.copy();
        if (!meal.isEmpty()) {
            result.grow(meal.getCount());
        }
        mealContainer = match.container.copy();
        storedExperience += match.experience;
        inventory.setStackInSlot(MEAL, result);
        for (int i = 0; i < INPUTS; i++) {
            ItemStack input = inventory.getStackInSlot(i);
            if (input.isEmpty()) {
                continue;
            }
            ItemStack remainder = input.getItem().hasContainerItem(input)
                    ? input.getItem().getContainerItem(input) : ItemStack.EMPTY;
            input.shrink(1);
            inventory.setStackInSlot(i, input);
            if (!remainder.isEmpty()) {
                if (inventory.getStackInSlot(i).isEmpty()) {
                    inventory.setStackInSlot(i, remainder);
                } else {
                    InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY() + 1, pos.getZ(), remainder);
                }
            }
        }
    }
    private void serveMeal() {
        ItemStack meal = inventory.getStackInSlot(MEAL);
        if (meal.isEmpty()) {
            return;
        }
        ItemStack container = inventory.getStackInSlot(CONTAINER);
        if (!mealContainer.isEmpty() && !matchesContainer(container)) {
            return;
        }
        ItemStack single = meal.copy();
        single.setCount(1);
        if (!inventory.insertItem(OUTPUT, single, true).isEmpty()) {
            return;
        }
        inventory.insertItem(OUTPUT, single, false);
        meal.shrink(1);
        inventory.setStackInSlot(MEAL, meal);
        if (!mealContainer.isEmpty()) {
            container.shrink(1);
            inventory.setStackInSlot(CONTAINER, container);
        }
    }

    private boolean matchesContainer(ItemStack stack) {
        return !stack.isEmpty() && stack.getItem() == mealContainer.getItem()
                && stack.getMetadata() == mealContainer.getMetadata();
    }

    public ItemStack takeServing(ItemStack held, EntityPlayer player) {
        ItemStack meal = inventory.getStackInSlot(MEAL);
        if (meal.isEmpty() || mealContainer.isEmpty() || !matchesContainer(held)) {
            return ItemStack.EMPTY;
        }
        ItemStack serving = meal.copy();
        serving.setCount(1);
        meal.shrink(1);
        inventory.setStackInSlot(MEAL, meal);
        if (!player.capabilities.isCreativeMode) {
            held.shrink(1);
        }
        return serving;
    }
    public void awardExperience(EntityPlayer player) {
        int amount = (int) storedExperience;
        if (amount > 0 && !world.isRemote) {
            storedExperience -= amount;
            while (amount > 0) {
                int split = EntityXPOrb.getXPSplit(amount);
                amount -= split;
                world.spawnEntity(new EntityXPOrb(world, player.posX, player.posY + 0.5, player.posZ, split));
            }
        }
    }
    public void dropContents() {
        for (int i = 0; i < inventory.getSlots(); i++) {
            ItemStack stack = inventory.getStackInSlot(i);
            if (i != MEAL && !stack.isEmpty()) {
                InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), stack);
            }
        }
        ItemStack drop = new ItemStack(FDContent.extremeCookingPot);
        if (!inventory.getStackInSlot(MEAL).isEmpty()) {
            drop.setTagInfo(ITEM_TAG, writeMeal(new NBTTagCompound()));
        }
        InventoryHelper.spawnItemStack(world, pos.getX(), pos.getY(), pos.getZ(), drop);
    }

    private NBTTagCompound writeMeal(NBTTagCompound tag) {
        tag.setTag("Meal", inventory.getStackInSlot(MEAL).writeToNBT(new NBTTagCompound()));
        tag.setTag("MealContainer", mealContainer.writeToNBT(new NBTTagCompound()));
        tag.setFloat("Experience", storedExperience);
        return tag;
    }

    public void readMeal(NBTTagCompound tag) {
        if (tag.hasKey("Meal")) {
            inventory.setStackInSlot(MEAL, new ItemStack(tag.getCompoundTag("Meal")));
            mealContainer = new ItemStack(tag.getCompoundTag("MealContainer"));
            storedExperience = tag.getFloat("Experience");
        }
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setTag("Inventory", inventory.serializeNBT());
        tag.setTag("MealContainer", mealContainer.writeToNBT(new NBTTagCompound()));
        tag.setFloat("Experience", storedExperience);
        tag.setInteger("CookTime", cookTime);
        return tag;
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        inventory.deserializeNBT(tag.getCompoundTag("Inventory"));
        mealContainer = new ItemStack(tag.getCompoundTag("MealContainer"));
        storedExperience = tag.getFloat("Experience");
        cookTime = tag.getInteger("CookTime");
        recipeDirty = true;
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
        IItemHandler handler;
        if (facing == null) {
            handler = inventory;
        } else if (facing == EnumFacing.UP) {
            handler = new RangedWrapper(inventory, 0, INPUTS);
        } else if (facing == EnumFacing.DOWN) {
            handler = new RangedWrapper(inventory, OUTPUT, OUTPUT + 1) {
                @Nonnull
                @Override
                public ItemStack insertItem(int slot, @Nonnull ItemStack stack, boolean simulate) {
                    return stack;
                }
            };
        } else {
            handler = new RangedWrapper(inventory, CONTAINER, CONTAINER + 1);
        }
        return CapabilityItemHandler.ITEM_HANDLER_CAPABILITY.cast(handler);
    }
}
