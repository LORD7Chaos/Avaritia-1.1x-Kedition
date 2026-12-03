package morph.avaritia.client.render.entity;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;

public class ModelRendererWing extends ModelRenderer {
   public ModelRendererWing(ModelBase model, String string) {
      super(model, string);
   }

   public ModelRendererWing(ModelBase model) {
      super(model);
   }

   public ModelRendererWing(ModelBase model, int x, int y) {
      super(model, x, y);
   }

   public void render(float f) {
      if (!this.isHidden && this.showModel) {
         GlStateManager.enableCull();
      }

      super.render(f);
      if (!this.isHidden && this.showModel) {
         GlStateManager.disableCull();
      }
   }
}
