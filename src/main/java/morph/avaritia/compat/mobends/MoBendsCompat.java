package morph.avaritia.compat.mobends;

import java.lang.reflect.Method;
import net.minecraft.client.model.ModelBiped;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class MoBendsCompat {
    private static Method wrap;
    private static Method refresh;

    static {
        if (Loader.isModLoaded("mobends")) {
            try {
                Class<?> factory = Class.forName("goblinbob.mobends.standard.client.model.armor.ArmorModelFactory");
                wrap = factory.getMethod("getArmorModel", ModelBiped.class, boolean.class);
                refresh = factory.getMethod("refresh");
            } catch (ReflectiveOperationException e) {
                e.printStackTrace();
            }
        }
    }

    public static boolean isBent(ModelBiped model) {
        return wrap != null && model.bipedBody.getClass().getName().startsWith("goblinbob.mobends");
    }

    public static ModelBiped bend(ModelBiped layer, ModelBiped worn) {
        try {
            ModelBiped bent = (ModelBiped) wrap.invoke(null, layer, true);
            bent.setModelAttributes(worn);
            bent.bipedHead.showModel = layer.bipedHead.showModel;
            bent.bipedHeadwear.showModel = layer.bipedHeadwear.showModel;
            bent.bipedBody.showModel = layer.bipedBody.showModel;
            bent.bipedRightArm.showModel = layer.bipedRightArm.showModel;
            bent.bipedLeftArm.showModel = layer.bipedLeftArm.showModel;
            bent.bipedRightLeg.showModel = layer.bipedRightLeg.showModel;
            bent.bipedLeftLeg.showModel = layer.bipedLeftLeg.showModel;
            return bent;
        } catch (ReflectiveOperationException e) {
            e.printStackTrace();
            return layer;
        }
    }

    public static void forgetBentModels() {
        if (refresh != null) {
            try {
                refresh.invoke(null);
            } catch (ReflectiveOperationException e) {
                e.printStackTrace();
            }
        }
    }
}
