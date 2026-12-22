package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;
import morph.avaritia.handler.ConfigHandler;

public class TileInfinityManaPool extends TileAvaritiaManaPool {
    public TileInfinityManaPool() {
        super(ConfigHandler.infinityPoolMana, "tile.avaritia.infinity_mana_pool.name", AvaritiaManaPoolIntegration.infinityPool);
    }
}
