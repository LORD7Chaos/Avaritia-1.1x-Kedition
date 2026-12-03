package morph.avaritia.lib.common;

/*
 * Created by WanionCane(https://github.com/WanionCane).
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import morph.avaritia.lib.common.matching.matcher.*;

import javax.annotation.Nonnull;

@SuppressWarnings("unused")
public final class CraftTweakerHelper
{
	public static final String NULL = "null";

	private CraftTweakerHelper() {}

	public static String MatcherToCtFormat(@Nonnull final AbstractMatcher<?> matcher)
	{
		final ItemStack itemStack = matcher.getStack();
		if (matcher instanceof EmptyMatcher)
			return NULL;
		else if (matcher instanceof ItemStackMatcher) {
			final StringBuilder formatBuilder = new StringBuilder().append('<');
			formatBuilder.append(itemStack.getItem().getRegistryName());
			if (itemStack.getItemDamage() > 0)
				formatBuilder.append(':').append(itemStack.getItemDamage());
			formatBuilder.append('>');
			if (itemStack.getCount() > 1)
				formatBuilder.append(" * ").append(itemStack.getCount());
			return formatBuilder.toString();
		} else if (matcher instanceof AnyDamageMatcher) {
			final StringBuilder formatBuilder = new StringBuilder().append('<');
			formatBuilder.append(itemStack.getItem().getRegistryName()).append(":*>");
			if (itemStack.getCount() > 1)
				formatBuilder.append(" * ").append(itemStack.getCount());
			return formatBuilder.toString();
		} else if (matcher instanceof NbtMatcher) {
			final boolean greaterThanOne = itemStack.getCount() > 1;
			final StringBuilder formatBuilder = new StringBuilder();
			if (greaterThanOne)
				formatBuilder.append('(');
			formatBuilder.append('<').append(itemStack.getItem().getRegistryName());
			if (itemStack.getItemDamage() > 0)
				formatBuilder.append(':').append(itemStack.getItemDamage());
			formatBuilder.append('>');
			if (greaterThanOne)
				formatBuilder.append(" * ").append(itemStack.getCount()).append(')');
			final NBTTagCompound nbtTagCompound = itemStack.getTagCompound();
			if (nbtTagCompound != null)
				formatBuilder.append(".withTag(").append(NBTUtils.formatNbt(nbtTagCompound)).append(')');
			return formatBuilder.toString();
		} else if (matcher instanceof OreDictMatcher) {
			return "<ore:" + OreDictionary.getOreName(((OreDictMatcher) matcher).getOre()) + ">";
		} else return NULL;
	}
}
