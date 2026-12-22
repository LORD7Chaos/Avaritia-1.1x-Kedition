package morph.avaritia.compat.thaumcraft;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.blocks.BlocksTC;
import thaumcraft.common.blocks.essentia.BlockJarItem;
import thaumcraft.common.tiles.essentia.TileAlembic;

public class ItemAvaritiaJar extends BlockJarItem {
    private final int capacity;

    public ItemAvaritiaJar(BlockAvaritiaJar block) {
        super(block);
        this.capacity = block.tier.capacity;
    }

    @Override
    public double getDurabilityForDisplay(ItemStack stack) {
        AspectList aspects = getAspects(stack);
        return aspects == null ? 1.0 : 1.0 - (double) aspects.visSize() / capacity;
    }

    @Override
    public EnumActionResult onItemUseFirst(EntityPlayer player, World world, BlockPos pos, EnumFacing side, float hitX,
            float hitY, float hitZ, EnumHand hand) {
        if (world.isRemote || world.getBlockState(pos).getBlock() != BlocksTC.alembic) {
            return EnumActionResult.PASS;
        }
        TileEntity entity = world.getTileEntity(pos);
        if (!(entity instanceof TileAlembic) || ((TileAlembic) entity).amount <= 0) {
            return EnumActionResult.PASS;
        }
        TileAlembic alembic = (TileAlembic) entity;
        ItemStack held = player.getHeldItem(hand);
        AspectList contents = getAspects(held);
        Aspect aspect = alembic.aspect;
        boolean filtered = held.hasTagCompound() && held.getTagCompound().hasKey("AspectFilter");
        if (filtered && getFilter(held) != aspect || contents != null && contents.getAspects()[0] != aspect) {
            return EnumActionResult.FAIL;
        }
        int stored = contents == null ? 0 : contents.visSize();
        int moved = Math.min(alembic.amount, capacity - stored);
        if (moved <= 0 || !alembic.takeFromContainer(aspect, moved)) {
            return EnumActionResult.FAIL;
        }
        ItemStack filled = held.copy();
        filled.setCount(1);
        setAspects(filled, new AspectList().add(aspect, stored + moved));
        held.shrink(1);
        if (held.isEmpty()) {
            player.setHeldItem(hand, filled);
        } else if (!player.inventory.addItemStackToInventory(filled)) {
            player.dropItem(filled, false);
        }
        player.playSound(SoundEvents.ITEM_BOTTLE_FILL, 0.25F, 1.0F);
        player.inventoryContainer.detectAndSendChanges();
        return EnumActionResult.SUCCESS;
    }
}
