package morph.avaritia.compat.farmersdelight.block;

import java.util.Random;
import morph.avaritia.compat.farmersdelight.FDContent;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class BlockBlazeTomatoBud extends BlockBush implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 4);
    public BlockBlazeTomatoBud() {
        setTickRandomly(true);
        setSoundType(SoundType.PLANT);
        setDefaultState(blockState.getBaseState().withProperty(AGE, 0));
    }
    @Override
    protected boolean canSustainBush(IBlockState state) {
        return state.getBlock() == Blocks.FARMLAND
                || state.getBlock().getRegistryName() != null
                && state.getBlock().getRegistryName().toString().equals("farmersdelight:rich_soil_farmland");
    }
    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
        super.updateTick(world, pos, state, rand);
        if (world.getBlockState(pos).getBlock() == this && world.getLightFromNeighbors(pos.up()) >= 9
                && rand.nextInt(6) == 0) {
            advance(world, pos, state, 1);
        }
    }
    private void advance(World world, BlockPos pos, IBlockState state, int amount) {
        int age = state.getValue(AGE) + amount;
        if (age <= 4) {
            world.setBlockState(pos, state.withProperty(AGE, age), 2);
        } else {
            world.setBlockState(pos, FDContent.tomatoVine.getDefaultState()
                    .withProperty(BlockBlazeTomato.AGE, Math.min(3, age - 5)), 2);
        }
    }
    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return new AxisAlignedBB(0.125, 0, 0.125, 0.875, 0.25 + state.getValue(AGE) * 0.18, 0.875);
    }
    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return FDContent.tomatoSeeds;
    }
    @Override
    public net.minecraft.item.ItemStack getItem(World world, BlockPos pos, IBlockState state) {
        return new net.minecraft.item.ItemStack(FDContent.tomatoSeeds);
    }
    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return true;
    }
    @Override
    public boolean canUseBonemeal(World world, Random rand, BlockPos pos, IBlockState state) {
        return true;
    }
    @Override
    public void grow(World world, Random rand, BlockPos pos, IBlockState state) {
        advance(world, pos, state, 1 + rand.nextInt(4));
    }
    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(AGE, Math.min(4, meta));
    }
    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(AGE);
    }
    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, AGE);
    }
}
