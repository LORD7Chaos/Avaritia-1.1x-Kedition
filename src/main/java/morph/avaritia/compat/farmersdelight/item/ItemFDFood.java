package morph.avaritia.compat.farmersdelight.item;

import com.wdcftgg.farmersdelightlegacy.common.item.ItemFoodTooltip;
import java.util.Collections;
import java.util.function.Supplier;
import morph.avaritia.compat.farmersdelight.FDFoodEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.common.IRarity;

public class ItemFDFood extends ItemFoodTooltip implements FDHalo {
    private IRarity rarity = EnumRarity.COMMON;
    private EnumAction action = EnumAction.EAT;
    private Supplier<ItemStack> container;
    private boolean reusable;
    private boolean burns;

    public ItemFDFood(int hunger, float saturation) {
        super(hunger, saturation, false);
    }

    public ItemFDFood(int hunger, float saturation, FDFoodEffects.Effects effects) {
        super(hunger, saturation, false, effects == null ? Collections.emptyList() : effects.entries());
    }

    public ItemFDFood rarity(IRarity value) {
        this.rarity = value;
        return this;
    }

    public ItemFDFood drink() {
        this.action = EnumAction.DRINK;
        return this;
    }

    public ItemFDFood alwaysEdible() {
        setAlwaysEdible();
        return this;
    }

    public ItemFDFood reusable() {
        this.reusable = true;
        setMaxStackSize(1);
        return this;
    }
    public ItemFDFood single() {
        setMaxStackSize(1);
        return this;
    }
    public ItemFDFood returns(Supplier<ItemStack> value) {
        this.container = value;
        return this;
    }
    public ItemFDFood burns() {
        this.burns = true;
        return this;
    }
    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return action;
    }
    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return rarity;
    }
    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World world, EntityLivingBase entity) {
        ItemStack before = stack.copy();
        ItemStack result = super.onItemUseFinish(stack, world, entity);
        if (reusable) {
            return before;
        }
        if (burns && !world.isRemote) {
            entity.setFire(1);
        }
        if (container != null && entity instanceof EntityPlayer
                && !((EntityPlayer) entity).capabilities.isCreativeMode) {
            ItemStack empty = container.get();
            if (result.isEmpty()) {
                return empty;
            }
            if (!((EntityPlayer) entity).inventory.addItemStackToInventory(empty)) {
                ((EntityPlayer) entity).dropItem(empty, false);
            }
        }
        return result;
    }
}
