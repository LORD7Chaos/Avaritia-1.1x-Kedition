package morph.avaritia.util;

import java.util.List;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;

public final class ToolTips {
   private ToolTips() {}

   public static void add(List<String> tooltip, String... keys) {
      for (String key : keys) {
         if (I18n.canTranslate(key)) {
            tooltip.add(TextFormatting.GRAY + I18n.translateToLocal(key));
         }
      }
   }

   public static void addFormatted(List<String> tooltip, String key, Object... args) {
      if (I18n.canTranslate(key)) {
         tooltip.add(TextFormatting.GRAY + String.format(I18n.translateToLocal(key), args));
      }
   }

   public static String minutes(int ticks) {
      return String.format("%.1f", ticks / 1200.0D);
   }
}
