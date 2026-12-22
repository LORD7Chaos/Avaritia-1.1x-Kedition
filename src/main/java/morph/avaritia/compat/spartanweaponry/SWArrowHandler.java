package morph.avaritia.compat.spartanweaponry;

import com.oblivioussp.spartanweaponry.item.ItemCrossbow;
import com.oblivioussp.spartanweaponry.item.ItemLongbow;
import morph.avaritia.api.IInfiniteDamage;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBow;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public final class SWArrowHandler {
    @SubscribeEvent
    public void onArrow(EntityJoinWorldEvent event) {
        if (event.getWorld().isRemote || !(event.getEntity() instanceof EntityArrow) || event.getEntity().ticksExisted > 0) {
            return;
        }
        EntityArrow arrow = (EntityArrow) event.getEntity();
        if (!(arrow.shootingEntity instanceof EntityLivingBase)) {
            return;
        }
        EntityLivingBase shooter = (EntityLivingBase) arrow.shootingEntity;
        Item weapon = shooter.getHeldItemMainhand().getItem();
        if (!isLauncher(weapon)) {
            weapon = shooter.getHeldItemOffhand().getItem();
        }
        if (isLauncher(weapon) && weapon instanceof IInfiniteDamage) {
            arrow.setDamage(SWContent.infinity.getAttackDamage());
        }
    }
    private static boolean isLauncher(Item item) {
        return item instanceof ItemBow || item instanceof ItemLongbow || item instanceof ItemCrossbow;
    }
}
