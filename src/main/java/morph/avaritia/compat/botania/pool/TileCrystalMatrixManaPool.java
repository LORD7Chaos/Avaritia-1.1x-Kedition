package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;

public class TileCrystalMatrixManaPool extends TileAvaritiaManaPool {
    public static final int CAPACITY = 10000000;

    public TileCrystalMatrixManaPool() {
        super(CAPACITY, "tile.avaritia.crystal_matrix_mana_pool.name", AvaritiaManaPoolIntegration.crystalMatrixPool);
    }
}
