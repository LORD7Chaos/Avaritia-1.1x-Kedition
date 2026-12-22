package morph.avaritia.compat.farmersdelight;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class PotionFD extends Potion {
    public static Potion overweight;
    public static Potion endest;
    public static Potion flowerFragrance;
    public static Potion lowGravity;
    private final ResourceLocation icon;
    private PotionFD(String name, boolean bad, int color) {
        super(bad, color);
        setRegistryName("avaritia", name);
        setPotionName("effect.avaritia.fd." + name);
        icon = new ResourceLocation("avaritia", "textures/gui/fd/effect/" + name + ".png");
    }
    static void register() {
        overweight = add(new PotionFD("overweight", true, 0x3A3A48));
        endest = add(new PotionFD("endest", false, 0x8A4FC7));
        flowerFragrance = add(new PotionFD("flower_fragrance", false, 0xF2A7C3));
        lowGravity = add(new PotionFD("low_gravity", false, 0xC9E4FF));
    }
    private static Potion add(Potion potion) {
        ForgeRegistries.POTIONS.register(potion);
        return potion;
    }
    @Override
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(int x, int y, PotionEffect effect, Minecraft mc) {
        draw(mc, x + 6, y + 7, 1.0F);
    }
    @Override
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(int x, int y, PotionEffect effect, Minecraft mc, float alpha) {
        draw(mc, x + 3, y + 3, alpha);
    }
    @SideOnly(Side.CLIENT)
    private void draw(Minecraft mc, int x, int y, float alpha) {
        mc.getTextureManager().bindTexture(icon);
        GlStateManager.enableBlend();
        GlStateManager.color(1.0F, 1.0F, 1.0F, alpha);
        Gui.drawModalRectWithCustomSizedTexture(x, y, 0, 0, 18, 18, 18, 18);
    }
}
