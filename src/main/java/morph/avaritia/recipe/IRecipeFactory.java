package morph.avaritia.recipe;

import com.google.gson.JsonObject;
import net.minecraftforge.common.crafting.JsonContext;

@FunctionalInterface
public interface IRecipeFactory<R> {
   R load(JsonContext var1, JsonObject var2);
}
