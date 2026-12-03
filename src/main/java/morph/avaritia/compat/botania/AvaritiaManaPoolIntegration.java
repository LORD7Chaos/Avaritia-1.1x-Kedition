package morph.avaritia.compat.botania;

import morph.avaritia.block.BlockResource;
import morph.avaritia.compat.botania.pool.BlockAvaritiaManaPool;
import morph.avaritia.compat.botania.pool.TileCrystalMatrixManaPool;
import morph.avaritia.compat.botania.pool.TileInfinityManaPool;
import morph.avaritia.compat.botania.pool.TileNeutroniumManaPool;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.GameRegistry;

public final class AvaritiaManaPoolIntegration {
    public static BlockAvaritiaManaPool crystalMatrixPool;
    public static BlockAvaritiaManaPool neutroniumPool;
    public static BlockAvaritiaManaPool infinityPool;

    private AvaritiaManaPoolIntegration() {}


    public static void preInit() {
        crystalMatrixPool = ModBlocks.registerBlock(
                new BlockAvaritiaManaPool(
                        "crystal_matrix_mana_pool",
                        "crystal_matrix_mana_pool",
                        TileCrystalMatrixManaPool::new
                )
        );
        ModBlocks.crystal_matrix_mana_pool = crystalMatrixPool;
        ModBlocks.registerItemBlock(crystalMatrixPool);

        neutroniumPool = ModBlocks.registerBlock(
                new BlockAvaritiaManaPool(
                        "neutronium_mana_pool",
                        "neutronium_mana_pool",
                        TileNeutroniumManaPool::new
                )
        );
        ModBlocks.neutronium_mana_pool = neutroniumPool;
        ModBlocks.registerItemBlock(neutroniumPool);

        infinityPool = ModBlocks.registerBlock(
                new BlockAvaritiaManaPool(
                        "infinity_mana_pool",
                        "infinity_mana_pool",
                        TileInfinityManaPool::new
                )
        );
        ModBlocks.infinity_mana_pool = infinityPool;
        ModBlocks.registerItemBlock(infinityPool);

        GameRegistry.registerTileEntity(
                TileCrystalMatrixManaPool.class,
                new ResourceLocation("avaritia", "crystal_matrix_mana_pool")
        );

        GameRegistry.registerTileEntity(
                TileNeutroniumManaPool.class,
                new ResourceLocation("avaritia", "neutronium_mana_pool")
        );

        GameRegistry.registerTileEntity(
                TileInfinityManaPool.class,
                new ResourceLocation("avaritia", "infinity_mana_pool")
        );
    }


    public static void initRecipes() {
        ItemStack botaniaPool = new ItemStack(vazkii.botania.common.block.ModBlocks.pool, 1, 0);
        ItemStack crystal = new ItemStack(ModBlocks.resource, 1, BlockResource.Type.CRYSTAL_MATRIX.getMetadata());
        ItemStack neutronium = new ItemStack(ModBlocks.resource, 1, BlockResource.Type.NEUTRONIUM.getMetadata());
        ItemStack infinity = new ItemStack(ModBlocks.resource, 1, BlockResource.Type.INFINITY.getMetadata());
        ItemStack manasteel = new ItemStack(vazkii.botania.common.block.ModBlocks.storage, 1, 0);
        ItemStack terrasteel = new ItemStack(vazkii.botania.common.block.ModBlocks.storage, 1, 1);
        ItemStack gaia = new ItemStack(vazkii.botania.common.item.ModItems.manaResource, 1, 14);
        ItemStack manaRune = new ItemStack(vazkii.botania.common.item.ModItems.rune, 1, 8);
        ItemStack greedRune = new ItemStack(vazkii.botania.common.item.ModItems.rune, 1, 11);
        ItemStack prideRune = new ItemStack(vazkii.botania.common.item.ModItems.rune, 1, 15);

        BotaniaAPI.registerRuneAltarRecipe(new ItemStack(crystalMatrixPool), 500000,
            botaniaPool, crystal.copy(), crystal.copy(), crystal.copy(), crystal.copy(),
            ModItems.crystal_matrix_ingot.copy(), ModItems.crystal_matrix_ingot.copy(),
            manasteel.copy(), manasteel.copy(), manaRune.copy());

        BotaniaAPI.registerRuneAltarRecipe(new ItemStack(neutroniumPool), 5000000,
            new ItemStack(crystalMatrixPool), neutronium.copy(), neutronium.copy(), neutronium.copy(), neutronium.copy(),
            ModItems.neutronium_ingot.copy(), ModItems.neutronium_ingot.copy(),
            terrasteel.copy(), terrasteel.copy(), manaRune.copy(), greedRune);

        BotaniaAPI.registerRuneAltarRecipe(new ItemStack(infinityPool), 50000000,
            new ItemStack(neutroniumPool), infinity.copy(), infinity.copy(), infinity.copy(), infinity.copy(),
            ModItems.infinity_ingot.copy(), ModItems.infinity_ingot.copy(),
            ModItems.infinity_catalyst.copy(), ModItems.infinity_catalyst.copy(),
            gaia.copy(), gaia.copy(), manaRune.copy(), prideRune);
    }
}
