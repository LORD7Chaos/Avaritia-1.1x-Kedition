package morph.avaritia.compat.thermal.mixin;

import cofh.core.block.BlockCoreTile;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlockCoreTile.class, remap = false)
public abstract class BlockCoreTileMixin {
    @Inject(method = "getItemStackTag", at = @At("RETURN"))
    private void avaritia$keep(IBlockAccess world, BlockPos pos, CallbackInfoReturnable<NBTTagCompound> info) {
        TileEntity tile = world.getTileEntity(pos);
        if (info.getReturnValue() != null && tile instanceof IAvaritiaTiered
                && ((IAvaritiaTiered) tile).avaritia$getTier() > 0) {
            info.getReturnValue().setByte(ThermalTier.TAG, (byte) ((IAvaritiaTiered) tile).avaritia$getTier());
        }
    }
}
