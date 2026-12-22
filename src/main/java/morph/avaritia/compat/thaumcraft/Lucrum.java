package morph.avaritia.compat.thaumcraft;

import morph.avaritia.compat.Compat;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.ExtremeCraftingManager;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import thaumcraft.api.blocks.BlocksTC;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.oredict.OreDictionary;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.crafting.InfusionRecipe;
import thaumcraft.api.items.ItemsTC;

public class Lucrum {
   public static Aspect ULTRA_DEATH;
   public static BlockInfinityRunicMatrix infinityRunicMatrix;
   public static final java.util.List<BlockAvaritiaJar> jars = new java.util.ArrayList<>();
   public static final java.util.List<BlockAvaritiaSmelter> smelters = new java.util.ArrayList<>();

   public static void preInit() throws Compat.ItemNotFoundException {
      ULTRA_DEATH = new Aspect(
         "terminus", 12124160, new Aspect[]{Aspect.DESIRE, Aspect.ELDRITCH}, new ResourceLocation("avaritia", "textures/misc/terminus.png"), 771
      );
      ModItems.akashic_record = ModItems.registerItem(new ItemAkashicRecord());
      ModItems.extremely_primordial_pearl = ModItems.registerItem(new ItemBigPearl());
      ModItems.crystal_studded_cosmic_neutronium_caster = ModItems.registerItem(new ItemCrystalCaster());
      OreDictionary.registerOre("pearlExtreme", ModItems.extremely_primordial_pearl);
      for (SmelterTier tier : SmelterTier.values()) {
         BlockAvaritiaSmelter smelter = ModBlocks.registerBlock(new BlockAvaritiaSmelter(tier));
         ModBlocks.registerItemBlock(smelter);
         smelters.add(smelter);
      }
      net.minecraftforge.fml.common.registry.GameRegistry.registerTileEntity(TileAvaritiaSmelter.class,
         new ResourceLocation("avaritia", "smelter"));
      for (JarTier tier : JarTier.values()) {
         BlockAvaritiaJar jar = ModBlocks.registerBlock(new BlockAvaritiaJar(tier));
         ModBlocks.registerItem(new ItemAvaritiaJar(jar).setRegistryName(jar.getRegistryName()));
         jars.add(jar);
      }
      net.minecraftforge.fml.common.registry.GameRegistry.registerTileEntity(TileAvaritiaJar.class,
         new ResourceLocation("avaritia", "jar"));
      infinityRunicMatrix = ModBlocks.registerBlock(new BlockInfinityRunicMatrix());
      ModBlocks.registerItemBlock(infinityRunicMatrix);
      net.minecraftforge.fml.common.registry.GameRegistry.registerTileEntity(TileInfinityRunicMatrix.class,
         new ResourceLocation("avaritia", "infinity_runic_matrix"));
   }

