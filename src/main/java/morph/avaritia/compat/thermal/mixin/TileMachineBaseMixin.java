package morph.avaritia.compat.thermal.mixin;

import cofh.thermalexpansion.block.machine.TileMachineBase;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = TileMachineBase.class, remap = false)
public abstract class TileMachineBaseMixin {
    @Inject(method = "getBasePower", at = @At("RETURN"), cancellable = true)
    private void avaritia$power(int level, CallbackInfoReturnable<Integer> info) {
        int tier = ((IAvaritiaTiered) this).avaritia$getTier();
        info.setReturnValue(info.getReturnValueI() * ThermalTier.power(tier));
    }
    @Inject(method = "getNumAugmentSlots", at = @At("RETURN"), cancellable = true)
    private void avaritia$slots(int level, CallbackInfoReturnable<Integer> info) {
        int tier = ((IAvaritiaTiered) this).avaritia$getTier();
        info.setReturnValue(info.getReturnValueI() + ThermalTier.augments(tier));
    }
}
