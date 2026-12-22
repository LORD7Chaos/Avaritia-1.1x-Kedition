package morph.avaritia.compat.farmersdelight.gui;

import javax.annotation.Nonnull;
import morph.avaritia.addons.block.chest.infinity.GuiInfinityChest;
import morph.avaritia.addons.block.chest.infinity.TileEntityInfinityChest;
import morph.avaritia.lib.common.WContainer;
import net.minecraft.util.ResourceLocation;

public class GuiInfinityStorage extends GuiInfinityChest {
    private static final ResourceLocation TEXTURE =
            new ResourceLocation("avaritia", "textures/gui/fd/infinity_cabinet.png");
    public GuiInfinityStorage(@Nonnull WContainer<TileEntityInfinityChest> container) {
        super(container, TEXTURE);
    }
}
