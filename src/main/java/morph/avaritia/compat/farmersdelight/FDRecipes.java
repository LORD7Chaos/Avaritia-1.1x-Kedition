package morph.avaritia.compat.farmersdelight;

import com.wdcftgg.farmersdelightlegacy.api.recipe.CuttingBoardRecipeApi;
import com.wdcftgg.farmersdelightlegacy.common.recipe.manager.CampfireCookingRecipeManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.ExtremeCraftingManager;
import morph.avaritia.recipe.extreme.ExtremeShapelessRecipe;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import singulariteam.eternalsingularity.item.EternalSingularityItem;

final class FDRecipes {
    private FDRecipes() {
    }

    static void register() {
        table();
        cooking();
        crafting();
        upgrades();
        cutting();
        extracting();
        heating();
    }

    private static void table() {
        table("blaze_knife", own("blaze_knife"),
                "  PCB", " PCB ", "PCB  ", " S   ", "D    ",
                'P', new ItemStack(Items.BLAZE_POWDER),
                'C', new ItemStack(Items.BLAZE_ROD),
                'B', new ItemStack(Blocks.BONE_BLOCK),
                'S', new ItemStack(Blocks.SOUL_SAND),
                'D', ModItems.diamond_lattice.copy());
        table("blaze_tomato_seeds", own("blaze_tomato_seeds"),
                " SFS ", "SCCCS", "FCDCF", "SCCCS", " SFS ",
                'S', new ItemStack(Blocks.SOUL_SAND),
                'F', new ItemStack(Items.FIRE_CHARGE),
                'C', new ItemStack(Items.BLAZE_ROD),
                'D', fd("tomato_seeds"));
        table("crop_extractor", own("crop_extractor"),
                "IIICICIII", "IF  N  FI", "I P...P I", "C . N . C", "IN.NEN.NI", "C . N . C", "I P...P I", "IF  N  FI", "IIICICIII",
                'I', new ItemStack(Blocks.IRON_BLOCK),
                'C', ModItems.crystal_matrix_ingot.copy(),
                'F', ModItems.neutronium_gear.copy(),
                'N', ModItems.neutron_nugget.copy(),
                'P', ModItems.neutron_pile.copy(),
                '.', ModItems.neutronium_ingot.copy(),
                'E', new ItemStack(ModItems.endest_pearl));
        table("crystal_cabbage_seeds", own("crystal_cabbage_seeds"),
                "   I   ", " L   L ", "  I I  ", "I  S  I", "  I I  ", " L   L ", "   I   ",
                'I', ModItems.crystal_matrix_ingot.copy(),
                'L', ModItems.diamond_lattice.copy(),
                'S', fd("cabbage_seeds"));
        table("crystal_knife", own("crystal_knife"),
                "     IB", "   IIB ", "  IIB  ", " IIB   ", "   I   ", " N     ", "B      ",
                'I', ModItems.crystal_matrix_ingot.copy(),
                'N', ModItems.neutronium_ingot.copy(),
                'B', new ItemStack(ModBlocks.resource, 1, 2));
        table("diamond_lattice_potato", own("diamond_lattice_potato"),
                "GDG", "DPD", "GDG",
                'G', new ItemStack(Items.GOLD_INGOT),
                'D', ModItems.diamond_lattice.copy(),
                'P', new ItemStack(Items.POTATO));
        table("endest_egg", own("endest_egg"),
                "   EEE   ", " EEPPPEE ", " EPPPPPE ", "EPPNGNPPE", "EPPG.GPPE", "EPPNGNPPE", " EPPPPPE ", " EEPPPEE ", "   EEE   ",
                'E', new ItemStack(Blocks.END_STONE),
                'P', new ItemStack(Items.ENDER_PEARL),
                'G', new ItemStack(Items.EGG),
                '.', new ItemStack(ModItems.endest_pearl),
                'N', ModItems.neutronium_ingot.copy());
        table("endest_egg_sandwich", own("endest_egg_sandwich"),
                "         ", "         ", "    NN   ", "   NEBN  ", "  NEBEN  ", "  NBEN   ", "   NN    ", "         ", "         ",
                'N', ModItems.neutron_pile.copy(),
                'B', own("neutronium_bread"),
                'E', own("endest_fried_egg"));
        table("experience_jelly", own("experience_jelly", 16),
                "         ", "         ", "   AAA   ", "  AAAAA  ", "  AAAAA  ", " AAAAAAA ", " AAACAAA ", " AAAAAAA ", "  AAAAA  ",
                'A', new ItemStack(Items.EXPERIENCE_BOTTLE),
                'C', new ItemStack(Items.NETHER_STAR));
        table("extreme_skillet", own("extreme_skillet"),
                "  CCCCC  ", "  CWEWC  ", "  CEWEC  ", "  CWEWC  ", "  CCWCC  ", "   QCQ   ", "    Q    ", "    Q    ", "    C    ",
                'W', new ItemStack(ModBlocks.resource, 1, 0),
                'E', ModItems.neutronium_ingot.copy(),
                'C', new ItemStack(ModBlocks.resource, 1, 2),
                'Q', ModItems.crystal_matrix_ingot.copy());
        table("extreme_stove", own("extreme_stove"),
                "NNNNNNNNN", "CCDDDDDCC", "CDD...DDC", "CD.ISI.DC", "CD.SES.DC", "CD.ISI.DC", "CD.FFF.DC", "CBFAAAFBC", "CB_____BC",
                'N', new ItemStack(ModBlocks.resource, 1, 0),
                'C', new ItemStack(ModBlocks.resource, 1, 2),
                'D', new ItemStack(Blocks.DIAMOND_BLOCK),
                '.', ModItems.crystal_matrix_ingot.copy(),
                'E', new ItemStack(ModBlocks.extremeCraftingTable),
                'I', ModItems.infinity_catalyst.copy(),
                'S', fd("stove"),
                'F', ModItems.starfuel.copy(),
                'A', ModItems.starfuel.copy(),
                'B', new ItemStack(Items.BLAZE_ROD),
                '_', new ItemStack(Blocks.MAGMA));
        table("infinity_apple", own("infinity_apple"),
                "NNNCCCNNN", "NSCMEMCSN", "NCIAAAICN", "CMAGGGAMC", "CEAG.GAEC", "CMAGGGAMC", "NCIAAAICN", "NSCMEMCSN", "NNNCCCNNN",
                'N', ModItems.neutronium_ingot.copy(),
                'C', ModItems.crystal_matrix_ingot.copy(),
                'S', ModItems.goldSingularity.copy(),
                'M', new ItemStack(ModItems.matter_cluster, 1, OreDictionary.WILDCARD_VALUE),
                'E', new ItemStack(EternalSingularityItem.instance),
                'I', ModItems.infinity_catalyst.copy(),
                'A', new ItemStack(Items.APPLE),
                'G', new ItemStack(Items.GOLDEN_APPLE),
                '.', new ItemStack(Items.GOLDEN_APPLE, 1, 1));
        table("infinity_catalyst_cookie", own("infinity_catalyst_cookie"),
                "    W    ", " W  W  W ", "  W W W  ", "    E    ", "WWWECEWWW", "    E    ", "  W W W  ", " W  W  W ", "    W    ",
                'W', own("neutronium_wheat"),
                'E', new ItemStack(EternalSingularityItem.instance),
                'C', ModItems.infinity_catalyst.copy());
        table("infinity_knife", own("infinity_knife"),
                "      CCI", "    CCCI ", "   CCCI  ", "  CCCI   ", " CCCI    ", " CII     ", "  N      ", " N       ", "M        ",
                'I', ModItems.infinity_ingot.copy(),
                'C', ModItems.infinity_catalyst.copy(),
                'N', ModItems.neutronium_ingot.copy(),
                'M', new ItemStack(ModBlocks.resource, 1, 2));
        table("infinity_large_hamburger", own("infinity_large_hamburger"),
                "  NNNNN  ", " NBBBBBN ", "  NFPFN  ", " N.CSC.N ", " N_.M._N ", " N.CSC.N ", "  NFPFN  ", " NBBBBBN ", "  NNNNN  ",
                'N', ModItems.neutron_pile.copy(),
                'B', own("neutronium_bread"),
                'F', ModItems.starfuel.copy(),
                'P', own("diamond_lattice_potato"),
                'C', own("crystal_cabbage_leaf"),
                '.', own("cosmic_beef_cooked"),
                '_', new ItemStack(Items.BLAZE_ROD),
                'M', new ItemStack(ModItems.cosmic_meatballs),
                'S', own("blaze_tomato_sauce"));
        table("infinity_taco", own("infinity_taco"),
                "    NN   ", "   NBBN  ", "  NBSC.N ", " NBP.SCBN", "NBS.M.SBN", "NBCS.PBN ", " N.CSBN  ", "  NBBN   ", "   NN    ",
                'N', ModItems.neutron_pile.copy(),
                'B', own("neutronium_bread"),
                'P', own("diamond_lattice_potato"),
                'C', own("crystal_cabbage_leaf"),
                '.', own("cosmic_beef_cooked"),
                'M', new ItemStack(ModItems.cosmic_meatballs),
                'S', own("blaze_tomato_sauce"));
        table("neutronium_bowl", own("neutronium_bowl"),
                "         ", "         ", "         ", "         ", "         ", "N       N", "N       N", " NN   NN ", "   NNN   ",
                'N', ModItems.neutronium_ingot.copy());
        table("neutronium_bread", own("neutronium_bread", 10),
                "         ", "     NN  ", "    NNBN ", "   NNBNN ", "  NNBNN  ", " NNBNN   ", " NBNN    ", "  NN     ", "         ",
                'N', own("neutronium_wheat_dough"),
                'B', new ItemStack(Items.BREAD));
        shapelessTable("neutronium_bread_direct", own("neutronium_bread"), own("neutronium_wheat"), 27);
        table("neutronium_knife", own("neutronium_knife"),
                "      IIB", "    IIIB ", "   IIIB  ", "  IIIB   ", " IIIB    ", " IIB     ", "  F      ", " F       ", "P        ",
                'I', ModItems.neutronium_ingot.copy(),
                'B', new ItemStack(ModBlocks.resource, 1, 0),
                'F', ModItems.starfuel.copy(),
                'P', new ItemStack(ModItems.endest_pearl));
        table("neutronium_pot", own("neutronium_pot"),
                "         ", "N       N", " N     N ", "N       N", "N       N", "N       N", "N       N", " NNNNNNN ", "  N   N  ",
                'N', ModItems.neutronium_ingot.copy());
        table("neutronium_wheat_dough", own("neutronium_wheat_dough", 12),
                "       ", "   N   ", "  NNN  ", " NNDNN ", "  NNN  ", "   N   ", "       ",
                'N', own("neutronium_wheat"),
                'D', ModItems.diamond_lattice.copy());
        table("neutronium_wheat_seeds", own("neutronium_wheat_seeds"),
                "D     D", "  DDD  ", " DNIND ", " DISID ", " DNIND ", "  DDD  ", "D     D",
                'D', ModItems.neutron_pile.copy(),
                'N', ModItems.neutron_nugget.copy(),
                'I', ModItems.neutronium_ingot.copy(),
                'S', new ItemStack(Items.WHEAT_SEEDS));
        table("record_fragment_cookie", own("record_fragment_cookie"),
                "         ", "         ", "         ", "   WWW   ", "  WWFWW  ", "   WWW   ", "         ", "         ", "         ",
                'W', own("neutronium_wheat"),
                'F', ModItems.record_fragment.copy());
        table("star_pie_crust", own("star_pie_crust"),
                "         ", "         ", "         ", "         ", " SW M WS ", " SSWWWSS ", "  SSSSS  ", "         ", "         ",
                'S', own("neutronium_wheat"),
                'W', ModItems.starfuel.copy(),
                'M', new ItemStack(Items.MILK_BUCKET));
    }

