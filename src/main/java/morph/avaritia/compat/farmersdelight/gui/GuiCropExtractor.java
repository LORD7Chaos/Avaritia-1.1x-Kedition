package morph.avaritia.compat.farmersdelight.gui;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiCropExtractor extends GuiContainer {
    private static final ResourceLocation BACKGROUND =
            new ResourceLocation("avaritia", "textures/gui/fd/crop_extractor.png");

    private final ContainerCropExtractor container;

    public GuiCropExtractor(ContainerCropExtractor container, InventoryPlayer player) {
        super(container);
        this.container = container;
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        super.drawScreen(mouseX, mouseY, partialTicks);
        renderHoveredToolTip(mouseX, mouseY);
    }

    @Override
    protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
        fontRenderer.drawString(I18n.format("tile.avaritia.fd.crop_extractor.name"), 10, 6, 4210752);
        fontRenderer.drawString(I18n.format("container.inventory"), 8, ySize - 94, 4210752);
    }

    @Override
    protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
        GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
        mc.getTextureManager().bindTexture(BACKGROUND);
        drawTexturedModalRect(guiLeft, guiTop, 0, 0, xSize, ySize);
        int total = container.tile.progressTotal;
        int arrow = total > 0 ? container.tile.progress * 25 / total : 0;
        if (arrow > 0) {
            drawTexturedModalRect(guiLeft + 72, guiTop + 38, 177, 47, arrow, 17);
        }
    }
}
