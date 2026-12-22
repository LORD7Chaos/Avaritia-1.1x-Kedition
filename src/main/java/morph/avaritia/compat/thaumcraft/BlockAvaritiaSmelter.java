package morph.avaritia.compat.thaumcraft;

import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.compat.CompatTabs;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thaumcraft.common.blocks.essentia.BlockSmelter;

public class BlockAvaritiaSmelter extends BlockSmelter implements IModelRegister {
    public final SmelterTier tier;

    public BlockAvaritiaSmelter(SmelterTier tier) {
        super(tier.material + "_smelter");
        this.tier = tier;
        ReflectionHelper.setPrivateValue(IForgeRegistryEntry.Impl.class, this, null, "registryName");
        setRegistryName(new ResourceLocation("avaritia", tier.material + "_smelter"));
        setTranslationKey("avaritia." + tier.material + "_smelter");
        setCreativeTab(CompatTabs.THAUMCRAFT);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileAvaritiaSmelter();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0,
                new ModelResourceLocation(getRegistryName(), "inventory"));
    }
}
