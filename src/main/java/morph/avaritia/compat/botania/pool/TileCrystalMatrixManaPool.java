package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;
import morph.avaritia.handler.ConfigHandler;

public class TileCrystalMatrixManaPool extends TileAvaritiaManaPool {
    public TileCrystalMatrixManaPool() {
        super(ConfigHandler.crystalMatrixPoolMana, "tile.avaritia.crystal_matrix_mana_pool.name", AvaritiaManaPoolIntegration.crystalMatrixPool);
    }
}