    private static void cooking() {
        pot(own("blaze_tomato_sauce"), own("neutronium_bowl"), 1.0F,
                own("blaze_tomato"),
                own("blaze_tomato"),
                own("blaze_tomato"),
                own("blaze_tomato"),
                new ItemStack(Items.BLAZE_ROD),
                new ItemStack(Items.BLAZE_ROD),
                new ItemStack(Items.BLAZE_ROD),
                new ItemStack(Items.BLAZE_ROD));
        pot(own("endest_pie"), ItemStack.EMPTY, 2.0F,
                own("star_pie_crust"),
                new ItemStack(Items.SUGAR),
                own("endest_egg"),
                new ItemStack(Items.MILK_BUCKET),
                new ItemStack(Items.MILK_BUCKET),
                new ItemStack(Items.SUGAR),
                ModItems.starfuel.copy());
        pot(own("furious_cocktail"), new ItemStack(Items.GLASS_BOTTLE), 0.0F,
                new ItemStack(Items.ENDER_EYE),
                new ItemStack(Items.GHAST_TEAR),
                new ItemStack(Items.SUGAR),
                new ItemStack(Items.SUGAR),
                new ItemStack(Items.MAGMA_CREAM),
                new ItemStack(Items.SPIDER_EYE),
                new ItemStack(Items.GOLDEN_CARROT),
                new ItemStack(Items.GOLDEN_CARROT),
                new ItemStack(Items.FERMENTED_SPIDER_EYE),
                new ItemStack(Items.FERMENTED_SPIDER_EYE),
                new ItemStack(Items.FERMENTED_SPIDER_EYE),
                new ItemStack(Items.BLAZE_POWDER),
                new ItemStack(Items.RABBIT_FOOT),
                new ItemStack(Items.FISH, 1, 3),
                new ItemStack(Items.WATER_BUCKET),
                new ItemStack(Blocks.STONE),
                new ItemStack(Blocks.SLIME_BLOCK),
                new ItemStack(Blocks.WEB),
                new ItemStack(Items.BLAZE_ROD),
                ModItems.record_fragment.copy());
        pot(own("how_did_we_get_here"), new ItemStack(Items.GLASS_BOTTLE), 1.0F,
                new ItemStack(Items.FISH, 1, 3),
                new ItemStack(Items.GOLDEN_APPLE),
                new ItemStack(Items.IRON_AXE),
                new ItemStack(Items.BOW),
                new ItemStack(Items.EMERALD),
                new ItemStack(Blocks.SEA_LANTERN),
                new ItemStack(Blocks.BEACON),
                new ItemStack(Items.SPECTRAL_ARROW),
                new ItemStack(Items.SKULL, 1, 1),
                new ItemStack(Items.MUSHROOM_STEW),
                new ItemStack(Blocks.RED_FLOWER, 1, 3),
                new ItemStack(Blocks.SPONGE, 1, 1),
                new ItemStack(Blocks.NOTEBLOCK),
                new ItemStack(Items.SHULKER_SHELL),
                new ItemStack(Items.FISH),
                own("furious_cocktail"),
                ModItems.neutron_nugget.copy(),
                new ItemStack(ModItems.endest_pearl));
        pot(own("infinity_flowers_tea"), new ItemStack(Items.GLASS_BOTTLE), 0.0F,
                new ItemStack(Blocks.YELLOW_FLOWER, 1, 0),
                new ItemStack(Blocks.RED_FLOWER, 1, 0),
                new ItemStack(Blocks.RED_FLOWER, 1, 1),
                new ItemStack(Blocks.RED_FLOWER, 1, 2),
                new ItemStack(Blocks.RED_FLOWER, 1, 3),
                new ItemStack(Blocks.RED_FLOWER, 1, 4),
                new ItemStack(Blocks.RED_FLOWER, 1, 5),
                new ItemStack(Blocks.RED_FLOWER, 1, 6),
                new ItemStack(Blocks.RED_FLOWER, 1, 7),
                new ItemStack(Blocks.RED_FLOWER, 1, 8),
                new ItemStack(Blocks.WATERLILY),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 3),
                new ItemStack(Blocks.CHORUS_FLOWER),
                new ItemStack(Items.SKULL, 1, 1),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 2),
                new ItemStack(Blocks.VINE),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 0),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 1),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 4),
                new ItemStack(Blocks.DOUBLE_PLANT, 1, 5),
                new ItemStack(Blocks.CACTUS),
                new ItemStack(Blocks.RED_MUSHROOM),
                fd("rice_panicle"),
                ModItems.neutron_nugget.copy());
        pot(own("infinity_fries"), own("neutronium_bowl"), 0.0F,
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                own("diamond_lattice_fries"),
                ModItems.neutron_nugget.copy());
        pot(own("infinity_milk"), new ItemStack(Items.GLASS_BOTTLE), 2.0F,
                new ItemStack(Items.SUGAR),
                new ItemStack(Items.MILK_BUCKET),
                ModItems.neutronium_gear.copy(),
                ModItems.neutron_pile.copy());
        pot(own("infinity_salad"), own("neutronium_bowl"), 0.0F,
                own("blaze_tomato"),
                own("crystal_cabbage_leaf"),
                own("diamond_lattice_fries"),
                own("crystal_cabbage"),
                own("diamond_lattice_potato"),
                own("neutronium_wheat"),
                own("blaze_tomato_sauce"),
                ModItems.neutron_nugget.copy());
        pot(own("mobs_stew"), own("neutronium_pot"), 0.0F,
                new ItemStack(Items.ROTTEN_FLESH),
                new ItemStack(Items.SPIDER_EYE),
                new ItemStack(Items.BONE),
                new ItemStack(Items.STRING),
                new ItemStack(Items.SLIME_BALL),
                new ItemStack(Items.PRISMARINE_SHARD),
                new ItemStack(Items.PRISMARINE_CRYSTALS),
                new ItemStack(Items.GUNPOWDER),
                new ItemStack(Items.ENDER_PEARL),
                new ItemStack(Items.REDSTONE),
                new ItemStack(Items.GLOWSTONE_DUST),
                new ItemStack(Items.STICK),
                new ItemStack(Items.GLASS_BOTTLE),
                new ItemStack(Items.SHULKER_SHELL),
                new ItemStack(Items.BLAZE_ROD),
                new ItemStack(Items.TOTEM_OF_UNDYING),
                new ItemStack(Items.BOW),
                new ItemStack(Items.IRON_AXE),
                new ItemStack(Items.GOLDEN_SWORD),
                new ItemStack(Items.MAGMA_CREAM),
                new ItemStack(Items.GHAST_TEAR),
                new ItemStack(Items.ENDER_EYE),
                new ItemStack(Items.NETHER_STAR),
                new ItemStack(Items.DRAGON_BREATH),
                new ItemStack(Blocks.DRAGON_EGG),
                new ItemStack(Blocks.SOUL_SAND),
                new ItemStack(Blocks.SPONGE, 1, 1),
                ModItems.neutron_nugget.copy());
        pot(own("star_pie"), ItemStack.EMPTY, 2.0F,
                own("star_pie_crust"),
                new ItemStack(Items.SUGAR),
                new ItemStack(Items.EGG),
                new ItemStack(Items.MILK_BUCKET),
                new ItemStack(Items.MILK_BUCKET),
                new ItemStack(Items.SUGAR),
                ModItems.starfuel.copy());
        pot(own("ultimate_gourmet_stew"), own("neutronium_pot"), 0.0F,
                anySingularity(),
                new ItemStack(ModItems.cosmic_meatballs),
                anySingularity(),
                new ItemStack(ModItems.ultimate_stew),
                anySingularity(),
                ModItems.neutron_nugget.copy());
    }

    private static void crafting() {
        shaped("blaze_tomato_crate", own("blaze_tomato_crate"), "###", "###", "###", '#', own("blaze_tomato"));
        shapeless("blaze_tomato_from_crate", own("blaze_tomato", 9), own("blaze_tomato_crate"));
        shaped("crystal_cabbage_crate", own("crystal_cabbage_crate"), "###", "###", "###", '#', own("crystal_cabbage"));
        shapeless("crystal_cabbage_from_crate", own("crystal_cabbage", 9), own("crystal_cabbage_crate"));
        shaped("diamond_lattice_potato_crate", own("diamond_lattice_potato_crate"), "###", "###", "###", '#', own("diamond_lattice_potato"));
        shapeless("diamond_lattice_potato_from_crate", own("diamond_lattice_potato", 9), own("diamond_lattice_potato_crate"));
        shaped("neutronium_hay_bale", own("neutronium_hay_bale"), "###", "###", "###", '#', own("neutronium_wheat"));
        shapeless("neutronium_wheat_from_hay_bale", own("neutronium_wheat", 9), own("neutronium_hay_bale"));
    }

    private static void upgrades() {
        table("extreme_cooking_pot", own("extreme_cooking_pot"),
                "SGS", "GPG", "STS",
                'S', ModItems.starfuel.copy(),
                'G', ModItems.neutronium_gear.copy(),
                'P', fd("cooking_pot"),
                'T', new ItemStack(ModBlocks.extremeCraftingTable));
        table("infinity_basket", own("infinity_basket"),
                "NGN", "IBI", "NGN",
                'N', new ItemStack(ModBlocks.resource, 1, 0),
                'G', ModItems.neutronium_gear.copy(),
                'I', new ItemStack(ModBlocks.resource, 1, 1),
                'B', fd("basket"));
        table("infinity_cabinet", own("infinity_cabinet"),
                "NGN", "ICI", "NGN",
                'N', new ItemStack(ModBlocks.resource, 1, 0),
                'G', ModItems.neutronium_gear.copy(),
                'I', new ItemStack(ModBlocks.resource, 1, 1),
                'C', cabinets());
        table("slice_of_endless_cake", own("slice_of_endless_cake", 7),
                "CCC", "CNC", "CCC",
                'C', new ItemStack(Items.CAKE),
                'N', ModItems.neutron_pile.copy());
    }

    private static void cutting() {
        ItemStack knife = null;
        cut("cosmic_beef", new ItemStack(ModItems.cosmic_meatballs), new ItemStack(ModItems.infinity_pickaxe),
                own("cosmic_beef", 4));
        cut("crystal_cabbage_leaf", own("crystal_cabbage"), knife, own("crystal_cabbage_leaf", 2));
        cut("diamond_lattice_fries", own("diamond_lattice_potato"), knife, own("diamond_lattice_fries", 2));
        cut("slice_of_star_pie", own("star_pie"), knife, own("slice_of_star_pie", 4));
        cut("slice_of_endest_pie", own("endest_pie"), knife, own("slice_of_endest_pie", 4));
    }
    private static void extracting() {
        FDExtractorRecipes.add(FDContent.tomato, own("blaze_tomato_seeds"), new ItemStack(Items.BLAZE_ROD));
        FDExtractorRecipes.add(FDContent.cabbage, own("crystal_cabbage_seeds"), ModItems.crystal_matrix_ingot.copy());
        FDExtractorRecipes.add(FDContent.potato, ModItems.diamond_lattice.copy());
        FDExtractorRecipes.add(FDContent.wheat, own("neutronium_wheat_seeds"), ModItems.neutron_nugget.copy());
    }
    private static void heating() {
        GameRegistry.addSmelting(FDContent.endestEgg, own("endest_fried_egg"), 0.5F);
        campfire("endest_fried_egg", "endest_egg", own("endest_fried_egg"), 600);
        campfire("cosmic_beef_cooked", "cosmic_beef", own("cosmic_beef_cooked"), 600);
    }
    private static void campfire(String name, String input, ItemStack output, int time) {
        CampfireCookingRecipeManager.registerScriptRecipe("avaritia:" + name, new String[] {"avaritia:" + input},
                output, time);
    }
    private static void cut(String name, ItemStack input, ItemStack tool, ItemStack output) {
        CuttingBoardRecipeApi.registerRecipe("avaritia:" + name, input, tool, output, 1.0F);
    }
    private static void table(String name, ItemStack output, Object... recipe) {
        ExtremeCraftingManager.addRecipe("fd_" + name, output, centered(recipe));
    }


    private static Object[] centered(Object[] recipe) {
        int rows = 0;
        while (rows < recipe.length && recipe[rows] instanceof String) {
            rows++;
        }
        int top = rows, bottom = -1, left = 9, right = -1;
        for (int y = 0; y < rows; y++) {
            String row = (String) recipe[y];
            for (int x = 0; x < row.length(); x++) {
                if (row.charAt(x) != ' ') {
                    top = Math.min(top, y);
                    bottom = y;
                    left = Math.min(left, x);
                    right = Math.max(right, x);
                }
            }
        }
        int offsetX = (9 - (right - left + 1)) / 2;
        int offsetY = (9 - (bottom - top + 1)) / 2;
        char[][] grid = new char[9][9];
        for (char[] line : grid) {
            Arrays.fill(line, ' ');
        }
        for (int y = top; y <= bottom; y++) {
            String row = (String) recipe[y];
            for (int x = left; x < row.length() && x <= right; x++) {
                grid[y - top + offsetY][x - left + offsetX] = row.charAt(x);
            }
        }
        List<Object> result = new ArrayList<>();
        for (char[] line : grid) {
            result.add(new String(line));
        }
        result.addAll(Arrays.asList(recipe).subList(rows, recipe.length));
        return result.toArray();
    }
    private static void shapelessTable(String name, ItemStack output, ItemStack input, int count) {
        NonNullList<Ingredient> ingredients = NonNullList.create();
        for (int i = 0; i < count; i++) {
            ingredients.add(Ingredient.fromStacks(input));
        }
        ResourceLocation id = new ResourceLocation("avaritia", "fd_" + name);
        AvaritiaRecipeManager.EXTREME_RECIPES.put(id,
                new ExtremeShapelessRecipe(ingredients, output).setRegistryName(id));
    }
    private static void pot(ItemStack output, ItemStack container, float experience, Object... inputs) {
        List<Ingredient> ingredients = new ArrayList<>();
        for (Object input : inputs) {
            ingredients.add(input instanceof Ingredient ? (Ingredient) input : Ingredient.fromStacks((ItemStack) input));
        }
        FDPotRecipes.add(output, container, experience, ingredients);
    }
    private static void shaped(String name, ItemStack output, Object... recipe) {
        GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", "fd_" + name), null, output, recipe);
    }
    private static void shapeless(String name, ItemStack output, ItemStack input) {
        GameRegistry.addShapelessRecipe(new ResourceLocation("avaritia", "fd_" + name), null, output,
                Ingredient.fromStacks(input));
    }
    private static ItemStack own(String name) {
        return own(name, 1);
    }
    private static ItemStack own(String name, int count) {
        return stack("avaritia", name, count);
    }
    private static ItemStack fd(String name) {
        return stack("farmersdelight", name, 1);
    }
    private static ItemStack stack(String namespace, String name, int count) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation(namespace, name));
        if (item == null) {
            throw new IllegalStateException("Missing item " + namespace + ":" + name);
        }
        return new ItemStack(item, count);
    }
    private static Ingredient anySingularity() {
        return Ingredient.fromStacks(
                new ItemStack(ModItems.singularity, 1, OreDictionary.WILDCARD_VALUE),
                new ItemStack(ModItems.custom_singularity, 1, OreDictionary.WILDCARD_VALUE));
    }
    private static Ingredient cabinets() {
        List<ItemStack> stacks = new ArrayList<>();
        for (Item item : ForgeRegistries.ITEMS) {
            ResourceLocation id = item.getRegistryName();
            if (id != null && id.getNamespace().equals("farmersdelight") && id.getPath().endsWith("_cabinet")) {
                stacks.add(new ItemStack(item));
            }
        }
        return Ingredient.fromStacks(stacks.toArray(new ItemStack[0]));
    }
}
