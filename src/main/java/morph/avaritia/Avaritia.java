package morph.avaritia;

import codechicken.lib.gui.SimpleCreativeTab;
import morph.avaritia.init.FoodRecipes;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.proxy.Proxy;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.util.CompressorBalanceCalculator;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import net.minecraftforge.event.RegistryEvent.Register;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;

@Mod(
   modid = "avaritia",
   name = "Avaritia",
   version = "2.4.0",
   acceptedMinecraftVersions = "[1.12]",
   dependencies = "required-after:codechickenlib@[3.2.3,);after:thaumcraft;after:bloodmagic;after:botania;after:farmersdelight;after:spartanweaponry;after:thermalexpansion"
)
public class Avaritia {
   public static final String MOD_ID = "avaritia";
   public static final String MOD_NAME = "Avaritia";
   public static final String MOD_VERSION = "2.1.0";
   public static final String DEPENDENCIES = "required-after:codechickenlib@[3.2.3,);";
   public static CreativeTabs tab = new SimpleCreativeTab("avaritia", "avaritia:resource", 5);
   @Instance("avaritia")
   public static Avaritia instance;
   @SidedProxy(clientSide = "morph.avaritia.proxy.ProxyClient", serverSide = "morph.avaritia.proxy.Proxy")
   public static Proxy proxy;

   @EventHandler
   public void preInit(FMLPreInitializationEvent event) {
      MinecraftForge.EVENT_BUS.register(this);
      MinecraftForge.EVENT_BUS.register(new morph.avaritia.handler.InfinityCoalHandler());
      morph.avaritia.lib.WanionLib.preInit();
      morph.avaritia.addons.Avaritiaddons.preInit();
      proxy.preInit(event);
      singulariteam.eternalsingularity.EternalSingularityMod.preInit(event.getModConfigurationDirectory(), event.getSide().isClient());
      OreDictionary.registerOre("blockWool", new ItemStack(Blocks.WOOL, 1, 32767));
      OreDictionary.registerOre("blockCrystalMatrix", new ItemStack(ModBlocks.resource, 1, 2));
      OreDictionary.registerOre("blockCosmicNeutronium", new ItemStack(ModBlocks.resource, 1, 0));
      OreDictionary.registerOre("blockInfinity", new ItemStack(ModBlocks.resource, 1, 1));
      OreDictionary.registerOre("ingotCrystalMatrix", ModItems.crystal_matrix_ingot);
      OreDictionary.registerOre("ingotCosmicNeutronium", ModItems.neutronium_ingot);
      OreDictionary.registerOre("ingotInfinity", ModItems.infinity_ingot);
      OreDictionary.registerOre("nuggetCosmicNeutronium", ModItems.neutron_nugget);
   }

   @EventHandler
   public void init(FMLInitializationEvent event) {
      proxy.init(event);
   }

   @EventHandler
   public void postInit(FMLPostInitializationEvent event) {
      proxy.postInit(event);
   }

   @SubscribeEvent
   public void registerRecipes(Register<IRecipe> event) {
      CompressorBalanceCalculator.gatherBalanceModifier();
      AvaritiaRecipeManager.init();
      morph.avaritia.item.ItemCustomSingularity.registerRecipes(ModItems.custom_singularity);
      morph.avaritia.item.ItemMatrixArmor.registerRecipes();
      morph.avaritia.block.BlockCompressedFurnace.registerRecipes();
      morph.avaritia.recipe.ModCraftingRecipes.register();
      FoodRecipes.initFoodRecipes();
      proxy.initRecipes();
      morph.avaritia.addons.AddonsRecipes.init();
   }
}
