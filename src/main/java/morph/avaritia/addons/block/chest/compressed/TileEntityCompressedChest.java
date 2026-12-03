package morph.avaritia.addons.block.chest.compressed;

/*
 * Created by WanionCane(https://github.com/WanionCane).
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.wrapper.InvWrapper;
import morph.avaritia.addons.block.chest.TileEntityAvaritiaddonsChest;
import morph.avaritia.addons.AddonsClient;

import javax.annotation.Nonnull;

public final class TileEntityCompressedChest extends TileEntityAvaritiaddonsChest
{
	public TileEntityCompressedChest()
	{
		addCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, new InvWrapper(this));
	}

	@Override
	public int getSizeInventory()
	{
		return 243;
	}

	@Nonnull
	@Override
	public String getDefaultName()
	{
		return "container.compressed_chest.name";
	}

	@Override
	@SideOnly(Side.CLIENT)
	protected ResourceLocation getTexture()
	{
		return AddonsClient.COMPRESSED_CHEST_TEXTURE;
	}
}
