package morph.avaritia.compat.thaumcraft;

public enum SmelterTier {
    CRYSTAL_MATRIX("crystal_matrix", 0.97F, 5, 512, 0.75F),
    NEUTRONIUM("neutronium", 0.99F, 2, 1024, 0.5F),
    INFINITY("infinity", 1.0F, 1, 4096, 0.25F);

    public final String material;
    public final float efficiency;
    public final int outputInterval;
    public final int capacity;
    public final float smeltTime;

    SmelterTier(String material, float efficiency, int outputInterval, int capacity, float smeltTime) {
        this.material = material;
        this.efficiency = efficiency;
        this.outputInterval = outputInterval;
        this.capacity = capacity;
        this.smeltTime = smeltTime;
    }
}
