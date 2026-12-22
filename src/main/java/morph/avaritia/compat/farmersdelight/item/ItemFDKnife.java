package morph.avaritia.compat.farmersdelight.item;

import com.wdcftgg.farmersdelightlegacy.api.knife.ItemKnifeBase;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.common.IRarity;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class ItemFDKnife extends ItemKnifeBase implements FDHalo {
    public enum Kind {
        PLAIN, NEUTRONIUM, INFINITY
    }

    private final IRarity rarity;
    private final Kind kind;

    public ItemFDKnife(ToolMaterial material, IRarity rarity, Kind kind) {
        super(material, material.getAttackDamage());
        this.rarity = rarity;
        this.kind = kind;
        if (kind == Kind.INFINITY) {
            setMaxDamage(0);
        }
    }

    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        if (kind == Kind.NEUTRONIUM && !attacker.world.isRemote) {
            Potion overweight = ForgeRegistries.POTIONS.getValue(new ResourceLocation("avaritia", "overweight"));
            if (overweight != null) {
                target.addPotionEffect(new PotionEffect(overweight, 100));
            }
        }
        return kind == Kind.INFINITY || super.hitEntity(stack, target, attacker);
    }

    @Override
    public void onUpdate(ItemStack stack, World world, net.minecraft.entity.Entity entity, int slot, boolean selected) {
        ensureLooting(stack);
    }
    @Override
    public void onCreated(ItemStack stack, World world, net.minecraft.entity.player.EntityPlayer player) {
        ensureLooting(stack);
    }
    private void ensureLooting(ItemStack stack) {
        if (kind == Kind.INFINITY
                && net.minecraft.enchantment.EnchantmentHelper.getEnchantmentLevel(Enchantments.LOOTING, stack) < 10) {
            stack.addEnchantment((Enchantment) Enchantments.LOOTING, 10);
        }
    }
    @Override
    public boolean isDamageable() {
        return kind != Kind.INFINITY && super.isDamageable();
    }
    @Override
    public boolean hasEffect(ItemStack stack) {
        return false;
    }
    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return rarity;
    }
}
