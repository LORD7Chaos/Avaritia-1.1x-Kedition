package morph.avaritia.addons.block.infinitycompressor;

import java.util.Arrays;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

public class GuiInfinityCompressor extends GuiContainer {
   private static final ResourceLocation TEXTURE = new ResourceLocation("avaritiaddons", "textures/gui/infinity_compressor.png");
   private final ContainerInfinityCompressor container;

   public GuiInfinityCompressor(ContainerInfinityCompressor container) {
      super(container);
      this.container = container;
      this.xSize = 176;
      this.ySize = ContainerInfinityCompressor.Y_SIZE;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
      int cost = this.container.values[1];
      if (cost > 0) {
         int mx = mouseX - this.guiLeft;
         int my = mouseY - this.guiTop;
         if (mx >= 98 && mx < 114 && my >= ContainerInfinityCompressor.LINE_Y && my < ContainerInfinityCompressor.LINE_Y + 16) {
            int progress = this.container.values[0];
            this.drawHoveringText(Arrays.asList(String.format("%.2f%%", 100.0F * progress / cost), progress + " / " + cost), mouseX, mouseY);
         }
      }
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String title = I18n.format("container.infinity_compressor");
      this.fontRenderer.drawString(title, this.xSize / 2 - this.fontRenderer.getStringWidth(title) / 2, 6, 0x404040);
      this.fontRenderer.drawString(I18n.format("container.inventory"), 8, 73, 0x404040);
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.getTextureManager().bindTexture(TEXTURE);
      int left = this.guiLeft;
      int top = this.guiTop;
      this.drawTexturedModalRect(left, top, 0, 0, this.xSize, this.ySize);
      int progress = this.container.values[0];
      int cost = this.container.values[1];
      if (cost > 0) {
         int y = top + ContainerInfinityCompressor.LINE_Y;
         this.drawTexturedModalRect(left + 70, y, 176, 0, 22, 16);
         if (progress > 0) {
            int height = Math.max(1, Math.min(16, (int)(16.0F * progress / cost)));
            this.drawTexturedModalRect(left + 98, y + 16 - height, 176, 32 - height, 16, height);
         }
      }
   }
}
