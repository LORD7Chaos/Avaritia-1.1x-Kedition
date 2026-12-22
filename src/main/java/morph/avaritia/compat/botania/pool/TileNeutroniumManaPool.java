package morph.avaritia.compat.botania.pool;

import morph.avaritia.compat.botania.AvaritiaManaPoolIntegration;
import morph.avaritia.handler.ConfigHandler;

public class TileNeutroniumManaPool extends TileAvaritiaManaPool {
    public TileNeutroniumManaPool() {
        super(ConfigHandler.neutroniumPoolMana, "tile.avaritia.neutronium_mana_pool.name", AvaritiaManaPoolIntegration.neutroniumPool);
    }
}
