package morph.avaritia.handler;

import codechicken.lib.configuration.ConfigFile;
import codechicken.lib.configuration.ConfigTag;
import com.google.common.collect.Lists;
import java.io.File;
import morph.avaritia.util.Lumberjack;
import org.apache.logging.log4j.Level;

public class ConfigHandler {
   public static final String CONFIG_VERSION = "1.0";
   public static ConfigFile config;
   private static String current_version;
   public static boolean endStone = true;
   public static boolean bedrockBreaker = true;
   public static boolean boringFood = false;
   public static boolean fracturedOres = false;
   public static boolean verboseCraftTweekerLogging = false;
   public static boolean copper = true;
   public static boolean tin = true;
   public static boolean silver = true;
   public static boolean lead = true;
   public static boolean steel = true;
   public static boolean nickel = true;
   public static boolean enderium = true;
   public static boolean darkSteel = true;
   public static boolean clay = true;
   public static boolean cosmicCustomColour = false;
   public static int cosmicColour = 0xFFFFFF;
   public static int cosmicTextures = 8;
   public static boolean enderIO = true;
   public static final float[] enderIOBallGrinding = {2.0F, 3.0F, 5.0F};
   public static final float[] enderIOBallChance = {2.5F, 3.5F, 5.0F};
   public static final float[] enderIOBallPower = {0.6F, 0.4F, 0.2F};
   public static final int[] enderIOBallDurability = {200000, 1000000, 10000000};
   public static final float[] enderIOCapacitorLevel = {6.0F, 7.5F, 9.0F};
   public static final int[] enderIOConduitEnergy = {100000, 500000, 2500000};
   public static final int[] enderIOConduitFluidExtract = {1000, 4000, 16000};
   public static final int[] enderIOConduitFluidMaxIO = {4000, 16000, 64000};
   public static final int[] enderIOConduitItemSpeed = {4, 8, 16};
   public static int modifier = 0;
   public static int multiplier = 0;
   public static boolean ae2 = true;
   public static boolean thaumic = true;
   public static boolean botan = true;
   public static boolean farmersDelight = true;
   public static boolean spartanWeaponry = true;
   public static boolean thermalExpansion = true;
   public static boolean blood = true;
   public static boolean te = true;
   public static boolean forestry = true;
   public static int crystalMatrixPoolMana = 10000000;
   public static int neutroniumPoolMana = 100000000;
   public static int infinityPoolMana = 1000000000;
   public static double crystalMatrixKitSpeed = 2.0D;
   public static double neutroniumKitSpeed = 4.0D;
   public static double infinityKitSpeed = 8.0D;
   public static int crystalMatrixKitItems = 8;
   public static int neutroniumKitItems = 16;
   public static int infinityKitItems = 64;
   public static boolean thermalBatchUsesEnergy = false;
   public static boolean thermalConversionKits = true;
   private static boolean compressedFurnaceBatch = true;
   private static final int[] compressedFurnaceItems = {2, 4, 8};
   public static boolean compressedFurnaceBatchUsesFuel = false;

   public static void init(File file) {
      config = new ConfigFile(file, false);

      try {
         config.load();
      } catch (Exception e) {
         Lumberjack.big(Level.WARN, "Found forge based Avaritia config, the config will be wiped and defaults will be used.");
         config.clear();
         current_version = "1.0";
      }

      config.setTagVersion("1.0");
      loadConfig();
   }

