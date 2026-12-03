package morph.avaritia.init;

import java.util.function.Consumer;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.handler.ConfigHandler;
import morph.avaritia.item.ItemArmorInfinity;
import morph.avaritia.item.ItemEndestPearl;
import morph.avaritia.item.ItemFracturedOre;
import morph.avaritia.item.ItemMatterCluster;
import morph.avaritia.item.ItemResource;
import morph.avaritia.item.ItemSingularity;
import morph.avaritia.item.tools.ItemAxeInfinity;
import morph.avaritia.item.tools.ItemBowInfinity;
import morph.avaritia.item.tools.ItemHoeInfinity;
import morph.avaritia.item.tools.ItemPickaxeInfinity;
import morph.avaritia.item.tools.ItemShovelInfinity;
import morph.avaritia.item.tools.ItemSwordInfinity;
import morph.avaritia.item.tools.ItemSwordSkulls;
import net.minecraft.init.MobEffects;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class ModItems {
   public static EnumRarity COSMIC_RARITY = EnumHelper.addRarity("COSMIC", TextFormatting.RED, "Cosmic");
   public static ItemResource resource;
   public static ItemSingularity singularity;
   public static morph.avaritia.item.ItemCustomSingularity custom_singularity;
   public static ItemSwordInfinity infinity_sword;
   public static ItemBowInfinity infinity_bow;
   public static ItemPickaxeInfinity infinity_pickaxe;
   public static ItemShovelInfinity infinity_shovel;
   public static ItemAxeInfinity infinity_axe;
   public static ItemHoeInfinity infinity_hoe;
   public static morph.avaritia.item.ItemMatrixArmor crystal_matrix_helmet;
   public static morph.avaritia.item.ItemMatrixArmor crystal_matrix_chestplate;
   public static morph.avaritia.item.ItemMatrixArmor crystal_matrix_leggings;
   public static morph.avaritia.item.ItemMatrixArmor crystal_matrix_boots;
   public static morph.avaritia.item.ItemMatrixArmor neutronium_helmet;
   public static morph.avaritia.item.ItemMatrixArmor neutronium_chestplate;
   public static morph.avaritia.item.ItemMatrixArmor neutronium_leggings;
   public static morph.avaritia.item.ItemMatrixArmor neutronium_boots;
   public static ItemArmorInfinity infinity_helmet;
   public static ItemArmorInfinity infinity_chestplate;
   public static ItemArmorInfinity infinity_pants;
   public static ItemArmorInfinity infinity_boots;
   public static ItemSwordSkulls skull_sword;
   public static Item crystal_matrix_sword;
   public static Item crystal_matrix_pickaxe;
   public static Item crystal_matrix_axe;
   public static Item crystal_matrix_shovel;
   public static Item crystal_matrix_hoe;
   public static Item neutronium_sword;
   public static Item neutronium_pickaxe;
   public static Item neutronium_axe;
   public static Item neutronium_shovel;
   public static Item neutronium_hoe;
   public static Item infinity_coal;

   public static ItemEndestPearl endest_pearl;
   public static ItemFood ultimate_stew;
   public static ItemFood cosmic_meatballs;
   public static ItemFracturedOre fractured_ore;
   public static ItemMatterCluster matter_cluster;
   public static ItemStack ironSingularity;
   public static ItemStack goldSingularity;
   public static ItemStack lapisSingularity;
   public static ItemStack redstoneSingularity;
   public static ItemStack quartzSingularity;
   public static ItemStack copperSingularity;
   public static ItemStack tinSingularity;
   public static ItemStack leadSingularity;
   public static ItemStack silverSingularity;
   public static ItemStack nickelSingularity;
   public static ItemStack claySingularity;
   public static ItemStack diamond_lattice;
   public static ItemStack crystal_matrix_ingot;
   public static ItemStack neutron_pile;
   public static ItemStack neutron_nugget;
   public static ItemStack neutronium_ingot;
   public static ItemStack infinity_catalyst;
   public static ItemStack infinity_ingot;

   public static ItemStack record_fragment;
   public static ItemStack starfuel;
   public static ItemStack neutronium_gear;
   public static Item extremely_primordial_pearl;
   public static Item akashic_record;
   public static Item crystal_studded_cosmic_neutronium_caster;
   public static Item armok_orb;

   public static void init() {
      resource = registerItem(new ItemResource(Avaritia.tab, "resource"));
      diamond_lattice = resource.registerItem("diamond_lattice", EnumRarity.UNCOMMON);
      crystal_matrix_ingot = resource.registerItem("crystal_matrix_ingot", EnumRarity.RARE);
      neutron_pile = resource.registerItem("neutron_pile", EnumRarity.UNCOMMON);
      neutron_nugget = resource.registerItem("neutron_nugget", EnumRarity.UNCOMMON);
      neutronium_ingot = resource.registerItem("neutronium_ingot", EnumRarity.RARE);
      infinity_catalyst = resource.registerItem("infinity_catalyst", EnumRarity.EPIC);
      infinity_ingot = resource.registerItem("infinity_ingot", COSMIC_RARITY);

      record_fragment = resource.registerItem("record_fragment", COSMIC_RARITY);
      starfuel = resource.registerItem("starfuel", EnumRarity.RARE);
      neutronium_gear = resource.registerItem("neutronium_gear", EnumRarity.RARE);
      singularity = registerItem(new ItemSingularity(Avaritia.tab, "singularity"));
      custom_singularity = registerItem(new morph.avaritia.item.ItemCustomSingularity());
      ironSingularity = singularity.registerItem("iron");
      goldSingularity = singularity.registerItem("gold");
      lapisSingularity = singularity.registerItem("lapis");
      redstoneSingularity = singularity.registerItem("redstone");
      quartzSingularity = singularity.registerItem("quartz");
      copperSingularity = singularity.registerItem("copper");
      tinSingularity = singularity.registerItem("tin");
      leadSingularity = singularity.registerItem("lead");
      silverSingularity = singularity.registerItem("silver");
      nickelSingularity = singularity.registerItem("nickel");
      claySingularity = singularity.registerItem("clay");
      infinity_sword = registerItem(new ItemSwordInfinity());
      infinity_bow = registerItem(new ItemBowInfinity());
      infinity_pickaxe = registerItem(new ItemPickaxeInfinity());
      infinity_shovel = registerItem(new ItemShovelInfinity());
      infinity_axe = registerItem(new ItemAxeInfinity());
      infinity_hoe = registerItem(new ItemHoeInfinity());
      infinity_helmet = new ItemArmorInfinity(EntityEquipmentSlot.HEAD);
      infinity_helmet.setTranslationKey("avaritia:infinity_helmet");
      registerItem((Item)infinity_helmet.setRegistryName("infinity_helmet"));
      infinity_chestplate = new ItemArmorInfinity(EntityEquipmentSlot.CHEST);
      infinity_chestplate.setTranslationKey("avaritia:infinity_chestplate");
      registerItem((Item)infinity_chestplate.setRegistryName("infinity_chestplate"));
      infinity_pants = new ItemArmorInfinity(EntityEquipmentSlot.LEGS);
      infinity_pants.setTranslationKey("avaritia:infinity_pants");
      registerItem((Item)infinity_pants.setRegistryName("infinity_pants"));
      infinity_boots = new ItemArmorInfinity(EntityEquipmentSlot.FEET);
      infinity_boots.setTranslationKey("avaritia:infinity_boots");
      registerItem((Item)infinity_boots.setRegistryName("infinity_boots"));
      crystal_matrix_sword = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Sword("crystal_matrix"));
      crystal_matrix_pickaxe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Pickaxe("crystal_matrix"));
      crystal_matrix_axe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Axe("crystal_matrix"));
      crystal_matrix_shovel = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Shovel("crystal_matrix"));
      crystal_matrix_hoe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Hoe("crystal_matrix"));
      neutronium_sword = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Sword("neutronium"));
      neutronium_pickaxe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Pickaxe("neutronium"));
      neutronium_axe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Axe("neutronium"));
      neutronium_shovel = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Shovel("neutronium"));
      neutronium_hoe = registerItem(new morph.avaritia.item.tools.ItemEndlessTools.Hoe("neutronium"));
      morph.avaritia.item.tools.ItemEndlessTools.CRYSTAL.setRepairItem(crystal_matrix_ingot);
      morph.avaritia.item.tools.ItemEndlessTools.NEUTRON.setRepairItem(neutronium_ingot);
      crystal_matrix_helmet = registerItem(new morph.avaritia.item.ItemMatrixArmor("crystal_matrix", "helmet", EntityEquipmentSlot.HEAD));
      crystal_matrix_chestplate = registerItem(new morph.avaritia.item.ItemMatrixArmor("crystal_matrix", "chestplate", EntityEquipmentSlot.CHEST));
      crystal_matrix_leggings = registerItem(new morph.avaritia.item.ItemMatrixArmor("crystal_matrix", "leggings", EntityEquipmentSlot.LEGS));
      crystal_matrix_boots = registerItem(new morph.avaritia.item.ItemMatrixArmor("crystal_matrix", "boots", EntityEquipmentSlot.FEET));
      neutronium_helmet = registerItem(new morph.avaritia.item.ItemMatrixArmor("neutronium", "helmet", EntityEquipmentSlot.HEAD));
      neutronium_chestplate = registerItem(new morph.avaritia.item.ItemMatrixArmor("neutronium", "chestplate", EntityEquipmentSlot.CHEST));
      neutronium_leggings = registerItem(new morph.avaritia.item.ItemMatrixArmor("neutronium", "leggings", EntityEquipmentSlot.LEGS));
      neutronium_boots = registerItem(new morph.avaritia.item.ItemMatrixArmor("neutronium", "boots", EntityEquipmentSlot.FEET));
      morph.avaritia.item.ItemMatrixArmor.CRYSTAL_MATRIX.setRepairItem(crystal_matrix_ingot);
      morph.avaritia.item.ItemMatrixArmor.NEUTRONIUM.setRepairItem(neutronium_ingot);
      skull_sword = registerItem(new ItemSwordSkulls());
      infinity_coal = registerItem(new morph.avaritia.item.ItemInfinityCoal());
      endest_pearl = registerItem(new ItemEndestPearl());
      ultimate_stew = new ItemFood(20, 20.0F, false);
      registerItem((Item)ultimate_stew.setRegistryName("ultimate_stew"));
      ultimate_stew.setPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 300, 1), 1.0F).setTranslationKey("avaritia:ultimate_stew").setCreativeTab(Avaritia.tab);
      cosmic_meatballs = new ItemFood(20, 20.0F, false);
      registerItem((Item)cosmic_meatballs.setRegistryName("cosmic_meatballs"));
      cosmic_meatballs.setPotionEffect(new PotionEffect(MobEffects.STRENGTH, 300, 1), 1.0F)
         .setTranslationKey("avaritia:cosmic_meatballs")
         .setCreativeTab(Avaritia.tab);
      if (ConfigHandler.fracturedOres) {
         fractured_ore = registerItem(new ItemFracturedOre());
         ItemFracturedOre.parseOreDictionary();
      }

      matter_cluster = registerItem(new ItemMatterCluster());
   }

   public static <V extends Item> V registerItem(V item) {
      registerImpl(item, ForgeRegistries.ITEMS::register);
      return item;
   }

   public static <V extends IForgeRegistryEntry<V>> V registerImpl(V registryObject, Consumer<V> registerCallback) {
      registerCallback.accept(registryObject);
      if (registryObject instanceof IModelRegister) {
         Avaritia.proxy.addModelRegister((IModelRegister)registryObject);
      }

      return registryObject;
   }
}
