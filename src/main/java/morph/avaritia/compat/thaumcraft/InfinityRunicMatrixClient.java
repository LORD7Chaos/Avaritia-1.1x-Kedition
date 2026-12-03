package morph.avaritia.compat.thaumcraft;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.renderers.tile.TileInfusionMatrixRenderer;
import thaumcraft.common.tiles.crafting.TileInfusionMatrix;

@SideOnly(Side.CLIENT)
public final class InfinityRunicMatrixClient {
    private InfinityRunicMatrixClient() {}

    public static void init() {
        ClientRegistry.bindTileEntitySpecialRenderer(TileInfinityRunicMatrix.class, new Renderer());
    }

    private static class Renderer extends TileInfusionMatrixRenderer {
        private static final int[] FRAMES = {0,0,0,1,1,1,2,2,2,3,3,4,4,5,6,7,8,7,6,5,4,4,3,3,2,2,2,1,1,1};
        private static final ResourceLocation[][] TEXTURES = new ResourceLocation[3][9];
        static {
            String[] names = {"normal", "ancient", "eldritch"};
            for (int i = 0; i < names.length; i++) {
                for (int f = 0; f < 9; f++) {
                    TEXTURES[i][f] = new ResourceLocation("avaritia", "textures/blocks/infinity_runic_matrix/" + names[i] + "_" + f + ".png");
                }
            }
        }
        private int frame;

        @Override
        public void render(TileInfusionMatrix tile, double x, double y, double z, float partialTicks, int destroyStage, float alpha) {
            frame = tile.getWorld() == null ? 0 : FRAMES[(int)(tile.getWorld().getTotalWorldTime() % FRAMES.length)];
            super.render(tile, x, y, z, partialTicks, destroyStage, alpha);
        }

        @Override
        protected void bindTexture(ResourceLocation texture) {
            if ("thaumcraft".equals(texture.getNamespace())) {
                String path = texture.getPath();
                if ("textures/blocks/infuser_normal.png".equals(path)) texture = TEXTURES[0][frame];
                else if ("textures/blocks/infuser_ancient.png".equals(path)) texture = TEXTURES[1][frame];
                else if ("textures/blocks/infuser_eldritch.png".equals(path)) texture = TEXTURES[2][frame];
            }
            super.bindTexture(texture);
        }
    }
}
