package morph.avaritia.compat.farmersdelight.item;

import com.wdcftgg.farmersdelightlegacy.common.item.ItemFoodTooltip.FoodEffectEntry;
import java.util.List;
import morph.avaritia.compat.farmersdelight.FDFoodEffects;
import morph.avaritia.init.ModItems;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.common.IRarity;
import net.minecraftforge.fml.common.registry.ForgeRegistries;

public class ItemFDStew extends ItemBlock {
    private final FDFoodEffects.Effects effects;
    public ItemFDStew(net.minecraft.block.Block block, FDFoodEffects.Effects effects) {
        super(block);
        this.effects = effects;
        setMaxStackSize(1);
    }
    @Override
    public EnumActionResult onItemUse(EntityPlayer player, World world, BlockPos pos, EnumHand hand, EnumFacing facing,
                                      float hitX, float hitY, float hitZ) {
        return player.isSneaking()
                ? super.onItemUse(player, world, pos, hand, facing, hitX, hitY, hitZ)
                : EnumActionResult.PASS;
    }
    @Override
    public ActionResult<ItemStack> onItemRightClick(World world, EntityPlayer player, EnumHand hand) {
        ItemStack stack = player.getHeldItem(hand);
        if (!player.canEat(true)) {
            return new ActionResult<>(EnumActionResult.FAIL, stack);
        }
        player.setActiveHand(hand);
        return new ActionResult<>(EnumActionResult.SUCCESS, stack);
    }
    @Override
    public ItemStack onItemUseFinish(ItemStack stack, World world, EntityLivingBase entity) {
        if (entity instanceof EntityPlayer && !world.isRemote) {
            ((EntityPlayer) entity).getFoodStats().addStats(15, 14.0F);
            apply(entity, effects.entries());
        }
        return stack;
    }
    public static void apply(EntityLivingBase entity, List<FoodEffectEntry> entries) {
        for (FoodEffectEntry entry : entries) {
            Potion potion = ForgeRegistries.POTIONS.getValue(entry.getEffectId());
            if (potion != null) {
                entity.addPotionEffect(new PotionEffect(potion, entry.getDuration(), entry.getAmplifier()));
            }
        }
    }
    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.EAT;
    }
    @Override
    public int getMaxItemUseDuration(ItemStack stack) {
        return 32;
    }
    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return ModItems.COSMIC_RARITY;
    }
}
