package morph.avaritia.compat.farmersdelight.item;

import com.wdcftgg.farmersdelightlegacy.common.item.ItemSkillet;
import morph.avaritia.init.ModItems;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.IRarity;

public class ItemFDSkillet extends ItemSkillet {
    public static final String TRAIL_TAG = "AvaritiaSkilletTrail";
    public ItemFDSkillet(Block block) {
        super(block);
        setMaxDamage(0);
    }
    @Override
    public boolean hitEntity(ItemStack stack, EntityLivingBase target, EntityLivingBase attacker) {
        if (!attacker.world.isRemote) {
            double dx = target.posX - attacker.posX;
            double dz = target.posZ - attacker.posZ;
            double length = Math.sqrt(dx * dx + dz * dz);
            if (length > 0) {
                dx /= length;
                dz /= length;
            }
            target.addVelocity(dx * 2.5D, 1.8D, dz * 2.5D);
            target.velocityChanged = true;
            target.getEntityData().setInteger(TRAIL_TAG, 20);
        }
        return true;
    }
    @Override
    public boolean onBlockDestroyed(ItemStack stack, net.minecraft.world.World world,
                                    net.minecraft.block.state.IBlockState state, net.minecraft.util.math.BlockPos pos,
                                    EntityLivingBase entity) {
        return true;
    }
    @Override
    public IRarity getForgeRarity(ItemStack stack) {
        return ModItems.COSMIC_RARITY;
    }
}
