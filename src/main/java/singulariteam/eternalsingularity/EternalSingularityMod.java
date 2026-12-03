package singulariteam.eternalsingularity;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import singulariteam.eternalsingularity.item.EternalSingularityItem;
import singulariteam.eternalsingularity.proxy.CommonProxy;

import javax.annotation.Nonnull;
import java.io.File;

public class EternalSingularityMod {
	public static Logger logger = LogManager.getLogger("EternalSingularity");
	public static CommonProxy proxy;

	public static final CreativeTabs creativeTabs = new CreativeTabs(Reference.MOD_ID) {
		@SideOnly(Side.CLIENT)
		@Nonnull
		@Override
		public ItemStack createIcon() {
			return new ItemStack(EternalSingularityItem.instance);
		}
	};

	public static void preInit(final File configDir, final boolean client) {
		proxy = createProxy(client);
		proxy.preInit(new File(configDir, Reference.MOD_ID + ".cfg"));
	}

	public static void init() {
		if (proxy != null)
			proxy.init();
	}

	public static void postInit() {
		if (proxy != null)
			proxy.postInit();
	}

	private static CommonProxy createProxy(final boolean client) {
		try {
			return (CommonProxy) Class.forName(client ? "singulariteam.eternalsingularity.proxy.ClientProxy" : "singulariteam.eternalsingularity.proxy.CommonProxy").newInstance();
		} catch (final Exception e) {
			throw new IllegalStateException("Unable to create the Eternal Singularity proxy", e);
		}
	}
}
