package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.base.conduit.IConduit;
import crazypants.enderio.base.conduit.IConduitTexture;
import crazypants.enderio.base.conduit.geom.CollidableComponent;
import crazypants.enderio.conduits.conduit.liquid.AdvancedLiquidConduit;
import crazypants.enderio.conduits.conduit.liquid.AdvancedLiquidConduitNetwork;
import crazypants.enderio.conduits.conduit.liquid.ILiquidConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduit;
import crazypants.enderio.conduits.render.BlockStateWrapperConduitBundle;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class TierFluidConduit extends AdvancedLiquidConduit {
    private static final String TIER = "avaritiaTier";
    private EnderIOTier tier;

    public TierFluidConduit() {
        this(EnderIOTier.CRYSTAL_MATRIX);
    }

    public TierFluidConduit(EnderIOTier tier) {
        this.tier = tier;
    }

    public EnderIOTier tier() {
        return tier;
    }

    private boolean sameKind(Object other) {
        return other instanceof TierFluidConduit && ((TierFluidConduit) other).tier == tier;
    }

    @Override
    public boolean canConnectToConduit(EnumFacing direction, IConduit conduit) {
        return sameKind(conduit) && super.canConnectToConduit(direction, conduit);
    }

    @Override
    protected boolean canJoinNeighbour(ILiquidConduit neighbour) {
        return sameKind(neighbour);
    }

    @Override
    protected boolean doExtract(EnumFacing dir) {
        AdvancedLiquidConduitNetwork network = (AdvancedLiquidConduitNetwork) getNetwork();
        return network != null && network.extractFrom(this, dir, ConfigHandler.enderIOConduitFluidExtract[tier.ordinal()]);
    }

    @Override
    public AdvancedLiquidConduitNetwork createNetworkForType() {
        return new TierFluidNetwork();
    }

    @Override
    public ItemStack createItem() {
        return AvaritiaConduits.stack(ConduitKind.FLUID, tier);
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        nbt.setByte(TIER, (byte) tier.ordinal());
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        tier = AvaritiaConduits.tier(nbt.getByte(TIER));
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IConduitTexture getTextureForState(CollidableComponent component) {
        if (component.isCore()) {
            return ConduitTextures.FLUID_CORE[tier.ordinal()];
        }
        if (IPowerConduit.COLOR_CONTROLLER_ID.equals(component.data) || fluidTypeLocked) {
            return super.getTextureForState(component);
        }
        return ConduitTextures.FLUID_ARM[tier.ordinal()];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void hashCodeForModelCaching(BlockStateWrapperConduitBundle.ConduitCacheKey hashCodes) {
        super.hashCodeForModelCaching(hashCodes);
        hashCodes.add(tier);
    }
}
