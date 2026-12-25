package morph.avaritia.network;

import codechicken.lib.packet.ICustomPacketHandler.IServerPacketHandler;
import codechicken.lib.packet.PacketCustom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import morph.avaritia.container.ContainerExtremeCrafting;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraftforge.items.ItemHandlerHelper;

public final class ExtremeTransferPacket implements IServerPacketHandler {
    private static final String CHANNEL = "avaritia_transfer";
    private static final int GRID_START = 1;
    private static final int GRID_SIZE = 81;
    private static final int INVENTORY_START = 82;
    private static final int INVENTORY_SIZE = 36;

    public static void register() {
        PacketCustom.assignHandler(CHANNEL, new ExtremeTransferPacket());
    }

    public static void send(int windowId, boolean maxTransfer, Map<Integer, ItemStack> targets) {
        PacketCustom packet = new PacketCustom(CHANNEL, 1);
        packet.writeByte(windowId);
        packet.writeBoolean(maxTransfer);
        packet.writeByte(targets.size());
        targets.forEach((slot, stack) -> {
            packet.writeByte(slot);
            packet.writeItemStack(stack);
        });
        packet.sendToServer();
    }

    @Override
    public void handlePacket(PacketCustom packet, EntityPlayerMP sender, INetHandlerPlayServer handler) {
        int windowId = packet.readUByte();
        boolean maxTransfer = packet.readBoolean();
        int size = Math.min(packet.readUByte(), GRID_SIZE);
        ItemStack[] targets = new ItemStack[GRID_SIZE];
        for (int i = 0; i < size; i++) {
            int slot = packet.readUByte();
            ItemStack stack = packet.readItemStack();
            if (slot < GRID_SIZE) {
                targets[slot] = stack;
            }
        }
        sender.getServerWorld().addScheduledTask(() -> {
            if (sender.openContainer.windowId == windowId && sender.openContainer instanceof ContainerExtremeCrafting
                    && sender.openContainer.canInteractWith(sender)) {
                transfer((ContainerExtremeCrafting) sender.openContainer, sender, targets, maxTransfer);
            }
        });
    }

    private static void transfer(ContainerExtremeCrafting container, EntityPlayerMP player, ItemStack[] targets,
            boolean maxTransfer) {
        List<ItemStack> fromGrid = copies(container, GRID_START, GRID_SIZE);
        List<ItemStack> inventory = copies(container, INVENTORY_START, INVENTORY_SIZE);
        List<ItemStack> pool = new ArrayList<>(fromGrid);
        pool.addAll(inventory);

        ItemStack[] grid = new ItemStack[GRID_SIZE];
        int rounds = 0;
        while (rounds < (maxTransfer ? 64 : 1) && addRound(targets, grid, pool)) {
            rounds++;
        }
        if (rounds == 0) {
            return;
        }

        for (int i = 0; i < INVENTORY_SIZE; i++) {
            container.getSlot(INVENTORY_START + i).putStack(inventory.get(i));
        }
        for (int i = 0; i < GRID_SIZE; i++) {
            container.getSlot(GRID_START + i).putStack(grid[i] == null ? ItemStack.EMPTY : grid[i]);
        }
        for (ItemStack rest : fromGrid) {
            if (!rest.isEmpty()) {
                ItemHandlerHelper.giveItemToPlayer(player, rest);
            }
        }
        container.onCraftMatrixChanged(container.craftMatrix);
        container.detectAndSendChanges();
    }

    private static List<ItemStack> copies(ContainerExtremeCrafting container, int start, int size) {
        List<ItemStack> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            Slot slot = container.getSlot(start + i);
            list.add(slot.getStack().copy());
        }
        return list;
    }

    private static boolean addRound(ItemStack[] targets, ItemStack[] grid, List<ItemStack> pool) {
        int[] taken = new int[pool.size()];
        int[] from = new int[targets.length];
        boolean any = false;
        for (int slot = 0; slot < targets.length; slot++) {
            from[slot] = -1;
            ItemStack target = targets[slot];
            if (target == null || target.isEmpty()) {
                continue;
            }
            if (grid[slot] != null && grid[slot].getCount() >= grid[slot].getMaxStackSize()) {
                return false;
            }
            for (int i = 0; i < pool.size() && from[slot] < 0; i++) {
                if (pool.get(i).getCount() > taken[i] && same(pool.get(i), target)) {
                    taken[i]++;
                    from[slot] = i;
                }
            }
            if (from[slot] < 0) {
                return false;
            }
            any = true;
        }
        for (int slot = 0; slot < targets.length; slot++) {
            if (from[slot] >= 0) {
                ItemStack one = pool.get(from[slot]).splitStack(1);
                if (grid[slot] == null) {
                    grid[slot] = one;
                } else {
                    grid[slot].grow(1);
                }
            }
        }
        return any;
    }

    public static boolean same(ItemStack a, ItemStack b) {
        return ItemStack.areItemsEqual(a, b) && ItemStack.areItemStackTagsEqual(a, b);
    }
}
