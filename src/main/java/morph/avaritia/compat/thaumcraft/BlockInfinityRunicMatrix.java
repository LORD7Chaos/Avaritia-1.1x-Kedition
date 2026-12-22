package morph.avaritia.compat.thaumcraft;

import morph.avaritia.compat.CompatTabs;
import morph.avaritia.api.registration.IModelRegister;
import net.minecraft.block.BlockContainer;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class BlockInfinityRunicMatrix extends BlockContainer implements IModelRegister {
    public BlockInfinityRunicMatrix() {
        super(Material.ROCK);
        setRegistryName("avaritia", "infinity_runic_matrix");
        setTranslationKey("avaritia.infinity_runic_matrix");
        setCreativeTab(CompatTabs.THAUMCRAFT);
        setHardness(2.0F);
        setResistance(20.0F);
        setSoundType(SoundType.STONE);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileInfinityRunicMatrix();
    }

    @Override
    public boolean isOpaqueCube(IBlockState state) { return false; }

    @Override
    public boolean isFullCube(IBlockState state) { return false; }

    @Override
    public BlockFaceShape getBlockFaceShape(IBlockAccess world, IBlockState state, BlockPos pos, EnumFacing side) {
        return BlockFaceShape.UNDEFINED;
    }

    @Override
    public EnumBlockRenderType getRenderType(IBlockState state) { return EnumBlockRenderType.INVISIBLE; }

    @Override
    public boolean canHarvestBlock(IBlockAccess world, BlockPos pos, net.minecraft.entity.player.EntityPlayer player) { return true; }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0,
            new ModelResourceLocation(getRegistryName(), "inventory"));
    }
}
