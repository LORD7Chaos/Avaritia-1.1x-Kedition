package morph.avaritia.compat.enderio;

import java.util.ArrayList;
import java.util.List;
import morph.avaritia.compat.enderio.item.ItemEnderIOCapacitor;
import morph.avaritia.compat.enderio.item.ItemEnderIOTiered;
import morph.avaritia.handler.ConfigHandler;
import morph.avaritia.init.ModBlocks;
import morph.avaritia.init.ModItems;
import morph.avaritia.util.Lumberjack;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;
import org.apache.logging.log4j.Level;

public final class EnderIOCompat {
    public static final List<ItemEnderIOTiered> BALLS = new ArrayList<>();
    public static final List<ItemEnderIOCapacitor> CAPACITORS = new ArrayList<>();
    public static final CreativeTabs TAB = new CreativeTabs("avaritia.enderio") {
        @Override
        public ItemStack createIcon() {
            return CAPACITORS.get(EnderIOTier.INFINITY.ordinal()).charged();
        }
    };
    private static final int ENDER_CAPACITOR = 2;
    private static final int BALLS_PER_CRAFT = 24;

    private EnderIOCompat() {
    }

    public static void preInit() {
        for (EnderIOTier tier : EnderIOTier.values()) {
            BALLS.add(register(new ItemEnderIOTiered(tier), "grinding_ball_" + tier.id));
            CAPACITORS.add(register(new ItemEnderIOCapacitor(tier), "capacitor_" + tier.id));
        }
        if (net.minecraftforge.fml.common.Loader.isModLoaded("enderioconduits")) {
            morph.avaritia.compat.enderio.conduit.AvaritiaConduits.preInit();
        }
    }

    private static <T extends Item> T register(T item, String name) {
        item.setRegistryName("avaritia", name);
        item.setTranslationKey("avaritia." + name);
        item.setCreativeTab(TAB);
        ModBlocks.registerItem(item);
        return item;
    }

    public static void sendGrindingBalls() {
        StringBuilder xml = new StringBuilder("<?xml version=\"1.0\" encoding=\"UTF-8\"?>")
                .append("<enderio:recipes xmlns:enderio=\"http://enderio.com/recipes\">");
        for (EnderIOTier tier : EnderIOTier.values()) {
            int i = tier.ordinal();
            xml.append("<grindingball name=\"Avaritia ").append(tier.id).append(" ball\"")
                    .append(" grinding=\"").append(ConfigHandler.enderIOBallGrinding[i]).append('"')
                    .append(" chance=\"").append(ConfigHandler.enderIOBallChance[i]).append('"')
                    .append(" power=\"").append(ConfigHandler.enderIOBallPower[i]).append('"')
                    .append(" durability=\"").append(ConfigHandler.enderIOBallDurability[i]).append("\">")
                    .append("<item name=\"").append(BALLS.get(i).getRegistryName()).append("\"/>")
                    .append("</grindingball>");
        }
        xml.append("</enderio:recipes>");
        FMLInterModComms.sendMessage("enderio", "recipe:xml", xml.toString());
    }

    public static void initRecipes() {
        if (net.minecraftforge.fml.common.Loader.isModLoaded("enderioconduits")) {
            morph.avaritia.compat.enderio.conduit.AvaritiaConduits.init();
        }
        balls(0, ModItems.crystal_matrix_ingot);
        balls(1, ModItems.neutronium_ingot);
        balls(2, ModItems.infinity_ingot);

        Item capacitor = ForgeRegistries.ITEMS.getValue(new ResourceLocation("enderio", "item_basic_capacitor"));
        if (capacitor == null) {
            Lumberjack.log(Level.WARN, "Ender IO capacitor item not found, skipping Avaritia capacitor recipes");
            return;
        }
        capacitor(0, ModItems.crystal_matrix_ingot, new ItemStack(capacitor, 1, ENDER_CAPACITOR), ModItems.diamond_lattice);
        capacitor(1, ModItems.neutronium_ingot, CAPACITORS.get(0), ModItems.neutron_pile);
        capacitor(2, ModItems.infinity_ingot, CAPACITORS.get(1), ModItems.neutronium_gear);
    }

    private static void balls(int tier, Object ingot) {
        ItemEnderIOTiered ball = BALLS.get(tier);
        shaped(ball.getRegistryName().getPath(), new ItemStack(ball, BALLS_PER_CRAFT), " I ", "III", " I ", 'I', ingot);
    }

    private static void capacitor(int tier, Object ingot, Object previous, Object core) {
        ItemEnderIOCapacitor result = CAPACITORS.get(tier);
        shaped(result.getRegistryName().getPath(), result.charged(), " I ", "CXC", " I ",
                'I', ingot, 'C', previous, 'X', core);
    }

    private static void shaped(String name, ItemStack result, Object... recipe) {
        GameRegistry.addShapedRecipe(new ResourceLocation("avaritia", name), null, result, recipe);
    }
}
