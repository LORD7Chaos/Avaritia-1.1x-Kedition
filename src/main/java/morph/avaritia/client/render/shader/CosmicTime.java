package morph.avaritia.client.render.shader;

import net.minecraft.client.Minecraft;

public final class CosmicTime {
   public static final float HALF_PERIOD = 24000.0F;
   private static final long FULL_PERIOD = 48000L;
   private static long ticks = 0L;

   private CosmicTime() {}

   public static void tick() {
      ticks = (ticks + 1L) % FULL_PERIOD;
   }

   public static float get() {
      float partial = 0.0F;
      try {
         partial = Minecraft.getMinecraft().getRenderPartialTicks();
      } catch (Throwable ignored) {
      }
      float t = (ticks + Math.max(0.0F, Math.min(1.0F, partial))) % (float)FULL_PERIOD;
      return t <= HALF_PERIOD ? t : (float)FULL_PERIOD - t;
   }
}
