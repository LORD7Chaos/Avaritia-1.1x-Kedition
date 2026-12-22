package morph.avaritia.compat.spartanweaponry.client;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class SWMasks {
    private static final String[] NAMES = {
            "battleaxe_infinity",
            "boomerang_infinity",
            "club_infinity",
            "crossbow_infinity_loaded",
            "crossbow_infinity_pulling_0",
            "crossbow_infinity_pulling_1",
            "crossbow_infinity_pulling_2",
            "crossbow_infinity_standby",
            "dagger_infinity",
            "glaive_infinity",
            "greatsword_infinity",
            "halberd_infinity",
            "hammer_infinity",
            "javelin_infinity",
            "katana_infinity",
            "lance_infinity",
            "longbow_infinity_pulling_0",
            "longbow_infinity_pulling_1",
            "longbow_infinity_pulling_2",
            "longbow_infinity_standby",
            "longsword_infinity",
            "mace_infinity",
            "parrying_dagger_infinity",
            "pike_infinity",
            "quarterstaff_infinity",
            "rapier_infinity",
            "saber_infinity",
            "scythe_infinity",
            "spear_infinity",
            "throwing_axe_infinity",
            "throwing_knife_infinity",
            "warhammer_infinity",
    };
    static final Map<Item, IBakedModel> MODELS = new HashMap<>();
    private static final Map<String, TextureAtlasSprite> SPRITES = new HashMap<>();
    public static TextureAtlasSprite get(ItemStack stack, EntityLivingBase entity) {
        IBakedModel base = MODELS.get(stack.getItem());
        if (base == null) {
            return null;
        }
        IBakedModel shown = base.getOverrides().handleItemState(base, stack, entity == null ? null : entity.world, entity);
        return SPRITES.get(shown.getParticleTexture().getIconName());
    }

    @SubscribeEvent
    public void stitch(TextureStitchEvent.Pre event) {
        for (String name : NAMES) {
            SPRITES.put("avaritia:items/sw/" + name, event.getMap().registerSprite(
                    new net.minecraft.util.ResourceLocation("avaritia", "items/sw/" + name + "_mask")));
        }
    }
}
