package morph.avaritia.compat.thaumcraft;

public enum JarTier {
    CRYSTAL_MATRIX("crystal_matrix", 1000),
    NEUTRONIUM("neutronium", 4000),
    INFINITY("infinity", 16000);

    public final String material;
    public final int capacity;

    JarTier(String material, int capacity) {
        this.material = material;
        this.capacity = capacity;
    }
}
