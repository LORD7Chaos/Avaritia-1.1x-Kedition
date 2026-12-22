package morph.avaritia.compat.farmersdelight;

import com.wdcftgg.farmersdelightlegacy.common.item.ItemFoodTooltip.FoodEffectEntry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public final class FDFoodEffects {
    private static final int LONG = 72000;
    private static final String NOURISHMENT = "farmersdelight:nourishment";
    public static final Effects BREAD = new Effects().add("resistance", 1200, 0);
    public static final Effects JELLY = new Effects().add("jump_boost", 600, 0);
    public static final Effects SANDWICH = new Effects().add("avaritia:endest", 400, 0);
    public static final Effects STAR_PIE = new Effects().add(NOURISHMENT, LONG, 0).add("avaritia:low_gravity", 1200, 0);
    public static final Effects ENDEST_PIE = new Effects().add(NOURISHMENT, LONG, 0).add("avaritia:low_gravity", 1200, 0)
            .add("avaritia:endest", 1200, 0);
    public static final Effects FRIES = new Effects().add(NOURISHMENT, LONG, 0);
    public static final Effects SALAD = new Effects().add("health_boost", LONG * 3600, 4);
    public static final Effects TACO = new Effects().add(NOURISHMENT, LONG, 0).add("fire_resistance", LONG, 0)
            .add("resistance", LONG, 1).add("night_vision", LONG, 0).add("water_breathing", LONG, 0)
            .add("health_boost", LONG, 4).add("absorption", LONG, 3);
    public static final Effects HAMBURGER = new Effects().add(NOURISHMENT, LONG, 0).add("saturation", LONG, 0);
    public static final Effects APPLE = new Effects().add("regeneration", LONG, 1).add("speed", LONG, 1)
            .add("saturation", LONG, 0).add("resistance", LONG, 4).add("fire_resistance", LONG, 0)
            .add("strength", LONG, 4).add("absorption", LONG, 4);
    public static final Effects TEA = new Effects().add("avaritia:flower_fragrance", LONG, 0);
    public static final Effects MOBS_STEW = new Effects().add("strength", LONG, 2).add("fire_resistance", LONG, 0)
            .add("resistance", LONG, 2).add("night_vision", LONG, 0).add("water_breathing", LONG, 0)
            .add("absorption", LONG, 1).add("jump_boost", LONG, 0).add("luck", LONG, 0);
    public static final Effects GOURMET_STEW = new Effects().add("strength", LONG, 4).add("haste", LONG, 2)
            .add("speed", LONG, 2).add("jump_boost", LONG, 2).add("fire_resistance", LONG, 0)
            .add("resistance", LONG, 1).add("absorption", LONG, 2).add("night_vision", LONG, 0)
            .add("water_breathing", LONG, 2).add("regeneration", LONG, 4);
    public static final Effects COCKTAIL = forever("fire_resistance", "invisibility", "jump_boost", "night_vision",
            "poison", "regeneration", "resistance", "slowness", "speed", "strength", "water_breathing", "weakness");
    public static final Effects EVERYTHING = forever("speed", "slowness", "strength", "jump_boost", "regeneration",
            "fire_resistance", "water_breathing", "invisibility", "night_vision", "weakness", "poison", "wither", "haste",
            "mining_fatigue", "levitation", "glowing", "absorption", "hunger", "nausea", "resistance", "blindness",
            "luck", "unluck");
    private FDFoodEffects() {
    }
    private static Effects forever(String... ids) {
        Effects effects = new Effects();
        for (String id : ids) {
            effects.add(id, Integer.MAX_VALUE, 0);
        }
        return effects;
    }
    public static final class Effects {
        private final List<FoodEffectEntry> entries = new ArrayList<>();
        private Effects add(String id, int duration, int amplifier) {
            entries.add(new FoodEffectEntry(new ResourceLocation(id), duration, amplifier, 1.0F));
            return this;
        }
        public List<FoodEffectEntry> entries() {
            return entries;
        }
    }
}
