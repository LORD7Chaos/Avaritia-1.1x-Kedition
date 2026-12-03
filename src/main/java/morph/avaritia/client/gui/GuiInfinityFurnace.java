package morph.avaritia.client.gui;

import morph.avaritia.container.ContainerInfinityFurnace;
import morph.avaritia.tile.TileInfinityFurnace;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiInfinityFurnace extends GuiContainer {
   private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/furnace.png");
   private final InventoryPlayer playerInventory;
   private final TileInfinityFurnace tile;

   public GuiInfinityFurnace(InventoryPlayer playerInventory, TileInfinityFurnace tile) {
      super(new ContainerInfinityFurnace(playerInventory, tile));
      this.playerInventory = playerInventory;
      this.tile = tile;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String title = this.tile.getDisplayName().getUnformattedText();
      this.fontRenderer.drawString(title, this.xSize / 2 - this.fontRenderer.getStringWidth(title) / 2, 6, 0x404040);
      this.fontRenderer.drawString(this.playerInventory.getDisplayName().getUnformattedText(), 8, this.ySize - 96 + 2, 0x404040);
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      this.mc.getTextureManager().bindTexture(TEXTURE);
      int left = (this.width - this.xSize) / 2;
      int top = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(left, top, 0, 0, this.xSize, this.ySize);
      drawRect(left + 55, top + 52, left + 73, top + 70, 0xFFC6C6C6);
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.mc.getTextureManager().bindTexture(TEXTURE);
      if (this.tile.getField(0) > 0) {
         int progress = 1 + (int)((this.mc.world.getTotalWorldTime() + partialTicks) * 2.4F) % 24;
         this.drawTexturedModalRect(left + 79, top + 34, 176, 14, progress, 17);
      }
   }
}
