package morph.avaritia.compat.enderio.client;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import java.util.ArrayList;
import java.util.List;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.compat.enderio.EnderIOCompat;
import morph.avaritia.compat.enderio.item.ItemEnderIOTiered;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;

public final class EnderIOClient {
    private EnderIOClient() {
    }

    public static void preInit() {
        if (net.minecraftforge.fml.common.Loader.isModLoaded("enderioconduits")) {
            for (morph.avaritia.compat.enderio.conduit.ItemAvaritiaConduit conduit
                    : morph.avaritia.compat.enderio.conduit.AvaritiaConduits.ITEMS.values()) {
                for (morph.avaritia.compat.enderio.EnderIOTier tier : morph.avaritia.compat.enderio.EnderIOTier.values()) {
                    ModelLoader.setCustomModelResourceLocation(conduit, tier.ordinal(),
                            new ModelResourceLocation("avaritia:" + conduit.kind.id + "_" + tier.id, "inventory"));
                }
            }
        }
        List<ItemEnderIOTiered> items = new ArrayList<>(EnderIOCompat.BALLS);
        items.addAll(EnderIOCompat.CAPACITORS);
        for (ItemEnderIOTiered item : items) {
            ModelResourceLocation location = new ModelResourceLocation(item.getRegistryName(), "inventory");
            ModelLoader.setCustomModelResourceLocation(item, 0, location);
            if (item.hasHalo()) {
                ModelRegistryHelper.register(location, new HaloRenderItem(TransformUtils.DEFAULT_ITEM,
                        registry -> (IBakedModel) registry.getObject(location)));
            }
        }
    }
}
