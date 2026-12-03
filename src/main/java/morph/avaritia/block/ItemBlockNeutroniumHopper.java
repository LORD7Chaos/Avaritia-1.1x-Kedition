package morph.avaritia.block;

import codechicken.lib.model.ModelRegistryHelper;
import codechicken.lib.util.TransformUtils;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.client.render.item.HaloRenderItem;
import morph.avaritia.init.AvaritiaTextures;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemBlockNeutroniumHopper extends ItemBlock implements IHaloRenderItem, IModelRegister {
    public ItemBlockNeutroniumHopper(Block block) {
        super(block);
        setRegistryName(block.getRegistryName());
    }
    @SideOnly(Side.CLIENT) @Override public boolean shouldDrawHalo(ItemStack stack) { return true; }
    @SideOnly(Side.CLIENT) @Override public TextureAtlasSprite getHaloTexture(ItemStack stack) { return AvaritiaTextures.HALO_NOISE; }
    @SideOnly(Side.CLIENT) @Override public int getHaloSize(ItemStack stack) { return 8; }
    @SideOnly(Side.CLIENT) @Override public int getHaloColour(ItemStack stack) { return -1711276033; }
    @SideOnly(Side.CLIENT) @Override public boolean shouldDrawPulse(ItemStack stack) { return false; }
    @SideOnly(Side.CLIENT) @Override public void registerModels() {
        ModelResourceLocation location = new ModelResourceLocation(getRegistryName(), "inventory");
        ModelLoader.setCustomModelResourceLocation(this, 0, location);
        IBakedModel wrapped = new HaloRenderItem(TransformUtils.DEFAULT_ITEM, registry -> (IBakedModel) registry.getObject(location));
        ModelRegistryHelper.register(location, wrapped);
    }
}
