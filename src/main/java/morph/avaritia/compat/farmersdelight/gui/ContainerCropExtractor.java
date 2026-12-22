package morph.avaritia.compat.farmersdelight.gui;

import javax.annotation.Nonnull;
import morph.avaritia.compat.farmersdelight.block.TileCropExtractor;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.SlotItemHandler;

public class ContainerCropExtractor extends ContainerFDBase {
    public final TileCropExtractor tile;

    public ContainerCropExtractor(InventoryPlayer player, TileCropExtractor tile) {
        super(tile, 2);
        this.tile = tile;
        addSlotToContainer(new SlotItemHandler(tile.getInventory(), TileCropExtractor.INPUT, 44, 35));
        for (int row = 0; row < 2; row++) {
            for (int column = 0; column < 2; column++) {
                addSlotToContainer(new SlotItemHandler(tile.getInventory(), 1 + row * 2 + column,
                        107 + column * 18, 26 + row * 18) {
                    @Override
                    public boolean isItemValid(@Nonnull ItemStack stack) {
                        return false;
                    }
                });
            }
        }
        machineSlots = TileCropExtractor.SLOTS;
        addPlayerSlots(player, 8, 84, 142);
    }

    @Override
    protected boolean insertFromPlayer(ItemStack stack) {
        return mergeItemStack(stack, 0, 1, false);
    }

    @Override
    protected int readField(int id) {
        return id == 0 ? tile.progress : tile.progressTotal;
    }

    @Override
    protected void writeField(int id, int value) {
        if (id == 0) {
            tile.progress = value;
        } else {
            tile.progressTotal = value;
        }
    }
}
