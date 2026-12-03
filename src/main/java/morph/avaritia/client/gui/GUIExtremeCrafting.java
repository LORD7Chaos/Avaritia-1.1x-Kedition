package morph.avaritia.client.gui;

import codechicken.lib.texture.TextureUtils;
import morph.avaritia.container.ContainerExtremeCrafting;
import morph.avaritia.tile.TileDireCraftingTable;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class GUIExtremeCrafting extends GuiContainer {
   private static final ResourceLocation GUI_TEX = new ResourceLocation("avaritia", "textures/gui/dire_crafting_gui.png");

   public GUIExtremeCrafting(InventoryPlayer par1InventoryPlayer, World par2World, BlockPos pos, TileDireCraftingTable table) {
      super(new ContainerExtremeCrafting(par1InventoryPlayer, par2World, pos, table));
      this.ySize = 256;
      this.xSize = 238;
   }

   protected void drawGuiContainerForegroundLayer(int i, int j) {
   }

   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
   }

   protected void drawGuiContainerBackgroundLayer(float par1, int par2, int par3) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      TextureUtils.changeTexture(GUI_TEX);
      int x = (this.width - this.xSize) / 2;
      int y = (this.height - this.ySize) / 2;
      this.drawTexturedModalRect(x, y, 0, 0, this.xSize, this.ySize);
   }
}
