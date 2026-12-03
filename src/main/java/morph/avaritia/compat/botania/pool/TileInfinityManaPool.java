package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;

public class TileInfinityManaPool extends TileAvaritiaManaPool {
    public static final int CAPACITY = 1000000000;

    public TileInfinityManaPool() {
        super(CAPACITY, "tile.avaritia.infinity_mana_pool.name", AvaritiaManaPoolIntegration.infinityPool);
    }
}
