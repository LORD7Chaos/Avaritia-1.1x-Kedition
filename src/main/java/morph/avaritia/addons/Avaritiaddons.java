package morph.avaritia.addons;

/*
 * Derived from Avaritiaddons by WanionCane (https://github.com/WanionCane).
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

import morph.avaritia.Avaritia;
import morph.avaritia.addons.block.chest.ItemBlockAvaritiaddonsChest;
import morph.avaritia.addons.network.ExtremeAutoCrafterGhostTransferMessage;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import javax.annotation.Nonnull;

public final class Avaritiaddons
{
	public static final int
			GUI_ID_EXTREME_AUTO_CRAFTER = 20,
			GUI_ID_INFINITY_COMPRESSOR = 21,
			GUI_ID_COMPRESSED_CHEST = 22,
			GUI_ID_INFINITY_CHEST = 23;

	public static final CreativeTabs creativeTabs = new CreativeTabs(Reference.MOD_ID)
	{
		@Override
		@Nonnull
		@SideOnly(Side.CLIENT)
		public ItemStack createIcon()
		{
			return new ItemStack(ItemBlockAvaritiaddonsChest.INSTANCE, 1, 1);
		}
	};

	public static Avaritia instance;
	public static SimpleNetworkWrapper networkWrapper;

	private static boolean initialised = false;

	private Avaritiaddons() {}

	public static CreativeTabs getCreativeTab()
	{
		return creativeTabs;
	}

	public static synchronized void preInit()
	{
		if (initialised)
			return;
		initialised = true;
		instance = Avaritia.instance;
		networkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.NETWORK_CHANNEL);
		int d = 0;
		networkWrapper.registerMessage(ExtremeAutoCrafterGhostTransferMessage.Handler.class, ExtremeAutoCrafterGhostTransferMessage.class, d++, Side.SERVER);
		networkWrapper.registerMessage(ExtremeAutoCrafterGhostTransferMessage.Handler.class, ExtremeAutoCrafterGhostTransferMessage.class, d, Side.CLIENT);
	}
}
