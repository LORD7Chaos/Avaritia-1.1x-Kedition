package morph.avaritia.addons;

/*
 * Derived from Avaritiaddons by WanionCane (https://github.com/WanionCane).
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

import morph.avaritia.addons.block.chest.ItemBlockAvaritiaddonsChest;
import morph.avaritia.addons.block.extremeautocrafter.ItemBlockExtremeAutoCrafter;
import morph.avaritia.addons.block.glass.ItemBlockInfinityGlass;
import morph.avaritia.addons.block.infinitycompressor.ItemBlockInfinityCompressor;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.recipe.AvaritiaRecipeManager;
import morph.avaritia.recipe.compressor.CompressorRecipe;
import morph.avaritia.recipe.extreme.ExtremeShapelessRecipe;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.util.NonNullList;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.oredict.OreIngredient;

public final class AddonsRecipes
{
	private AddonsRecipes() {}

	public static void init()
	{
		final Config config = Config.INSTANCE;
		if (config.createAutoExtremeTableRecipe)
			GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "extremeautocrafter"), null, new ItemStack(ItemBlockExtremeAutoCrafter.INSTANCE, 1), " S ", "NCN", " N ", 'S', config.shouldUseRedstoneSingularity ? Ingredient.fromStacks(ModItems.redstoneSingularity) : "blockRedstone", 'N', config.shouldUseNeutroniumIngot ? "blockCosmicNeutronium" : "nuggetCosmicNeutronium", 'C', Ingredient.fromStacks(new ItemStack(ModBlocks.extremeCraftingTable)));
		if (config.createCompressedChestRecipe) {
			if (config.compressedChestUsesObsidianChest && Loader.isModLoaded("ironchest")) {
				final Item iron_chest = Item.getByNameOrId("ironchest:iron_chest");
				if (iron_chest != null)
					GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "compressed_chest"), null, new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0), "CCC", "CCC", "CCC", 'C', Ingredient.fromStacks(new ItemStack(iron_chest, 1, 6)));
			}
			else if (config.hardCompressedChestRecipe) {
				if (config.hardCompressedChestRecipeUsesNeutroniumCompressor) {
					final CompressorRecipe compressedChestRecipe = new CompressorRecipe(new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0), config.howManyChestsShouldTheCompressorTake, true, NonNullList.withSize(1, Ingredient.fromItem(Item.getItemFromBlock(Blocks.CHEST))));
					compressedChestRecipe.setRegistryName(new ResourceLocation(Reference.MOD_ID, "compressed_chest"));
					AvaritiaRecipeManager.COMPRESSOR_RECIPES.put(compressedChestRecipe.getRegistryName(), compressedChestRecipe);
				} else {
					final ExtremeShapelessRecipe compressedChestRecipe = new ExtremeShapelessRecipe(NonNullList.withSize(81, new OreIngredient("chest")), new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0));
					compressedChestRecipe.setRegistryName(new ResourceLocation(Reference.MOD_ID, "compressed_chest"));
					AvaritiaRecipeManager.EXTREME_RECIPES.put(compressedChestRecipe.getRegistryName(), compressedChestRecipe);
				}
			} else
				GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "compressed_chest"), null, new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0), "CCC", "CCC", "CCC", 'C', Ingredient.fromItem(Item.getItemFromBlock(Blocks.CHEST)));
		}
		if (config.createInfinityChestRecipe) {
			if (config.hardInfinityChestRecipe)
				GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_chest"), null, new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 1), "INI", "BCB", "IBI", 'I', "ingotInfinity", 'N', "blockCosmicNeutronium", 'B', "blockInfinity", 'C', Ingredient.fromStacks(new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0)));
			else
				GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_chest"), null, new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 1), "TNT", "ICI", "TIT", 'T', Ingredient.fromStacks(ModItems.infinity_catalyst), 'N', "blockCosmicNeutronium", 'I', "ingotInfinity", 'C', Ingredient.fromStacks(new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 0)));
		}
		if (config.createInfinityCompressorRecipe) {
			if (config.hardInfinityCompressorRecipe)
				GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_compressor"), null, new ItemStack(ItemBlockInfinityCompressor.INSTANCE, 1), "III", "ICI", "III", 'I', "ingotInfinity", 'C', Ingredient.fromStacks(new ItemStack(ModBlocks.neutronium_compressor, 1)));
			else
				GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_compressor"), null, new ItemStack(ItemBlockInfinityCompressor.INSTANCE, 1), "TTT", "TCT", "TTT", 'T', Ingredient.fromStacks(ModItems.infinity_catalyst), 'C', Ingredient.fromStacks(new ItemStack(ModBlocks.neutronium_compressor, 1)));
		}
		OreDictionary.registerOre("glassInfinity", new ItemStack(ItemBlockInfinityGlass.INSTANCE, 1));
		if (config.createInfinityGlassRecipe) {
			GameRegistry.addShapedRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_glass"), null, new ItemStack(ItemBlockInfinityGlass.INSTANCE, 1), "GGG", "GIG", "GGG", 'G', "blockGlass", 'I', "blockInfinity");
			GameRegistry.addShapelessRecipe(new ResourceLocation(Reference.MOD_ID, "infinity_block"), null, new ItemStack(ModBlocks.resource, 1, 1), new OreIngredient("glassInfinity"));
		}
	}
}
