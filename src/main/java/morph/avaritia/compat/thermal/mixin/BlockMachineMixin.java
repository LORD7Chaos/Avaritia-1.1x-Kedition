package morph.avaritia.compat.thermal.mixin;

import cofh.thermalexpansion.block.machine.BlockMachine;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = BlockMachine.class, remap = false)
public abstract class BlockMachineMixin {
    @Inject(method = {"onBlockPlacedBy", "func_180633_a"}, at = @At("HEAD"))
    private void avaritia$restore(World world, BlockPos pos, IBlockState state, EntityLivingBase placer,
            ItemStack stack, CallbackInfo info) {
        TileEntity tile = world.getTileEntity(pos);
        if (stack.getTagCompound() != null && tile instanceof IAvaritiaTiered) {
            ((IAvaritiaTiered) tile).avaritia$setTier(stack.getTagCompound().getByte(ThermalTier.TAG));
        }
    }
}
