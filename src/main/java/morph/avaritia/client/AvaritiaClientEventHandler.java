package morph.avaritia.client;

import codechicken.lib.texture.TextureUtils;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import morph.avaritia.client.render.entity.ModelArmorInfinity;
import morph.avaritia.client.render.shader.CosmicShaderHelper;
import morph.avaritia.init.AvaritiaTextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.client.event.GuiScreenEvent.DrawScreenEvent.Pre;
import net.minecraftforge.client.event.TextureStitchEvent.Post;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent.Phase;
import net.minecraftforge.fml.common.gameevent.TickEvent.RenderTickEvent;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class AvaritiaClientEventHandler {
   public static FloatBuffer cosmicUVs = BufferUtils.createFloatBuffer(40);

   @SubscribeEvent
   public void textureStichPost(Post event) {
      TextureUtils.bindBlockTexture();
      ModelArmorInfinity.itempagewidth = GL11.glGetTexLevelParameteri(3553, 0, 4096);
      ModelArmorInfinity.itempageheight = GL11.glGetTexLevelParameteri(3553, 0, 4097);
      ModelArmorInfinity.armorModel.rebuildOverlay();
      ModelArmorInfinity.legModel.rebuildOverlay();
   }

   @SubscribeEvent
   public void onRenderTick(RenderTickEvent event) {
      if (event.phase == Phase.START) {
         cosmicUVs = BufferUtils.createFloatBuffer(4 * AvaritiaTextures.COSMIC.length);

         for (TextureAtlasSprite cosmicIcon : AvaritiaTextures.COSMIC) {
            TextureAtlasSprite icon = cosmicIcon;
            cosmicUVs.put(icon.getMinU());
            cosmicUVs.put(icon.getMinV());
            cosmicUVs.put(icon.getMaxU());
            cosmicUVs.put(icon.getMaxV());
         }

         ((Buffer)cosmicUVs).flip();
      }
   }

   @SubscribeEvent
   public void onClientTick(net.minecraftforge.fml.common.gameevent.TickEvent.ClientTickEvent event) {
      if (event.phase == Phase.END) {
         morph.avaritia.client.render.shader.CosmicTime.tick();
      }
   }

   @SubscribeEvent
   public void onDrawScreenPre(Pre event) {
      CosmicShaderHelper.inventoryRender = true;
   }

   @SubscribeEvent
   public void drawScreenPost(net.minecraftforge.client.event.GuiScreenEvent.DrawScreenEvent.Post event) {
      CosmicShaderHelper.inventoryRender = false;
   }
}
