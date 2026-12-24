package morph.avaritia.compat.enderio.item;

import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.init.ModItems;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemEnderIOTiered extends Item implements IHaloRenderItem {
    protected final EnderIOTier tier;

    public ItemEnderIOTiered(EnderIOTier tier) {
        this.tier = tier;
    }

    public boolean hasHalo() {
        return tier != EnderIOTier.CRYSTAL_MATRIX;
    }

    @Override
    public EnumRarity getRarity(ItemStack stack) {
        return tier == EnderIOTier.INFINITY ? ModItems.COSMIC_RARITY
                : tier == EnderIOTier.NEUTRONIUM ? EnumRarity.EPIC : EnumRarity.RARE;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawHalo(ItemStack stack) {
        return hasHalo();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getHaloTexture(ItemStack stack) {
        return tier == EnderIOTier.NEUTRONIUM ? AvaritiaTextures.HALO_NOISE : AvaritiaTextures.HALO;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloColour(ItemStack stack) {
        return tier == EnderIOTier.NEUTRONIUM ? 0x99FFFFFF : 0xFF000000;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloSize(ItemStack stack) {
        return tier == EnderIOTier.NEUTRONIUM ? 8 : 10;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawPulse(ItemStack stack) {
        return tier == EnderIOTier.INFINITY;
    }
}
