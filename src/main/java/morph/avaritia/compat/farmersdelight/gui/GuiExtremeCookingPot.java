package morph.avaritia.compat.farmersdelight.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiExtremeCookingPot extends GuiContainer {
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation("avaritia", "textures/gui/fd/extreme_cooking_pot.png");

    private final ContainerExtremeCookingPot container;

    public GuiExtremeCookingPot(ContainerExtremeCookingPot container, InventoryPlayer player) {
        super(container);
        this.container = container;
        xSize = 234;
        ySize = 277;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        renderHoveredToolTip(mouseX, mouseY);
        if (isPointInRegion(174, 63, 21, 21, mouseX, mouseY)) {
            drawHoveringText(I18n.format("container.avaritia.fd." + (container.tile.heated ? "heated" : "not_heated")),
                    mouseX, mouseY);
        }
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        String title = I18n.format("tile.avaritia.fd.extreme_cooking_pot.name");
        fontRenderer.drawString(title, Math.max(8, (xSize - fontRenderer.getStringWidth(title)) / 2 - 60), 6, 4210752);
        fontRenderer.drawString(I18n.format("container.inventory"), 39, 184, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(BACKGROUND);
        drawModalRectWithCustomSizedTexture(guiLeft, guiTop, 0, 0, xSize, ySize, 512, 512);
        if (container.tile.heated) {
            drawModalRectWithCustomSizedTexture(guiLeft + 177, guiTop + 66, 234, 0, 17, 15, 512, 512);
        }
        int total = container.tile.cookTimeTotal;
        int arrow = total > 0 ? container.tile.cookTime * 24 / total : 0;
        drawModalRectWithCustomSizedTexture(guiLeft + 172, guiTop + 90, 234, 15, arrow + 1, 17, 512, 512);
    }
}
