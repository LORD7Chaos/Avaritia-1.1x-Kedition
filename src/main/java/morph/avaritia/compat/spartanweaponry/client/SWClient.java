package morph.avaritia.compat.spartanweaponry.client;

import codechicken.lib.model.ModelRegistryHelper;
import java.util.Map;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.compat.spartanweaponry.SWContent;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;

public final class SWClient {
    private SWClient() {
    }

    public static void preInit() {
        MinecraftForge.EVENT_BUS.register(new SWMasks());
        for (Map.Entry<String, Item> entry : SWContent.ITEMS.entrySet()) {
            Item item = entry.getValue();
            ModelResourceLocation location = new ModelResourceLocation("avaritia:sw/" + entry.getKey(), "inventory");
            ModelLoader.setCustomModelResourceLocation(item, 0, location);
            if (item instanceof ICosmicRenderItem) {
                SWCosmicRender render = new SWCosmicRender(registry -> {
                    IBakedModel model = (IBakedModel) registry.getObject(location);
                    SWMasks.MODELS.put(item, model);
                    return model;
                });
                ModelRegistryHelper.register(location, render);
            }
        }
    }
}
