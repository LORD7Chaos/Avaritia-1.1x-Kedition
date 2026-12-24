package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.conduits.conduit.liquid.AdvancedLiquidConduit;
import crazypants.enderio.conduits.conduit.liquid.AdvancedLiquidConduitNetwork;
import crazypants.enderio.conduits.conduit.liquid.ConduitTank;
import crazypants.enderio.conduits.conduit.liquid.LiquidConduitNetwork;
import java.lang.reflect.Field;
import morph.avaritia.handler.ConfigHandler;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

public class TierFluidNetwork extends AdvancedLiquidConduitNetwork {
    private static final Field TANK = ReflectionHelper.findField(AdvancedLiquidConduitNetwork.class, "tank");

    private ConduitTank tank() {
        try {
            return (ConduitTank) TANK.get(this);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    private int maxIO() {
        for (AdvancedLiquidConduit conduit : getConduits()) {
            if (conduit instanceof TierFluidConduit) {
                return ConfigHandler.enderIOConduitFluidMaxIO[((TierFluidConduit) conduit).tier().ordinal()];
            }
        }
        return 0;
    }

    @Override
    public int fill(FluidStack resource, boolean doFill) {
        if (resource == null) {
            return 0;
        }
        FluidStack offer = resource.copy();
        offer.amount = Math.min(offer.amount, maxIO());
        ConduitTank tank = tank();
        boolean wasEmpty = !tank.containsValidLiquid();
        int filled = tank.fill(offer, doFill);
        if (doFill && filled > 0 && wasEmpty) {
            int volume = tank.getFluidAmount();
            setFluidType(offer);
            tank.setAmount(volume);
        }
        return filled;
    }

    @Override
    public FluidStack drain(FluidStack resource, boolean doDrain) {
        ConduitTank tank = tank();
        if (resource == null || tank.isEmpty() || !tank.containsValidLiquid()
                || !LiquidConduitNetwork.areFluidsCompatable(getFluidType(), resource)) {
            return null;
        }
        FluidStack result = resource.copy();
        result.amount = Math.min(Math.min(resource.amount, tank.getFluidAmount()), maxIO());
        if (doDrain) {
            tank.addAmount(-result.amount);
        }
        return result;
    }
}
