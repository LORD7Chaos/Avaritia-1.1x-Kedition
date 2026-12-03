package morph.avaritia.item;

import com.google.common.collect.Multimap;
import java.util.UUID;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemMatrixArmor extends ItemArmor implements IModelRegister {
   public static final ArmorMaterial CRYSTAL_MATRIX = EnumHelper.addArmorMaterial(
      "avaritia_crystal_matrix", "avaritia:crystal_matrix", 99, new int[]{11, 16, 19, 10}, 17, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 3.0F
   );
   public static final ArmorMaterial NEUTRONIUM = EnumHelper.addArmorMaterial(
      "avaritia_neutronium", "avaritia:neutronium", 199, new int[]{19, 25, 29, 18}, 21, SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND, 5.0F
   );

   private static final double[] CRYSTAL_HEALTH = {1.5D, 4.0D, 3.0D, 1.5D};
   private static final double[] NEUTRONIUM_HEALTH = {3.0D, 8.0D, 6.0D, 3.0D};
   private static final UUID[] UUID_HEALTH = uuids("4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0001", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0002", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0003", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0004");
   private static final UUID[] UUID_SPEED = uuids("4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0011", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0012", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0013", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0014");
   private static final UUID[] UUID_ATTACK_SPEED = uuids("4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0021", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0022", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0023", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0024");
   private static final UUID[] UUID_KNOCKBACK = uuids("4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0031", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0032", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0033", "4b1b0d70-1e2b-4c75-9f0a-6a0f3d9b0034");

   private final String set;
   private final boolean neutronium;

   public ItemMatrixArmor(String set, String suffix, EntityEquipmentSlot slot) {
      super("neutronium".equals(set) ? NEUTRONIUM : CRYSTAL_MATRIX, 0, slot);
      this.set = set;
      this.neutronium = "neutronium".equals(set);
      this.setRegistryName(set + "_" + suffix);
      this.setTranslationKey("avaritia:" + set + "_" + suffix);
      this.setCreativeTab(Avaritia.tab);
   }

   private static UUID[] uuids(String... values) {
      UUID[] out = new UUID[values.length];
      for (int i = 0; i < values.length; i++) {
         out[i] = UUID.fromString(values[i]);
      }
      return out;
   }

   private static int tableIndex(EntityEquipmentSlot slot) {
      switch (slot) {
         case HEAD: return 0;
         case CHEST: return 1;
         case LEGS: return 2;
         default: return 3;
      }
   }

   @Override
   public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
      Multimap<String, AttributeModifier> map = super.getAttributeModifiers(slot, stack);
      if (slot == this.armorType) {
         int i = tableIndex(slot);
         String name = "avaritia:" + this.set;
         double health = (this.neutronium ? NEUTRONIUM_HEALTH : CRYSTAL_HEALTH)[i];
         map.put(SharedMonsterAttributes.MAX_HEALTH.getName(), new AttributeModifier(UUID_HEALTH[i], name + " max health", health, 0));
         map.put(SharedMonsterAttributes.MOVEMENT_SPEED.getName(), new AttributeModifier(UUID_SPEED[i], name + " speed", this.neutronium ? 0.04D : 0.03D, 1));
         map.put(SharedMonsterAttributes.KNOCKBACK_RESISTANCE.getName(), new AttributeModifier(UUID_KNOCKBACK[i], name + " knockback resistance", this.neutronium ? 0.2D : 0.1D, 0));
         if (this.neutronium) {
            map.put(SharedMonsterAttributes.ATTACK_SPEED.getName(), new AttributeModifier(UUID_ATTACK_SPEED[i], name + " attack speed", 0.03D, 1));
         }
      }
      return map;
   }

   @Override
   public String getArmorTexture(ItemStack stack, Entity entity, EntityEquipmentSlot slot, String type) {
      return "avaritia:textures/models/armor/" + this.set + "_layer_" + (slot == EntityEquipmentSlot.LEGS ? 2 : 1) + ".png";
   }

   @Override
   public EnumRarity getRarity(ItemStack stack) {
      return this.neutronium ? EnumRarity.EPIC : EnumRarity.RARE;
   }

   @SideOnly(Side.CLIENT)
   @Override
   public void registerModels() {
      ModelLoader.setCustomModelResourceLocation(this, 0, new ModelResourceLocation(this.getRegistryName(), "inventory"));
   }

   public static void registerRecipes() {
      Ingredient ingot = Ingredient.fromStacks(morph.avaritia.init.ModItems.crystal_matrix_ingot);
      Ingredient lattice = Ingredient.fromStacks(morph.avaritia.init.ModItems.diamond_lattice);
      Ingredient block = Ingredient.fromStacks(new ItemStack(morph.avaritia.init.ModBlocks.resource, 1, 2));
      add("crystal_matrix_helmet", morph.avaritia.init.ModItems.crystal_matrix_helmet, "LIL", "I I", 'I', ingot, 'L', lattice);
      add("crystal_matrix_chestplate", morph.avaritia.init.ModItems.crystal_matrix_chestplate, "I I", "IBI", "III", 'I', ingot, 'B', block);
      add("crystal_matrix_leggings", morph.avaritia.init.ModItems.crystal_matrix_leggings, "IBI", "I I", "I I", 'I', ingot, 'B', block);
      add("crystal_matrix_boots", morph.avaritia.init.ModItems.crystal_matrix_boots, "L L", "I I", 'I', ingot, 'L', lattice);

      Ingredient nIngot = Ingredient.fromStacks(morph.avaritia.init.ModItems.neutronium_ingot);
      Ingredient nBlock = Ingredient.fromStacks(new ItemStack(morph.avaritia.init.ModBlocks.resource, 1, 0));
      add("neutronium_helmet", morph.avaritia.init.ModItems.neutronium_helmet, "IBI", "ICI", 'I', nIngot, 'B', nBlock, 'C', piece(morph.avaritia.init.ModItems.crystal_matrix_helmet));
      add("neutronium_chestplate", morph.avaritia.init.ModItems.neutronium_chestplate, "ICI", "IBI", "III", 'I', nIngot, 'B', nBlock, 'C', piece(morph.avaritia.init.ModItems.crystal_matrix_chestplate));
      add("neutronium_leggings", morph.avaritia.init.ModItems.neutronium_leggings, "IBI", "ICI", "I I", 'I', nIngot, 'B', nBlock, 'C', piece(morph.avaritia.init.ModItems.crystal_matrix_leggings));
      add("neutronium_boots", morph.avaritia.init.ModItems.neutronium_boots, "ICI", "I I", 'I', nIngot, 'C', piece(morph.avaritia.init.ModItems.crystal_matrix_boots));
   }

   private static Ingredient piece(ItemMatrixArmor armor) {
      return Ingredient.fromStacks(new ItemStack(armor));
   }

   private static void add(String name, ItemMatrixArmor result, Object... recipe) {
      net.minecraftforge.fml.common.registry.GameRegistry.addShapedRecipe(new net.minecraft.util.ResourceLocation("avaritia", name), null, new ItemStack(result), recipe);
   }
}
