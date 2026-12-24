package morph.avaritia.compat.enderio.item;

import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.compat.enderio.EnderIOTier;
import morph.avaritia.handler.ConfigHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemEnderIOCapacitor extends ItemEnderIOTiered {
    private static final String DATA = "eiocap";
    private static final String LEVEL = "level";

    public ItemEnderIOCapacitor(EnderIOTier tier) {
        super(tier);
    }

    public float level() {
        return ConfigHandler.enderIOCapacitorLevel[tier.ordinal()];
    }

    public ItemStack charged() {
        ItemStack stack = new ItemStack(this);
        writeLevel(stack);
        return stack;
    }

    private void writeLevel(ItemStack stack) {
        NBTTagCompound data = stack.getOrCreateSubCompound(DATA);
        if (!data.hasKey(LEVEL) || data.getFloat(LEVEL) != level()) {
            data.setFloat(LEVEL, level());
        }
    }

    @Override
    public void getSubItems(CreativeTabs tab, NonNullList<ItemStack> items) {
        if (isInCreativeTab(tab)) {
            items.add(charged());
        }
    }

    @Override
    public void onUpdate(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!world.isRemote) {
            writeLevel(stack);
        }
    }

    @Override
    public void onCreated(ItemStack stack, World world, net.minecraft.entity.player.EntityPlayer player) {
        writeLevel(stack);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        NBTTagCompound data = stack.getSubCompound(DATA);
        float shown = data != null && data.hasKey(LEVEL) ? data.getFloat(LEVEL) : level();
        tooltip.add(I18n.format("info.avaritia.enderio_capacitor.level", shown));
    }
}
