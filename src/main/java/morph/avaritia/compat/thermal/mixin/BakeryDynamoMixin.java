package morph.avaritia.compat.thermal.mixin;

import cofh.thermalexpansion.init.TEProps;
import cofh.thermalexpansion.render.BakeryDynamo;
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

@Mixin(value = BakeryDynamo.class, remap = false)
public abstract class BakeryDynamoMixin {
    private static final String OVERLAY = "Lcofh/thermalexpansion/render/BakeryDynamo;getOverlaySprite(I)Lnet/minecraft/client/renderer/texture/TextureAtlasSprite;";

    @Shadow
    private static TextureAtlasSprite getOverlaySprite(int level) {
        throw new AssertionError();
    }

    @Redirect(method = "bakeLayerFace", at = @At(value = "INVOKE", target = OVERLAY))
    private TextureAtlasSprite avaritia$blockOverlay(int level, EnumFacing face,
            BlockRenderLayer layer, IExtendedBlockState state) {
        int tier = ThermalOverlays.tier(state.getValue(TEProps.TILE_DYNAMO));
        return tier > 0 ? ThermalOverlays.dynamo(tier) : getOverlaySprite(level);
    }

    @Redirect(method = "bakeItemQuads", at = @At(value = "INVOKE", target = OVERLAY))
    private TextureAtlasSprite avaritia$itemOverlay(int level, EnumFacing face, ItemStack stack) {
        int tier = ThermalOverlays.tier(stack);
        return tier > 0 ? ThermalOverlays.dynamo(tier) : getOverlaySprite(level);
    }
}
