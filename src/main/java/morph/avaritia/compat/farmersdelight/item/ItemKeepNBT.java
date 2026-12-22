package morph.avaritia.compat.farmersdelight.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IRarity;

public class ItemKeepNBT extends ItemBlock {
    private final IRarity rarity;
    public ItemKeepNBT(Block block, IRarity rarity) {
        super(block);
        this.rarity = rarity;
        setMaxStackSize(1);
    }
    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return rarity;
    }
}
