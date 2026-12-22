package morph.avaritia.compat.thermal;

import net.minecraft.client.resources.I18n;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public final class ThermalEvents {
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onTooltip(ItemTooltipEvent event) {
        NBTTagCompound tag = event.getItemStack().getTagCompound();
        if (tag != null && tag.getByte(ThermalTier.TAG) > 0) {
            event.getToolTip().add(Math.min(1, event.getToolTip().size()),
                    I18n.format("tooltip.avaritia.thermal_tier." + ThermalTier.clamp(tag.getByte(ThermalTier.TAG))));
        }
    }
}
