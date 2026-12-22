package morph.avaritia.compat.thaumcraft;

import java.lang.reflect.Method;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aura.AuraHelper;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.blocks.essentia.BlockSmelter;
import thaumcraft.common.lib.crafting.ThaumcraftCraftingManager;
import thaumcraft.common.lib.utils.BlockStateUtils;
import thaumcraft.common.tiles.devices.TileBellows;
import thaumcraft.common.tiles.essentia.TileAlembic;
import thaumcraft.common.tiles.essentia.TileSmelter;

public class TileAvaritiaSmelter extends TileSmelter {
    private static final Method PROCESS_ALEMBICS = ReflectionHelper.findMethod(TileAlembic.class, "processAlembics",
            null, World.class, BlockPos.class, Aspect.class);

    private boolean initialSync = true;
    private boolean alumentum;
    private int ticks;
    private int bellowsCount = -1;

    private SmelterTier tier() {
        Block block = getBlockType();
        return block instanceof BlockAvaritiaSmelter ? ((BlockAvaritiaSmelter) block).tier : SmelterTier.CRYSTAL_MATRIX;
    }

    @Override
    public void update() {
        if (initialSync) {
            initialSync = false;
            syncTile(false);
        }
        boolean wasBurning = furnaceBurnTime > 0;
        boolean dirty = false;
        ticks++;
        if (furnaceBurnTime > 0) {
            furnaceBurnTime--;
        }
        if (world.isRemote) {
            return;
        }
        if (bellowsCount < 0) {
            checkNeighbours();
        }
        if (ticks % tier().outputInterval == 0 && aspects.size() > 0) {
            fillAlembics();
        }
        if (furnaceBurnTime == 0) {
            boolean smeltable = canProcess();
            if (smeltable && consumeFuel()) {
                dirty = true;
                BlockSmelter.setFurnaceState(world, getPos(), true);
            } else {
                BlockSmelter.setFurnaceState(world, getPos(), false);
            }
        }
        if (BlockStateUtils.isEnabled(getBlockMetadata()) && canProcess()) {
            if (++furnaceCookTime >= smeltTime) {
                furnaceCookTime = 0;
                smeltItem();
                dirty = true;
            }
        } else {
            furnaceCookTime = 0;
        }
        if (dirty || wasBurning != furnaceBurnTime > 0) {
            markDirty();
        }
    }

    private boolean consumeFuel() {
        ItemStack fuel = getStackInSlot(1);
        int burnTime = TileEntityFurnace.getItemBurnTime(fuel);
        furnaceBurnTime = burnTime;
        currentItemBurnTime = burnTime;
        if (burnTime <= 0) {
            return false;
        }
        alumentum = fuel.getItem() == ItemsTC.alumentum;
        Item item = fuel.getItem();
        fuel.shrink(1);
        if (fuel.isEmpty()) {
            setInventorySlotContents(1, item.getContainerItem(fuel));
        }
        return true;
    }

    private void fillAlembics() {
        pushEssentia(getPos());
        for (EnumFacing face : EnumFacing.HORIZONTALS) {
            if (isAttached(face, BlocksTC.smelterAux)) {
                pushEssentia(getPos().offset(face));
            }
        }
    }

    private boolean fillAlembic(BlockPos from, Aspect aspect) {
        try {
            return (Boolean) PROCESS_ALEMBICS.invoke(null, world, from, aspect);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    private void pushEssentia(BlockPos from) {
        for (Aspect aspect : aspects.getAspects()) {
            if (aspects.getAmount(aspect) > 0 && fillAlembic(from, aspect)) {
                takeFromContainer(aspect, 1);
                return;
            }
        }
    }

    private boolean isAttached(EnumFacing face, Block block) {
        if (BlockStateUtils.getFacing(getBlockMetadata()) == face) {
            return false;
        }
        IBlockState state = world.getBlockState(getPos().offset(face));
        return state.getBlock() == block && BlockStateUtils.getFacing(state) == face.getOpposite();
    }

    private boolean canProcess() {
        if (getStackInSlot(0).isEmpty()) {
            return false;
        }
        AspectList tags = ThaumcraftCraftingManager.getObjectTags(getStackInSlot(0));
        if (tags == null || tags.size() == 0 || tags.visSize() > tier().capacity - vis) {
            return false;
        }
        float bellows = 1.0F - 0.125F * Math.max(0, bellowsCount);
        smeltTime = Math.max(1, (int) (tags.visSize() * 2 * bellows * tier().smeltTime * (alumentum ? 0.8F : 1.0F)));
        return true;
    }

    @Override
    public void smeltItem() {
        if (!canProcess()) {
            return;
        }
        AspectList tags = ThaumcraftCraftingManager.getObjectTags(getStackInSlot(0)).copy();
        float efficiency = tier().efficiency;
        int flux = 0;
        for (Aspect aspect : tags.getAspects()) {
            if (efficiency < 1.0F) {
                float chance = aspect == Aspect.FLUX ? efficiency * 0.66F : efficiency;
                for (int i = 0, amount = tags.getAmount(aspect); i < amount; i++) {
                    if (world.rand.nextFloat() > chance) {
                        tags.reduce(aspect, 1);
                        flux++;
                    }
                }
            }
            aspects.add(aspect, tags.getAmount(aspect));
        }
        for (EnumFacing face : EnumFacing.HORIZONTALS) {
            if (flux > 0 && isAttached(face, BlocksTC.smelterVent) && world.rand.nextFloat() < 0.333F) {
                world.addBlockEvent(getPos(), getBlockType(), 1, face.getOpposite().ordinal());
                flux--;
            }
        }
        if (flux > 0) {
            AuraHelper.polluteAura(world, getPos(), flux, true);
        }
        vis = aspects.visSize();
        getStackInSlot(0).shrink(1);
        if (getStackInSlot(0).isEmpty()) {
            setInventorySlotContents(0, ItemStack.EMPTY);
        }
    }

    @Override
    public void checkNeighbours() {
        EnumFacing front = BlockStateUtils.getFacing(getBlockMetadata());
        EnumFacing[] sides = java.util.Arrays.stream(EnumFacing.HORIZONTALS).filter(face -> face != front)
                .toArray(EnumFacing[]::new);
        bellowsCount = TileBellows.getBellows(world, pos, sides);
    }

    @Override
    public void readFromNBT(NBTTagCompound tag) {
        super.readFromNBT(tag);
        alumentum = tag.getBoolean("Alumentum");
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.setBoolean("Alumentum", alumentum);
        return tag;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getVisScaled(int size) {
        return vis * size / tier().capacity;
    }
}
