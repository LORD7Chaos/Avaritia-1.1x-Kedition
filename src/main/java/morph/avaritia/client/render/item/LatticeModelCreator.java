package morph.avaritia.client.render.item;

import codechicken.lib.colour.Colour;
import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.util.VertexDataUtils;
import codechicken.lib.vec.Vector3;
import codechicken.lib.vec.Vertex5;
import codechicken.lib.vec.uv.UV;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad.Builder;

public class LatticeModelCreator {
   public static List<BakedQuad> generateLatticeModel(Set<TextureAtlasSprite> sprites) {
      List<BakedQuad> quads = new LinkedList<>();
      VertexFormat format = DefaultVertexFormats.ITEM;
      Colour colour = new ColourRGBA(-1);
      double scale = 0.0625;
      int i = 0;

      for (TextureAtlasSprite sprite : sprites) {
         float minU = sprite.getMinU();
         float maxU = sprite.getMaxU();
         float minV = sprite.getMinV();
         float maxV = sprite.getMaxV();
         int iconWidth = sprite.getIconWidth();
         int iconHeight = sprite.getIconHeight();
         Vertex5 v1 = new Vertex5();
         Vertex5 v2 = new Vertex5();
         Vertex5 v3 = new Vertex5();
         Vertex5 v4 = new Vertex5();
         v1.set(0.0, 0.0, 0.0, maxU, maxV);
         v2.set(1.0, 0.0, 0.0, minU, maxV);
         v3.set(1.0, 1.0, 0.0, minU, minV);
         v4.set(0.0, 1.0, 0.0, maxU, minV);
         quads.add(buildQuad(format, sprite, EnumFacing.SOUTH, colour, i, v1, v2, v3, v4));
         v1.set(0.0, 1.0, 0.0 - scale, maxU, minV);
         v2.set(1.0, 1.0, 0.0 - scale, minU, minV);
         v3.set(1.0, 0.0, 0.0 - scale, minU, maxV);
         v4.set(0.0, 0.0, 0.0 - scale, maxU, maxV);
         quads.add(buildQuad(format, sprite, EnumFacing.NORTH, colour, i, v1, v2, v3, v4));
         double sU = 0.5 * (maxU - minU) / iconWidth;
         double sV = 0.5 * (maxV - minV) / iconWidth;

         for (int j = 0; j < iconWidth; j++) {
            double d1 = (double)j / iconWidth;
            double d2 = maxU + (minU - maxU) * d1 - sU;
            v1.set(d1, 0.0, 0.0 - scale, d2, maxV);
            v2.set(d1, 0.0, 0.0, d2, maxV);
            v3.set(d1, 1.0, 0.0, d2, minV);
            v4.set(d1, 1.0, 0.0 - scale, d2, minV);
            quads.add(buildQuad(format, sprite, EnumFacing.WEST, colour, i, v1, v2, v3, v4));
         }

         for (int j = 0; j < iconWidth; j++) {
            double d1 = (double)j / iconWidth;
            double d2 = maxU + (minU - maxU) * d1 - sU;
            double d3 = d1 + 1.0F / iconWidth;
            v1.set(d3, 1.0, 0.0 - scale, d2, minV);
            v2.set(d3, 1.0, 0.0, d2, minV);
            v3.set(d3, 0.0, 0.0, d2, maxV);
            v4.set(d3, 0.0, 0.0 - scale, d2, maxV);
            quads.add(buildQuad(format, sprite, EnumFacing.EAST, colour, i, v1, v2, v3, v4));
         }

         for (int j = 0; j < iconHeight; j++) {
            double d1 = (float)j / iconHeight;
            double d2 = maxV + (minV - maxV) * d1 - sV;
            double d3 = d1 + 1.0F / iconHeight;
            v1.set(0.0, d3, 0.0, maxU, d2);
            v2.set(1.0, d3, 0.0, minU, d2);
            v3.set(1.0, d3, 0.0 - scale, minU, d2);
            v4.set(0.0, d3, 0.0 - scale, maxU, d2);
            quads.add(buildQuad(format, sprite, EnumFacing.UP, colour, i, v1, v2, v3, v4));
         }

         for (int j = 0; j < iconHeight; j++) {
            double d1 = (float)j / iconHeight;
            double d2 = maxV + (minV - maxV) * d1 - sV;
            v1.set(1.0, d1, 0.0, minU, d2);
            v2.set(0.0, d1, 0.0, maxU, d2);
            v3.set(0.0, d1, 0.0 - scale, maxU, d2);
            v4.set(1.0, d1, 0.0 - scale, minU, d2);
            quads.add(buildQuad(format, sprite, EnumFacing.DOWN, colour, i, v1, v2, v3, v4));
         }

         i++;
      }

      return quads;
   }

   private static BakedQuad buildQuad(
      VertexFormat format, TextureAtlasSprite sprite, EnumFacing face, Colour colour, int tint, Vertex5 v1, Vertex5 v2, Vertex5 v3, Vertex5 v4
   ) {
      Builder builder = new Builder(format);
      builder.setQuadTint(tint);
      builder.setQuadOrientation(face);
      builder.setTexture(sprite);
      putVertex(builder, format, face, v1, colour);
      putVertex(builder, format, face, v2, colour);
      putVertex(builder, format, face, v3, colour);
      putVertex(builder, format, face, v4, colour);
      return VertexDataUtils.copyQuad(builder.build());
   }

   private static void putVertex(Builder builder, VertexFormat format, EnumFacing face, Vertex5 vert, Colour colour) {
      for (int e = 0; e < format.getElementCount(); e++) {
         VertexFormatElement element = format.getElement(e);
         switch (element.getUsage()) {
            case POSITION:
               Vector3 vec = vert.vec;
               builder.put(e, new float[]{(float)vec.x, (float)vec.y, (float)vec.z, 1.0F});
               break;
            case NORMAL:
               builder.put(e, new float[]{face.getXOffset(), face.getYOffset(), face.getZOffset(), 0.0F});
               break;
            case COLOR:
               builder.put(e, new float[]{(colour.r & 0xFF) / 255.0F, (colour.g & 0xFF) / 255.0F, (colour.b & 0xFF) / 255.0F, (colour.a & 0xFF) / 255.0F});
               break;
            case UV:
               UV uv = vert.uv;
               builder.put(e, new float[]{(float)uv.u, (float)uv.v, 0.0F, 1.0F});
               break;
            default:
               builder.put(e, new float[0]);
         }
      }
   }
}
