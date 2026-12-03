package morph.avaritia.client.gui;

import morph.avaritia.container.ContainerNeutroniumCompressor;
import morph.avaritia.tile.TileNeutroniumCompressor;
import net.covers1624.lib.gui.DrawableGuiElement;
import net.covers1624.lib.gui.GuiAnimBase;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.tuple.Pair;

public class GUINeutroniumCompressor extends GuiMachineBase<TileNeutroniumCompressor, ContainerNeutroniumCompressor> {
   private static final ResourceLocation GUI_TEX = new ResourceLocation("avaritia", "textures/gui/compressor.png");

   public GUINeutroniumCompressor(InventoryPlayer player, TileNeutroniumCompressor machine) {
      super(new ContainerNeutroniumCompressor(player, machine));
      this.setBackgroundTexture(GUI_TEX);
      GuiAnimBase.DrawableBuilder builder = this.drawableBuilder();
      builder.setGuiLocation(62, 35).setSpriteSize(176, 0, 22, 16);
      builder.setAnimationDirection(DrawableGuiElement.AnimationDirection.LEFT_RIGHT);
      builder.setRenderPredicate(() -> this.machineTile.getConsumptionProgress() > 0);
      builder.setAnimationSupplier(() -> Pair.of(this.kick(this.machineTile.getConsumptionProgress()), this.machineTile.getConsumptionTarget()));
      this.addDrawable(builder.build());
      builder = this.drawableBuilder();
      builder.setGuiLocation(90, 35).setSpriteSize(176, 16, 16, 16);
      builder.setAnimationDirection(DrawableGuiElement.AnimationDirection.BOTTOM_UP);
      builder.setRenderPredicate(() -> this.machineTile.getCompressionProgress() > 0);
      builder.setAnimationSupplier(() -> Pair.of(this.kick(this.machineTile.getCompressionProgress()), this.machineTile.getCompressionTarget()));
      builder.setTooltipSupplier(() -> String.format("%.2f%%", scaleF(this.machineTile.getCompressionProgress(), machine.getCompressionTarget(), 100.0F)));
      this.addDrawable(builder.build());
   }

   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      this.drawDefaultBackground();
      super.drawScreen(mouseX, mouseY, partialTicks);
      this.renderHoveredToolTip(mouseX, mouseY);
   }

   @Override
   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      String s = I18n.format("container.neutronium_compressor", new Object[0]);
      this.fontRenderer.drawString(s, this.xSize / 2 - this.fontRenderer.getStringWidth(s) / 2, 6, 4210752);
      this.fontRenderer.drawString(I18n.format("container.inventory", new Object[0]), 8, this.ySize - 96 + 2, 4210752);
      if (this.machineTile.getCompressionProgress() > 0) {
         s = this.machineTile.getCompressionProgress() + " / " + this.machineTile.getCompressionTarget();
         int x = this.xSize / 2 - this.fontRenderer.getStringWidth(s) / 2;
         this.fontRenderer.drawString(s, x, 60, 4210752);
      }

      if (!this.machineTile.getTargetStack().isEmpty()) {
         s = "Output";
         int x = (this.xSize + 147 - 8) / 2 - this.fontRenderer.getStringWidth(s) / 2;
         this.fontRenderer.drawString(s, x, 25, 4210752);
      }

      if (!this.machineTile.getTargetStack().isEmpty()) {
         s = "Input";
         if (this.machineTile.getInputItems() != null && this.machineTile.getInputItems().size() > 1) {
            s = s + "s";
         }

         int x = 20 - this.fontRenderer.getStringWidth(s) / 2;
         this.fontRenderer.drawString(s, x, 25, 4210752);
      }

      super.drawGuiContainerForegroundLayer(mouseX, mouseY);
   }

   private int kick(int num) {
      return num > 0 ? num + 1 : num;
   }

   @Override
   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      this.drawBackground();
      super.drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
   }
}
