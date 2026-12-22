package morph.avaritia.compat.farmersdelight.gui;

import javax.annotation.Nonnull;
import morph.avaritia.compat.farmersdelight.block.TileExtremeCookingPot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerExtremeCookingPot extends ContainerFDBase {
    public final TileExtremeCookingPot tile;

    public ContainerExtremeCookingPot(InventoryPlayer player, TileExtremeCookingPot tile) {
        super(tile, 3);
        this.tile = tile;
        ItemStackHandler inventory = tile.getInventory();
        for (int row = 0; row < 9; row++) {
            for (int column = 0; column < 9; column++) {
                addSlotToContainer(new SlotItemHandler(inventory, row * 9 + column, 8 + column * 18, 18 + row * 18));
            }
        }
        addSlotToContainer(new SlotItemHandler(inventory, TileExtremeCookingPot.MEAL, 206, 90) {
            @Override
            public boolean isItemValid(@Nonnull ItemStack stack) {
                return false;
            }
            @Override
            public boolean canTakeStack(EntityPlayer player) {
                return false;
            }
        });
        addSlotToContainer(new SlotItemHandler(inventory, TileExtremeCookingPot.CONTAINER, 174, 125));
        addSlotToContainer(new SlotItemHandler(inventory, TileExtremeCookingPot.OUTPUT, 206, 125) {
            @Override
            public boolean isItemValid(@Nonnull ItemStack stack) {
                return false;
            }
            @Override
            public ItemStack onTake(EntityPlayer player, ItemStack stack) {
                tile.awardExperience(player);
                return super.onTake(player, stack);
            }
        });
        machineSlots = TileExtremeCookingPot.OUTPUT + 1;
        addPlayerSlots(player, 39, 196, 254);
    }
    @Override
    protected boolean insertFromPlayer(ItemStack stack) {
        boolean container = stack.getItem() == net.minecraft.init.Items.BOWL
                || stack.getItem() == net.minecraft.init.Items.GLASS_BOTTLE
                || stack.getItem().getRegistryName().toString().startsWith("avaritia:neutronium_bowl")
                || stack.getItem().getRegistryName().toString().startsWith("avaritia:neutronium_pot");
        if (container && mergeItemStack(stack, TileExtremeCookingPot.CONTAINER, TileExtremeCookingPot.CONTAINER + 1,
                false)) {
            return true;
        }
        return mergeItemStack(stack, 0, TileExtremeCookingPot.INPUTS, false);
    }
    @Override
    protected int readField(int id) {
        return id == 0 ? tile.cookTime : id == 1 ? tile.cookTimeTotal : tile.heated ? 1 : 0;
    }
    @Override
    protected void writeField(int id, int value) {
        if (id == 0) {
            tile.cookTime = value;
        } else if (id == 1) {
            tile.cookTimeTotal = value;
        } else {
            tile.heated = value != 0;
        }
    }
}