   public static void init() throws Compat.ItemNotFoundException {
      ThaumcraftApi.addInfusionCraftingRecipe(
         new ResourceLocation("avaritia", "big_pearl"),
         new InfusionRecipe(
            "BIG_PEARL",
            new ItemStack(ModItems.extremely_primordial_pearl),
            12,
            new AspectList()
               .add(Aspect.AIR, 250)
               .add(Aspect.FIRE, 250)
               .add(Aspect.WATER, 250)
               .add(Aspect.EARTH, 250)
               .add(Aspect.ORDER, 250)
               .add(Aspect.ENTROPY, 250)
               .add(Aspect.MAGIC, 250)
               .add(Aspect.ELDRITCH, 250)
               .add(ULTRA_DEATH, 125),
            Ingredient.fromItem(ItemsTC.primordialPearl),
            new Object[]{
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl),
               Ingredient.fromItem(ItemsTC.primordialPearl)
            }
         )
      );
      ThaumcraftApi.addInfusionCraftingRecipe(
         new ResourceLocation("avaritia", "akashic_record"),
         new InfusionRecipe(
            "AKASHIC_RECORD",
            new ItemStack(ModItems.akashic_record),
            12,
            new AspectList().add(Aspect.MIND, 250).add(Aspect.MAGIC, 250).add(ULTRA_DEATH, 125),
            new ItemStack(ItemsTC.curio, 1, 4),
            new Object[]{"ingotInfinity", "ingotInfinity", "ingotInfinity", "ingotInfinity"}
         )
      );
      InfinityRunicMatrixRituals.register(infinityRunicMatrix);
      ThaumcraftApi.addInfusionCraftingRecipe(
         new ResourceLocation("avaritia", "infinity_runic_matrix"),
         new InfusionRecipe(
            "AVARITIA_INFINITY_MATRIX", new ItemStack(infinityRunicMatrix), 15,
            new AspectList().add(Aspect.MAGIC, 256).add(Aspect.ENERGY, 256)
               .add(Aspect.ORDER, 256).add(Aspect.METAL, 128).add(Aspect.ELDRITCH, 128)
               .add(ULTRA_DEATH, 128),
            new ItemStack(BlocksTC.infusionMatrix),
                 ModItems.infinity_ingot.copy(),
                 new ItemStack(ModBlocks.resource, 1, 1),
                 ModItems.infinity_ingot.copy(),
                 new ItemStack(ModBlocks.resource, 1, 1),
                 ModItems.infinity_ingot.copy(),
                 new ItemStack(ModBlocks.resource, 1, 1),
                 ModItems.infinity_ingot.copy(),
                 new ItemStack(ModBlocks.resource, 1, 1)

         )
      );
      ThaumcraftApi.registerResearchLocation(new ResourceLocation("avaritia", "research/research.json"));
   }

   public static void postInit() throws Compat.ItemNotFoundException {
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModItems.resource, 1, 1), new AspectList().add(ULTRA_DEATH, 1).add(Aspect.ENERGY, 8).add(Aspect.CRYSTAL, 32)
      );
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.resource, 1, 4), new AspectList().add(ULTRA_DEATH, 2).add(Aspect.METAL, 12).add(Aspect.ENERGY, 12));
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.resource, 1, 5), new AspectList().add(ULTRA_DEATH, 5).add(Aspect.EXCHANGE, 12));
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.resource, 1, 6), new AspectList().add(ULTRA_DEATH, 16).add(Aspect.ELDRITCH, 64));
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModBlocks.neutron_collector),
         new AspectList().add(ULTRA_DEATH, 5).add(Aspect.METAL, 64).add(Aspect.ENERGY, 64).add(Aspect.MECHANISM, 64)
      );
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 0), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100));
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModItems.singularity, 1, 1), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100).add(Aspect.DESIRE, 100)
      );
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 2), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.SENSES, 100));
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModItems.singularity, 1, 3), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.MECHANISM, 100).add(Aspect.ENERGY, 100)
      );
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModItems.singularity, 1, 4), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.CRYSTAL, 100).add(Aspect.ORDER, 100)
      );
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 5), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100));
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 6), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100));
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 7), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100));
      ThaumcraftApi.registerObjectTag(new ItemStack(ModItems.singularity, 1, 8), new AspectList().add(ULTRA_DEATH, 3).add(Aspect.METAL, 100));
      ThaumcraftApi.registerObjectTag(
         new ItemStack(ModItems.infinity_sword),
         new AspectList().add(ULTRA_DEATH, 60).add(Aspect.AVERSION, 999).add(Aspect.DEATH, 999).add(Aspect.ELDRITCH, 100)
      );
      ThaumcraftApi.registerComplexObjectTag(
         new ItemStack(ModItems.skull_sword), new AspectList().add(ULTRA_DEATH, 1).add(Aspect.FIRE, 2).add(Aspect.CRYSTAL, 16).add(Aspect.DEATH, 4)
      );
   }

   private static void smelterRecipe(SmelterTier tier, int vis, ItemStack previous, Object ingot) {
      BlockAvaritiaSmelter smelter = smelters.get(tier.ordinal());
      ThaumcraftApi.addArcaneCraftingRecipe(
         smelter.getRegistryName(),
         new thaumcraft.api.crafting.ShapedArcaneRecipe(
            new ResourceLocation(""), "AVARITIA_" + tier.name() + "_SMELTER", vis, new AspectList().add(Aspect.FIRE, 4),
            new ItemStack(smelter), "BFB", "IGI", "III",
            'B', "plateBrass",
            'F', previous,
            'G', new ItemStack(BlocksTC.metalAlchemicalAdvanced),
            'I', ingot
         )
      );
   }

   private static void jarRecipe(JarTier tier, int vis, ItemStack previous, Object ingot) {
      BlockAvaritiaJar jar = jars.get(tier.ordinal());
      ThaumcraftApi.addArcaneCraftingRecipe(
         jar.getRegistryName(),
         new thaumcraft.api.crafting.ShapedArcaneRecipe(
            new ResourceLocation(""), "AVARITIA_" + tier.name() + "_JAR", vis, new AspectList().add(Aspect.WATER, 2),
            new ItemStack(jar), "GSG", "IJI", "GIG",
            'G', "paneGlass",
            'S', "slabWood",
            'J', previous,
            'I', ingot
         )
      );
   }

   public static void initRecipes() throws Compat.ItemNotFoundException {
      jarRecipe(JarTier.CRYSTAL_MATRIX, 150, new ItemStack(BlocksTC.jarNormal), "ingotCrystalMatrix");
      jarRecipe(JarTier.NEUTRONIUM, 300, new ItemStack(jars.get(0)), "ingotCosmicNeutronium");
      jarRecipe(JarTier.INFINITY, 600, new ItemStack(jars.get(1)), "ingotInfinity");
      smelterRecipe(SmelterTier.CRYSTAL_MATRIX, 750, new ItemStack(BlocksTC.smelterVoid), "ingotCrystalMatrix");
      smelterRecipe(SmelterTier.NEUTRONIUM, 1000, new ItemStack(smelters.get(0)), "ingotCosmicNeutronium");
      smelterRecipe(SmelterTier.INFINITY, 1250, new ItemStack(smelters.get(1)), "ingotInfinity");
      ExtremeCraftingManager.addRecipe(
         "infinity_caster",
         new ItemStack(ModItems.crystal_studded_cosmic_neutronium_caster, 1),
         "  C C C  ",
         "  C C C  ",
         "  CNCNC C",
         "C CNCNCNC",
         "CNNXXXNNC",
         "CCNXIXNC ",
         " NNXXXNN ",
         "  NN NN  ",
         "   NNN   ",
         'C',
         "ingotCrystalMatrix",
         'X',
         "ingotInfinity",
         'N',
         "ingotCosmicNeutronium",
         'I',
         new ItemStack(ModItems.resource, 1, 5)
      );
   }
}
