package morph.avaritia.compat.spartanweaponry;

import com.google.common.collect.Multimap;
import com.oblivioussp.spartanweaponry.api.ToolMaterialEx;
import com.oblivioussp.spartanweaponry.item.ItemDagger;
import com.oblivioussp.spartanweaponry.item.ItemLongsword;
import com.oblivioussp.spartanweaponry.item.ItemKatana;
import com.oblivioussp.spartanweaponry.item.ItemScythe;
import com.oblivioussp.spartanweaponry.item.ItemSaber;
import com.oblivioussp.spartanweaponry.item.ItemRapier;
import com.oblivioussp.spartanweaponry.item.ItemGreatsword;
import com.oblivioussp.spartanweaponry.item.ItemHammer;
import com.oblivioussp.spartanweaponry.item.ItemWarhammer;
import com.oblivioussp.spartanweaponry.item.ItemSpear;
import com.oblivioussp.spartanweaponry.item.ItemHalberd;
import com.oblivioussp.spartanweaponry.item.ItemPike;
import com.oblivioussp.spartanweaponry.item.ItemLance;
import com.oblivioussp.spartanweaponry.item.ItemLongbow;
import com.oblivioussp.spartanweaponry.item.ItemCrossbow;
import com.oblivioussp.spartanweaponry.item.ItemThrowingKnife;
import com.oblivioussp.spartanweaponry.item.ItemThrowingAxe;
import com.oblivioussp.spartanweaponry.item.ItemJavelin;
import com.oblivioussp.spartanweaponry.item.ItemBoomerang;
import com.oblivioussp.spartanweaponry.item.ItemBattleaxe;
import com.oblivioussp.spartanweaponry.item.ItemMace;
import com.oblivioussp.spartanweaponry.item.ItemGlaive;
import com.oblivioussp.spartanweaponry.item.ItemQuarterstaff;
import com.oblivioussp.spartanweaponry.item.ItemParryingDagger;
import com.oblivioussp.spartanweaponry.item.ItemCaestus;
import com.oblivioussp.spartanweaponry.item.ItemClub;
import java.nio.charset.StandardCharsets;
import java.util.UUID;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

final class SWEndlessItems {
    private SWEndlessItems() {
    }
    private static Multimap<String, AttributeModifier> withSpeed(Multimap<String, AttributeModifier> attributes,
            EntityEquipmentSlot slot, Item item) {
        if (slot == EntityEquipmentSlot.MAINHAND || slot == EntityEquipmentSlot.OFFHAND) {
            String name = item.getRegistryName().getPath();
            double bonus = name.endsWith(SWContent.NEUTRONIUM) ? 0.04D : 0.03D;
            UUID id = UUID.nameUUIDFromBytes(("avaritia:endless:" + name).getBytes(StandardCharsets.UTF_8));
            attributes.put(SharedMonsterAttributes.MOVEMENT_SPEED.getName(),
                    new AttributeModifier(id, "Endless tool speed", bonus, 1));
        }
        return attributes;
    }
    static final class Dagger extends ItemDagger {
        Dagger(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Longsword extends ItemLongsword {
        Longsword(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Katana extends ItemKatana {
        Katana(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Scythe extends ItemScythe {
        Scythe(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Saber extends ItemSaber {
        Saber(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Rapier extends ItemRapier {
        Rapier(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Greatsword extends ItemGreatsword {
        Greatsword(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Hammer extends ItemHammer {
        Hammer(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Warhammer extends ItemWarhammer {
        Warhammer(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Spear extends ItemSpear {
        Spear(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Halberd extends ItemHalberd {
        Halberd(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Pike extends ItemPike {
        Pike(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Lance extends ItemLance {
        Lance(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Longbow extends ItemLongbow {
        Longbow(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Crossbow extends ItemCrossbow {
        Crossbow(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class ThrowingKnife extends ItemThrowingKnife {
        ThrowingKnife(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class ThrowingAxe extends ItemThrowingAxe {
        ThrowingAxe(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Javelin extends ItemJavelin {
        Javelin(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Boomerang extends ItemBoomerang {
        Boomerang(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Battleaxe extends ItemBattleaxe {
        Battleaxe(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Mace extends ItemMace {
        Mace(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Glaive extends ItemGlaive {
        Glaive(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Quarterstaff extends ItemQuarterstaff {
        Quarterstaff(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class ParryingDagger extends ItemParryingDagger {
        ParryingDagger(String name, ToolMaterialEx tier) {
            super(name, "avaritia", tier);
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Caestus extends ItemCaestus {
        Caestus(String name, ToolMaterialEx tier) {
            super(name, tier);
            modId = "avaritia";
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
    static final class Club extends ItemClub {
        Club(String name, ToolMaterialEx tier) {
            super(name, tier, tier.getMaxUses());
            modId = "avaritia";
        }
        @Override
        public Multimap<String, AttributeModifier> getAttributeModifiers(EntityEquipmentSlot slot, ItemStack stack) {
            return withSpeed(super.getAttributeModifiers(slot, stack), slot, this);
        }
    }
}
