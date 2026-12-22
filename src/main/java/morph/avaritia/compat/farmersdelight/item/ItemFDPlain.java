package morph.avaritia.compat.farmersdelight.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IRarity;

public class ItemFDPlain extends Item implements FDHalo {
    private final IRarity rarity;

    public ItemFDPlain(IRarity rarity) {
        this.rarity = rarity;
    }

    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return rarity;
    }
}