   public static void loadConfig() {
      ConfigTag general = config.getTag("general");
      general.setComment("General configuration of Avaritia components.");
      ConfigTag tag = general.getTag("use_end_stone");
      tag.setComment("Disable to remove end stone out of some of Avaritia's recipes.");
      endStone = tag.setDefaultBoolean(true).getBoolean();
      tag = general.getTag("break_bedrock");
      tag.setComment("Disable if you don't want the World Breaker to break unbreakable blocks.");
      bedrockBreaker = tag.setDefaultBoolean(true).getBoolean();
      tag = general.getTag("boring_food");
      tag.setComment("Enable to keep the Ultimate Stew and Cosmic Meatballs from grabbing more ingredients.");
      boringFood = tag.setDefaultBoolean(false).getBoolean();
      tag = general.getTag("fractured_ores");
      tag.setComment("Enable if you don't have RotaryCraft installed and want some buggy fractured ores.");
      fracturedOres = tag.setDefaultBoolean(false).getBoolean();
      tag = general.getTag("aoe_trash_defaults");
      tag.setComment(
         "These are the OreDictionary ID's for default trashed items. These are synced from the server to the client. And will appear as defaults on the client also. Clients can override these, They are defaults not Musts."
      );
      String[] defaults = new String[]{"dirt", "sand", "gravel", "cobblestone", "netherrack", "stoneGranite", "stoneDiorite", "stoneAndesite"};
      tag.setDefaultStringList(Lists.newArrayList(defaults));
      AvaritiaEventHandler.defaultTrashOres.clear();
      AvaritiaEventHandler.defaultTrashOres.addAll(tag.getStringList());
      tag = general.getTag("verbose_craft_tweaker_logging");
      tag.setComment("Enables verbose logging of actions taken on avaritia by CraftTweaker scripts. Only effects CraftTweakers script log file.");
      verboseCraftTweekerLogging = tag.setDefaultBoolean(false).getBoolean();
      general = config.getTag("materials");
      general.setComment("Disable to stop using that material in recipes. Useful if a mod adds unobtainable placeholder ores.");
      copper = general.getTag("copper").setDefaultBoolean(true).getBoolean();
      tin = general.getTag("tin").setDefaultBoolean(true).getBoolean();
      silver = general.getTag("silver").setDefaultBoolean(true).getBoolean();
      lead = general.getTag("lead").setDefaultBoolean(true).getBoolean();
      nickel = general.getTag("nickel").setDefaultBoolean(true).getBoolean();
      steel = general.getTag("steel").setDefaultBoolean(true).getBoolean();
      enderium = general.getTag("enderium").setDefaultBoolean(true).getBoolean();
      darkSteel = general.getTag("dark_steel").setDefaultBoolean(true).getBoolean();
      clay = general.getTag("clay").setDefaultBoolean(true).getBoolean();
      general = config.getTag("compat");
      general.setComment("Disable to stop compat with other mods");
      ae2 = general.getTag("ae2").setDefaultBoolean(true).getBoolean();
      thaumic = general.getTag("thaumic").setDefaultBoolean(true).getBoolean();
      botan = general.getTag("botan").setDefaultBoolean(true).getBoolean();
      farmersDelight = general.getTag("farmersDelight").setDefaultBoolean(true).getBoolean();
      spartanWeaponry = general.getTag("spartanWeaponry").setDefaultBoolean(true).getBoolean();
      thermalExpansion = general.getTag("thermalExpansion").setDefaultBoolean(true).getBoolean();
      blood = general.getTag("blood").setDefaultBoolean(true).getBoolean();
      te = general.getTag("te").setDefaultBoolean(true).getBoolean();
      forestry = general.getTag("forestry").setDefaultBoolean(true).getBoolean();
      enderIO = config.getTag("compat").getTag("enderIO").setDefaultBoolean(true).getBoolean();
      loadEnderIO();
      general = config.getTag("mana_pools");
      general.setComment("Mana capacity of the Avaritia mana pools, from 1000 to 2147483647. A pool holding more than the new capacity loses the excess. A vanilla Botania pool holds 1000000.");
      crystalMatrixPoolMana = Math.max(1000, general.getTag("crystal_matrix_capacity").setDefaultInt(10000000).getInt());
      neutroniumPoolMana = Math.max(1000, general.getTag("neutronium_capacity").setDefaultInt(100000000).getInt());
      infinityPoolMana = Math.max(1000, general.getTag("infinity_capacity").setDefaultInt(1000000000).getInt());
      general = config.getTag("thermal_upgrades");
      general.setComment("Speed of Thermal Expansion machines and dynamos with an Avaritia upgrade kit, as a multiplier of their Resonant speed, from 1.0 to 1000.0. Each value is the total, they do not stack. Restart the game after changing.");
      crystalMatrixKitSpeed = decimal(general.getTag("crystal_matrix_speed").setDefaultString("2.0").getString(), 2.0D, 1.0D, 1000.0D);
      neutroniumKitSpeed = decimal(general.getTag("neutronium_speed").setDefaultString("4.0").getString(), 4.0D, 1.0D, 1000.0D);
      infinityKitSpeed = decimal(general.getTag("infinity_speed").setDefaultString("8.0").getString(), 8.0D, 1.0D, 1000.0D);
      tag = general.getTag("crystal_matrix_items");
      tag.setComment("How many times a machine with this kit repeats its recipe in one operation, from 1 (disabled) to 64. Limited by the input, the output space and the fluids. Dynamos are not affected.");
      crystalMatrixKitItems = Math.max(1, Math.min(64, tag.setDefaultInt(8).getInt()));
      neutroniumKitItems = Math.max(1, Math.min(64, general.getTag("neutronium_items").setDefaultInt(16).getInt()));
      infinityKitItems = Math.max(1, Math.min(64, general.getTag("infinity_items").setDefaultInt(64).getInt()));
      tag = general.getTag("batch_uses_energy");
      tag.setComment("Disabled, the whole operation costs as much energy as a single recipe. Enabled, every additional recipe also takes its energy from the machine buffer.");
      thermalBatchUsesEnergy = tag.setDefaultBoolean(false).getBoolean();
      tag = general.getTag("conversion_kits");
      tag.setComment("Adds the conversion kits, which upgrade a machine or dynamo of any lower tier at once.");
      thermalConversionKits = tag.setDefaultBoolean(true).getBoolean();
      general = config.getTag("compressed_furnaces");
      general.setComment("Items smelted per operation by the compressed furnaces, limited by the input and the output slot. Restart the game after changing.");
      tag = general.getTag("enabled");
      tag.setComment("Disabled, the compressed furnaces smelt one item per operation.");
      compressedFurnaceBatch = tag.setDefaultBoolean(true).getBoolean();
      String[] furnaces = {"compressed_items", "double_compressed_items", "triple_compressed_items"};
      for (int i = 0; i < furnaces.length; i++) {
         compressedFurnaceItems[i] = Math.max(1, Math.min(64, general.getTag(furnaces[i]).setDefaultInt(compressedFurnaceItems[i]).getInt()));
      }
      tag = general.getTag("batch_uses_fuel");
      tag.setComment("Disabled, the whole operation burns as much fuel as a single item. Enabled, every additional item also takes its burn time.");
      compressedFurnaceBatchUsesFuel = tag.setDefaultBoolean(false).getBoolean();
      general = config.getTag("balance");
      general.setComment("Balance modifications for the Compressor.");
      tag = general.getTag("cost_modifier");
      tag.setComment("Added to the existing modifier to make prices more expensive or cheaper. Can be negative.");
      modifier = tag.setDefaultInt(0).getInt();
      tag = general.getTag("cost_multiplier");
      tag.setComment("Added to the existing multiplier to make prices more expensive or cheaper. Can be negative.");
      multiplier = tag.setDefaultInt(0).getInt();
      general = config.getTag("cosmic_render");
      general.setComment("Client side settings of the cosmic render (Infinity tools and armor, singularities, ...).");
      tag = general.getTag("custom_colour");
      tag.setComment("Enable to recolour the cosmic render with the colour below. Disabled keeps the original look.");
      cosmicCustomColour = tag.setDefaultBoolean(false).getBoolean();
      tag = general.getTag("colour");
      tag.setComment("Colour of the cosmic render as a hex RRGGBB value, e.g. FF0000 for red, 00FFFF for cyan. Needs custom_colour.");
      cosmicColour = tag.setDefaultHex(0x7F3FFF).getHex() & 0xFFFFFF;
      tag = general.getTag("textures");
      tag.setComment("How many of the star textures the cosmic render uses, from 1 (only cosmic_0) to 16 (cosmic_0 to cosmic_15). The number of stars stays the same.");
      cosmicTextures = Math.max(1, Math.min(16, tag.setDefaultInt(8).getInt()));
      config.save();
   }

