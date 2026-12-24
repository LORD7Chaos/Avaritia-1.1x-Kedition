package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.base.conduit.IConduitTexture;
import crazypants.enderio.base.conduit.geom.CollidableComponent;
import crazypants.enderio.base.render.property.EnumMergingBlockRenderMode;
import crazypants.enderio.conduits.conduit.item.ItemConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduit;
import crazypants.enderio.conduits.render.BlockStateWrapperConduitBundle;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class TierItemConduit extends ItemConduit {
    private static final String TIER = "avaritiaTier";
    private EnderIOTier tier;

    public TierItemConduit() {
        this(EnderIOTier.CRYSTAL_MATRIX);
    }

    public TierItemConduit(EnderIOTier tier) {
        this.tier = tier;
    }

    @Override
    public ItemStack createItem() {
        return AvaritiaConduits.stack(ConduitKind.ITEM, tier);
    }

    @Override
    public int getMaximumExtracted(EnumFacing dir) {
        return super.getMaximumExtracted(dir) * ConfigHandler.enderIOConduitItemSpeed[tier.ordinal()];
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
    public IConduitTexture getCoreIcon() {
        return ConduitTextures.ITEM_CORE[tier.ordinal()];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public IConduitTexture getTextureForState(CollidableComponent component) {
        if (component.isCore() || EXTERNAL_INTERFACE_GEOM.equals(component.data)
                || IPowerConduit.COLOR_CONTROLLER_ID.equals(component.data)) {
            return super.getTextureForState(component);
        }
        return ConduitTextures.ITEM_ARM[tier.ordinal()];
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void hashCodeForModelCaching(BlockStateWrapperConduitBundle.ConduitCacheKey hashCodes) {
        super.hashCodeForModelCaching(hashCodes);
        hashCodes.add(tier);
    }
}
