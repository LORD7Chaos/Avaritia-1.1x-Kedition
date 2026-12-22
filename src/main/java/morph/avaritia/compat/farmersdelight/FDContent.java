package morph.avaritia.compat.farmersdelight;

import java.util.ArrayList;
import java.util.List;
import morph.avaritia.compat.farmersdelight.block.*;
import morph.avaritia.compat.farmersdelight.item.*;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.util.EnumHelper;

public final class FDContent {
    public static final CreativeTabs TAB = new CreativeTabs("avaritia.fd") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(extremeStove);
        }
    };

    public static final List<Item> ITEMS = new ArrayList<>();
    private static final int LONG = 72000;
    public static Block extremeStove, extremeCookingPot, extremeSkillet, cropExtractor, infinityCabinet, infinityBasket;
    public static Block mobsStewBlock, gourmetStewBlock, ultimateStewBlock, starPie, endestPie;
    public static Block potatoCrop, cabbageCrop, wheatCrop, tomatoBud, tomatoVine;
    public static Block potatoCrate, tomatoCrate, cabbageCrate, wheatBale;
    public static Item blazeKnife, crystalKnife, neutroniumKnife, infinityKnife, skillet;
    public static Item tomatoSeeds, tomato, tomatoSauce, potato, fries, cabbageSeeds, cabbage, cabbageLeaf;
    public static Item wheatSeeds, wheat, wheatDough, bread, cosmicBeef, cookedCosmicBeef, endestEgg, friedEgg;
    public static Item starPieCrust, starPieSlice, endestPieSlice, sandwich, recordCookie, experienceJelly, endlessCakeSlice;
    public static Item infinityFries, infinitySalad, infinityTaco, catalystCookie, hamburger, infinityApple;
    public static Item mobsStew, gourmetStew, flowersTea, cocktail, howDidWeGetHere, infinityMilk, bowl, pot;
    private FDContent() {
    }
    static void register() {
        extremeStove = block(new BlockExtremeStove(), "extreme_stove");
        extremeCookingPot = block(new BlockExtremeCookingPot(), "extreme_cooking_pot");
        extremeSkillet = block(new BlockExtremeSkillet(), "extreme_skillet");
        cropExtractor = block(new BlockCropExtractor(), "crop_extractor");
        infinityCabinet = block(new BlockInfinityStorage.Cabinet(), "infinity_cabinet");
        infinityBasket = block(new BlockInfinityStorage.Basket(), "infinity_basket");
        mobsStewBlock = block(new BlockFDStew(FDFoodEffects.MOBS_STEW), "mobs_stew");
        gourmetStewBlock = block(new BlockFDStew(FDFoodEffects.GOURMET_STEW), "ultimate_gourmet_stew");
        ultimateStewBlock = block(new BlockFDStew(null), "ultimate_stew_block");
        starPie = block(new BlockExtremePie("slice_of_star_pie"), "star_pie");
        endestPie = block(new BlockExtremePie("slice_of_endest_pie"), "endest_pie");
        potatoCrop = block(new BlockFDCrops(() -> potato, () -> potato), "diamond_lattice_potatoes");
        cabbageCrop = block(new BlockFDCrops(() -> cabbageSeeds, () -> cabbage), "crystal_cabbages");
        wheatCrop = block(new BlockFDCrops(() -> wheatSeeds, () -> wheat), "neutronium_wheats");
        tomatoBud = block(new BlockBlazeTomatoBud(), "budding_blaze_tomatoes");
        tomatoVine = block(new BlockBlazeTomato(), "blaze_tomatoes");
        potatoCrate = block(new BlockDecor(Material.WOOD, SoundType.WOOD, 2.0F), "diamond_lattice_potato_crate");
        tomatoCrate = block(new BlockDecor(Material.WOOD, SoundType.WOOD, 2.0F), "blaze_tomato_crate");
        cabbageCrate = block(new BlockDecor(Material.WOOD, SoundType.WOOD, 2.0F), "crystal_cabbage_crate");
        wheatBale = block(new BlockDecor.Bale(), "neutronium_hay_bale");

        Item.ToolMaterial blaze = EnumHelper.addToolMaterial("AVARITIA_FD_BLAZE", 4, 7777, 13.0F, 8.0F, 20);
        Item.ToolMaterial crystal = EnumHelper.addToolMaterial("AVARITIA_FD_CRYSTAL", 5, 8888, 15.0F, 12.0F, 25);
        Item.ToolMaterial infinity = EnumHelper.addToolMaterial("AVARITIA_FD_INFINITY", 32, 9999, 9999.0F, 50.0F, 200);

        blazeKnife = item(new ItemFDKnife(blaze, EnumRarity.UNCOMMON, ItemFDKnife.Kind.PLAIN), "blaze_knife");
        crystalKnife = item(new ItemFDKnife(crystal, EnumRarity.EPIC, ItemFDKnife.Kind.PLAIN), "crystal_knife");
        neutroniumKnife = item(new ItemFDKnife(crystal, EnumRarity.EPIC, ItemFDKnife.Kind.NEUTRONIUM), "neutronium_knife");
        infinityKnife = item(new ItemFDKnife(infinity, ModItems.COSMIC_RARITY, ItemFDKnife.Kind.INFINITY), "infinity_knife");

        tomatoSeeds = item(new ItemFDSeeds(tomatoBud), "blaze_tomato_seeds");
        tomato = item(food(3, 1.0F), "blaze_tomato");
        tomatoSauce = item(food(10, 0.65F).drink().returns(() -> new ItemStack(bowl)).burns(), "blaze_tomato_sauce");
        potato = item((ItemSeedFood) new ItemSeedFood(3, 1.0F, potatoCrop, net.minecraft.init.Blocks.FARMLAND), "diamond_lattice_potato");
        fries = item(food(3, 1.0F), "diamond_lattice_fries");
        cabbageSeeds = item(new ItemFDSeeds(cabbageCrop), "crystal_cabbage_seeds");
        cabbage = item(food(3, 1.0F), "crystal_cabbage");
        cabbageLeaf = item(food(3, 1.0F), "crystal_cabbage_leaf");
        wheatSeeds = item(new ItemFDSeeds(wheatCrop).rarity(EnumRarity.EPIC), "neutronium_wheat_seeds");
        wheat = item(new ItemFDPlain(EnumRarity.EPIC), "neutronium_wheat");
        wheatDough = item(food(3, 1.0F).rarity(EnumRarity.EPIC), "neutronium_wheat_dough");
        bread = item(food(7, 0.525F, FDFoodEffects.BREAD).rarity(EnumRarity.EPIC), "neutronium_bread");
        cosmicBeef = item(food(12, 0.8F), "cosmic_beef");
        cookedCosmicBeef = item(food(15, 1.25F).rarity(EnumRarity.UNCOMMON), "cosmic_beef_cooked");
        endestEgg = item(new ItemEndestEgg(), "endest_egg");
        friedEgg = item(food(9, 0.75F).rarity(EnumRarity.EPIC), "endest_fried_egg");
        starPieCrust = item(food(10, 0.65F).rarity(EnumRarity.EPIC), "star_pie_crust");
        item(new ItemBlock(starPie).setMaxStackSize(1), "star_pie");
        starPieSlice = item(food(16, 0.7F, FDFoodEffects.STAR_PIE).rarity(ModItems.COSMIC_RARITY), "slice_of_star_pie");
        item(new ItemBlock(endestPie).setMaxStackSize(1), "endest_pie");
        endestPieSlice = item(food(16, 0.7F, FDFoodEffects.ENDEST_PIE).rarity(ModItems.COSMIC_RARITY), "slice_of_endest_pie");
        sandwich = item(food(15, 1.0F, FDFoodEffects.SANDWICH).rarity(EnumRarity.EPIC), "endest_egg_sandwich");
        recordCookie = item(new ItemFDSpecialFood(ItemFDSpecialFood.Kind.RECORD_COOKIE, 7, 0.525F), "record_fragment_cookie");
        experienceJelly = item(new ItemFDSpecialFood(ItemFDSpecialFood.Kind.EXPERIENCE_JELLY, 2, 0.525F,
                FDFoodEffects.JELLY).rarity(EnumRarity.UNCOMMON).alwaysEdible(), "experience_jelly");
        endlessCakeSlice = item(new ItemFDSpecialFood(ItemFDSpecialFood.Kind.CAKE_SLICE, 2, 0.1F)
                .rarity(EnumRarity.RARE), "slice_of_endless_cake");

        infinityFries = item(food(20, 0.7F, FDFoodEffects.FRIES).rarity(EnumRarity.EPIC)
                .returns(() -> new ItemStack(bowl)), "infinity_fries");
        infinitySalad = item(food(15, 0.775F, FDFoodEffects.SALAD).rarity(EnumRarity.EPIC)
                .returns(() -> new ItemStack(bowl)), "infinity_salad");
        infinityTaco = item(food(17, 10.0F, FDFoodEffects.TACO).rarity(ModItems.COSMIC_RARITY).reusable(), "infinity_taco");
        catalystCookie = item(new ItemFDSpecialFood(ItemFDSpecialFood.Kind.CATALYST_COOKIE, 20, 20.0F)
                .rarity(ModItems.COSMIC_RARITY).alwaysEdible().reusable(), "infinity_catalyst_cookie");
        hamburger = item(food(20, 20.0F, FDFoodEffects.HAMBURGER).rarity(ModItems.COSMIC_RARITY).reusable(),
                "infinity_large_hamburger");
        infinityApple = item(food(20, 1.0F, FDFoodEffects.APPLE).rarity(ModItems.COSMIC_RARITY).alwaysEdible()
                .reusable(), "infinity_apple");
        mobsStew = item(new ItemFDStew(mobsStewBlock, FDFoodEffects.MOBS_STEW), "mobs_stew");
        gourmetStew = item(new ItemFDStew(gourmetStewBlock, FDFoodEffects.GOURMET_STEW), "ultimate_gourmet_stew");
        flowersTea = item(food(15, 0.825F, FDFoodEffects.TEA).rarity(ModItems.COSMIC_RARITY).alwaysEdible().drink(),
                "infinity_flowers_tea");
        cocktail = item(food(0, 0.0F, FDFoodEffects.COCKTAIL).alwaysEdible().drink().single(), "furious_cocktail");
        howDidWeGetHere = item(food(0, 0.0F, FDFoodEffects.EVERYTHING).rarity(ModItems.COSMIC_RARITY).alwaysEdible()
                .drink().single(), "how_did_we_get_here");
        infinityMilk = item(new ItemFDSpecialFood(ItemFDSpecialFood.Kind.MILK, 0, 0.0F)
                .rarity(ModItems.COSMIC_RARITY).alwaysEdible().drink().reusable(), "infinity_milk");

        bowl = item(new ItemFDPlain(EnumRarity.COMMON), "neutronium_bowl");
        pot = item(new ItemFDPlain(EnumRarity.EPIC), "neutronium_pot");

        item(new ItemBlock(potatoCrate), "diamond_lattice_potato_crate");
        item(new ItemBlock(tomatoCrate), "blaze_tomato_crate");
        item(new ItemBlock(cabbageCrate), "crystal_cabbage_crate");
        item(new ItemBlock(wheatBale), "neutronium_hay_bale");
        item(new ItemBlock(cropExtractor), "crop_extractor");
        item(new ItemKeepNBT(infinityCabinet, ModItems.COSMIC_RARITY), "infinity_cabinet");
        item(new ItemKeepNBT(infinityBasket, ModItems.COSMIC_RARITY), "infinity_basket");
        item(new ItemBlock(extremeStove), "extreme_stove");
        item(new ItemKeepNBT(extremeCookingPot, EnumRarity.COMMON), "extreme_cooking_pot");
        skillet = item(new ItemFDSkillet(extremeSkillet), "extreme_skillet");
    }

    private static ItemFDFood food(int hunger, float saturation) {
        return new ItemFDFood(hunger, saturation);
    }

    private static ItemFDFood food(int hunger, float saturation, FDFoodEffects.Effects effects) {
        return new ItemFDFood(hunger, saturation, effects);
    }

    private static Block block(Block block, String name) {
        block.setRegistryName("avaritia", name);
        block.setTranslationKey("avaritia.fd." + name);
        block.setCreativeTab(TAB);
        return ModBlocks.registerBlock(block);
    }
    private static <T extends Item> T item(T item, String name) {
        item.setRegistryName("avaritia", name);
        item.setTranslationKey("avaritia.fd." + name);
        item.setCreativeTab(TAB);
        ITEMS.add(item);
        ModBlocks.registerItem(item);
        return item;
    }
}
