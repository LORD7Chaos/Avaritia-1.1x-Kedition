package morph.avaritia.factory;

import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ContainerRecipeFactory extends Container {
    public static final int CREATE = 0;
    public static final int REMOVE = 1;
    public static final int AMOUNT_RESET = 10;
    public static final int AMOUNT_DIGIT = 20;
    public static final int AMOUNT_LENGTH = 7;

    public final boolean compressor;
    private final InventoryBasic ghost;
    private final World world;
    private final BlockPos pos;
    private int amount = 1000;

    public ContainerRecipeFactory(InventoryPlayer player, World world, BlockPos pos, boolean compressor) {
        this.compressor = compressor;
        this.world = world;
        this.pos = pos;
        this.ghost = new InventoryBasic("recipe_factory", false, compressor ? 2 : 82);
        int playerX;
        int playerY;
        if (compressor) {
            addSlotToContainer(new GhostSlot(ghost, 0, 39, 35));
            addSlotToContainer(new GhostSlot(ghost, 1, 117, 35));
            playerX = 8;
            playerY = 84;
        } else {
            addSlotToContainer(new GhostSlot(ghost, 0, 210, 80));
            for (int row = 0; row < 9; row++) {
                for (int column = 0; column < 9; column++) {
                    addSlotToContainer(new GhostSlot(ghost, 1 + column + row * 9, 12 + column * 18, 8 + row * 18));
                }
            }
            playerX = 39;
            playerY = 174;
        }
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new Slot(player, column + row * 9 + 9, playerX + column * 18, playerY + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlotToContainer(new Slot(player, column, playerX + column * 18, playerY + 58));
        }
    }

    public int getAmount() {
        return amount;
    }

    public ItemStack getOutput() {
        return ghost.getStackInSlot(compressor ? 1 : 0);
    }

    public ItemStack getInput(int index) {
        return ghost.getStackInSlot(compressor ? 0 : 1 + index);
    }

    public boolean hasInput() {
        for (int i = 0; i < (compressor ? 1 : 81); i++) {
            if (!getInput(i).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    public boolean canCreate() {
        return !getOutput().isEmpty() && hasInput() && (!compressor || amount > 0);
    }

    public boolean canRemove() {
        return !getOutput().isEmpty() && !hasInput();
    }

    public int ghostSlots() {
        return ghost.getSizeInventory();
    }

    public void setGhost(int slot, ItemStack stack) {
        if (slot >= 0 && slot < ghost.getSizeInventory()) {
            ItemStack copy = stack.copy();
            copy.setCount(Math.min(copy.getCount(), 1));
            ghost.setInventorySlotContents(slot, copy);
        }
    }

    @Override
    public ItemStack slotClick(int slotId, int button, ClickType type, EntityPlayer player) {
        if (slotId >= 0 && slotId < ghost.getSizeInventory()) {
            if (type == ClickType.PICKUP || type == ClickType.QUICK_MOVE) {
                click(slotId, button, type == ClickType.QUICK_MOVE, player.inventory.getItemStack());
            }
            return ItemStack.EMPTY;
        }
        return super.slotClick(slotId, button, type, player);
    }

    private void click(int slot, int button, boolean shift, ItemStack held) {
        boolean output = slot == (compressor ? 1 : 0);
        ItemStack current = ghost.getStackInSlot(slot).copy();
        if (shift) {
            current = ItemStack.EMPTY;
        } else if (held.isEmpty()) {
            if (button == 1 && output && !current.isEmpty()) {
                current.shrink(1);
            } else {
                current = ItemStack.EMPTY;
            }
        } else if (button == 1 && output && ItemStack.areItemsEqual(current, held)
                && ItemStack.areItemStackTagsEqual(current, held)) {
            current.setCount(Math.min(current.getCount() + 1, current.getMaxStackSize()));
        } else {
            current = held.copy();
            if (!output || button == 1) {
                current.setCount(1);
            }
        }
        ghost.setInventorySlotContents(slot, current);
    }

    @Override
    public boolean enchantItem(EntityPlayer player, int id) {
        if (id == AMOUNT_RESET) {
            amount = 0;
        } else if (id >= AMOUNT_DIGIT && id <= AMOUNT_DIGIT + 9) {
            if (String.valueOf(amount).length() < AMOUNT_LENGTH) {
                amount = amount * 10 + id - AMOUNT_DIGIT;
            }
        } else if (!world.isRemote && (id == CREATE && canCreate() || id == REMOVE && canRemove())) {
            RecipeFactoryActions.run(this, player, id == CREATE);
        }
        return true;
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        Block block = world.getBlockState(pos).getBlock();
        return block instanceof BlockRecipeFactory && player.getDistanceSq(pos) <= 64.0;
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean canDragIntoSlot(Slot slot) {
        return !(slot instanceof GhostSlot);
    }

    @Override
    public boolean canMergeSlot(ItemStack stack, Slot slot) {
        return !(slot instanceof GhostSlot);
    }

    private static final class GhostSlot extends Slot {
        private GhostSlot(InventoryBasic inventory, int index, int x, int y) {
            super(inventory, index, x, y);
        }

        @Override
        public boolean isItemValid(ItemStack stack) {
            return false;
        }

        @Override
        public boolean canTakeStack(EntityPlayer player) {
            return false;
        }
    }
}
