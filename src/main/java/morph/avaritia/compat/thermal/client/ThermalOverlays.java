package morph.avaritia.compat.thermal.client;

import codechicken.lib.model.bakery.ModelBakery;
import codechicken.lib.model.bakery.key.IBlockStateKeyGenerator;
import codechicken.lib.model.bakery.key.IItemStackKeyGenerator;
import cofh.thermalexpansion.init.TEProps;
import java.util.Map;
import morph.avaritia.compat.thermal.IAvaritiaTiered;
import morph.avaritia.compat.thermal.ThermalTier;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.ReflectionHelper;

public final class ThermalOverlays {
    private static final TextureAtlasSprite[] MACHINE = new TextureAtlasSprite[ThermalTier.MAX + 1];
    private static final TextureAtlasSprite[] DYNAMO = new TextureAtlasSprite[ThermalTier.MAX + 1];

    @SubscribeEvent
    public void stitch(TextureStitchEvent.Pre event) {
        for (int tier = 1; tier <= ThermalTier.MAX; tier++) {
            MACHINE[tier] = event.getMap().registerSprite(new ResourceLocation("avaritia",
                    "blocks/thermal/machine_overlay_" + ThermalTier.name(tier)));
            DYNAMO[tier] = event.getMap().registerSprite(new ResourceLocation("avaritia",
                    "blocks/thermal/dynamo_overlay_" + ThermalTier.name(tier)));
        }
    }

    public static TextureAtlasSprite machine(int tier) {
        return MACHINE[ThermalTier.clamp(tier)];
    }

    public static TextureAtlasSprite dynamo(int tier) {
        return DYNAMO[ThermalTier.clamp(tier)];
    }

    public static int tier(Object tile) {
        return tile instanceof IAvaritiaTiered ? ((IAvaritiaTiered) tile).avaritia$getTier() : 0;
    }

    public static int tier(ItemStack stack) {
        NBTTagCompound tag = stack.getTagCompound();
        return tag == null ? 0 : ThermalTier.clamp(tag.getByte(ThermalTier.TAG));
    }

    public static void extendModelKeys() {
        extend("machine", TEProps.TILE_MACHINE);
        extend("dynamo", TEProps.TILE_DYNAMO);
    }

    private static void extend(String name, IUnlistedProperty<?> property) {
        ResourceLocation id = new ResourceLocation("thermalexpansion", name);
        Block block = ForgeRegistries.BLOCKS.getValue(id);
        Item item = ForgeRegistries.ITEMS.getValue(id);
        IBlockStateKeyGenerator blockKey = ModelBakery.getKeyGenerator(block);
        IBlockStateKeyGenerator tieredBlockKey =
                state -> blockKey.generateKey(state) + ",tier=" + tier(state.getValue(property));
        generators("blockKeyGeneratorMap").put(block, tieredBlockKey);
        IItemStackKeyGenerator itemKey = ModelBakery.getKeyGenerator(item);
        IItemStackKeyGenerator tieredItemKey = stack -> itemKey.generateKey(stack) + ",tier=" + tier(stack);
        generators("itemKeyGeneratorMap").put(item, tieredItemKey);
    }

    private static Map<Object, Object> generators(String field) {
        return ReflectionHelper.getPrivateValue(ModelBakery.class, null, field);
    }
}
