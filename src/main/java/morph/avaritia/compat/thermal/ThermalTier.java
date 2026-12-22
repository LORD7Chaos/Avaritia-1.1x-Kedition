package morph.avaritia.compat.thermal;

public final class ThermalTier {
    public static final String TAG = "AvaritiaTier";
    public static final int MAX = 3;
    public static final int RESONANT = 4;

    private static final int[] POWER = {1, 2, 4, 8};
    private static final int[] AUGMENTS = {0, 1, 2, 2};
    private static final String[] NAMES = {"", "crystal_matrix", "neutronium", "infinity"};

    private ThermalTier() {
    }

    public static int clamp(int tier) {
        return Math.max(0, Math.min(MAX, tier));
    }

    public static int power(int tier) {
        return POWER[clamp(tier)];
    }

    public static int augments(int tier) {
        return AUGMENTS[clamp(tier)];
    }

    public static String name(int tier) {
        return NAMES[clamp(tier)];
    }
}
