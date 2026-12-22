package morph.avaritia.compat.farmersdelight.item;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IRarity;

public class ItemFDSeeds extends ItemSeeds {
    private IRarity rarity = EnumRarity.COMMON;

    public ItemFDSeeds(Block crop) {
        super(crop, Blocks.FARMLAND);
    }

    public ItemFDSeeds rarity(IRarity value) {
        this.rarity = value;
        return this;
    }

    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return rarity;
    }
}
