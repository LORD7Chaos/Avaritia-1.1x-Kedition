package morph.avaritia.compat.farmersdelight.block;

import java.util.Random;
import morph.avaritia.compat.farmersdelight.FDContent;
import morph.avaritia.compat.farmersdelight.FDFoodEffects;
import morph.avaritia.compat.farmersdelight.item.ItemFDStew;
import morph.avaritia.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockFDStew extends Block {
    private final FDFoodEffects.Effects effects;
    public BlockFDStew(FDFoodEffects.Effects effects) {
        super(Material.IRON);
        this.effects = effects;
        setSoundType(SoundType.METAL);
        setHardness(2.0F);
        setResistance(3.0F);
    }
    @Override
    @net.minecraftforge.fml.relauncher.SideOnly(net.minecraftforge.fml.relauncher.Side.CLIENT)
    public net.minecraft.util.BlockRenderLayer getRenderLayer() {
        return net.minecraft.util.BlockRenderLayer.CUTOUT;
    }
    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand,
                                    EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (!world.isRemote) {
            if (effects != null) {
                player.getFoodStats().addStats(2, 0.2F);
                ItemFDStew.apply(player, effects.entries());
            }
            world.playSound(null, pos, SoundEvents.ENTITY_GENERIC_EAT, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        return true;
    }
    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return this == FDContent.ultimateStewBlock ? ModItems.ultimate_stew : Item.getItemFromBlock(this);
    }
    @Override
    public ItemStack getItem(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(getItemDropped(state, world.rand, 0));
    }
    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return new AxisAlignedBB(0.0625, 0, 0.0625, 0.9375, 0.8125, 0.9375);
    }
    @Override
    public boolean isFullCube(IBlockState state) {
        return false;
    }
    @Override
    public boolean isOpaqueCube(IBlockState state) {
        return false;
    }
}
