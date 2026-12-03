package morph.avaritia.recipe;

import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.fml.common.Loader;

public class ModExistsConditionalFactory implements IConditionFactory {
   public BooleanSupplier parse(JsonContext context, JsonObject json) {
      String mod = JsonUtils.getString(json, "mod");
      return () -> Loader.isModLoaded(mod);
   }
}
