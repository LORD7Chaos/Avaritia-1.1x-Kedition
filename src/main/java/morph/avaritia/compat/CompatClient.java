package morph.avaritia.compat;

import morph.avaritia.compat.botania.MiscellaneousIcons;
import morph.avaritia.compat.botania.RenderTileInfinitato;
import morph.avaritia.compat.botania.TileInfinitato;
import morph.avaritia.init.ModBlocks;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import vazkii.botania.api.BotaniaAPIClient;

public class CompatClient {
   public static void earlyComprettify() {
      if (Compat.botan) {
         ModelLoader.setCustomModelResourceLocation(
            Item.getItemFromBlock(ModBlocks.gaia_block), 0, new ModelResourceLocation(ModBlocks.gaia_block.getRegistryName(), "inventory")
         );
         ModelLoader.setCustomModelResourceLocation(
            Item.getItemFromBlock(ModBlocks.infinitato), 0, new ModelResourceLocation(ModBlocks.infinitato.getRegistryName(), "facing=north")
         );
         BotaniaAPIClient.registerSubtileModel("asgardandelion", new ModelResourceLocation("botania:asgardandelion"));
         BotaniaAPIClient.registerSubtileModel("soarleander", new ModelResourceLocation("botania:soarleander"));
         MinecraftForge.EVENT_BUS.register(MiscellaneousIcons.INSTANCE);
      }
   }

   public static void comprettify() {
      if (Compat.thaumic) {
         morph.avaritia.compat.thaumcraft.InfinityRunicMatrixClient.init();
         morph.avaritia.compat.thaumcraft.AvaritiaJarClient.init();
      }
      if (Compat.botan) {
         ClientRegistry.bindTileEntitySpecialRenderer(TileInfinitato.class, new RenderTileInfinitato());
         ClientRegistry.bindTileEntitySpecialRenderer(morph.avaritia.compat.botania.TileInfinityManaSpreader.class, new morph.avaritia.compat.botania.RenderInfinityManaSpreader());
         morph.avaritia.compat.botania.pool.RenderAvaritiaManaPool poolRenderer = new morph.avaritia.compat.botania.pool.RenderAvaritiaManaPool();
         ClientRegistry.bindTileEntitySpecialRenderer(morph.avaritia.compat.botania.pool.TileCrystalMatrixManaPool.class, poolRenderer);
         ClientRegistry.bindTileEntitySpecialRenderer(morph.avaritia.compat.botania.pool.TileNeutroniumManaPool.class, poolRenderer);
         ClientRegistry.bindTileEntitySpecialRenderer(morph.avaritia.compat.botania.pool.TileInfinityManaPool.class, poolRenderer);
         net.minecraft.client.Minecraft.getMinecraft().getBlockColors().registerBlockColorHandler(
            (state, world, pos, tintIndex) -> tintIndex == 0 ? state.getValue(vazkii.botania.api.state.BotaniaStateProps.COLOR).getColorValue() : -1,
            ModBlocks.crystal_matrix_mana_pool, ModBlocks.neutronium_mana_pool, ModBlocks.infinity_mana_pool);
      }
   }

   public static void lateComprettify() {
   }
}
