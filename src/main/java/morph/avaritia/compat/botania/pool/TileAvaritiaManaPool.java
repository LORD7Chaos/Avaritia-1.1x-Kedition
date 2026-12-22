package morph.avaritia.compat.botania.pool;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.helper.RenderHelper;
import vazkii.botania.common.item.ItemManaTablet;
import vazkii.botania.common.item.ModItems;
import org.lwjgl.opengl.GL11;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.HUDHandler;
import vazkii.botania.common.block.tile.mana.TilePool;

public abstract class TileAvaritiaManaPool extends TilePool {
    private int capacity;
    private final String displayNameKey;
    private final net.minecraft.block.Block displayBlock;

    protected TileAvaritiaManaPool(int capacity, String displayNameKey, net.minecraft.block.Block displayBlock) {
        this.capacity = capacity;
        this.displayNameKey = displayNameKey;
        this.displayBlock = displayBlock;
        this.manaCap = capacity;
    }

    @Override
    public void update() {
        if (manaCap != capacity) {
            manaCap = capacity;
        }
        super.update();
        if (getCurrentMana() > capacity) {
            recieveMana(capacity - getCurrentMana());
        }
    }

    @Override
    public void readPacketNBT(NBTTagCompound tag) {
        if (world != null && world.isRemote && tag.getInteger("manaCap") > 0) {
            capacity = tag.getInteger("manaCap");
        }
        NBTTagCompound copy = tag.copy();
        copy.setInteger("mana", Math.max(0, Math.min(capacity, tag.getInteger("mana"))));
        copy.setInteger("manaCap", capacity);
        super.readPacketNBT(copy);
    }

    @Override
    public void recieveMana(int amount) {
        if (world == null) return;
        int before = getCurrentMana();
        int after = (int) Math.max(0L, Math.min((long) capacity, (long) before + amount));
        manaCap = capacity;
        if (before != after) {
            super.recieveMana(after - before);
            if (!world.isRemote) world.markChunkDirty(pos, this);
        }
    }

    @Override
    public void onChunkUnload() {
        manaCap = capacity;
        super.onChunkUnload();
    }

    @Override
    public boolean shouldRefresh(net.minecraft.world.World world, net.minecraft.util.math.BlockPos pos, net.minecraft.block.state.IBlockState oldState, net.minecraft.block.state.IBlockState newState) {
        return oldState.getBlock() != newState.getBlock();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void renderHUD(Minecraft mc, ScaledResolution res) {
        ItemStack stack = new ItemStack(displayBlock);
        HUDHandler.drawSimpleManaHUD(0x00C6FF, getCurrentMana(), manaCap, net.minecraft.client.resources.I18n.format(displayNameKey), res);
        int x = res.getScaledWidth() / 2 - 11;
        int y = res.getScaledHeight() / 2 + 30;
        GlStateManager.enableBlend();
        GlStateManager.blendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
        mc.renderEngine.bindTexture(HUDHandler.manaBar);
        RenderHelper.drawTexturedModalRect(x, y, 0, isOutputtingPower() ? 22 : 0, 38, 22, 15);
        GlStateManager.color(1F, 1F, 1F, 1F);
        ItemStack tablet = new ItemStack(ModItems.manaTablet);
        ItemManaTablet.setStackCreative(tablet);
        net.minecraft.client.renderer.RenderHelper.enableGUIStandardItemLighting();
        mc.getRenderItem().renderItemAndEffectIntoGUI(tablet, x - 20, y);
        if (!stack.isEmpty()) mc.getRenderItem().renderItemAndEffectIntoGUI(stack, x + 26, y);
        net.minecraft.client.renderer.RenderHelper.disableStandardItemLighting();
        GlStateManager.disableLighting();
        GlStateManager.disableBlend();
    }
}
