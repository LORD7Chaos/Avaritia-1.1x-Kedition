package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.base.conduit.IConduitTexture;
import crazypants.enderio.base.conduit.geom.CollidableComponent;
import crazypants.enderio.conduits.conduit.power.IPowerConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduitData;
import crazypants.enderio.conduits.render.ConduitTextureWrapper;
import com.enderio.core.client.render.IconUtil;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class TierPowerData implements IPowerConduitData {
    public static final int FIRST_ID = 40;
    private final EnderIOTier tier;

    public TierPowerData(EnderIOTier tier) {
        this.tier = tier;
    }

    @Override
    public int getID() {
        return FIRST_ID + tier.ordinal();
    }

    @Override
    public ItemStack createItemStackForSubtype() {
        return AvaritiaConduits.stack(ConduitKind.POWER, tier);
    }

    @Override
    public int getMaxEnergyIO() {
        return ConfigHandler.enderIOConduitEnergy[tier.ordinal()];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IConduitTexture getTextureForState(CollidableComponent component) {
        if (component.isCore()) {
            return ConduitTextures.POWER_CORE[tier.ordinal()];
        }
        if (IPowerConduit.COLOR_CONTROLLER_ID.equals(component.data)) {
            return new ConduitTextureWrapper(IconUtil.instance.whiteTexture);
        }
        return ConduitTextures.POWER_ARM[tier.ordinal()];
    }
}
