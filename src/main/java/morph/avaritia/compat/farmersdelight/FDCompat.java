package morph.avaritia.compat.farmersdelight;

import com.wdcftgg.farmersdelightlegacy.api.heat.HeatSourceApi;
import morph.avaritia.Avaritia;
import morph.avaritia.compat.farmersdelight.block.TileCropExtractor;
import morph.avaritia.compat.farmersdelight.block.TileExtremeCookingPot;
import morph.avaritia.compat.farmersdelight.block.TileExtremeStove;
import morph.avaritia.compat.farmersdelight.block.TileInfinityBasket;
import morph.avaritia.compat.farmersdelight.block.TileInfinityCabinet;
import morph.avaritia.compat.farmersdelight.item.EntityEndestEgg;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class FDCompat {
    public static final int GUI_COOKING_POT = 50;
    public static final int GUI_CROP_EXTRACTOR = 51;
    public static final int GUI_INFINITY_STORAGE = 52;

    private FDCompat() {
    }

    public static void preInit() {
        PotionFD.register();
        FDContent.register();
        tile(TileExtremeStove.class, "fd_extreme_stove");
        tile(TileExtremeCookingPot.class, "fd_extreme_cooking_pot");
        tile(TileCropExtractor.class, "fd_crop_extractor");
        tile(TileInfinityCabinet.class, "fd_infinity_cabinet");
        tile(TileInfinityBasket.class, "fd_infinity_basket");
        EntityRegistry.registerModEntity(new ResourceLocation("avaritia", "fd_endest_egg"), EntityEndestEgg.class,
                "avaritia.fd.endest_egg", 30, Avaritia.instance, 64, 10, true);
        MinecraftForge.EVENT_BUS.register(new FDEvents());
        HeatSourceApi.registerDirectHeatSourcePredicate("avaritia:mobs_stew",
                (world, pos, state) -> state.getBlock() == FDContent.mobsStewBlock);
    }

    public static void initRecipes() {
        FDRecipes.register();
    }
    private static void tile(Class<? extends TileEntity> type, String name) {
        GameRegistry.registerTileEntity(type, new ResourceLocation("avaritia", name));
    }
}
