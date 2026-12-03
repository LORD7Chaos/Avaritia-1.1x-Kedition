package morph.avaritia.item;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import morph.avaritia.Avaritia;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.init.AvaritiaTextures;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemInfinityCoal extends Item
        implements IModelRegister, IHaloRenderItem {

    public ItemInfinityCoal() {
        setRegistryName("avaritia", "infinity_coal");
        setTranslationKey("avaritia:infinity_coal");
        setCreativeTab(Avaritia.tab);
        setMaxStackSize(1);
    }

    @Override
    public boolean hasContainerItem(ItemStack stack) {
        return true;
    }

    @Override
    public ItemStack getContainerItem(ItemStack stack) {
        return new ItemStack(this);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawHalo(ItemStack stack) {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getHaloTexture(ItemStack stack) {
        return AvaritiaTextures.HALO;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloSize(ItemStack stack) {
        return 10;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloColour(ItemStack stack) {
        return 0xFF000000;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawPulse(ItemStack stack) {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelResourceLocation location =
                new ModelResourceLocation(
                        getRegistryName(), "inventory"
                );

        ModelLoader.setCustomModelResourceLocation(
                this, 0, location
        );

        IBakedModel model = new HaloRenderItem(
                TransformUtils.DEFAULT_ITEM,
                registry -> (IBakedModel) registry.getObject(location)
        );

        ModelRegistryHelper.register(location, model);
    }
}
