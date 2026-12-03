package morph.avaritia.compat.botania;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;

public class ModelInfinitato extends ModelBase {
   private ModelRenderer potato;

   public ModelInfinitato() {
      this.textureWidth = 32;
      this.textureHeight = 32;
      this.potato = new ModelRenderer(this, 0, 0);
      this.potato.addBox(0.0F, 0.0F, 0.0F, 8, 12, 8);
      this.potato.setRotationPoint(-4.0F, 12.0F, -4.0F);
      this.potato.setTextureSize(32, 32);
   }

   public void render() {
      this.potato.render(0.0625F);
   }
}
