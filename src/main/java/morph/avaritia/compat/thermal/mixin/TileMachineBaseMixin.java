package morph.avaritia.compat.thermal.mixin;

import cofh.core.block.TilePowered;
import cofh.thermalexpansion.block.machine.TileMachineBase;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import morph.avaritia.handler.ConfigHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = TileMachineBase.class, remap = false)
public abstract class TileMachineBaseMixin extends TilePowered {
    @Shadow
    int processMax;
    @Shadow
    int processRem;
    @Shadow
    protected abstract boolean canStart();
    @Shadow
    protected abstract void processFinish();
    @Shadow
    protected abstract void processStart();

    @Inject(method = {"update", "func_73660_a"}, at = @At(value = "INVOKE",
            target = "Lcofh/thermalexpansion/block/machine/TileMachineBase;processFinish()V", shift = At.Shift.AFTER))
    private void avaritia$batch(CallbackInfo info) {
        int items = ThermalTier.items(((IAvaritiaTiered) this).avaritia$getTier());
        int remaining = processRem;
        for (int i = 1; i < items; i++) {
            if (ConfigHandler.thermalBatchUsesEnergy && energyStorage.getEnergyStored() < processMax
                    || !canStart()) {
                break;
            }
            processStart();
            processFinish();
            if (ConfigHandler.thermalBatchUsesEnergy) {
                energyStorage.modifyEnergyStored(-processMax);
            }
        }
        processRem = remaining;
    }

    @Inject(method = "getBasePower", at = @At("RETURN"), cancellable = true)
    private void avaritia$power(int level, CallbackInfoReturnable<Integer> info) {
        int tier = ((IAvaritiaTiered) this).avaritia$getTier();
        info.setReturnValue(ThermalTier.boost(info.getReturnValueI(), tier));
    }
    @Inject(method = "getNumAugmentSlots", at = @At("RETURN"), cancellable = true)
    private void avaritia$slots(int level, CallbackInfoReturnable<Integer> info) {
        int tier = ((IAvaritiaTiered) this).avaritia$getTier();
        info.setReturnValue(info.getReturnValueI() + ThermalTier.augments(tier));
    }
}
