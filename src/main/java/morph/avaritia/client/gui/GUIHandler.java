package morph.avaritia.client.gui;

import morph.avaritia.container.ContainerCustomWorkbench;
import morph.avaritia.container.ContainerExtremeCrafting;
import morph.avaritia.container.ContainerNeutronCollector;
import morph.avaritia.container.ContainerNeutroniumCompressor;
import morph.avaritia.tile.TileDireCraftingTable;
import morph.avaritia.tile.TileNeutronCollector;
import morph.avaritia.tile.TileNeutroniumCompressor;
import net.minecraft.client.gui.inventory.GuiCrafting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GUIHandler implements IGuiHandler {
   public Object getClientGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
      BlockPos pos = new BlockPos(x, y, z);
      TileEntity tile = world.getTileEntity(pos);
      switch (ID) {
         case 60: case 61: return new morph.avaritia.factory.GuiRecipeFactory(new morph.avaritia.factory.ContainerRecipeFactory(player.inventory, world, pos, ID == 61));
         case 50: case 51: case 52: return morph.avaritia.compat.Compat.farmers ? morph.avaritia.compat.farmersdelight.gui.FDGuiHandler.client(player, tile) : null;
         case 40: return tile instanceof morph.avaritia.tile.TileCollectorCombiner ? new morph.avaritia.client.gui.GuiCollectorCombiner(player.inventory, (morph.avaritia.tile.TileCollectorCombiner)tile) : null;
         case 31: case 32: case 33: return tile instanceof morph.avaritia.tile.TileCompressedFurnace ? new net.minecraft.client.gui.inventory.GuiFurnace(player.inventory, (morph.avaritia.tile.TileCompressedFurnace)tile) : null;
         case 30: return tile instanceof morph.avaritia.tile.TileInfinityFurnace ? new morph.avaritia.client.gui.GuiInfinityFurnace(player.inventory,(morph.avaritia.tile.TileInfinityFurnace)tile) : null;
         case 0:
            return new GuiCrafting(player.inventory, world, pos);
         case 1:
            return new GUIExtremeCrafting(player.inventory, world, pos, (TileDireCraftingTable)tile);
         case 2:
            return new GUINeutronCollector(player.inventory, (TileNeutronCollector)tile);
         case 3:
            return new GUINeutroniumCompressor(player.inventory, (TileNeutroniumCompressor)tile);
                  case 4:
            return tile instanceof morph.avaritia.tile.TileCompressedNeutronCollector ? new morph.avaritia.client.gui.GUICompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileCompressedNeutronCollector)tile) : null;
         case 5:
            return tile instanceof morph.avaritia.tile.TileDoubleCompressedNeutronCollector ? new morph.avaritia.client.gui.GUIDoubleCompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileDoubleCompressedNeutronCollector)tile) : null;
         case 6:
            return tile instanceof morph.avaritia.tile.TileTripleCompressedNeutronCollector ? new morph.avaritia.client.gui.GUITripleCompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileTripleCompressedNeutronCollector)tile) : null;
