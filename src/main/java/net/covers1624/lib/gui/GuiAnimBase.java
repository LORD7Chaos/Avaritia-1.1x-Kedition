package net.covers1624.lib.gui;

import codechicken.lib.texture.TextureUtils;
import codechicken.lib.vec.Rectangle4i;
import java.awt.Point;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.tuple.Pair;

public abstract class GuiAnimBase extends GuiContainer {
   private Set<DrawableGuiElement> drawableElements = new HashSet<>();
   private ResourceLocation BACKGROUND_TEX;

   public GuiAnimBase(Container container) {
      super(container);
   }

   protected void setBackgroundTexture(ResourceLocation location) {
      this.BACKGROUND_TEX = location;
   }

   protected void drawGuiContainerForegroundLayer(int mouseX, int mouseY) {
      GlStateManager.pushMatrix();
      GlStateManager.translate(-this.guiLeft, -this.guiTop, 0.0F);

      for (DrawableGuiElement drawableGuiElement : this.drawableElements) {
         Point guiPos = this.getGuiPos();
         Rectangle4i bounds = drawableGuiElement.getBounds().offset(guiPos.x, guiPos.y);
         if (bounds.contains(mouseX, mouseY)) {
            drawableGuiElement.renderTooltip(new Point(mouseX, mouseY));
            break;
         }
      }

      GlStateManager.popMatrix();
   }

   protected void drawGuiContainerBackgroundLayer(float partialTicks, int mouseX, int mouseY) {
      Point guiPos = this.getGuiPos();
      GlStateManager.pushMatrix();
      GlStateManager.translate(guiPos.x, guiPos.y, 0.0F);

      for (DrawableGuiElement drawableElement : this.drawableElements) {
         try {
            drawableElement.draw();
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      GlStateManager.popMatrix();
   }

   protected void addDrawable(DrawableGuiElement element) {
      this.drawableElements.add(element);
   }

   protected GuiAnimBase.DrawableBuilder drawableBuilder() {
      return new GuiAnimBase.DrawableBuilder()
         .setParent(this)
         .setSpriteLocation(this.BACKGROUND_TEX)
         .setAnimationDirection(DrawableGuiElement.AnimationDirection.STATIC);
   }

   protected Point getGuiPos() {
      int x = (this.width - this.xSize) / 2;
      int y = (this.height - this.ySize) / 2;
      return new Point(x, y);
   }

   protected void drawBackground() {
      Point guiPos = this.getGuiPos();
      TextureUtils.changeTexture(this.BACKGROUND_TEX);
      this.drawTexturedModalRect(guiPos.x, guiPos.y, 0, 0, this.xSize, this.ySize);
   }

   protected static class DrawableBuilder {
      private Gui parent;
      private ResourceLocation spriteLocation;
      private Rectangle4i sprite;
      private Point location;
      private BooleanSupplier renderPredicate;
      private Supplier<Pair<Integer, Integer>> animationSupplier;
      private DrawableGuiElement.AnimationDirection animationDirection;
      private Supplier<String> tooltipSupplier;

      public DrawableBuilder() {
      }

      public GuiAnimBase.DrawableBuilder setParent(Gui parent) {
         this.parent = parent;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setSpriteLocation(ResourceLocation spriteLocation) {
         this.spriteLocation = spriteLocation;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setSpriteSize(Rectangle4i sprite) {
         this.sprite = sprite;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setGuiLocation(Point location) {
         this.location = location;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setSpriteSize(int x, int y, int w, int h) {
         return this.setSpriteSize(new Rectangle4i(x, y, w, h));
      }

      public GuiAnimBase.DrawableBuilder setGuiLocation(int x, int y) {
         return this.setGuiLocation(new Point(x, y));
      }

      public GuiAnimBase.DrawableBuilder setAnimationSupplier(Supplier<Pair<Integer, Integer>> animationSupplier) {
         this.animationSupplier = animationSupplier;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setAnimationDirection(DrawableGuiElement.AnimationDirection animationDirection) {
         this.animationDirection = animationDirection;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setRenderPredicate(BooleanSupplier renderPredicate) {
         this.renderPredicate = renderPredicate;
         return this;
      }

      public GuiAnimBase.DrawableBuilder setTooltipSupplier(Supplier<String> tooltipSupplier) {
         this.tooltipSupplier = tooltipSupplier;
         return this;
      }

      public DrawableGuiElement build() {
         return new DrawableGuiElement(
            this.parent,
            this.spriteLocation,
            this.sprite,
            this.location,
            this.animationDirection,
            this.animationSupplier,
            this.renderPredicate,
            this.tooltipSupplier
         );
      }
   }
}
