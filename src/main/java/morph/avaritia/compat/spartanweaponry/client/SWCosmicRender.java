package morph.avaritia.compat.spartanweaponry.client;

import javax.vecmath.Matrix4f;
import morph.avaritia.client.render.item.CosmicItemRender;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import org.apache.commons.lang3.tuple.Pair;

class SWCosmicRender extends CosmicItemRender {
    SWCosmicRender(IWrappedModelGetter getter) {
        super(codechicken.lib.util.TransformUtils.DEFAULT_TOOL, getter);
    }
    IBakedModel wrapped() {
        return wrapped;
    }
    @Override
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(ItemCameraTransforms.TransformType type) {
        if (wrapped == null) {
            return super.handlePerspective(type);
        }
        return Pair.of(this, wrapped.handlePerspective(type).getRight());
    }
}
