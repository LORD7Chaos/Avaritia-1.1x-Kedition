package morph.avaritia.compat.enderio.conduit;

import crazypants.enderio.base.conduit.registry.ConduitDefinition;
import crazypants.enderio.base.conduit.registry.ConduitRegistry;
import crazypants.enderio.base.conduit.registry.ConduitTypeDefinition;
import crazypants.enderio.conduits.conduit.item.ItemConduit;
import crazypants.enderio.conduits.conduit.liquid.AdvancedLiquidConduit;
import crazypants.enderio.conduits.conduit.power.IPowerConduitData;
import java.nio.charset.StandardCharsets;
import java.util.EnumMap;
import java.util.Map;
import java.util.UUID;
import morph.avaritia.compat.enderio.EnderIOCompat;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.util.Lumberjack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import org.apache.logging.log4j.Level;

public final class AvaritiaConduits {
    public static final Map<ConduitKind, ItemAvaritiaConduit> ITEMS = new EnumMap<>(ConduitKind.class);

    private AvaritiaConduits() {
    }

    public static EnderIOTier tier(int index) {
        EnderIOTier[] tiers = EnderIOTier.values();
        return tiers[Math.max(0, Math.min(tiers.length - 1, index))];
    }

    public static ItemStack stack(ConduitKind kind, EnderIOTier tier) {
        return new ItemStack(ITEMS.get(kind), 1, tier.ordinal());
    }

    public static void preInit() {
        ConduitTextures.load();
        for (EnderIOTier tier : EnderIOTier.values()) {
            IPowerConduitData.Registry.register(new TierPowerData(tier));
        }
        for (ConduitKind kind : ConduitKind.values()) {
            ItemAvaritiaConduit item = new ItemAvaritiaConduit(kind);
            item.setCreativeTab(EnderIOCompat.TAB);
            ITEMS.put(kind, item);
            ModBlocks.registerItem(item);
        }
    }

    public static void init() {
        register("item_conduit", ConduitRegistry.getNetwork(new ItemConduit()), TierItemConduit.class);
        register("fluid_conduit", ConduitRegistry.getNetwork(new AdvancedLiquidConduit()), TierFluidConduit.class);
        initRecipes();
    }

    private static void register(String name, ConduitTypeDefinition network,
            Class<? extends crazypants.enderio.base.conduit.IConduit> type) {
        UUID uuid = UUID.nameUUIDFromBytes(("avaritia:" + name).getBytes(StandardCharsets.UTF_8));
        ConduitRegistry.injectMember(new ConduitDefinition(network, uuid, type.asSubclass(
                crazypants.enderio.base.conduit.IServerConduit.class), type.asSubclass(
                crazypants.enderio.base.conduit.IClientConduit.class)));
    }

    private static void initRecipes() {
        recipes(ConduitKind.POWER, "item_power_conduit", 2);
        recipes(ConduitKind.FLUID, "item_liquid_conduit", 2);
        recipes(ConduitKind.ITEM, "item_item_conduit", 0);
    }

    private static void recipes(ConduitKind kind, String base, int meta) {
        Item item = ForgeRegistries.ITEMS.getValue(new ResourceLocation("enderio", base));
        if (item == null) {
            Lumberjack.log(Level.WARN, "Ender IO item " + base + " not found, skipping Avaritia conduit recipes");
            return;
        }
        Object[] ingots = {ModItems.crystal_matrix_ingot, ModItems.neutronium_ingot, ModItems.infinity_ingot};
        ItemStack previous = new ItemStack(item, 1, meta);
        for (EnderIOTier tier : EnderIOTier.values()) {
            ItemStack result = stack(kind, tier);
            result.setCount(2);
            GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", kind.id + "_" + tier.id), null, result,
                    "BBB", "CIC", "BBB", 'B', "itemConduitBinder", 'C', previous, 'I', ingots[tier.ordinal()]);
            previous = stack(kind, tier);
        }
    }
}
