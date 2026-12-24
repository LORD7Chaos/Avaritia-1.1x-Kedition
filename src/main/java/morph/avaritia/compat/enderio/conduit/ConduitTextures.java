package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.base.conduit.IConduitTexture;
import crazypants.enderio.base.conduit.geom.Offset;
import crazypants.enderio.base.render.registry.TextureRegistry;
import crazypants.enderio.conduits.render.ConduitTexture;
import morph.avaritia.compat.enderio.EnderIOTier;

public final class ConduitTextures {
    public static final IConduitTexture[] POWER_ARM = new IConduitTexture[3];
    public static final IConduitTexture[] POWER_CORE = new IConduitTexture[3];
    public static final IConduitTexture[] FLUID_ARM = new IConduitTexture[3];
    public static final IConduitTexture[] FLUID_CORE = new IConduitTexture[3];
    public static final IConduitTexture[] ITEM_ARM = new IConduitTexture[3];
    public static final IConduitTexture[] ITEM_CORE = new IConduitTexture[3];

    static {
        for (EnderIOTier tier : EnderIOTier.values()) {
            int i = tier.ordinal();
            POWER_ARM[i] = new ConduitTexture(texture("power_arm", tier), ConduitTexture.arm(2));
            POWER_CORE[i] = new ConduitTexture(texture("power_core", tier), ConduitTexture.core(2));
            FLUID_ARM[i] = new ConduitTexture(texture("fluid_arm", tier), ConduitTexture.arm(3));
            FLUID_CORE[i] = new ConduitTexture(texture("fluid_core", tier), ConduitTexture.core(2));
            ITEM_ARM[i] = new ConduitTexture(texture("item_arm", tier), ConduitTexture.arm(0));
            ITEM_CORE[i] = new ConduitTexture(texture("item_core", tier), ConduitTexture.core());
        }
    }

    private ConduitTextures() {
    }

    private static TextureRegistry.TextureSupplier texture(String name, EnderIOTier tier) {
        return TextureRegistry.registerTexture("avaritia:blocks/enderio/" + name + "_" + tier.id, false);
    }

    public static void load() {
    }
}
