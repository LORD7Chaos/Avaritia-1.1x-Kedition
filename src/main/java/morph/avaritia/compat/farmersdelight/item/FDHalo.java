package morph.avaritia.compat.farmersdelight.item;

import java.util.HashMap;
import java.util.Map;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.init.AvaritiaTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface FDHalo extends IHaloRenderItem {
    final class Spec {
        final boolean noise;
        final int colour;
        final int size;
        final boolean pulse;

        private Spec(boolean noise, int colour, int size, boolean pulse) {
            this.noise = noise;
            this.colour = colour;
            this.size = size;
            this.pulse = pulse;
        }
    }

    Map<Item, Spec> SPECS = new HashMap<>();

    static void cosmic(Item item, int size, boolean pulse) {
        SPECS.put(item, new Spec(false, 0xFF000000, size, pulse));
    }
    static void neutronium(Item item) {
        SPECS.put(item, new Spec(true, 0x99FFFFFF, 6, false));
    }

    @SideOnly(Side.CLIENT)
    @Override
    default boolean shouldDrawHalo(ItemStack stack) {
        return SPECS.containsKey(stack.getItem());
    }

    @SideOnly(Side.CLIENT)
    @Override
    default TextureAtlasSprite getHaloTexture(ItemStack stack) {
        Spec spec = SPECS.get(stack.getItem());
        return spec != null && spec.noise ? AvaritiaTextures.HALO_NOISE : AvaritiaTextures.HALO;
    }

    @SideOnly(Side.CLIENT)
    @Override
    default int getHaloColour(ItemStack stack) {
        Spec spec = SPECS.get(stack.getItem());
        return spec == null ? 0 : spec.colour;
    }

    @SideOnly(Side.CLIENT)
    @Override
    default int getHaloSize(ItemStack stack) {
        Spec spec = SPECS.get(stack.getItem());
        return spec == null ? 0 : spec.size;
    }

    @SideOnly(Side.CLIENT)
    @Override
    default boolean shouldDrawPulse(ItemStack stack) {
        Spec spec = SPECS.get(stack.getItem());
        return spec != null && spec.pulse;
    }
}
