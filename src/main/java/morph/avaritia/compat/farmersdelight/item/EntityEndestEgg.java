package morph.avaritia.compat.farmersdelight.item;

import morph.avaritia.entity.EntityGapingVoid;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;

public class EntityEndestEgg extends EntityThrowable {
    public EntityEndestEgg(World world) {
        super(world);
    }
    public EntityEndestEgg(World world, EntityLivingBase thrower) {
        super(world, thrower);
    }
    @Override
    protected void onImpact(RayTraceResult result) {
        if (!world.isRemote) {
            EntityGapingVoid voidEntity = new EntityGapingVoid(world);
            double x = result.hitVec.x;
            double y = result.hitVec.y;
            double z = result.hitVec.z;
            if (result.sideHit != null) {
                x += result.sideHit.getXOffset() * 0.25;
                y += result.sideHit.getYOffset() * 0.25;
                z += result.sideHit.getZOffset() * 0.25;
            }
            voidEntity.setLocationAndAngles(x, y, z, rotationYaw, 0.0F);
            world.spawnEntity(voidEntity);
            setDead();
        }
    }
}
