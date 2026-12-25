package morph.avaritia.factory;

import codechicken.lib.packet.ICustomPacketHandler.IServerPacketHandler;
import codechicken.lib.packet.PacketCustom;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.INetHandlerPlayServer;

public final class FactoryPacket implements IServerPacketHandler {
    private static final String CHANNEL = "avaritia_factory";

    public static void register() {
        PacketCustom.assignHandler(CHANNEL, new FactoryPacket());
    }

    public static void sendSlot(int windowId, int slot, ItemStack stack) {
        PacketCustom packet = new PacketCustom(CHANNEL, 1);
        packet.writeByte(windowId);
        packet.writeByte(slot);
        packet.writeItemStack(stack);
        packet.sendToServer();
    }

    @Override
    public void handlePacket(PacketCustom packet, EntityPlayerMP sender, INetHandlerPlayServer handler) {
        int windowId = packet.readUByte();
        int slot = packet.readUByte();
        ItemStack stack = packet.readItemStack();
        sender.getServerWorld().addScheduledTask(() -> {
            if (sender.openContainer.windowId == windowId && sender.openContainer instanceof ContainerRecipeFactory) {
                ((ContainerRecipeFactory) sender.openContainer).setGhost(slot, stack);
            }
        });
    }
}
