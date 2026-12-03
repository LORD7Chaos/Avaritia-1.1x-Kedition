package morph.avaritia.compat.botania;

import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class InfinityManaSpreaderIntegration {
    public static BlockInfinityManaSpreader block;
    private InfinityManaSpreaderIntegration() {}

    public static void preInit() {
        block = ModBlocks.registerBlock(new BlockInfinityManaSpreader());
        ModBlocks.registerItemBlock(block);
        GameRegistry.registerTileEntity(TileInfinityManaSpreader.class, new ResourceLocation("avaritia", "infinity_mana_spreader"));
    }

    public static void initRecipes() {
        ItemStack infinity = new ItemStack(ModBlocks.resource, 1, 1);
        ItemStack terrasteel = new ItemStack(vazkii.botania.common.block.ModBlocks.storage, 1, 1);
        ItemStack elven = new ItemStack(vazkii.botania.common.block.ModBlocks.spreader, 1, 2);
        ItemStack gaia = new ItemStack(vazkii.botania.common.block.ModBlocks.spreader, 1, 3);
        BotaniaAPI.registerRuneAltarRecipe(new ItemStack(block), 20000000,
            gaia, elven.copy(), elven.copy(),
            infinity.copy(), infinity.copy(), infinity.copy(), infinity.copy(),
            ModItems.infinity_ingot.copy(), ModItems.infinity_ingot.copy(),
            ModItems.infinity_ingot.copy(), ModItems.infinity_ingot.copy(),
            ModItems.infinity_catalyst.copy(), ModItems.infinity_catalyst.copy(),
            terrasteel.copy(), terrasteel.copy(),
            new ItemStack(vazkii.botania.common.item.ModItems.rune, 1, 8));
    }
}
