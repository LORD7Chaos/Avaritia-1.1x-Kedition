package morph.avaritia.compat.farmersdelight.block;

import java.util.Random;
import morph.avaritia.compat.farmersdelight.FDContent;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyInteger;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class BlockBlazeTomato extends BlockBush implements IGrowable {
    public static final PropertyInteger AGE = PropertyInteger.create("age", 0, 3);
    public static final PropertyBool ROPELOGGED = PropertyBool.create("ropelogged");
    public BlockBlazeTomato() {
        setTickRandomly(true);
        setSoundType(SoundType.PLANT);
        setDefaultState(blockState.getBaseState().withProperty(AGE, 0).withProperty(ROPELOGGED, false));
    }
    private static Block rope() {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation("farmersdelight", "rope"));
    }
    @Override
    public boolean canBlockStay(World world, BlockPos pos, IBlockState state) {
        Block below = world.getBlockState(pos.down()).getBlock();
        return below == this || below == Blocks.FARMLAND || below.getRegistryName() != null
                && below.getRegistryName().toString().equals("farmersdelight:rich_soil_farmland");
    }
    @Override
    public boolean canPlaceBlockAt(World world, BlockPos pos) {
        return canBlockStay(world, pos, getDefaultState());
    }
    @Override
    protected void checkAndDropBlock(World world, BlockPos pos, IBlockState state) {
        if (!canBlockStay(world, pos, state)) {
            dropBlockAsItem(world, pos, state, 0);
            world.setBlockState(pos, state.getValue(ROPELOGGED) ? rope().getDefaultState()
                    : Blocks.AIR.getDefaultState(), 3);
        }
    }
    @Override
    public void updateTick(World world, BlockPos pos, IBlockState state, Random rand) {
        super.updateTick(world, pos, state, rand);
        IBlockState current = world.getBlockState(pos);
        if (current.getBlock() != this || world.getLightFromNeighbors(pos.up()) < 9 || rand.nextInt(6) != 0) {
            return;
        }
        if (current.getValue(AGE) < 3) {
            world.setBlockState(pos, current.withProperty(AGE, current.getValue(AGE) + 1), 2);
        }
        climb(world, pos);
    }
    private boolean canClimb(World world, BlockPos pos) {
        if (world.getBlockState(pos.up()).getBlock() != rope()) {
            return false;
        }
        int height = 1;
        while (world.getBlockState(pos.down(height)).getBlock() == this) {
            height++;
        }
        return height < 3;
    }
    private void climb(World world, BlockPos pos) {
        if (canClimb(world, pos)) {
            world.setBlockState(pos.up(), getDefaultState().withProperty(ROPELOGGED, true), 3);
        }
    }
    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand,
                                    EnumFacing facing, float hitX, float hitY, float hitZ) {
        if (state.getValue(AGE) < 3) {
            return false;
        }
        if (!world.isRemote) {
            spawnAsEntity(world, pos, new ItemStack(FDContent.tomato, 1 + world.rand.nextInt(2)));
            world.setBlockState(pos, state.withProperty(AGE, 0), 2);
        }
        return true;
    }
    @Override
    public void getDrops(NonNullList<ItemStack> drops, IBlockAccess world, BlockPos pos, IBlockState state, int fortune) {
        drops.add(new ItemStack(FDContent.tomatoSeeds));
        if (state.getValue(AGE) == 3) {
            drops.add(new ItemStack(FDContent.tomato));
        }
    }
    @Override
    public void breakBlock(World world, BlockPos pos, IBlockState state) {
        super.breakBlock(world, pos, state);
        if (state.getValue(ROPELOGGED) && world.isAirBlock(pos)) {
            world.setBlockState(pos, rope().getDefaultState(), 3);
        }
    }

    @Override
    public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess world, BlockPos pos) {
        return new AxisAlignedBB(0.125, 0, 0.125, 0.875, 1, 0.875);
    }

    @Override
    public Item getItemDropped(IBlockState state, Random rand, int fortune) {
        return FDContent.tomatoSeeds;
    }

    @Override
    public ItemStack getItem(World world, BlockPos pos, IBlockState state) {
        return new ItemStack(FDContent.tomatoSeeds);
    }

    @Override
    public boolean canGrow(World world, BlockPos pos, IBlockState state, boolean isClient) {
        return state.getValue(AGE) < 3 || canClimb(world, pos);
    }

    @Override
    public boolean canUseBonemeal(World world, Random rand, BlockPos pos, IBlockState state) {
        return true;
    }

    @Override
    public void grow(World world, Random rand, BlockPos pos, IBlockState state) {
        if (state.getValue(AGE) < 3) {
            world.setBlockState(pos, state.withProperty(AGE, Math.min(3, state.getValue(AGE) + 1 + rand.nextInt(2))), 2);
        } else {
            climb(world, pos);
        }
    }

    @Override
    public IBlockState getStateFromMeta(int meta) {
        return getDefaultState().withProperty(AGE, meta & 3).withProperty(ROPELOGGED, (meta & 4) != 0);
    }

    @Override
    public int getMetaFromState(IBlockState state) {
        return state.getValue(AGE) | (state.getValue(ROPELOGGED) ? 4 : 0);
    }

    @Override
    protected BlockStateContainer createBlockState() {
        return new BlockStateContainer(this, AGE, ROPELOGGED);
    }
}
