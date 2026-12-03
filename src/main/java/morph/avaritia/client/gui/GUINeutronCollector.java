package morph.avaritia.client.gui;

import codechicken.lib.math.MathHelper;
import morph.avaritia.container.ContainerNeutronCollector;
import morph.avaritia.tile.TileNeutronCollector;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class GUINeutronCollector extends GuiMachineBase<TileNeutronCollector, ContainerNeutronCollector> {
   private static final ResourceLocation GUI_TEX = new ResourceLocation("avaritia", "textures/gui/neutron_collector_gui.png");

   public GUINeutronCollector(InventoryPlayer player, TileNeutronCollector machine) {
      super(new ContainerNeutronCollector(player, machine));
      this.setBackgroundTexture(GUI_TEX);
   }

   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String s = I18n.format("container.neutron_collector", new Object[0]);
      float scaled_progress = scaleF(this.machineTile.getProgress(), 7111.0F, 100.0F);
      String progress = "Progress: " + MathHelper.round(scaled_progress, 10.0F) + "%";
      this.fontRenderer.drawString(s, this.xSize / 2 - this.fontRenderer.getStringWidth(s) / 2, 6, 4210752);
      this.fontRenderer.drawString(progress, this.xSize / 2 - this.fontRenderer.getStringWidth(progress) / 2, 60, 4210752);
      this.fontRenderer.drawString(I18n.format("container.inventory", new Object[0]), 8, this.ySize - 96 + 2, 4210752);
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawBackground();
      super.drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
   }
}