   public static int compressedFurnaceItems(int tier) {
      return compressedFurnaceBatch ? compressedFurnaceItems[Math.max(1, Math.min(3, tier)) - 1] : 1;
   }

   private static void loadEnderIO() {
      ConfigTag section = config.getTag("enderio");
      section.setComment("Ender IO grinding balls and capacitors. Ball multipliers go from 0.01 to 5.0, power below 1.0 saves energy. Capacitor levels go from 1.0 to 9.9 (Basic 1, Ender 3, Stellar 5). Restart the game after changing.");
      String[] names = {"crystal_matrix", "neutronium", "infinity"};
      for (int i = 0; i < names.length; i++) {
         String ball = names[i] + "_ball_";
         enderIOBallGrinding[i] = ballValue(section.getTag(ball + "grinding"), enderIOBallGrinding[i]);
         enderIOBallChance[i] = ballValue(section.getTag(ball + "chance"), enderIOBallChance[i]);
         enderIOBallPower[i] = ballValue(section.getTag(ball + "power"), enderIOBallPower[i]);
         enderIOBallDurability[i] = Math.max(1, section.getTag(ball + "durability").setDefaultInt(enderIOBallDurability[i]).getInt());
         String level = section.getTag(names[i] + "_capacitor_level").setDefaultString(String.valueOf(enderIOCapacitorLevel[i])).getString();
         enderIOCapacitorLevel[i] = (float) decimal(level, enderIOCapacitorLevel[i], 1.0D, 9.9D);
         String conduit = names[i] + "_conduit_";
         enderIOConduitEnergy[i] = positive(section.getTag(conduit + "energy_per_tick"), enderIOConduitEnergy[i], 1000000000);
         enderIOConduitFluidExtract[i] = positive(section.getTag(conduit + "fluid_extract_per_tick"), enderIOConduitFluidExtract[i], 1000000000);
         enderIOConduitFluidMaxIO[i] = positive(section.getTag(conduit + "fluid_max_io_per_tick"), enderIOConduitFluidMaxIO[i], 1000000000);
         enderIOConduitItemSpeed[i] = positive(section.getTag(conduit + "item_speed_multiplier"), enderIOConduitItemSpeed[i], 64);
      }
   }

   private static int positive(ConfigTag tag, int fallback, int max) {
      return Math.max(1, Math.min(max, tag.setDefaultInt(fallback).getInt()));
   }

   private static float ballValue(ConfigTag tag, float fallback) {
      String text = tag.setDefaultString(String.valueOf(fallback)).getString();
      return (float) decimal(text, fallback, 0.01D, 5.0D);
   }

   private static double decimal(String text, double fallback, double min, double max) {
      double value;
      try {
         value = Double.parseDouble(text.trim().replace(',', '.'));
      } catch (NumberFormatException e) {
         Lumberjack.log(Level.WARN, "Invalid number '" + text + "', using " + fallback);
         return fallback;
      }
      return Double.isNaN(value) ? fallback : Math.max(min, Math.min(max, value));
   }
}
