package morph.avaritia.compat.thaumcraft;

import net.minecraft.client.Minecraft;
import net.minecraft.item.Item;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.client.renderers.tile.TileJarRenderer;
import thaumcraft.common.tiles.essentia.TileJarFillable;

@SideOnly(Side.CLIENT)
public final class AvaritiaJarClient {
    private AvaritiaJarClient() {
    }

    public static void init() {
        ClientRegistry.bindTileEntitySpecialRenderer(TileAvaritiaJar.class, new Renderer());
        for (BlockAvaritiaJar jar : Lucrum.jars) {
            Minecraft.getMinecraft().getItemColors().registerItemColorHandler((stack, tintIndex) -> {
                AspectList aspects = ((ItemAvaritiaJar) stack.getItem()).getAspects(stack);
                return aspects != null && tintIndex == 1 ? aspects.getAspects()[0].getColor() : 0xFFFFFF;
            }, Item.getItemFromBlock(jar));
        }
    }

    private static final class Renderer extends TileJarRenderer {
        @Override
        public void renderLiquid(TileJarFillable jar, double x, double y, double z, float partialTicks) {
            int amount = jar.amount;
            jar.amount = Math.max(1, (int) ((long) amount * TileJarFillable.CAPACITY / ((TileAvaritiaJar) jar).capacity()));
            super.renderLiquid(jar, x, y, z, partialTicks);
            jar.amount = amount;
        }
    }
}
