package morph.avaritia.compat.farmersdelight.block;

import java.util.function.Supplier;
import net.minecraft.block.BlockCrops;
import net.minecraft.item.Item;

public class BlockFDCrops extends BlockCrops {
    private final Supplier<Item> seed;
    private final Supplier<Item> crop;

    public BlockFDCrops(Supplier<Item> seed, Supplier<Item> crop) {
        this.seed = seed;
        this.crop = crop;
    }

    @Override
    protected Item getSeed() {
        return seed.get();
    }

    @Override
    protected Item getCrop() {
        return crop.get();
    }
}
