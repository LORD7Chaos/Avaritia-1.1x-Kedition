package morph.avaritia.compat.farmersdelight.client;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.compat.farmersdelight.FDContent;
import morph.avaritia.compat.farmersdelight.item.FDHalo;
import morph.avaritia.compat.farmersdelight.block.TileInfinityBasket;
import morph.avaritia.compat.farmersdelight.block.TileInfinityCabinet;
import morph.avaritia.compat.farmersdelight.item.EntityEndestEgg;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public final class FDClient {
    private FDClient() {
    }

    public static void preInit() {
        halos();
        for (Item item : FDContent.ITEMS) {
            ModelResourceLocation location =
                    new ModelResourceLocation("avaritia:fd/" + item.getRegistryName().getPath(), "inventory");
            ModelLoader.setCustomModelResourceLocation(item, 0, location);
            if (FDHalo.SPECS.containsKey(item)) {
                ModelRegistryHelper.register(location, new HaloRenderItem(
                        item == FDContent.neutroniumKnife ? TransformUtils.DEFAULT_TOOL : TransformUtils.DEFAULT_ITEM,
                        registry -> (IBakedModel) registry.getObject(location)));
            }
        }
        RenderingRegistry.registerEntityRenderingHandler(EntityEndestEgg.class, manager ->
                new RenderSnowball<>(manager, FDContent.endestEgg, Minecraft.getMinecraft().getRenderItem()));
        ClientRegistry.bindTileEntitySpecialRenderer(TileInfinityCabinet.class, new Nothing<>());
        ClientRegistry.bindTileEntitySpecialRenderer(TileInfinityBasket.class, new Nothing<>());
    }
    private static void halos() {
        FDHalo.cosmic(FDContent.cosmicBeef, 6, false);
        FDHalo.cosmic(FDContent.cookedCosmicBeef, 6, false);
        FDHalo.cosmic(FDContent.endlessCakeSlice, 6, false);
        FDHalo.cosmic(FDContent.infinityTaco, 6, false);
        FDHalo.cosmic(FDContent.catalystCookie, 8, true);
        FDHalo.cosmic(FDContent.hamburger, 6, false);
        FDHalo.cosmic(FDContent.infinityApple, 6, false);
        FDHalo.cosmic(FDContent.howDidWeGetHere, 6, false);
        FDHalo.neutronium(FDContent.neutroniumKnife);
        FDHalo.neutronium(FDContent.wheat);
        FDHalo.neutronium(FDContent.wheatDough);
        FDHalo.neutronium(FDContent.bread);
        FDHalo.neutronium(FDContent.bowl);
        FDHalo.neutronium(FDContent.pot);
    }
    private static final class Nothing<T extends TileEntity> extends TileEntitySpecialRenderer<T> {
    }
}
