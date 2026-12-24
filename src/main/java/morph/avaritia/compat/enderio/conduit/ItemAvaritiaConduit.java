package morph.avaritia.compat.enderio.conduit;

import com.enderio.core.api.client.gui.IAdvancedTooltipProvider;
import com.enderio.core.client.handlers.SpecialTooltipHandler;
import crazypants.enderio.base.lang.LangPower;
import crazypants.enderio.base.conduit.IConduit;
import crazypants.enderio.base.conduit.IServerConduit;
import crazypants.enderio.conduits.conduit.AbstractItemConduit;
import crazypants.enderio.conduits.conduit.ItemConduitSubtype;
import crazypants.enderio.conduits.conduit.item.IItemConduit;
import crazypants.enderio.conduits.conduit.liquid.ILiquidConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduitData;
import crazypants.enderio.conduits.conduit.power.PowerConduit;
import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemAvaritiaConduit extends AbstractItemConduit implements IAdvancedTooltipProvider {
    public final ConduitKind kind;

    public ItemAvaritiaConduit(ConduitKind kind) {
        super("avaritia:" + kind.id, subtypes(kind));
        this.kind = kind;
    }

    private static ItemConduitSubtype[] subtypes(ConduitKind kind) {
        EnderIOTier[] tiers = EnderIOTier.values();
        ItemConduitSubtype[] subtypes = new ItemConduitSubtype[tiers.length];
        for (int i = 0; i < tiers.length; i++) {
            String name = kind.id + "_" + tiers[i].id;
            subtypes[i] = new ItemConduitSubtype("item.avaritia." + name, "avaritia:" + name);
        }
        return subtypes;
    }

    @Override
    public String getTranslationKey(ItemStack stack) {
        return "item.avaritia." + kind.id + "_" + AvaritiaConduits.tier(stack.getItemDamage()).id;
    }

    @Override
    public Class<? extends IConduit> getBaseConduitType() {
        switch (kind) {
            case POWER:
                return IPowerConduit.class;
            case FLUID:
                return ILiquidConduit.class;
            default:
                return IItemConduit.class;
        }
    }

    @Override
    public IServerConduit createConduit(ItemStack stack, EntityPlayer player) {
        EnderIOTier tier = AvaritiaConduits.tier(stack.getItemDamage());
        switch (kind) {
            case POWER:
                return new PowerConduit(IPowerConduitData.Registry.fromID(TierPowerData.FIRST_ID + tier.ordinal()));
            case FLUID:
                return new TierFluidConduit(tier);
            default:
                return new TierItemConduit(tier);
        }
    }

    @Override
    public boolean shouldHideFacades(ItemStack stack, EntityPlayer player) {
        return true;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addCommonEntries(ItemStack stack, @Nullable EntityPlayer player, List<String> tooltip, boolean flag) {
        if (kind == ConduitKind.POWER) {
            int max = ConfigHandler.enderIOConduitEnergy[AvaritiaConduits.tier(stack.getItemDamage()).ordinal()];
            tooltip.add(I18n.format("enderio.power.max_output") + " " + LangPower.RFt(max));
        }
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addBasicEntries(ItemStack stack, @Nullable EntityPlayer player, List<String> tooltip, boolean flag) {
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addDetailedEntries(ItemStack stack, @Nullable EntityPlayer player, List<String> tooltip, boolean flag) {
        int i = AvaritiaConduits.tier(stack.getItemDamage()).ordinal();
        if (kind == ConduitKind.FLUID) {
            tooltip.add(I18n.format("enderio.item_liquid_conduit.tooltip.max_extract") + " "
                    + ConfigHandler.enderIOConduitFluidExtract[i] + " mB/t");
            tooltip.add(I18n.format("enderio.item_liquid_conduit.tooltip.max_io") + " "
                    + ConfigHandler.enderIOConduitFluidMaxIO[i] + " mB/t");
        } else if (kind == ConduitKind.ITEM) {
            tooltip.add(I18n.format("info.avaritia.conduit.item_speed", ConfigHandler.enderIOConduitItemSpeed[i]));
        }
        SpecialTooltipHandler.addDetailedTooltipFromResources(tooltip, "avaritia." + kind.id);
    }
}
