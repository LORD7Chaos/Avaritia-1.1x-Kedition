package morph.avaritia.item.tools;

import com.google.common.collect.Multimap;
import java.util.UUID;
import morph.avaritia.Avaritia;
import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.init.ModItems;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.*;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public final class ItemEndlessTools {
    private ItemEndlessTools() {}
    public static final Item.ToolMaterial CRYSTAL = EnumHelper.addToolMaterial("ENDLESS_CRYSTAL", 5, 2401, 120F, 48F, 17);
    public static final Item.ToolMaterial NEUTRON = EnumHelper.addToolMaterial("ENDLESS_NEUTRON", 6, 3152, 300F, 97F, 21);
    private static Item.ToolMaterial tier(String material) {return material.equals("neutronium") ? NEUTRON : CRYSTAL;}
    private static double speed(String material) {return material.equals("neutronium") ? 0.04D : 0.03D;}
    private static void setup(Item item, String material, String kind) {
        item.setRegistryName(material+"_"+kind);
        item.setTranslationKey("avaritia:"+material+"_"+kind);
        item.setCreativeTab(Avaritia.tab);
    }
    private static Multimap<String,AttributeModifier> bonus(Multimap<String,AttributeModifier> map, EntityEquipmentSlot slot, String material, int id) {
        if (slot == EntityEquipmentSlot.MAINHAND || slot == EntityEquipmentSlot.OFFHAND) {
            UUID uuid = UUID.nameUUIDFromBytes(("avaritia:endless:"+material+":"+id).getBytes(java.nio.charset.StandardCharsets.UTF_8));
            map.put(SharedMonsterAttributes.MOVEMENT_SPEED.getName(), new AttributeModifier(uuid, "Endless tool speed", speed(material), 1));
        }
        return map;
    }
    private static float specialSpeed(float normal, IBlockState state) {
        ResourceLocation key = state.getBlock().getRegistryName();
        if (key != null) {
            String name = key.toString();
            if (name.startsWith("endless:needs_crystal_tool")) return 150000F;
            if (name.startsWith("endless:needs_neutron_tool")) return 1000000F;
        }
        return normal;
    }
    @SideOnly(Side.CLIENT)
    private static void model(Item item) {
        ModelLoader.setCustomModelResourceLocation(item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory"));
    }
    public static class Sword extends ItemSword implements IModelRegister {
        private final String material;
        public Sword(String material) { super(tier(material)); this.material=material; setup(this, material, "sword"); }
        @Override public Multimap<String,AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {return bonus(super.getAttributeModifiers(slot,stack),slot,material,4);}
        @SideOnly(Side.CLIENT) @Override public void registerModels() {model(this);}
    }
    public static class Pickaxe extends ItemPickaxe implements IModelRegister {
        private final String material;
        public Pickaxe(String material) { super(tier(material)); this.material=material; setup(this, material, "pickaxe"); }
        @Override public Multimap<String,AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {return bonus(super.getAttributeModifiers(slot,stack),slot,material,5);}
        @SideOnly(Side.CLIENT) @Override public void registerModels() {model(this);}
        @Override public float getDestroySpeed(ItemStack stack, IBlockState state) {return specialSpeed(super.getDestroySpeed(stack,state),state);}
    }
    public static class Axe extends ItemAxe implements IModelRegister {
        private final String material;
        public Axe(String material) { super(tier(material), 2F, -3.0F); this.material=material; setup(this, material, "axe"); }
        @Override public Multimap<String,AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {return bonus(super.getAttributeModifiers(slot,stack),slot,material,6);}
        @SideOnly(Side.CLIENT) @Override public void registerModels() {model(this);}
        @Override public float getDestroySpeed(ItemStack stack, IBlockState state) {return specialSpeed(super.getDestroySpeed(stack,state),state);}
    }
    public static class Shovel extends ItemSpade implements IModelRegister {
        private final String material;
        public Shovel(String material) { super(tier(material)); this.material=material; setup(this, material, "shovel"); }
        @Override public Multimap<String,AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {return bonus(super.getAttributeModifiers(slot,stack),slot,material,7);}
        @SideOnly(Side.CLIENT) @Override public void registerModels() {model(this);}
        @Override public float getDestroySpeed(ItemStack stack, IBlockState state) {return specialSpeed(super.getDestroySpeed(stack,state),state);}
    }
    public static class Hoe extends ItemHoe implements IModelRegister {
        private final String material;
        public Hoe(String material) { super(tier(material)); this.material=material; setup(this, material, "hoe"); }
        @Override public Multimap<String,AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {Multimap<String,AttributeModifier> attributes = com.google.common.collect.HashMultimap.create();
            if (slot == EntityEquipmentSlot.MAINHAND) {
                attributes.put(SharedMonsterAttributes.ATTACK_DAMAGE.getName(), new AttributeModifier(ATTACK_DAMAGE_MODIFIER, "Tool modifier", material.equals("neutronium") ? 97D : 48D, 0));
                attributes.put(SharedMonsterAttributes.ATTACK_SPEED.getName(), new AttributeModifier(ATTACK_SPEED_MODIFIER, "Tool modifier", -3D, 0));
            }
            return bonus(attributes,slot,material,8);}
        @SideOnly(Side.CLIENT) @Override public void registerModels() {model(this);}
        @Override public float getDestroySpeed(ItemStack stack, IBlockState state) {return specialSpeed(super.getDestroySpeed(stack,state),state);}
    }
}
