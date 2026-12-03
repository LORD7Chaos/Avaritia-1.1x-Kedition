package morph.avaritia.client.gui;

import morph.avaritia.container.ContainerCollectorCombiner;
import morph.avaritia.tile.TileCollectorCombiner;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;

public class GuiCollectorCombiner extends GuiContainer {
   private static final ResourceLocation TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
   public static final int HEADER = 13;
   public static final int GAP = 6;
   public static final int OUTPUT_TOP = HEADER + 18 + GAP;
   public static final int PLAYER_TOP = OUTPUT_TOP + 4 * 18;

   public GuiCollectorCombiner(InventoryPlayer playerInventory, TileCollectorCombiner tile) {
      super(new ContainerCollectorCombiner(playerInventory, tile));
      this.ySize = PLAYER_TOP + 96;
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      this.fontRenderer.drawString(I18n.format("container.collector_combiner"), 8, 3, 0x404040);
      this.fontRenderer.drawString(I18n.format("container.inventory"), 8, this.ySize - 96 + 2, 0x404040);
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      this.mc.getTextureManager().bindTexture(TEXTURE);
      int left = (this.width - this.xSize) / 2;
      int top = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(left, top, 0, 0, this.xSize, HEADER);
      this.drawTexturedModalRect(left, top + HEADER, 0, 17, this.xSize, 18);
      this.drawTexturedModalRect(left, top + HEADER + 18, 0, 4, this.xSize, GAP);
      this.drawTexturedModalRect(left, top + OUTPUT_TOP, 0, 17, this.xSize, 4 * 18);
      this.drawTexturedModalRect(left, top + PLAYER_TOP, 0, 126, this.xSize, 96);
   }
}
