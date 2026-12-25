package morph.avaritia.init;

import java.util.function.Consumer;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.block.BlockCompressedCraftingTable;
import morph.avaritia.block.BlockDoubleCompressedCraftingTable;
import morph.avaritia.block.BlockExtremeCraftingTable;
import morph.avaritia.block.BlockNeutronCollector;
import morph.avaritia.block.BlockNeutroniumCompressor;
import morph.avaritia.block.BlockResource;
import morph.avaritia.block.ItemBlockResource;
import morph.avaritia.tile.TileDireCraftingTable;
import morph.avaritia.tile.TileNeutronCollector;
import morph.avaritia.tile.TileNeutroniumCompressor;
import net.minecraft.block.Block;
import net.minecraft.block.BlockContainer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class ModBlocks {
   public static BlockCompressedCraftingTable compressedCraftingTable;
   public static BlockDoubleCompressedCraftingTable doubleCompressedCraftingTable;
   public static BlockExtremeCraftingTable extremeCraftingTable;
   public static BlockResource resource;
   public static BlockNeutronCollector neutron_collector;
   public static BlockNeutroniumCompressor neutronium_compressor;
   public static morph.avaritia.block.BlockCompressedNeutronCollector compressed_neutron_collector;
   public static morph.avaritia.block.BlockDoubleCompressedNeutronCollector double_compressed_neutron_collector;
   public static morph.avaritia.block.BlockTripleCompressedNeutronCollector triple_compressed_neutron_collector;
   public static Block gaia_block;
   public static BlockContainer infinitato;
   public static morph.avaritia.block.BlockInfinityFurnace infinity_furnace;
   public static morph.avaritia.block.BlockCollectorCombiner collector_combiner;
   public static morph.avaritia.block.BlockCompressedFurnace compressed_furnace;
   public static morph.avaritia.block.BlockCompressedFurnace double_compressed_furnace;
   public static morph.avaritia.block.BlockCompressedFurnace triple_compressed_furnace;

   public static morph.avaritia.block.BlockNeutroniumHopper neutronium_hopper;
   public static net.minecraft.block.Block crystal_matrix_mana_pool;
   public static net.minecraft.block.Block neutronium_mana_pool;
   public static net.minecraft.block.Block infinity_mana_pool;

   public static void init() {
      neutronium_hopper = registerBlock(new morph.avaritia.block.BlockNeutroniumHopper());
      registerItem(new morph.avaritia.block.ItemBlockNeutroniumHopper(neutronium_hopper));
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileNeutroniumHopper.class, new net.minecraft.util.ResourceLocation("avaritia", "neutronium_hopper"));
      infinity_furnace = registerBlock(new morph.avaritia.block.BlockInfinityFurnace());
      registerItemBlock(infinity_furnace);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileInfinityFurnace.class,new net.minecraft.util.ResourceLocation("avaritia","infinity_furnace"));
      collector_combiner = registerBlock(new morph.avaritia.block.BlockCollectorCombiner());
      registerItemBlock(collector_combiner);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileCollectorCombiner.class, new net.minecraft.util.ResourceLocation("avaritia", "collector_combiner"));
      compressed_furnace = registerBlock(new morph.avaritia.block.BlockCompressedFurnace(1, "compressed_furnace"));
      registerItemBlock(compressed_furnace);
      double_compressed_furnace = registerBlock(new morph.avaritia.block.BlockCompressedFurnace(2, "double_compressed_furnace"));
      registerItemBlock(double_compressed_furnace);
      triple_compressed_furnace = registerBlock(new morph.avaritia.block.BlockCompressedFurnace(3, "triple_compressed_furnace"));
      registerItemBlock(triple_compressed_furnace);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileCompressedFurnace.class, new net.minecraft.util.ResourceLocation("avaritia", "compressed_furnace"));
      compressedCraftingTable = registerBlock(new BlockCompressedCraftingTable());
      registerItemBlock(compressedCraftingTable);
      doubleCompressedCraftingTable = registerBlock(new BlockDoubleCompressedCraftingTable());
      registerItemBlock(doubleCompressedCraftingTable);
      extremeCraftingTable = registerBlock(new BlockExtremeCraftingTable());
      registerItemBlock(extremeCraftingTable);
      GameRegistry.registerTileEntity(TileDireCraftingTable.class, "avaritia_extreme_crafting_table");
      resource = registerBlock(new BlockResource());
      registerItem(new ItemBlockResource(resource));
      neutron_collector = registerBlock(new BlockNeutronCollector());
      registerItemBlock(neutron_collector);
      GameRegistry.registerTileEntity(TileNeutronCollector.class, "neutron_collector");
      compressed_neutron_collector = registerBlock(new morph.avaritia.block.BlockCompressedNeutronCollector());
      registerItemBlock(compressed_neutron_collector);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileCompressedNeutronCollector.class, new net.minecraft.util.ResourceLocation("avaritia", "compressed_neutron_collector"));
      double_compressed_neutron_collector = registerBlock(new morph.avaritia.block.BlockDoubleCompressedNeutronCollector());
      registerItemBlock(double_compressed_neutron_collector);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileDoubleCompressedNeutronCollector.class, new net.minecraft.util.ResourceLocation("avaritia", "double_compressed_neutron_collector"));
      triple_compressed_neutron_collector = registerBlock(new morph.avaritia.block.BlockTripleCompressedNeutronCollector());
      registerItemBlock(triple_compressed_neutron_collector);
      GameRegistry.registerTileEntity(morph.avaritia.tile.TileTripleCompressedNeutronCollector.class, new net.minecraft.util.ResourceLocation("avaritia", "triple_compressed_neutron_collector"));
      if (net.minecraftforge.fml.common.Loader.isModLoaded("crafttweaker")) {
         registerItemBlock(registerBlock(new morph.avaritia.factory.BlockRecipeFactory(false)));
         registerItemBlock(registerBlock(new morph.avaritia.factory.BlockRecipeFactory(true)));
      }
      neutronium_compressor = registerBlock(new BlockNeutroniumCompressor());
      registerItemBlock(neutronium_compressor);
      GameRegistry.registerTileEntity(TileNeutroniumCompressor.class, "neutronium_compressor");
      registerBlock(morph.avaritia.addons.block.extremeautocrafter.BlockExtremeAutoCrafter.INSTANCE);
      registerItem(morph.avaritia.addons.block.extremeautocrafter.ItemBlockExtremeAutoCrafter.INSTANCE);
      GameRegistry.registerTileEntity(morph.avaritia.addons.block.extremeautocrafter.TileEntityExtremeAutoCrafter.class, new net.minecraft.util.ResourceLocation("avaritiaddons", "extremeautocrafter"));
      registerBlock(morph.avaritia.addons.block.chest.BlockAvaritiaddonsChest.INSTANCE);
      registerItem(morph.avaritia.addons.block.chest.ItemBlockAvaritiaddonsChest.INSTANCE);
      GameRegistry.registerTileEntity(morph.avaritia.addons.block.chest.compressed.TileEntityCompressedChest.class, new net.minecraft.util.ResourceLocation("avaritiaddons", "compressed_chest"));
      GameRegistry.registerTileEntity(morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest.class, new net.minecraft.util.ResourceLocation("avaritiaddons", "infinity_chest"));
      registerBlock(morph.avaritia.addons.block.glass.BlockInfinityGlass.INSTANCE);
      registerItem(morph.avaritia.addons.block.glass.ItemBlockInfinityGlass.INSTANCE);
      registerBlock(morph.avaritia.addons.block.infinitycompressor.BlockInfinityCompressor.INSTANCE);
      registerItem(morph.avaritia.addons.block.infinitycompressor.ItemBlockInfinityCompressor.INSTANCE);
      GameRegistry.registerTileEntity(morph.avaritia.addons.block.infinitycompressor.TileEntityInfinityCompressor.class, new net.minecraft.util.ResourceLocation("avaritiaddons", "infinity_compressor"));
   }

   public static <V extends Block> V registerBlock(V block) {
      registerImpl(block, ForgeRegistries.BLOCKS::register);
      return block;
   }

   public static <V extends Item> V registerItem(V item) {
      registerImpl(item, ForgeRegistries.ITEMS::register);
      return item;
   }

   public static <V extends IForgeRegistryEntry<V>> V registerImpl(V registryObject, Consumer<V> registerCallback) {
      registerCallback.accept(registryObject);
      if (registryObject instanceof IModelRegister) {
         Avaritia.proxy.addModelRegister((IModelRegister)registryObject);
      }

      return registryObject;
   }

   public static ItemBlock registerItemBlock(Block block) {
      ItemBlock itemBlock = new ItemBlock(block);
      registerItem((Item)itemBlock.setRegistryName(block.getRegistryName()));
      return itemBlock;
   }
}
