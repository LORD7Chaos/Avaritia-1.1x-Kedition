package morph.avaritia.compat.thermal.mixin;

import cofh.core.block.TileAugmentableSecure;
import cofh.core.block.TileCore;
import cofh.core.network.PacketBase;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = TileAugmentableSecure.class, remap = false)
public abstract class TileAugmentableSecureMixin implements IAvaritiaTiered {
    @Unique
    private int avaritia$tier;
    @Shadow
    protected byte level;
    @Shadow
    protected abstract boolean setLevel(int level);
    @Shadow
    public abstract void updateAugmentStatus();
    @Override
    public int avaritia$getTier() {
        return avaritia$tier;
    }
    @Override
    public void avaritia$setTier(int tier) {
        avaritia$tier = ThermalTier.clamp(tier);
    }
    @Override
    public void avaritia$upgrade(int tier) {
        avaritia$setTier(tier);
        setLevel(level);
        updateAugmentStatus();
        TileCore self = (TileCore) (Object) this;
        self.markDirty();
        self.sendTilePacket(Side.CLIENT);
    }
    @Override
    public void avaritia$convert(int tier) {
        avaritia$setTier(tier);
        setLevel(ThermalTier.RESONANT);
        updateAugmentStatus();
        TileCore self = (TileCore) (Object) this;
        self.markDirty();
        self.sendTilePacket(Side.CLIENT);
    }
    @Inject(method = {"readFromNBT", "func_145839_a"}, at = @At("HEAD"))
    private void avaritia$read(NBTTagCompound tag, CallbackInfo info) {
        avaritia$tier = ThermalTier.clamp(tag.getByte(ThermalTier.TAG));
    }
    @Inject(method = {"writeToNBT", "func_189515_b"}, at = @At("RETURN"))
    private void avaritia$write(NBTTagCompound tag, CallbackInfoReturnable<NBTTagCompound> info) {
        tag.setByte(ThermalTier.TAG, (byte) avaritia$tier);
    }
    @Inject(method = "getTilePacket", at = @At("RETURN"))
    private void avaritia$send(CallbackInfoReturnable<PacketBase> info) {
        info.getReturnValue().addByte((byte) avaritia$tier);
    }
    @Inject(method = "handleTilePacket", at = @At("RETURN"))
    private void avaritia$receive(PacketBase payload, CallbackInfo info) {
        int tier = payload.getByte();
        if (tier != avaritia$tier) {
            avaritia$setTier(tier);
            setLevel(level);
        }
    }
}
