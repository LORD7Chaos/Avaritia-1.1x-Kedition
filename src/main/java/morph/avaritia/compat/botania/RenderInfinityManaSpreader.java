/**
 * This class was created by <Vazkii>. It's distributed as
 * part of the Botania Mod. Get the Source Code in github:
 * https://github.com/Vazkii/Botania
 *
 * Botania is Open Source and distributed under the
 * Botania License: http://botaniamod.net/license.php
 *
 * File Created @ [Jan 25, 2014, 9:42:31 PM (GMT)]
 */
package morph.avaritia.compat.botania;


import javax.annotation.Nonnull;

import net.minecraft.block.BlockCarpet;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.client.core.handler.ClientTickHandler;
import vazkii.botania.client.model.ModelSpreader;

public class RenderInfinityManaSpreader extends TileEntitySpecialRenderer<TileInfinityManaSpreader> {

    private static final int[] FRAMES = {0,0,0,1,1,1,2,2,2,3,3,4,4,5,6,7,8,7,6,5,4,4,3,3,2,2,2,1,1,1};
    private static final ResourceLocation[] TEXTURES = new ResourceLocation[9];
    static {
        for (int i = 0; i < TEXTURES.length; i++) TEXTURES[i] = new ResourceLocation("avaritia", "textures/model/infinity_mana_spreader/frame_" + i + ".png");
    }
	private static final ModelSpreader model = new ModelSpreader();

	@Override
	public void render(@Nonnull TileInfinityManaSpreader spreader, double d0, double d1, double d2, float ticks, int digProgress, float unused) {
		if(!spreader.getWorld().isBlockLoaded(spreader.getPos(), false)
				|| spreader.getWorld().getBlockState(spreader.getPos()).getBlock() != InfinityManaSpreaderIntegration.block)
			return;
		
		GlStateManager.pushMatrix();
		GlStateManager.enableRescaleNormal();
		GlStateManager.color(1F, 1F, 1F, 1F);
		GlStateManager.translate(d0, d1, d2);

		GlStateManager.translate(0.5F, 1.5F, 0.5F);
		GlStateManager.rotate(spreader.rotationX + 90F, 0F, 1F, 0F);
		GlStateManager.translate(0F, -1F, 0F);
		GlStateManager.rotate(spreader.rotationY, 1F, 0F, 0F);
		GlStateManager.translate(0F, 1F, 0F);

        int frame = FRAMES[(int) (spreader.getWorld().getTotalWorldTime() % FRAMES.length)];
        Minecraft.getMinecraft().renderEngine.bindTexture(TEXTURES[frame]);
		GlStateManager.scale(1F, -1F, -1F);

		double time = ClientTickHandler.ticksInGame + ticks;

		model.render();
		GlStateManager.color(1F, 1F, 1F);

		GlStateManager.pushMatrix();
		double worldTicks = spreader.getWorld() == null ? 0 : time;
		GlStateManager.rotate((float) worldTicks % 360, 0F, 1F, 0F);
		GlStateManager.translate(0F, (float) Math.sin(worldTicks / 20.0) * 0.05F, 0F);
		model.renderCube();
		GlStateManager.popMatrix();
		GlStateManager.scale(1F, -1F, -1F);
		ItemStack stack = spreader.getItemHandler().getStackInSlot(0);

		if(!stack.isEmpty()) {
			Minecraft.getMinecraft().renderEngine.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
			stack.getItem();
			GlStateManager.pushMatrix();
			GlStateManager.translate(0.0F, -1F, -0.4675F);
			GlStateManager.rotate(180, 0, 0, 1);
			GlStateManager.rotate(180, 1, 0, 0);
			GlStateManager.scale(1.0F, 1.0F, 1.0F);
			Minecraft.getMinecraft().getRenderItem().renderItem(stack, ItemCameraTransforms.TransformType.NONE);
			GlStateManager.popMatrix();
		}

		if(spreader.paddingColor != -1) {
			Minecraft.getMinecraft().renderEngine.bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);

			IBlockState carpet = Blocks.CARPET.getDefaultState().withProperty(BlockCarpet.COLOR, EnumDyeColor.byMetadata(spreader.paddingColor));

			GlStateManager.translate(-0.5F, -0.5F, 0.5F);
			float f = 1 / 16F;

			GlStateManager.translate(0, -f - 0.001, 0);
			Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(carpet, 1.0F);
			GlStateManager.translate(0, f + 0.001, 0);
			GlStateManager.rotate(-90, 0, 1, 0);

			GlStateManager.translate(-0.001, 0, 0);
			GlStateManager.rotate(270, 0, 0, 1);
			Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(carpet, 1.0F);
			GlStateManager.translate(0, 0.001, 0);
			GlStateManager.rotate(-90, 0, 1, 0);

			GlStateManager.translate(0, 15 * f + 0.001, -0.001);
			Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(carpet, 1.0F);
			GlStateManager.translate(0, -0.001, 0.001);
			GlStateManager.rotate(-90, 0, 1, 0);

			GlStateManager.translate(15 * f + 0.001, f, 0.001);
			GlStateManager.rotate(270, 0, 0, 1);
			Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(carpet, 1.0F);
			GlStateManager.translate(-0.001, 0, -0.001);
			GlStateManager.rotate(-90, 0, 1, 0);

			GlStateManager.translate(-0.001, -1 + f + 0.001, -f + 0.001);
			GlStateManager.rotate(90, 1, 0, 0);
			Minecraft.getMinecraft().getBlockRendererDispatcher().renderBlockBrightness(carpet, 1.0F);
		}

		GlStateManager.disableRescaleNormal();
		GlStateManager.popMatrix();
	}

}
