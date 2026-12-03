package morph.avaritia.recipe;

import codechicken.lib.recipe.AbstractConfigConditionalFactory;
import morph.avaritia.handler.ConfigHandler;

public class ConfigConditionalFactory extends AbstractConfigConditionalFactory {
   public ConfigConditionalFactory() {
      super(ConfigHandler.config);
   }
}
