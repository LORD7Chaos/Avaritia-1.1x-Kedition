package morph.avaritia.compat.spartanweaponry;

import morph.avaritia.init.ModItems;

public final class SWCompat {
    private SWCompat() {
    }
    public static void preInit() {
        SWContent.register();
        net.minecraftforge.common.MinecraftForge.EVENT_BUS.register(new SWArrowHandler());
    }
    public static void initRecipes() {
        SWContent.crystal.getMaterial().setRepairItem(ModItems.crystal_matrix_ingot);
        SWContent.neutronium.getMaterial().setRepairItem(ModItems.neutronium_ingot);
        SWContent.infinity.getMaterial().setRepairItem(ModItems.infinity_ingot);
        SWRecipes.register();
    }
}
