package morph.avaritia.compat.botania;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent.Pre;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class MiscellaneousIcons {
   public static final MiscellaneousIcons INSTANCE = new MiscellaneousIcons();
   public TextureAtlasSprite armstrong;
   public TextureAtlasSprite egbert;
   public TextureAtlasSprite francis;
   public TextureAtlasSprite moon;

   @SubscribeEvent
   public void onTextureStitch(Pre evt) {
      this.armstrong = evt.getMap().registerSprite(new ResourceLocation("avaritia:items/costume_armstrong"));
      this.egbert = evt.getMap().registerSprite(new ResourceLocation("avaritia:items/costume_egbert"));
      this.francis = evt.getMap().registerSprite(new ResourceLocation("avaritia:items/costume_francis"));
      this.moon = evt.getMap().registerSprite(new ResourceLocation("avaritia:items/costume_moon"));
   }

   private MiscellaneousIcons() {
   }
}
