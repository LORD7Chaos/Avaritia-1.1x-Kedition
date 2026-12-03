package morph.avaritia.compat.thaumcraft;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thaumcraft.api.crafting.IDustTrigger;
import thaumcraft.api.crafting.Part;
import thaumcraft.common.blocks.basic.BlockPillar;
import thaumcraft.common.lib.crafting.DustTriggerMultiblock;

public final class InfinityRunicMatrixRituals {
    private InfinityRunicMatrixRituals() {}

    public static void register(BlockInfinityRunicMatrix matrix) {
        registerAltar(matrix, "normal", "INFUSION", BlocksTC.stoneArcane,
                BlocksTC.pillarArcane, BlocksTC.pedestalArcane.getDefaultState());
        registerAltar(matrix, "ancient", "INFUSIONANCIENT", BlocksTC.stoneAncient,
                BlocksTC.pillarAncient, BlocksTC.pedestalAncient.getStateFromMeta(2));
        registerAltar(matrix, "eldritch", "INFUSIONELDRITCH", BlocksTC.stoneEldritchTile,
                BlocksTC.pillarEldritch, BlocksTC.pedestalEldritch.getStateFromMeta(1));

        IDustTrigger.registerDustTrigger(new IDustTrigger() {
            @Override
            public Placement getValidFace(World world, EntityPlayer player, BlockPos pos, EnumFacing face) {
                TileEntity tile = world.getTileEntity(pos);
                if (!(tile instanceof TileInfinityRunicMatrix)) return null;
                TileInfinityRunicMatrix infuser = (TileInfinityRunicMatrix) tile;
                if (infuser.active || infuser.crafting || !infuser.validLocation()) return null;
                if (!ThaumcraftCapabilities.getKnowledge(player).isResearchKnown("INFUSION")) return null;
                return new Placement(0, 0, 0, face);
            }

            @Override
            public void execute(World world, EntityPlayer player, BlockPos pos, Placement placement, EnumFacing side) {
                if (!world.isRemote && world.getTileEntity(pos) instanceof TileInfinityRunicMatrix) {
                    ((TileInfinityRunicMatrix) world.getTileEntity(pos)).requestDustActivation();
                }
            }
        });
    }

    private static void registerAltar(BlockInfinityRunicMatrix matrix, String suffix, String research,
                                      Block stone, Block pillar, IBlockState pedestal) {
        Part im = new Part(matrix, null);
        Part top = new Part(stone, "AIR");
        Part east = new Part(stone, new ItemStack(pillar, 1, BlockPillar.calcMeta(EnumFacing.EAST)));
        Part north = new Part(stone, new ItemStack(pillar, 1, BlockPillar.calcMeta(EnumFacing.NORTH)));
        Part south = new Part(stone, new ItemStack(pillar, 1, BlockPillar.calcMeta(EnumFacing.SOUTH)));
        Part west = new Part(stone, new ItemStack(pillar, 1, BlockPillar.calcMeta(EnumFacing.WEST)));
        Part center = new Part(pedestal, null);
        Part[][][] blueprint = {
            {{null, null, null}, {null, im, null}, {null, null, null}},
            {{top, null, top}, {null, null, null}, {top, null, top}},
            {{east, null, north}, {null, center, null}, {south, null, west}}
        };
        IDustTrigger.registerDustTrigger(new DustTriggerMultiblock(research, blueprint) {
            @Override
            public void execute(World world, EntityPlayer player, BlockPos pos, Placement placement, EnumFacing side) {
                super.execute(world, player, pos, placement, side);
                if (!world.isRemote) {
                    BlockPos matrixPos = pos.add(placement.xOffset + 1, placement.yOffset + 2, placement.zOffset + 1);
                    TileEntity tile = world.getTileEntity(matrixPos);
                    if (tile instanceof TileInfinityRunicMatrix) {
                        ((TileInfinityRunicMatrix) tile).requestDustActivation();
                    }
                }
            }
        });
        ThaumcraftApi.addMultiblockRecipeToCatalog(new ResourceLocation("avaritia", "infinity_altar_" + suffix),
                new ThaumcraftApi.BluePrint(research, blueprint, new ItemStack(stone, 8),
                        new ItemStack(pedestal.getBlock(), 1, pedestal.getBlock().getMetaFromState(pedestal)),
                        new ItemStack(matrix)));
    }
}
