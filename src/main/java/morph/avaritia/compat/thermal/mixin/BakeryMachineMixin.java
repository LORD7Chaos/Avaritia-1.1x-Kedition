package morph.avaritia.compat.thermal.mixin;

import cofh.thermalexpansion.init.TEProps;
import cofh.thermalexpansion.render.BakeryMachine;
import morph.avaritia.compat.thermal.client.ThermalOverlays;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.property.IExtendedBlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = BakeryMachine.class, remap = false)
public abstract class BakeryMachineMixin {
    private static final String OVERLAY = "Lcofh/thermalexpansion/render/BakeryMachine;getOverlaySprite(Lnet/minecraft/util/EnumFacing;I)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;";

    @Shadow
    private static TextureAtlasSprite getOverlaySprite(EnumFacing face, int level) {
        throw new AssertionError();
    }

    @Redirect(method = "bakeLayerFace", at = @At(value = "INVOKE", target = OVERLAY))
    private TextureAtlasSprite avaritia$blockOverlay(EnumFacing side, int level, EnumFacing face,
            BlockRenderLayer layer, IExtendedBlockState state) {
        int tier = ThermalOverlays.tier(state.getValue(TEProps.TILE_MACHINE));
        return tier > 0 ? ThermalOverlays.machine(tier) : getOverlaySprite(side, level);
    }

    @Redirect(method = "bakeItemQuads", at = @At(value = "INVOKE", target = OVERLAY))
    private TextureAtlasSprite avaritia$itemOverlay(EnumFacing side, int level, EnumFacing face, ItemStack stack) {
        int tier = ThermalOverlays.tier(stack);
        return tier > 0 ? ThermalOverlays.machine(tier) : getOverlaySprite(side, level);
    }
}
