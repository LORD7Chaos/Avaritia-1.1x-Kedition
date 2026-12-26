package morph.avaritia.compat.thermal;

import morph.avaritia.handler.ConfigHandler;

public final class ThermalTier {
    public static final String TAG = "AvaritiaTier";
    public static final int MAX = 3;
    public static final int RESONANT = 4;

    private static final int[] AUGMENTS = {0, 1, 2, 2};
    private static final String[] NAMES = {"", "crystal_matrix", "neutronium", "infinity"};

    private ThermalTier() {
    }

    public static int clamp(int tier) {
        return Math.max(0, Math.min(MAX, tier));
    }

    public static int boost(int power, int tier) {
        return (int) Math.min(Integer.MAX_VALUE, Math.round(power * speed(tier)));
    }

    private static double speed(int tier) {
        switch (clamp(tier)) {
            case 1:
                return ConfigHandler.crystalMatrixKitSpeed;
            case 2:
                return ConfigHandler.neutroniumKitSpeed;
            case 3:
                return ConfigHandler.infinityKitSpeed;
            default:
                return 1.0D;
        }
    }

    public static int items(int tier) {
        switch (clamp(tier)) {
            case 1:
                return ConfigHandler.crystalMatrixKitItems;
            case 2:
                return ConfigHandler.neutroniumKitItems;
            case 3:
                return ConfigHandler.infinityKitItems;
            default:
                return 1;
        }
    }

    public static int augments(int tier) {
        return AUGMENTS[clamp(tier)];
    }

    public static String name(int tier) {
        return NAMES[clamp(tier)];
    }
}
