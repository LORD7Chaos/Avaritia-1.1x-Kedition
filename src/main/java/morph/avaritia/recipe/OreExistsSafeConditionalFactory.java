package morph.avaritia.recipe;

import com.google.gson.JsonObject;
import java.util.function.BooleanSupplier;
import net.minecraft.item.ItemStack;
import net.minecraft.util.JsonUtils;
import net.minecraftforge.common.crafting.IConditionFactory;
import net.minecraftforge.common.crafting.JsonContext;
import net.minecraftforge.oredict.OreDictionary;

public class OreExistsSafeConditionalFactory implements IConditionFactory {
   public BooleanSupplier parse(JsonContext context, JsonObject json) {
      String ore = JsonUtils.getString(json, "ore");
      return () -> OreDictionary.doesOreNameExist(ore)
         && OreDictionary.getOres(ore).size() > 0
         && !((ItemStack)OreDictionary.getOres(ore).get(0)).isEmpty();
   }
}
