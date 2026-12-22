package morph.avaritia.compat.farmersdelight.gui;

import morph.avaritia.addons.block.chest.infinity.ContainerInfinityChest;
import morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest;
import morph.avaritia.compat.farmersdelight.block.TileCropExtractor;
import morph.avaritia.compat.farmersdelight.block.TileExtremeCookingPot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;

public final class FDGuiHandler {
    private FDGuiHandler() {
    }
    public static Object server(EntityPlayer player, TileEntity tile) {
        if (tile instanceof TileExtremeCookingPot) {
            return new ContainerExtremeCookingPot(player.inventory, (TileExtremeCookingPot) tile);
        }
        if (tile instanceof TileCropExtractor) {
            return new ContainerCropExtractor(player.inventory, (TileCropExtractor) tile);
        }
        if (tile instanceof TileEntityInfinityChest) {
            return new ContainerInfinityChest((TileEntityInfinityChest) tile, player.inventory);
        }
        return null;
    }
    public static Object client(EntityPlayer player, TileEntity tile) {
        if (tile instanceof TileExtremeCookingPot) {
            return new GuiExtremeCookingPot(
                    new ContainerExtremeCookingPot(player.inventory, (TileExtremeCookingPot) tile), player.inventory);
        }
        if (tile instanceof TileCropExtractor) {
            return new GuiCropExtractor(
                    new ContainerCropExtractor(player.inventory, (TileCropExtractor) tile), player.inventory);
        }
        if (tile instanceof TileEntityInfinityChest) {
            return new GuiInfinityStorage(
                    new ContainerInfinityChest((TileEntityInfinityChest) tile, player.inventory));
        }
        return null;
    }
}
