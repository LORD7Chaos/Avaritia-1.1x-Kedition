package morph.avaritia.compat.farmersdelight.item;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.compat.farmersdelight.FDFoodEffects;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemFDSpecialFood extends ItemFDFood {
    public enum Kind {
        RECORD_COOKIE, EXPERIENCE_JELLY, CAKE_SLICE, CATALYST_COOKIE, MILK
    }

    private final Kind kind;

    public ItemFDSpecialFood(Kind kind, int hunger, float saturation) {
        this(kind, hunger, saturation, null);
    }

    public ItemFDSpecialFood(Kind kind, int hunger, float saturation, FDFoodEffects.Effects effects) {
        super(hunger, saturation, effects);
        this.kind = kind;
    }

    @Override
    public void onFoodEaten(ItemStack stack, World world, EntityPlayer player) {
        super.onFoodEaten(stack, world, player);
        if (world.isRemote) {
            return;
        }
        switch (kind) {
            case RECORD_COOKIE:
                playRandomSound(world, player);
                break;
            case EXPERIENCE_JELLY:
                mend(player, 100);
                break;
            case CAKE_SLICE:
                player.removePotionEffect(MobEffects.POISON);
                player.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 400, 1));
                player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 6000, 0));
                player.addPotionEffect(new PotionEffect(MobEffects.FIRE_RESISTANCE, 6000, 0));
                player.addPotionEffect(new PotionEffect(MobEffects.ABSORPTION, 2400, 3));
                break;
            case CATALYST_COOKIE:
                upgradeEffects(player);
                break;
            case MILK:
                removeHarmfulEffects(player);
                break;
            default:
                break;
        }
    }

    private static void playRandomSound(World world, EntityPlayer player) {
        List<SoundEvent> sounds = new ArrayList<>(ForgeRegistries.SOUND_EVENTS.getValuesCollection());
        if (!sounds.isEmpty()) {
            SoundEvent sound = sounds.get(world.rand.nextInt(sounds.size()));
            world.playSound(null, player.posX, player.posY, player.posZ, sound, SoundCategory.PLAYERS,
                    1.0F, 0.8F + world.rand.nextFloat() * 0.4F);
        }
    }

    private static void mend(EntityPlayer player, int experience) {
        List<ItemStack> gear = new ArrayList<>(player.inventory.armorInventory);
        gear.add(player.getHeldItemMainhand());
        gear.add(player.getHeldItemOffhand());
        for (ItemStack stack : gear) {
            if (experience > 0 && !stack.isEmpty() && stack.isItemDamaged()
                    && net.minecraft.enchantment.EnchantmentHelper.getEnchantmentLevel(
                    net.minecraft.init.Enchantments.MENDING, stack) > 0) {
                int repair = Math.min(experience * 2, stack.getItemDamage());
                stack.setItemDamage(stack.getItemDamage() - repair);
                experience -= repair / 2;
            }
        }
        if (experience > 0) {
            player.addExperience(experience);
        }
    }
    private static void upgradeEffects(EntityPlayer player) {
        for (PotionEffect effect : new ArrayList<>(player.getActivePotionEffects())) {
            PotionEffect stronger = new PotionEffect(effect.getPotion(), effect.getDuration(),
                    effect.getAmplifier() + 1, effect.getIsAmbient(), effect.doesShowParticles());
            player.removePotionEffect(effect.getPotion());
            player.addPotionEffect(stronger);
        }
    }
    private static void removeHarmfulEffects(EntityPlayer player) {
        for (PotionEffect effect : new ArrayList<>(player.getActivePotionEffects())) {
            Boolean bad = ObfuscationReflectionHelper.getPrivateValue(Potion.class, effect.getPotion(), "field_76418_K");
            if (bad) {
                player.removePotionEffect(effect.getPotion());
            }
        }
    }

    @Override
    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        super.addInformation(stack, world, tooltip, flag);
        if (kind == Kind.CATALYST_COOKIE) {
            tooltip.add(I18n.format("tooltip.avaritia.fd.infinity_catalyst_cookie"));
        }
    }
}
