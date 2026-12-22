package morph.avaritia.compat.thermal.client;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.compat.thermal.ThermalCompat;
import morph.avaritia.compat.thermal.item.ItemThermalKit;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;

public final class ThermalClient {
    private ThermalClient() {
    }

    public static void preInit() {
        MinecraftForge.EVENT_BUS.register(new ThermalOverlays());
        for (Item kit : ThermalCompat.KITS) {
            ModelResourceLocation location = new ModelResourceLocation(kit.getRegistryName(), "inventory");
            ModelLoader.setCustomModelResourceLocation(kit, 0, location);
            if (((ItemThermalKit) kit).hasHalo()) {
                ModelRegistryHelper.register(location, new HaloRenderItem(TransformUtils.DEFAULT_ITEM,
                        registry -> (IBakedModel) registry.getObject(location)));
            }
        }
    }
}
