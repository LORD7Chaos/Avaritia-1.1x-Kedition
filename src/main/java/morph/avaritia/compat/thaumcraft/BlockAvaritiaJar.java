package morph.avaritia.compat.thaumcraft;

import morph.avaritia.api.registration.IModelRegister;
import morph.avaritia.compat.CompatTabs;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.World;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.AspectList;
import thaumcraft.api.aspects.IEssentiaContainerItem;
import thaumcraft.api.items.ItemsTC;
import thaumcraft.common.blocks.essentia.BlockJar;

public class BlockAvaritiaJar extends BlockJar implements IModelRegister {
    private static final int PHIAL = 10;

    public final JarTier tier;

    public BlockAvaritiaJar(JarTier tier) {
        super(TileAvaritiaJar.class, tier.material + "_jar");
        this.tier = tier;
        ReflectionHelper.setPrivateValue(IForgeRegistryEntry.Impl.class, this, null, "registryName");
        setRegistryName(new ResourceLocation("avaritia", tier.material + "_jar"));
        setTranslationKey("avaritia." + tier.material + "_jar");
        setCreativeTab(CompatTabs.THAUMCRAFT);
    }

    @Override
    public boolean onBlockActivated(World world, BlockPos pos, IBlockState state, EntityPlayer player, EnumHand hand,
            EnumFacing side, float hitX, float hitY, float hitZ) {
        ItemStack held = player.getHeldItem(hand);
        TileEntity tile = world.getTileEntity(pos);
        if (held.getItem() == ItemsTC.phial && tile instanceof TileAvaritiaJar) {
            if (!world.isRemote) {
                usePhial(world, pos, player, held, (TileAvaritiaJar) tile);
            }
            return true;
        }
        return super.onBlockActivated(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }

    private void usePhial(World world, BlockPos pos, EntityPlayer player, ItemStack held, TileAvaritiaJar jar) {
        IEssentiaContainerItem phial = (IEssentiaContainerItem) ItemsTC.phial;
        ItemStack result;
        if (held.getItemDamage() == 0) {
            Aspect aspect = jar.aspect;
            if (aspect == null || jar.amount < PHIAL || !jar.takeFromContainer(aspect, PHIAL)) {
                return;
            }
            result = new ItemStack(ItemsTC.phial, 1, 1);
            phial.setAspects(result, new AspectList().add(aspect, PHIAL));
        } else {
            AspectList contents = phial.getAspects(held);
            if (contents == null || contents.size() != 1) {
                return;
            }
            Aspect aspect = contents.getAspects()[0];
            if (jar.amount > tier.capacity - PHIAL || !jar.doesContainerAccept(aspect)
                    || jar.amount > 0 && jar.aspect != aspect) {
                return;
            }
            jar.addToContainer(aspect, PHIAL);
            result = new ItemStack(ItemsTC.phial, 1, 0);
        }
        held.shrink(1);
        if (!player.inventory.addItemStackToInventory(result)) {
            player.dropItem(result, false);
        }
        world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 0.25F, 1.0F);
        player.inventoryContainer.detectAndSendChanges();
    }

    @Override
    public int getComparatorInputOverride(IBlockState state, World world, BlockPos pos) {
        TileEntity tile = world.getTileEntity(pos);
        if (!(tile instanceof TileAvaritiaJar)) {
            return 0;
        }
        int amount = ((TileAvaritiaJar) tile).amount;
        return MathHelper.floor(amount * 14.0F / tier.capacity) + (amount > 0 ? 1 : 0);
    }

    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(this), 0,
                new ModelResourceLocation(getRegistryName(), "inventory"));
    }
}
