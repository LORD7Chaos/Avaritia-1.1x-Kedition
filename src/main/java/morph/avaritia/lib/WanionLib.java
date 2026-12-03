package morph.avaritia.lib;

/*
 * Derived from WanionLib by WanionCane (https://github.com/WanionCane).
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/.
 */

import morph.avaritia.lib.client.ClientTickHandler;
import morph.avaritia.lib.common.Dependencies;
import morph.avaritia.lib.proxy.CommonProxy;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class WanionLib
{
	public static SimpleNetworkWrapper networkWrapper;
	public static CommonProxy proxy;

	private static final Dependencies<IDependency> dependencies = new Dependencies<>();
	private static final Logger logger = LogManager.getLogger("Avaritia/WanionLib");
	private static boolean initialised = false;

	private WanionLib() {}

	public static Dependencies<IDependency> getDependencies()
	{
		return dependencies;
	}

	public static Logger getLogger()
	{
		return logger;
	}

	@SideOnly(Side.CLIENT)
	public static ClientTickHandler getClientTickHandler()
	{
		return dependencies.get(ClientTickHandler.class);
	}

	public static synchronized void preInit()
	{
		if (initialised)
			return;
		initialised = true;
		proxy = createProxy();
		networkWrapper = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.NETWORK_CHANNEL);
		proxy.registerMessages();
	}

	private static CommonProxy createProxy()
	{
		if (FMLCommonHandler.instance().getSide().isClient()) {
			try {
				return (CommonProxy) Class.forName("morph.avaritia.lib.proxy.ClientProxy").newInstance();
			} catch (final Exception e) {
				throw new IllegalStateException("Unable to create the Avaritia/WanionLib client proxy", e);
			}
		}
		return new CommonProxy();
	}

	public interface IDependency {}
}
