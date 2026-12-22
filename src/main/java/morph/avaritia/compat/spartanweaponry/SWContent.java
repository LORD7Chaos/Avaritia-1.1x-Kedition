package morph.avaritia.compat.spartanweaponry;

import com.oblivioussp.spartanweaponry.api.ToolMaterialEx;
import com.oblivioussp.spartanweaponry.util.ConfigHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiFunction;
import morph.avaritia.init.ModBlocks;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class SWContent {
    public static final String CRYSTAL = "crystal_matrix";
    public static final String NEUTRONIUM = "neutronium";
    public static final String INFINITY = "infinity";
    public static final CreativeTabs TAB = new CreativeTabs("avaritia.sw") {
        @Override
        public ItemStack createIcon() {
            Item icon = get("longsword", INFINITY);
            return new ItemStack(icon != null ? icon : ITEMS.values().iterator().next());
        }
    };
    public static final Map<String, Item> ITEMS = new LinkedHashMap<>();

    static ToolMaterialEx crystal;
    static ToolMaterialEx neutronium;
    static ToolMaterialEx infinity;

    private SWContent() {
    }

    public static Item get(String weapon, String material) {
        return ITEMS.get(weapon + "_" + material);
    }

    static void register() {
        crystal = material(CRYSTAL, "ingotCrystalMatrix", 0x4A9D98, 0xBEFFFF, 5, 2401, 120.0F, 48.0F, 17);
        neutronium = material(NEUTRONIUM, "ingotCosmicNeutronium", 0x141416, 0x3E3E44, 6, 3152, 300.0F, 97.0F, 21);
        infinity = material(INFINITY, "ingotInfinity", 0x1B1B1E, 0xF8F8FA, 32, 9999, 9999.0F, 9999.0F, 200);
        add("dagger", ConfigHandler.disableDagger,
                (name, tier) -> new SWEndlessItems.Dagger(name, tier),
                (name, tier) -> new SWInfinityItems.Dagger(name, tier));
        add("longsword", ConfigHandler.disableLongsword,
                (name, tier) -> new SWEndlessItems.Longsword(name, tier),
                (name, tier) -> new SWInfinityItems.Longsword(name, tier));
        add("katana", ConfigHandler.disableKatana,
                (name, tier) -> new SWEndlessItems.Katana(name, tier),
                (name, tier) -> new SWInfinityItems.Katana(name, tier));
        add("scythe", ConfigHandler.disableScythe,
                (name, tier) -> new SWEndlessItems.Scythe(name, tier),
                (name, tier) -> new SWInfinityItems.Scythe(name, tier));
        add("saber", ConfigHandler.disableSaber,
                (name, tier) -> new SWEndlessItems.Saber(name, tier),
                (name, tier) -> new SWInfinityItems.Saber(name, tier));
        add("rapier", ConfigHandler.disableRapier,
                (name, tier) -> new SWEndlessItems.Rapier(name, tier),
                (name, tier) -> new SWInfinityItems.Rapier(name, tier));
        add("greatsword", ConfigHandler.disableGreatsword,
                (name, tier) -> new SWEndlessItems.Greatsword(name, tier),
                (name, tier) -> new SWInfinityItems.Greatsword(name, tier));
        add("hammer", ConfigHandler.disableHammer,
                (name, tier) -> new SWEndlessItems.Hammer(name, tier),
                (name, tier) -> new SWInfinityItems.Hammer(name, tier));
        add("warhammer", ConfigHandler.disableWarhammer,
                (name, tier) -> new SWEndlessItems.Warhammer(name, tier),
                (name, tier) -> new SWInfinityItems.Warhammer(name, tier));
        add("spear", ConfigHandler.disableSpear,
                (name, tier) -> new SWEndlessItems.Spear(name, tier),
                (name, tier) -> new SWInfinityItems.Spear(name, tier));
        add("halberd", ConfigHandler.disableHalberd,
                (name, tier) -> new SWEndlessItems.Halberd(name, tier),
                (name, tier) -> new SWInfinityItems.Halberd(name, tier));
        add("pike", ConfigHandler.disablePike,
                (name, tier) -> new SWEndlessItems.Pike(name, tier),
                (name, tier) -> new SWInfinityItems.Pike(name, tier));
        add("lance", ConfigHandler.disableLance,
                (name, tier) -> new SWEndlessItems.Lance(name, tier),
                (name, tier) -> new SWInfinityItems.Lance(name, tier));
        add("longbow", ConfigHandler.disableLongbow,
                (name, tier) -> new SWEndlessItems.Longbow(name, tier),
                (name, tier) -> new SWInfinityItems.Longbow(name, tier));
        add("crossbow", ConfigHandler.disableCrossbow,
                (name, tier) -> new SWEndlessItems.Crossbow(name, tier),
                (name, tier) -> new SWInfinityItems.Crossbow(name, tier));
        add("throwing_knife", ConfigHandler.disableThrowingKnife,
                (name, tier) -> new SWEndlessItems.ThrowingKnife(name, tier),
                (name, tier) -> new SWInfinityItems.ThrowingKnife(name, tier));
        add("throwing_axe", ConfigHandler.disableThrowingAxe,
                (name, tier) -> new SWEndlessItems.ThrowingAxe(name, tier),
                (name, tier) -> new SWInfinityItems.ThrowingAxe(name, tier));
        add("javelin", ConfigHandler.disableJavelin,
                (name, tier) -> new SWEndlessItems.Javelin(name, tier),
                (name, tier) -> new SWInfinityItems.Javelin(name, tier));
        add("boomerang", ConfigHandler.disableBoomerang,
                (name, tier) -> new SWEndlessItems.Boomerang(name, tier),
                (name, tier) -> new SWInfinityItems.Boomerang(name, tier));
        add("battleaxe", ConfigHandler.disableBattleaxe,
                (name, tier) -> new SWEndlessItems.Battleaxe(name, tier),
                (name, tier) -> new SWInfinityItems.Battleaxe(name, tier));
        add("mace", ConfigHandler.disableMace,
                (name, tier) -> new SWEndlessItems.Mace(name, tier),
                (name, tier) -> new SWInfinityItems.Mace(name, tier));
        add("glaive", ConfigHandler.disableGlaive,
                (name, tier) -> new SWEndlessItems.Glaive(name, tier),
                (name, tier) -> new SWInfinityItems.Glaive(name, tier));
        add("quarterstaff", ConfigHandler.disableQuarterstaff,
                (name, tier) -> new SWEndlessItems.Quarterstaff(name, tier),
                (name, tier) -> new SWInfinityItems.Quarterstaff(name, tier));
        add("parrying_dagger", ConfigHandler.disableParryingDagger,
                (name, tier) -> new SWEndlessItems.ParryingDagger(name, tier),
                (name, tier) -> new SWInfinityItems.ParryingDagger(name, tier));
        add("caestus", ConfigHandler.disableCaestus,
                (name, tier) -> new SWEndlessItems.Caestus(name, tier),
                (name, tier) -> new SWInfinityItems.Caestus(name, tier));
        add("club", ConfigHandler.disableClub,
                (name, tier) -> new SWEndlessItems.Club(name, tier),
                (name, tier) -> new SWInfinityItems.Club(name, tier));
    }
    private static ToolMaterialEx material(String name, String ore, int primary, int secondary, int level, int uses,
            float efficiency, float damage, int enchantability) {
        return new ToolMaterialEx(name, ore, "avaritia", primary, secondary, level, uses, efficiency, damage,
                enchantability);
    }
    private static void add(String weapon, boolean disabled, BiFunction<String, ToolMaterialEx, Item> plain,
            BiFunction<String, ToolMaterialEx, Item> cosmic) {
        if (disabled) {
            return;
        }
        put(weapon, CRYSTAL, crystal, plain);
        put(weapon, NEUTRONIUM, neutronium, plain);
        put(weapon, INFINITY, infinity, cosmic);
    }

    private static void put(String weapon, String material, ToolMaterialEx tier,
            BiFunction<String, ToolMaterialEx, Item> factory) {
        String name = weapon + "_" + material;
        Item item = factory.apply(name, tier);
        item.setCreativeTab(TAB);
        ITEMS.put(name, item);
        ModBlocks.registerItem(item);
    }
}
