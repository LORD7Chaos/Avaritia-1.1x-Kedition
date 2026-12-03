package morph.avaritia.compat.botania;

import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.mana.IKeyLocked;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.api.mana.IThrottledPacket;
import vazkii.botania.client.core.handler.HUDHandler;
import vazkii.botania.common.block.tile.TileBrewery;
import vazkii.botania.common.block.tile.TileRuneAltar;
import vazkii.botania.common.block.tile.mana.TilePool;
import vazkii.botania.common.block.tile.mana.TileSpreader;

public class TileInfinityManaSpreader extends TileSpreader {
    public static final int CAPACITY = Integer.MAX_VALUE;
    private int lastSyncedMana = -1;
    private long lastSyncTick = Long.MIN_VALUE;

    @Override public int getMaxMana() { return CAPACITY; }
    @Override public boolean isRedstone() { return false; }
    @Override public boolean isDreamwood() { return false; }
    @Override public boolean isULTRA_SPREADER() { return true; }

    @Override
    public boolean shouldRefresh(World world, BlockPos pos, IBlockState oldState, IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }

    @Override
    public void recieveMana(int amount) {
        int before = getCurrentMana();
        int after = (int) Math.max(0L, Math.min((long) CAPACITY, (long) before + amount));
        if (after != before) {
            super.recieveMana(after - before);
            if (world != null && !world.isRemote) world.markChunkDirty(pos, this);
        }
    }

    @Override
    public void markDirty() {
        if (world == null) return;
        super.markDirty();
        if (!world.isRemote) world.markChunkDirty(pos, this);
    }

    @Override
    public boolean bindTo(EntityPlayer player, ItemStack wand, BlockPos target, EnumFacing side) {
        boolean bound = super.bindTo(player, wand, target, side);
        if (bound && world != null && !world.isRemote) markDirty();
        return bound;
    }

    @Override
    public void update() {
        super.update();
        if (world != null && !world.isRemote) {
            int current = getCurrentMana();
            long tick = world.getTotalWorldTime();
            if (current != lastSyncedMana && (lastSyncedMana < 0 || current == 0 || current == CAPACITY || tick - lastSyncTick >= 10)) {
                lastSyncedMana = current;
                lastSyncTick = tick;
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, pos);
            }
        }
    }

    @Override
    public void tryShootBurst() {
        if (world == null || world.isRemote || getCurrentMana() <= 0 || !canShootBurst) return;

        if (!getItemHandler().getStackInSlot(0).isEmpty()) {
            int before = getCurrentMana();
            super.tryShootBurst();
            if (before != getCurrentMana()) world.markChunkDirty(pos, this);
            return;
        }
        BlockPos targetPos = getBinding();
        if (targetPos == null || targetPos.equals(pos)) return;
        BlockPos min = new BlockPos(Math.min(pos.getX(), targetPos.getX()), Math.min(pos.getY(), targetPos.getY()), Math.min(pos.getZ(), targetPos.getZ()));
        BlockPos max = new BlockPos(Math.max(pos.getX(), targetPos.getX()), Math.max(pos.getY(), targetPos.getY()), Math.max(pos.getZ(), targetPos.getZ()));
        if (!world.isAreaLoaded(min, max)) return;

        TileEntity tile = world.getTileEntity(targetPos);
        if (!(tile instanceof IManaReceiver) || tile.isInvalid()) return;
        IManaReceiver target = (IManaReceiver) tile;
        if (!target.canRecieveManaFromBursts() || target.isFull()) return;
        if (target instanceof IKeyLocked && !getOutputKey().equals(((IKeyLocked) target).getInputKey())) return;

        int before = target.getCurrentMana();
        if (before < 0) return;
        long capacity;
        if (tile instanceof TilePool) {
            capacity = ((TilePool) tile).manaCap;
        } else if (tile instanceof TileSpreader) {
            capacity = ((TileSpreader) tile).getMaxMana();
        } else if (tile instanceof TileRuneAltar) {
            capacity = ((TileRuneAltar) tile).manaToGet;
        } else if (tile instanceof TileBrewery) {
            capacity = ((TileBrewery) tile).getManaCost();
        } else {
            int old = getCurrentMana();
            super.tryShootBurst();
            if (old != getCurrentMana()) world.markChunkDirty(pos, this);
            return;
        }
        int amount = (int) Math.max(0L, Math.min((long) getCurrentMana(), Math.min(capacity, (long) Integer.MAX_VALUE) - before));
        if (amount == 0) return;

        target.recieveMana(amount);
        int accepted = (int) Math.max(0L, Math.min((long) amount, (long) target.getCurrentMana() - before));
        if (accepted > 0) {
            recieveMana(-accepted);
            world.markChunkDirty(targetPos, tile);
            if (target instanceof IThrottledPacket) ((IThrottledPacket) target).markDispatchable();
            else VanillaPacketDispatcher.dispatchTEToNearbyPlayers(world, targetPos);
        }
    }

    @Override
    public void readPacketNBT(NBTTagCompound tag) {
        if (tag.hasKey("mana") && tag.getInteger("mana") < 0) tag.setInteger("mana", 0);
        super.readPacketNBT(tag);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(Minecraft mc, ScaledResolution res) {
        ItemStack stack = new ItemStack(InfinityManaSpreaderIntegration.block);
        HUDHandler.drawSimpleManaHUD(0xE0A0FF, getCurrentMana(), getMaxMana(), stack.getDisplayName(), res);
        ItemStack lens = getItemHandler().getStackInSlot(0);
        if (!lens.isEmpty()) mc.getRenderItem().renderItemAndEffectIntoGUI(lens, res.getScaledWidth() / 2 - 8, res.getScaledHeight() / 2 + 30);
    }
}
