package morph.avaritia.network;

import codechicken.lib.packet.PacketCustom;
import morph.avaritia.tile.TileMachineBase;
import net.minecraft.entity.player.EntityPlayer;

public class NetworkDispatcher {
   public static final String NET_CHANNEL = "avaritia";

   public static void dispatchMachineUpdate(TileMachineBase machineTile) {
      PacketCustom packet = new PacketCustom("avaritia", 1);
      packet.writePos(machineTile.getPos());
      machineTile.writeUpdateData(packet);
      packet.sendToChunk(machineTile);
   }

   public static void dispatchGuiChanges(EntityPlayer player, TileMachineBase machineTile, boolean isFullSync) {
      PacketCustom packet = new PacketCustom("avaritia", 2);
      packet.writePos(machineTile.getPos());
      packet.writeBoolean(isFullSync);
      machineTile.writeGuiData(packet, isFullSync);
      packet.sendToPlayer(player);
   }
}
