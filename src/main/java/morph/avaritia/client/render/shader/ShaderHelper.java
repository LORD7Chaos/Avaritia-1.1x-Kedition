package morph.avaritia.client.render.shader;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import morph.avaritia.util.Lumberjack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import org.apache.logging.log4j.Level;
import org.lwjgl.opengl.ARBShaderObjects;

public final class ShaderHelper {
   private static final int VERT = 35633;
   private static final int FRAG = 35632;
   private static final String PREFIX = "/assets/avaritia/shader/";
   public static int cosmicShader = 0;
   private static boolean initializationAttempted = false;

   public static void initShaders() {
      if (!useShaders() || initializationAttempted) return;
      initializationAttempted = true;
      cosmicShader = createProgram("cosmic.vert", "cosmic.frag");
      if (cosmicShader <= 0) {
         Lumberjack.log(Level.ERROR, "Avaritia cosmic shader failed to initialize; check shader compile errors above.");
      }
   }

   public static void useShader(int shader, ShaderCallback callback) {
      if (!useShaders()) return;
      if (shader == 0) {
         ARBShaderObjects.glUseProgramObjectARB(0);
         return;
      }
      if (shader == cosmicShader && cosmicShader == 0) return;
      ARBShaderObjects.glUseProgramObjectARB(shader);
      Minecraft mc = Minecraft.getMinecraft();
      int time = ARBShaderObjects.glGetUniformLocationARB(shader, "time");
      if (time >= 0) {
         ARBShaderObjects.glUniform1fARB(time, CosmicTime.get());
      }
      if (callback != null) callback.call(shader);
   }

   public static boolean isCosmicShaderReady() {
      if (!useShaders()) return false;
      if (!initializationAttempted) initShaders();
      return cosmicShader > 0;
   }

   public static void useShader(int shader) {
      useShader(shader, null);
   }

   public static void releaseShader() {
      useShader(0);
   }

   public static boolean useShaders() {
      return OpenGlHelper.shadersSupported;
   }

   private static int createProgram(String vert, String frag) {
      int vertId = 0;
      int fragId = 0;
      int program = 0;
      if (vert != null) {
         vertId = createShader("/assets/avaritia/shader/" + vert, 35633);
      }

      if (frag != null) {
         fragId = createShader("/assets/avaritia/shader/" + frag, 35632);
      }

      program = ARBShaderObjects.glCreateProgramObjectARB();
      if (program == 0) {
         return 0;
      }

      if ((vert != null && vertId <= 0) || (frag != null && fragId <= 0)) {
         ARBShaderObjects.glDeleteObjectARB(program);
         return 0;
      }

      if (vert != null) {
         ARBShaderObjects.glAttachObjectARB(program, vertId);
      }

      if (frag != null) {
         ARBShaderObjects.glAttachObjectARB(program, fragId);
      }

      ARBShaderObjects.glLinkProgramARB(program);
      if (ARBShaderObjects.glGetObjectParameteriARB(program, 35714) == 0) {
         Lumberjack.log(Level.ERROR, getLogInfo(program));
         return 0;
      } else {
         ARBShaderObjects.glValidateProgramARB(program);
         if (ARBShaderObjects.glGetObjectParameteriARB(program, 35715) == 0) {
            Lumberjack.log(Level.WARN, "Avaritia cosmic shader validation warning: " + getLogInfo(program));
         }
         return program;
      }
   }

   private static int createShader(String filename, int shaderType) {
      int shader = 0;

      try {
         shader = ARBShaderObjects.glCreateShaderObjectARB(shaderType);
         if (shader == 0) {
            return 0;
         } else {
            ARBShaderObjects.glShaderSourceARB(shader, readFileAsString(filename));
            ARBShaderObjects.glCompileShaderARB(shader);
            if (ARBShaderObjects.glGetObjectParameteriARB(shader, 35713) == 0) {
               throw new RuntimeException("Error creating shader \"" + filename + "\": " + getLogInfo(shader));
            } else {
               return shader;
            }
         }
      } catch (Exception e) {
         ARBShaderObjects.glDeleteObjectARB(shader);
         e.printStackTrace();
         return 0;
      }
   }

   private static String getLogInfo(int obj) {
      return ARBShaderObjects.glGetInfoLogARB(obj, ARBShaderObjects.glGetObjectParameteriARB(obj, 35716));
   }

   private static String readFileAsString(String filename) throws Exception {
      StringBuilder source = new StringBuilder();
      InputStream in = ShaderHelper.class.getResourceAsStream(filename);
      Exception exception = null;
      if (in == null) {
         return "";
      }

      try {
         BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
         Exception innerExc = null;

         try {
            String line;
            try {
               while ((line = reader.readLine()) != null) {
                  source.append(line).append('\n');
               }
            } catch (Exception exc) {
               exception = exc;
            }
         } finally {
            try {
               reader.close();
            } catch (Exception exc) {
               if (innerExc != null) {
                  exc.printStackTrace();
               }
            }
         }

         if (innerExc != null) {
            throw innerExc;
         }
      } catch (Exception exc) {
         exception = exc;
      } finally {
         try {
            in.close();
         } catch (Exception exc) {
            if (exception == null) {
               exception = exc;
            } else {
               exc.printStackTrace();
            }
         }

         if (exception != null) {
            throw exception;
         }
      }

      return source.toString();
   }
}
