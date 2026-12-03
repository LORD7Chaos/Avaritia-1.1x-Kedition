package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;

public class TileNeutroniumManaPool extends TileAvaritiaManaPool {
    public static final int CAPACITY = 100000000;

    public TileNeutroniumManaPool() {
        super(CAPACITY, "tile.avaritia.neutronium_mana_pool.name", AvaritiaManaPoolIntegration.neutroniumPool);
    }
}
