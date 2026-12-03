package morph.avaritia.compat.botania;

import morph.avaritia.compat.Compat;
import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.ExtremeCraftingManager;
import morph.avaritia.recipe.extreme.ExtremeShapedRecipe;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.crafting.CraftingHelper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.recipe.RecipeRuneAltar;

public class Tsundere {
   public static void preInit() throws Compat.ItemNotFoundException {
      InfinityManaSpreaderIntegration.preInit();
      AvaritiaManaPoolIntegration.preInit();
      ModBlocks.gaia_block = ModBlocks.registerBlock(new BlockGaia());
      ModBlocks.registerItemBlock(ModBlocks.gaia_block);
      ModBlocks.infinitato = ModBlocks.registerBlock(new BlockInfinitato());
      ModBlocks.registerItemBlock(ModBlocks.infinitato);
      GameRegistry.registerTileEntity(TileInfinitato.class, "avaritia_infinitato");
      BotaniaAPI.registerSubTile("asgardandelion", SubTileAsgardandelion.class);
      BotaniaAPI.registerSubTileSignature(SubTileAsgardandelion.class, new Signature("asgardandelion"));
      BotaniaAPI.addSubTileToCreativeMenu("asgardandelion");
      BotaniaAPI.registerSubTile("soarleander", SubTileSoarleander.class);
      BotaniaAPI.registerSubTileSignature(SubTileSoarleander.class, new Signature("soarleander"));
      BotaniaAPI.addSubTileToCreativeMenu("soarleander");
   }

   public static void init() throws Compat.ItemNotFoundException {
      ItemStack cheaty = getFlower("asgardandelion");
      SubTileAsgardandelion.lexicon = new LudicrousLexicon("asgardandelion", BotaniaAPI.categoryGenerationFlowers);
      SubTileAsgardandelion.lexicon.addPage(BotaniaAPI.internalHandler.textPage("avaritia.lexicon.asgardandelion.0"));
      SubTileAsgardandelion.lexicon.setIcon(cheaty);
      ItemStack chicken = getFlower("soarleander");
      BotaniaAPI.registerRuneAltarRecipe(
         chicken,
         8000,
         new Object[]{
            getFlower("gourmaryllis"),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO),
            new ItemStack(Items.POTATO)
         }
      );
      SubTileSoarleander.lexicon = new LudicrousLexicon("soarleander", BotaniaAPI.categoryGenerationFlowers);
      SubTileSoarleander.lexicon.addPage(BotaniaAPI.internalHandler.textPage("avaritia.lexicon.soarleander.0"));
      SubTileSoarleander.lexicon.setIcon(chicken);
      SubTileSoarleander.lexicon
         .setLexiconPages(
            new LexiconPage[]{
               BotaniaAPI.internalHandler.textPage("avaritia.lexicon.soarleander.0"),
               BotaniaAPI.internalHandler
                  .runeRecipePage(
                     "avaritia.lexicon.soarleander.1",
                     new RecipeRuneAltar(
                        chicken,
                        8000,
                        new Object[]{
                           getFlower("gourmaryllis"),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO),
                           new ItemStack(Items.POTATO)
                        }
                     )
                  )
            }
         );
      Block potato = vazkii.botania.common.block.ModBlocks.tinyPotato;
      BlockInfinitato.lexiconEntry = new LudicrousLexicon("infinitato", BotaniaAPI.categoryMisc);
      BlockInfinitato.lexiconEntry
         .setLexiconPages(
            new LexiconPage[]{
               BotaniaAPI.internalHandler.textPage("avaritia.lexicon.infinitato.0"),
               new PageLudicrousRecipe(
                  "avaritia.lexicon.infinitato.1",
                  new ExtremeShapedRecipe(
                     new ItemStack(ModBlocks.infinitato),
                     CraftingHelper.parseShaped(
                        new Object[]{
                           "IIIIIIIII",
                           "IIIIIIIII",
                           "IIISISIII",
                           "IIIIIIIII",
                           "IISIXISII",
                           "IIISSSIII",
                           "IIIIIIIII",
                           "IIIIIIIII",
                           "IIIIIIIII",
                           'I',
                           new ItemStack(potato),
                           'X',
                           new ItemStack(ModItems.resource, 1, 5),
                           'S',
                           new ItemStack(Items.DIAMOND)
                        }
                     )
                  )
               )
            }
         )
         .setIcon(new ItemStack(ModBlocks.infinitato));
   }

   public static void initRecipes() throws Compat.ItemNotFoundException {
      InfinityManaSpreaderIntegration.initRecipes();
      AvaritiaManaPoolIntegration.initRecipes();
      ItemStack cheaty = getFlower("asgardandelion");
      ExtremeCraftingManager.addRecipe(
         "asgardandelion",
         cheaty,
         "   III   ",
         "  IIIII  ",
         "  IIXII  ",
         "  IIIII  ",
         "   III   ",
         " nn N nn ",
         "nnnnNnnnn",
         " nn N nn ",
         "    N    ",
         'I',
         "ingotInfinity",
         'X',
         new ItemStack(ModItems.resource, 1, 5),
         'N',
         "ingotCosmicNeutronium",
         'n',
         new ItemStack(ModItems.resource, 1, 3)
      );
      Block potato = vazkii.botania.common.block.ModBlocks.tinyPotato;
      ExtremeCraftingManager.addRecipe(
         "infinitato",
         new ItemStack(ModBlocks.infinitato),
         "IIIIIIIII",
         "IIIIIIIII",
         "IIISISIII",
         "IIIIIIIII",
         "IISIXISII",
         "IIISSSIII",
         "IIIIIIIII",
         "IIIIIIIII",
         "IIIIIIIII",
         'I',
         new ItemStack(potato),
         'X',
         new ItemStack(ModItems.resource, 1, 5),
         'S',
         new ItemStack(Items.DIAMOND)
      );
   }

   private static ItemStack getFlower(String type) {
      ItemStack flower = new ItemStack(vazkii.botania.common.block.ModBlocks.specialFlower, 1, 0);
      NBTTagCompound tag = new NBTTagCompound();
      tag.setString("type", type);
      flower.setTagCompound(tag);
      return flower;
   }
}