case morph.avaritia.addons.Avaritiaddons.GUI_ID_EXTREME_AUTO_CRAFTER:
            return tile instanceof morph.avaritia.addons.block.extremeautocrafter.TileEntityExtremeAutoCrafter ? new morph.avaritia.addons.block.extremeautocrafter.GuiExtremeAutoCrafter((morph.avaritia.addons.block.extremeautocrafter.TileEntityExtremeAutoCrafter)tile, player.inventory) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_INFINITY_COMPRESSOR:
            return tile instanceof morph.avaritia.addons.block.infinitycompressor.TileEntityInfinityCompressor ? new morph.avaritia.addons.block.infinitycompressor.GuiInfinityCompressor(new morph.avaritia.addons.block.infinitycompressor.ContainerInfinityCompressor((morph.avaritia.addons.block.infinitycompressor.TileEntityInfinityCompressor)tile, player.inventory)) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_COMPRESSED_CHEST:
            return tile instanceof morph.avaritia.addons.block.chest.compressed.TileEntityCompressedChest ? new morph.avaritia.addons.block.chest.compressed.GuiCompressedChest(new morph.avaritia.addons.block.chest.compressed.ContainerCompressedChest((morph.avaritia.addons.block.chest.compressed.TileEntityCompressedChest)tile, player.inventory)) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_INFINITY_CHEST:
            return tile instanceof morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest ? new morph.avaritia.addons.block.chest.infinity.GuiInfinityChest(new morph.avaritia.addons.block.chest.infinity.ContainerInfinityChest((morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest)tile, player.inventory)) : null;
         default:
            return null;
      }
   }

   public Object getServerGuiElement(int ID, EntityPlayer player, World world, int x, int y, int z) {
      BlockPos pos = new BlockPos(x, y, z);
      TileEntity tile = world.getTileEntity(pos);
      switch (ID) {
         case 60: case 61: return new morph.avaritia.factory.ContainerRecipeFactory(player.inventory, world, pos, ID == 61);
         case 50: case 51: case 52: return morph.avaritia.compat.Compat.farmers ? morph.avaritia.compat.farmersdelight.gui.FDGuiHandler.server(player, tile) : null;
         case 40: return tile instanceof morph.avaritia.tile.TileCollectorCombiner ? new morph.avaritia.container.ContainerCollectorCombiner(player.inventory, (morph.avaritia.tile.TileCollectorCombiner)tile) : null;
         case 31: case 32: case 33: return tile instanceof morph.avaritia.tile.TileCompressedFurnace ? new net.minecraft.inventory.ContainerFurnace(player.inventory, (morph.avaritia.tile.TileCompressedFurnace)tile) : null;
         case 30: return tile instanceof morph.avaritia.tile.TileInfinityFurnace ? new morph.avaritia.container.ContainerInfinityFurnace(player.inventory,(morph.avaritia.tile.TileInfinityFurnace)tile) : null;
         case 0:
            return new ContainerCustomWorkbench(player.inventory, world, pos);
         case 1:
            return new ContainerExtremeCrafting(player.inventory, world, pos, (TileDireCraftingTable)tile);
         case 2:
            return new ContainerNeutronCollector(player.inventory, (TileNeutronCollector)tile);
         case 3:
            return new ContainerNeutroniumCompressor(player.inventory, (TileNeutroniumCompressor)tile);
                  case 4:
            return tile instanceof morph.avaritia.tile.TileCompressedNeutronCollector ? new morph.avaritia.container.ContainerCompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileCompressedNeutronCollector)tile) : null;
         case 5:
            return tile instanceof morph.avaritia.tile.TileDoubleCompressedNeutronCollector ? new morph.avaritia.container.ContainerDoubleCompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileDoubleCompressedNeutronCollector)tile) : null;
         case 6:
            return tile instanceof morph.avaritia.tile.TileTripleCompressedNeutronCollector ? new morph.avaritia.container.ContainerTripleCompressedNeutronCollector(player.inventory, (morph.avaritia.tile.TileTripleCompressedNeutronCollector)tile) : null;
case morph.avaritia.addons.Avaritiaddons.GUI_ID_EXTREME_AUTO_CRAFTER:
            return tile instanceof morph.avaritia.addons.block.extremeautocrafter.TileEntityExtremeAutoCrafter ? new morph.avaritia.addons.block.extremeautocrafter.ContainerExtremeAutoCrafter((morph.avaritia.addons.block.extremeautocrafter.TileEntityExtremeAutoCrafter)tile, player.inventory) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_INFINITY_COMPRESSOR:
            return tile instanceof morph.avaritia.addons.block.infinitycompressor.TileEntityInfinityCompressor ? new morph.avaritia.addons.block.infinitycompressor.ContainerInfinityCompressor((morph.avaritia.addons.block.infinitycompressor.TileEntityInfinityCompressor)tile, player.inventory) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_COMPRESSED_CHEST:
            return tile instanceof morph.avaritia.addons.block.chest.compressed.TileEntityCompressedChest ? new morph.avaritia.addons.block.chest.compressed.ContainerCompressedChest((morph.avaritia.addons.block.chest.compressed.TileEntityCompressedChest)tile, player.inventory) : null;
         case morph.avaritia.addons.Avaritiaddons.GUI_ID_INFINITY_CHEST:
            return tile instanceof morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest ? new morph.avaritia.addons.block.chest.infinity.ContainerInfinityChest((morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest)tile, player.inventory) : null;
         default:
            return null;
      }
   }
}
