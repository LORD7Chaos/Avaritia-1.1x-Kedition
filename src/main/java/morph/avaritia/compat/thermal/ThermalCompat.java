package morph.avaritia.compat.thermal;

import java.util.ArrayList;
import java.util.List;
import morph.avaritia.compat.thermal.item.ItemThermalKit;
import morph.avaritia.handler.ConfigHandler;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.ExtremeCraftingManager;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class ThermalCompat {
    public static final List<Item> KITS = new ArrayList<>();
    public static final CreativeTabs TAB = new CreativeTabs("avaritia.thermal") {
        @Override
        public ItemStack createIcon() {
            return new ItemStack(KITS.get(ThermalTier.MAX - 1));
        }
    };
    private static final int RESONANT_UPGRADE = 3;
    private static final int RESONANT_CONVERSION = 35;
    private ThermalCompat() {
    }
    public static void preInit() {
        for (int tier = 1; tier <= ThermalTier.MAX; tier++) {
            register("thermal_upgrade_", tier, false);
        }
        if (ConfigHandler.thermalConversionKits) {
            for (int tier = 1; tier <= ThermalTier.MAX; tier++) {
                register("thermal_conversion_", tier, true);
            }
        }
        MinecraftForge.EVENT_BUS.register(new ThermalEvents());
    }
    private static void register(String prefix, int tier, boolean conversion) {
        String name = prefix + ThermalTier.name(tier);
        Item kit = new ItemThermalKit(tier, conversion).setRegistryName("avaritia", name)
                .setTranslationKey("avaritia." + name).setCreativeTab(TAB);
        KITS.add(kit);
        ModBlocks.registerItem(kit);
    }
    public static void initRecipes() {
        Item upgrade = ForgeRegistries.ITEMS.getValue(new ResourceLocation("thermalfoundation", "upgrade"));
        recipe(KITS.get(0), " I ", "IRI", "DGD",
                'I', ModItems.crystal_matrix_ingot, 'G', "gearEnderium", 'D', ModItems.diamond_lattice,
                'R', Ingredient.fromStacks(new ItemStack(upgrade, 1, RESONANT_UPGRADE),
                        new ItemStack(upgrade, 1, RESONANT_CONVERSION)));
        recipe(KITS.get(1), " I ", "IKI", "DGD",
                'I', ModItems.neutronium_ingot, 'K', KITS.get(0), 'G', ModItems.neutronium_gear,
                'D', ModItems.crystal_matrix_ingot);
        ExtremeCraftingManager.addRecipe("thermal_upgrade_infinity", new ItemStack(KITS.get(2)),
                "         ",
                "   III   ",
                "  INCNI  ",
                " INGXGNI ",
                " ICXKXCI ",
                " INGXGNI ",
                "  INCNI  ",
                "   III   ",
                "         ",
                'I', ModItems.infinity_ingot,
                'N', ModItems.neutronium_ingot,
                'C', ModItems.crystal_matrix_ingot,
                'G', ModItems.neutronium_gear,
                'X', ModItems.infinity_catalyst,
                'K', KITS.get(1));
        if (ConfigHandler.thermalConversionKits) {
            conversion(KITS.get(3), new ItemStack(upgrade, 1, RESONANT_CONVERSION), KITS.get(0));
            conversion(KITS.get(4), KITS.get(3), KITS.get(1));
            conversion(KITS.get(5), KITS.get(4), KITS.get(2));
        }
    }
    private static void conversion(Item result, Object previous, Item kit) {
        GameRegistry.addShapelessRecipe(new ResourceLocation("avaritia", result.getRegistryName().getPath()), null,
                new ItemStack(result), Ingredient.fromStacks(previous instanceof Item
                        ? new ItemStack((Item) previous) : (ItemStack) previous),
                Ingredient.fromItem(kit));
    }
    private static void recipe(Item result, Object... recipe) {
        GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", result.getRegistryName().getPath()), null,
                new ItemStack(result), recipe);
    }
}
