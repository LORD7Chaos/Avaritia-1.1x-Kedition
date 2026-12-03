package morph.avaritia.compat.botania;

import java.lang.reflect.Method;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.world.WorldEvent.Unload;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import uk.kihira.tails.client.PartRegistry;
import uk.kihira.tails.client.render.RenderPart;
import uk.kihira.tails.common.PartInfo;
import uk.kihira.tails.common.PartsData.PartType;

public class InfiniteFoxes {
   @SideOnly(Side.CLIENT)
   private static InfiniteFoxes.FakeTailEntity fakeEntity;
   @SideOnly(Side.CLIENT)
   private static Object tailPartInfo;
   @SideOnly(Side.CLIENT)
   private static Object earPartInfo;
   @SideOnly(Side.CLIENT)
   private static Object foxTailRender;
   @SideOnly(Side.CLIENT)
   private static Object foxEarsRender;
   @SideOnly(Side.CLIENT)
   private static Method m_RenderPart_render;

   public static void floof() {
      if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
         grabReflections();
         MinecraftForge.EVENT_BUS.register(new InfiniteFoxes());
      }
   }

   @SideOnly(Side.CLIENT)
   public static void grabReflections() {
      try {
         Class c_PartType = PartType.class;
         Class c_PartInfo = PartInfo.class;
         tailPartInfo = new PartInfo(true, 0, 2, 0, new int[]{-5480951, -6594259, -5197647}, PartType.TAIL, 1.0F, null);
         earPartInfo = new PartInfo(true, 0, 0, 0, new int[]{-5480951, -16777216, -5197647}, PartType.EARS, 1.0F, null);
         Class c_RenderPart = RenderPart.class;
         foxTailRender = PartRegistry.getRenderPart(PartType.TAIL, 0);
         foxEarsRender = PartRegistry.getRenderPart(PartType.EARS, 0);
         m_RenderPart_render = c_RenderPart.getMethod("render", EntityLivingBase.class, c_PartInfo, double.class, double.class, double.class, float.class);
      } catch (Exception e) {
         e.printStackTrace();
         System.out.print("lolsb");
      }
   }

   @SideOnly(Side.CLIENT)
   public static void renderInfinitatoFluff(float partialTicks) {
      if (fakeEntity == null) {
         fakeEntity = new InfiniteFoxes.FakeTailEntity(Minecraft.getMinecraft().world);
      }

      if (m_RenderPart_render != null) {
         try {
            GlStateManager.scale(2.0F, 2.0F, 2.0F);
            GlStateManager.translate(0.0F, 0.25F, 0.5F);
            m_RenderPart_render.invoke(foxTailRender, fakeEntity, tailPartInfo, 0, 0, 0, partialTicks);
            GlStateManager.translate(0.0F, 0.25F, -0.75F);
            GlStateManager.scale(2.0F, 2.0F, 2.0F);
            m_RenderPart_render.invoke(foxEarsRender, fakeEntity, earPartInfo, 0, 0, 0, partialTicks);
         } catch (Exception var2) {
         }
      }
   }

   @SubscribeEvent
   @SideOnly(Side.CLIENT)
   public void onWorldUnload(Unload e) {
      if (fakeEntity != null) {
         fakeEntity.setDead();
         fakeEntity = null;
      }
   }

   @SideOnly(Side.CLIENT)
   public static class FakeTailEntity extends EntityLiving {
      public FakeTailEntity(World world) {
         super(world);
      }

      public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
         return nbt;
      }

      public void readEntityFromNBT(NBTTagCompound nbt) {
      }
   }
}
