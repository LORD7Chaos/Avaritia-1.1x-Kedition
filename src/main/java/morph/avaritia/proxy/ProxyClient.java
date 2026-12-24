package morph.avaritia.proxy;

import codechicken.lib.packet.PacketCustom;
import codechicken.lib.texture.TextureUtils;
import codechicken.lib.util.ItemNBTUtils;
import java.util.HashSet;
import java.util.Set;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.AvaritiaClientEventHandler;
import morph.avaritia.client.render.entity.RenderGapingVoid;
import morph.avaritia.client.render.entity.RenderHeavenArrow;
import morph.avaritia.client.render.entity.WrappedEntityItemRenderer;
import morph.avaritia.client.render.shader.ShaderHelper;
import morph.avaritia.compat.CompatClient;
import morph.avaritia.entity.EntityEndestPearl;
import morph.avaritia.entity.EntityGapingVoid;
import morph.avaritia.entity.EntityHeavenArrow;
import morph.avaritia.entity.EntityHeavenSubArrow;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.init.ModItems;
import morph.avaritia.item.ItemMatterCluster;
import morph.avaritia.network.ClientPacketHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class ProxyClient extends Proxy {
   private Set<IModelRegister> modelRegisters = new HashSet<>();
   public static final int[] SINGULARITY_COLOURS_FOREGROUND = new int[]{
      12566463, 15265571, 5931746, 14614528, 15657958, 14971392, 10864606, 4472946, 16382457, 14606727, 8949933
   };
   public static final int[] SINGULARITY_COLOURS_BACKGROUND = new int[]{
      8355711, 14393875, 2247599, 9437184, 9733757, 8999194, 10201522, 4078926, 14013909, 12895896, 6712191
   };
   public static final int[][] SINGULARITY_COLOURS = new int[][]{SINGULARITY_COLOURS_FOREGROUND, SINGULARITY_COLOURS_BACKGROUND};

   private static void registerCosmic(ModelResourceLocation location, boolean tool) {
      codechicken.lib.model.ModelRegistryHelper.register(location, new morph.avaritia.client.render.item.CosmicItemRender(
         tool ? codechicken.lib.util.TransformUtils.DEFAULT_TOOL : codechicken.lib.util.TransformUtils.DEFAULT_ITEM,
         modelRegistry -> (net.minecraft.client.renderer.block.model.IBakedModel)modelRegistry.getObject(location)));
   }

   @Override
   public void preInit(FMLPreInitializationEvent event) {
      super.preInit(event);
      morph.avaritia.addons.AddonsClient.modelInit();
      TextureUtils.addIconRegister(new AvaritiaTextures());
      MinecraftForge.EVENT_BUS.register(new AvaritiaClientEventHandler());

      for (IModelRegister register : this.modelRegisters) {
         register.registerModels();
      }

      ResourceLocation tools = new ResourceLocation("avaritia:tools");
      ResourceLocation resource = new ResourceLocation("avaritia:resource");
      final ModelResourceLocation pickaxeModel = new ModelResourceLocation(tools, "infinity_pickaxe=pickaxe");
      final ModelResourceLocation hammerModel = new ModelResourceLocation(tools, "infinity_pickaxe=hammer");
      ModelLoader.registerItemVariants(ModItems.infinity_pickaxe, pickaxeModel, hammerModel);
      registerCosmic(pickaxeModel, true);
      registerCosmic(hammerModel, true);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_pickaxe, stack -> stack.hasTagCompound() && ItemNBTUtils.getBoolean(stack, "hammer") ? hammerModel : pickaxeModel);

      final ModelResourceLocation shovelModel = new ModelResourceLocation(tools, "infinity_shovel=shovel");
      final ModelResourceLocation destroyerModel = new ModelResourceLocation(tools, "infinity_shovel=destroyer");
      ModelLoader.registerItemVariants(ModItems.infinity_shovel, shovelModel, destroyerModel);
      registerCosmic(shovelModel, true);
      registerCosmic(destroyerModel, true);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_shovel, stack -> stack.hasTagCompound() && ItemNBTUtils.getBoolean(stack, "destroyer") ? destroyerModel : shovelModel);

      final ModelResourceLocation infinity_axeModel = new ModelResourceLocation(tools, "type=infinity_axe");
      ModelLoader.registerItemVariants(ModItems.infinity_axe, infinity_axeModel);
      registerCosmic(infinity_axeModel, true);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_axe, stack -> infinity_axeModel);

      final ModelResourceLocation infinity_hoeModel = new ModelResourceLocation(tools, "type=infinity_hoe");
      ModelLoader.registerItemVariants(ModItems.infinity_hoe, infinity_hoeModel);
      registerCosmic(infinity_hoeModel, true);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_hoe, stack -> infinity_hoeModel);

      final ModelResourceLocation infinity_helmetModel = new ModelResourceLocation(tools, "armor=helmet");
      ModelLoader.registerItemVariants(ModItems.infinity_helmet, infinity_helmetModel);
      registerCosmic(infinity_helmetModel, false);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_helmet, stack -> infinity_helmetModel);

      final ModelResourceLocation infinity_chestplateModel = new ModelResourceLocation(tools, "armor=chestplate");
      ModelLoader.registerItemVariants(ModItems.infinity_chestplate, infinity_chestplateModel);
      registerCosmic(infinity_chestplateModel, false);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_chestplate, stack -> infinity_chestplateModel);

      final ModelResourceLocation infinity_pantsModel = new ModelResourceLocation(tools, "armor=legs");
      ModelLoader.registerItemVariants(ModItems.infinity_pants, infinity_pantsModel);
      registerCosmic(infinity_pantsModel, false);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_pants, stack -> infinity_pantsModel);

      final ModelResourceLocation infinity_bootsModel = new ModelResourceLocation(tools, "armor=boots");
      ModelLoader.registerItemVariants(ModItems.infinity_boots, infinity_bootsModel);
      registerCosmic(infinity_bootsModel, false);
      ModelLoader.setCustomMeshDefinition(ModItems.infinity_boots, stack -> infinity_bootsModel);

      final ModelResourceLocation skull_swordModel = new ModelResourceLocation(tools, "type=skull_sword");
      ModelLoader.registerItemVariants(ModItems.skull_sword, skull_swordModel);
      ModelLoader.setCustomMeshDefinition(ModItems.skull_sword, stack -> skull_swordModel);

      final ModelResourceLocation ultimate_stewModel = new ModelResourceLocation(resource, "type=ultimate_stew");
      ModelLoader.registerItemVariants(ModItems.ultimate_stew, ultimate_stewModel);
      ModelLoader.setCustomMeshDefinition(ModItems.ultimate_stew, stack -> ultimate_stewModel);

      final ModelResourceLocation cosmic_meatballsModel = new ModelResourceLocation(resource, "type=cosmic_meatballs");
      ModelLoader.registerItemVariants(ModItems.cosmic_meatballs, cosmic_meatballsModel);
      ModelLoader.setCustomMeshDefinition(ModItems.cosmic_meatballs, stack -> cosmic_meatballsModel);

      final ModelResourceLocation emptyClusterModel = new ModelResourceLocation(resource, "matter_cluster=empty");
      final ModelResourceLocation fullClusterModel = new ModelResourceLocation(resource, "matter_cluster=full");
      ModelLoader.registerItemVariants(ModItems.matter_cluster, emptyClusterModel, fullClusterModel);
      ModelLoader.setCustomMeshDefinition(ModItems.matter_cluster, stack -> ItemMatterCluster.getClusterSize(stack) == ItemMatterCluster.CAPACITY ? fullClusterModel : emptyClusterModel);

      net.minecraftforge.client.model.ModelLoader.setCustomModelResourceLocation(net.minecraft.item.Item.getItemFromBlock(ModBlocks.infinity_furnace),0,new ModelResourceLocation("avaritia:infinity_furnace","inventory"));
      net.minecraftforge.client.model.ModelLoader.setCustomModelResourceLocation(net.minecraft.item.Item.getItemFromBlock(ModBlocks.collector_combiner), 0, new ModelResourceLocation("avaritia:collector_combiner", "inventory"));
      for (net.minecraft.block.Block furnace : new net.minecraft.block.Block[]{ModBlocks.compressed_furnace, ModBlocks.double_compressed_furnace, ModBlocks.triple_compressed_furnace}) {
         net.minecraftforge.client.model.ModelLoader.setCustomModelResourceLocation(net.minecraft.item.Item.getItemFromBlock(furnace), 0, new ModelResourceLocation(furnace.getRegistryName(), "inventory"));
      }
      CompatClient.earlyComprettify();
      if (morph.avaritia.compat.Compat.farmers) {
         morph.avaritia.compat.farmersdelight.client.FDClient.preInit();
      }
      if (morph.avaritia.compat.Compat.spartan) {
         morph.avaritia.compat.spartanweaponry.client.SWClient.preInit();
      }

      if (morph.avaritia.compat.Compat.thermal) {
         morph.avaritia.compat.thermal.client.ThermalClient.preInit();
      }
      if (morph.avaritia.compat.Compat.enderio) {
         morph.avaritia.compat.enderio.client.EnderIOClient.preInit();
      }
      this.registerRenderers();
      PacketCustom.assignHandler("avaritia", new ClientPacketHandler());
   }

   @Override
   public void init(FMLInitializationEvent event) {
      super.init(event);
      morph.avaritia.addons.AddonsClient.init();
      CompatClient.comprettify();
      if (morph.avaritia.compat.Compat.thermal) {
         morph.avaritia.compat.thermal.client.ThermalOverlays.extendModelKeys();
      }
   }

   @Override
   public void postInit(FMLPostInitializationEvent event) {
      super.postInit(event);
      CompatClient.lateComprettify();
      ItemColors itemColors = Minecraft.getMinecraft().getItemColors();
      itemColors.registerItemColorHandler((stack, tintIndex) -> SINGULARITY_COLOURS[tintIndex ^ 1][stack.getMetadata()], new Item[]{ModItems.singularity});
      itemColors.registerItemColorHandler((stack, tintIndex) -> morph.avaritia.item.ItemCustomSingularity.getColour(stack, tintIndex), new Item[]{ModItems.custom_singularity});
      net.minecraft.block.Block[] furnaces = new net.minecraft.block.Block[]{ModBlocks.compressed_furnace, ModBlocks.double_compressed_furnace, ModBlocks.triple_compressed_furnace};
      Minecraft.getMinecraft().getBlockColors().registerBlockColorHandler((state, world, pos, tintIndex) -> tintIndex == 0 ? morph.avaritia.block.BlockCompressedFurnace.shade(state.getBlock()) : -1, furnaces);
      for (net.minecraft.block.Block furnace : furnaces) {
         itemColors.registerItemColorHandler((stack, tintIndex) -> tintIndex == 0 ? morph.avaritia.block.BlockCompressedFurnace.shade(furnace) : -1, new Item[]{Item.getItemFromBlock(furnace)});
      }
      RenderManager manager = Minecraft.getMinecraft().getRenderManager();
      Render<EntityItem> render = (Render<EntityItem>)(Render<?>)manager.getEntityClassRenderObject(EntityItem.class);
      if (render == null) {
         throw new RuntimeException("EntityItem does not have a Render bound... This is likely a bug..");
      }

      manager.entityRenderMap.put(EntityItem.class, new WrappedEntityItemRenderer(manager, render));
   }

   @Override
   public void addModelRegister(IModelRegister register) {
      this.modelRegisters.add(register);
   }

   private void registerRenderers() {
      RenderingRegistry.registerEntityRenderingHandler(
         EntityEndestPearl.class, manager -> new RenderSnowball(manager, ModItems.endest_pearl, Minecraft.getMinecraft().getRenderItem())
      );
      RenderingRegistry.registerEntityRenderingHandler(EntityGapingVoid.class, RenderGapingVoid::new);
      RenderingRegistry.registerEntityRenderingHandler(EntityHeavenArrow.class, RenderHeavenArrow::new);
      RenderingRegistry.registerEntityRenderingHandler(EntityHeavenSubArrow.class, RenderHeavenArrow::new);
   }

   @Override
   public boolean isClient() {
      return true;
   }

   @Override
   public boolean isServer() {
      return false;
   }

   @Override
   public World getClientWorld() {
      return Minecraft.getMinecraft().world;
   }
}
