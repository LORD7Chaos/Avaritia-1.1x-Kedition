package morph.avaritia.init;

import net.minecraftforge.common.config.Config;

@Config(modid = "avaritia", name = "avaritia_dense_collectors")
public class DenseCollectorConfig {
    @Config.Name("Dense neutron collection time")
    @Config.RangeInt(min = 1)
    public static int production_ticks = 7111;
}
