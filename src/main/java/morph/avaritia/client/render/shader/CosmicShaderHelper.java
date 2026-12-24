package morph.avaritia.client.render.shader;

import morph.avaritia.client.AvaritiaClientEventHandler;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.lwjgl.opengl.ARBShaderObjects;

public class CosmicShaderHelper {
   public static final ShaderCallback shaderCallback = new ShaderCallback() {
      @Override
      public void call(int shader) {
         Minecraft mc = Minecraft.getMinecraft();
         float yaw = 0.0F;
         float pitch = 0.0F;
         float scale = 1.0F;
         if (!CosmicShaderHelper.inventoryRender) {
            if (mc.player != null) {
               yaw = (float)(mc.player.rotationYaw * 2.0F * Math.PI / 360.0);
               pitch = -((float)(mc.player.rotationPitch * 2.0F * Math.PI / 360.0));
            }
         } else {
            scale = 25.0F;
         }

         int x = ARBShaderObjects.glGetUniformLocationARB(shader, "yaw");
         ARBShaderObjects.glUniform1fARB(x, yaw);
         int z = ARBShaderObjects.glGetUniformLocationARB(shader, "pitch");
         ARBShaderObjects.glUniform1fARB(z, pitch);
         int l = ARBShaderObjects.glGetUniformLocationARB(shader, "lightlevel");
         ARBShaderObjects.glUniform3fARB(l, CosmicShaderHelper.lightlevel[0], CosmicShaderHelper.lightlevel[1], CosmicShaderHelper.lightlevel[2]);
         int lightmix = ARBShaderObjects.glGetUniformLocationARB(shader, "lightmix");
         ARBShaderObjects.glUniform1fARB(lightmix, 0.2F);
         int uvs = ARBShaderObjects.glGetUniformLocationARB(shader, "cosmicuvs");
         ARBShaderObjects.glUniformMatrix2ARB(uvs, false, AvaritiaClientEventHandler.cosmicUVs);
         int textures = ARBShaderObjects.glGetUniformLocationARB(shader, "cosmicTextures");
         ARBShaderObjects.glUniform1iARB(textures, ConfigHandler.cosmicTextures);
         int s = ARBShaderObjects.glGetUniformLocationARB(shader, "externalScale");
         ARBShaderObjects.glUniform1fARB(s, scale);
         int tint = ARBShaderObjects.glGetUniformLocationARB(shader, "cosmicTint");
         if (tint >= 0) {
            int rgb = ConfigHandler.cosmicColour;
            ARBShaderObjects.glUniform4fARB(tint, (rgb >> 16 & 0xFF) / 255.0F, (rgb >> 8 & 0xFF) / 255.0F, (rgb & 0xFF) / 255.0F, ConfigHandler.cosmicCustomColour ? 1.0F : 0.0F);
         }
         int o = ARBShaderObjects.glGetUniformLocationARB(shader, "opacity");
         ARBShaderObjects.glUniform1fARB(o, CosmicShaderHelper.cosmicOpacity);
      }
   };
   public static float[] lightlevel = new float[3];
   public static boolean inventoryRender = false;
   public static float cosmicOpacity = 1.0F;

   public static void useShader() {
      if (ShaderHelper.isCosmicShaderReady()) {
         ShaderHelper.useShader(ShaderHelper.cosmicShader, shaderCallback);
      }
   }

   public static void releaseShader() {
      ShaderHelper.releaseShader();
   }

   public static void setLightFromLocation(World world, BlockPos pos) {
      if (world == null) {
         setLightLevel(1.0F);
      } else {
         int coord = world.getCombinedLight(pos, 0);
         int[] map = Minecraft.getMinecraft().entityRenderer.lightmapColors;
         if (map == null) {
            setLightLevel(1.0F);
         } else {
            int mx = coord % 65536 / 16;
            int my = coord / 65536 / 16;
            int lightcolour = map[my * 16 + mx];
            setLightLevel((lightcolour >> 16 & 0xFF) / 256.0F, (lightcolour >> 8 & 0xFF) / 256.0F, (lightcolour & 0xFF) / 256.0F);
         }
      }
   }

   public static void setLightLevel(float level) {
      setLightLevel(level, level, level);
   }

   public static void setLightLevel(float r, float g, float b) {
      lightlevel[0] = Math.max(0.0F, Math.min(1.0F, r));
      lightlevel[1] = Math.max(0.0F, Math.min(1.0F, g));
      lightlevel[2] = Math.max(0.0F, Math.min(1.0F, b));
   }
}
