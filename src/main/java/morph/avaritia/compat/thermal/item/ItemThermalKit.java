package morph.avaritia.compat.thermal.item;

import cofh.api.core.ISecurable;
import cofh.core.util.helpers.ChatHelper;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.StringHelper;
import cofh.thermalexpansion.block.dynamo.TileDynamoBase;
import cofh.thermalexpansion.block.machine.TileMachineBase;
import java.util.List;
import javax.annotation.Nullable;
import morph.avaritia.api.IHaloRenderItem;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import morph.avaritia.init.AvaritiaTextures;
import morph.avaritia.init.ModItems;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemThermalKit extends Item implements IHaloRenderItem {
    private final int tier;
    private final boolean conversion;
    public ItemThermalKit(int tier, boolean conversion) {
        this.tier = tier;
        this.conversion = conversion;
    }
    @Override
    public EnumActionResult onItemUseFirst(EntityPlayer player, World world, BlockPos pos, EnumFacing side,
            float hitX, float hitY, float hitZ, EnumHand hand) {
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileMachineBase || tile instanceof TileDynamoBase) || !(tile instanceof IAvaritiaTiered)) {
            return EnumActionResult.PASS;
        }
        if (tile instanceof ISecurable && !((ISecurable) tile).canPlayerAccess(player)) {
            return EnumActionResult.PASS;
        }
        IAvaritiaTiered tiered = (IAvaritiaTiered) tile;
        int level = tile instanceof TileMachineBase ? ((TileMachineBase) tile).getLevel()
                : ((TileDynamoBase) tile).getLevel();
        if (conversion ? tiered.avaritia$getTier() >= tier
                : level != ThermalTier.RESONANT || tiered.avaritia$getTier() != tier - 1) {
            return EnumActionResult.PASS;
        }
        if (ServerHelper.isServerWorld(world)) {
            if (conversion) {
                tiered.avaritia$convert(tier);
            } else {
                tiered.avaritia$upgrade(tier);
            }
            if (!player.capabilities.isCreativeMode) {
                player.getHeldItem(hand).shrink(1);
            }
            world.playSound(null, player.getPosition(), SoundEvents.BLOCK_ANVIL_USE, SoundCategory.PLAYERS, 0.6F, 1.0F);
            ChatHelper.sendIndexedChatMessageToPlayer(player,
                    new TextComponentTranslation("chat.thermalfoundation.upgrade.install.success"));
        }
        return EnumActionResult.SUCCESS;
    }
    @Override
    public boolean isFull3D() {
        return true;
    }
    @Override
    public boolean doesSneakBypassUse(ItemStack stack, IBlockAccess world, BlockPos pos, EntityPlayer player) {
        return true;
    }
    @Override
    public EnumRarity getRarity(ItemStack stack) {
        return tier == 3 ? ModItems.COSMIC_RARITY : tier == 2 ? EnumRarity.EPIC : EnumRarity.RARE;
    }
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(ItemStack stack, @Nullable World world, List<String> tooltip, ITooltipFlag flag) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        String kind = conversion ? "full" : "incremental";
        tooltip.add(StringHelper.getInfoText("info.thermalfoundation.upgrade." + kind + ".0"));
        tooltip.add(StringHelper.getNoticeText(conversion ? "info.avaritia.thermal_conversion"
                : "info.avaritia.thermal_upgrade.requires." + tier));
    }

    public boolean hasHalo() {
        return tier >= 2;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawHalo(ItemStack stack) {
        return hasHalo();
    }

    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getHaloTexture(ItemStack stack) {
        return tier == 2 ? AvaritiaTextures.HALO_NOISE : AvaritiaTextures.HALO;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloColour(ItemStack stack) {
        return tier == 2 ? 0x99FFFFFF : 0xFF000000;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public int getHaloSize(ItemStack stack) {
        return tier == 2 ? 8 : 10;
    }

    @SideOnly(Side.CLIENT)
    @Override
    public boolean shouldDrawPulse(ItemStack stack) {
        return tier == 3;
    }
}
