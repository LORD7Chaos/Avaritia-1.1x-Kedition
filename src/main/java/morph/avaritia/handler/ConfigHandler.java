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
      general = config.getTag("mana_pools");
      general.setComment("Mana capacity of the Avaritia mana pools, from 1000 to 2147483647. A pool holding more than the new capacity loses the excess. A vanilla Botania pool holds 1000000.");
      crystalMatrixPoolMana = Math.max(1000, general.getTag("crystal_matrix_capacity").setDefaultInt(10000000).getInt());
      neutroniumPoolMana = Math.max(1000, general.getTag("neutronium_capacity").setDefaultInt(100000000).getInt());
      infinityPoolMana = Math.max(1000, general.getTag("infinity_capacity").setDefaultInt(1000000000).getInt());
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
      config.save();
   }
}
