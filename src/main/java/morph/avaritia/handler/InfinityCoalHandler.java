package morph.avaritia.handler;

import morph.avaritia.init.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class InfinityCoalHandler {
    @SubscribeEvent
    public void onFuelBurnTime(FurnaceFuelBurnTimeEvent event) {
        ItemStack fuel = event.getItemStack();
        if (!fuel.isEmpty() && fuel.getItem() == ModItems.infinity_coal) {
            event.setBurnTime(1600);
        }
    }
}
