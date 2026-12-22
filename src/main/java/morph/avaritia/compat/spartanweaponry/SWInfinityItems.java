package morph.avaritia.compat.spartanweaponry;

import com.oblivioussp.spartanweaponry.api.ToolMaterialEx;
import com.oblivioussp.spartanweaponry.item.ItemDagger;
import com.oblivioussp.spartanweaponry.item.ItemLongsword;
import com.oblivioussp.spartanweaponry.item.ItemKatana;
import com.oblivioussp.spartanweaponry.item.ItemScythe;
import com.oblivioussp.spartanweaponry.item.ItemSaber;
import com.oblivioussp.spartanweaponry.item.ItemRapier;
import com.oblivioussp.spartanweaponry.item.ItemGreatsword;
import com.oblivioussp.spartanweaponry.item.ItemHammer;
import com.oblivioussp.spartanweaponry.item.ItemWarhammer;
import com.oblivioussp.spartanweaponry.item.ItemSpear;
import com.oblivioussp.spartanweaponry.item.ItemHalberd;
import com.oblivioussp.spartanweaponry.item.ItemPike;
import com.oblivioussp.spartanweaponry.item.ItemLance;
import com.oblivioussp.spartanweaponry.item.ItemLongbow;
import com.oblivioussp.spartanweaponry.item.ItemCrossbow;
import com.oblivioussp.spartanweaponry.item.ItemThrowingKnife;
import com.oblivioussp.spartanweaponry.item.ItemThrowingAxe;
import com.oblivioussp.spartanweaponry.item.ItemJavelin;
import com.oblivioussp.spartanweaponry.item.ItemBoomerang;
import com.oblivioussp.spartanweaponry.item.ItemBattleaxe;
import com.oblivioussp.spartanweaponry.item.ItemMace;
import com.oblivioussp.spartanweaponry.item.ItemGlaive;
import com.oblivioussp.spartanweaponry.item.ItemQuarterstaff;
import com.oblivioussp.spartanweaponry.item.ItemParryingDagger;
import com.oblivioussp.spartanweaponry.item.ItemCaestus;
import com.oblivioussp.spartanweaponry.item.ItemClub;
import morph.avaritia.api.ICosmicRenderItem;
import morph.avaritia.api.IInfiniteDamage;
import morph.avaritia.compat.spartanweaponry.client.SWMasks;
import morph.avaritia.entity.EntityImmortalItem;
import morph.avaritia.init.ModItems;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

final class SWInfinityItems {
    private SWInfinityItems() {
    }
    static final class Dagger extends ItemDagger implements ICosmicRenderItem, IInfiniteDamage {
        Dagger(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Longsword extends ItemLongsword implements ICosmicRenderItem, IInfiniteDamage {
        Longsword(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Katana extends ItemKatana implements ICosmicRenderItem, IInfiniteDamage {
        Katana(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Scythe extends ItemScythe implements ICosmicRenderItem, IInfiniteDamage {
        Scythe(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Saber extends ItemSaber implements ICosmicRenderItem, IInfiniteDamage {
        Saber(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Rapier extends ItemRapier implements ICosmicRenderItem, IInfiniteDamage {
        Rapier(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Greatsword extends ItemGreatsword implements ICosmicRenderItem, IInfiniteDamage {
        Greatsword(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Hammer extends ItemHammer implements ICosmicRenderItem, IInfiniteDamage {
        Hammer(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Warhammer extends ItemWarhammer implements ICosmicRenderItem, IInfiniteDamage {
        Warhammer(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Spear extends ItemSpear implements ICosmicRenderItem, IInfiniteDamage {
        Spear(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Halberd extends ItemHalberd implements ICosmicRenderItem, IInfiniteDamage {
        Halberd(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Pike extends ItemPike implements ICosmicRenderItem, IInfiniteDamage {
        Pike(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Lance extends ItemLance implements ICosmicRenderItem, IInfiniteDamage {
        Lance(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Longbow extends ItemLongbow implements ICosmicRenderItem, IInfiniteDamage {
        Longbow(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Crossbow extends ItemCrossbow implements ICosmicRenderItem, IInfiniteDamage {
        Crossbow(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class ThrowingKnife extends ItemThrowingKnife implements ICosmicRenderItem, IInfiniteDamage {
        ThrowingKnife(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class ThrowingAxe extends ItemThrowingAxe implements ICosmicRenderItem, IInfiniteDamage {
        ThrowingAxe(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Javelin extends ItemJavelin implements ICosmicRenderItem, IInfiniteDamage {
        Javelin(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Boomerang extends ItemBoomerang implements ICosmicRenderItem, IInfiniteDamage {
        Boomerang(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Battleaxe extends ItemBattleaxe implements ICosmicRenderItem, IInfiniteDamage {
        Battleaxe(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Mace extends ItemMace implements ICosmicRenderItem, IInfiniteDamage {
        Mace(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Glaive extends ItemGlaive implements ICosmicRenderItem, IInfiniteDamage {
        Glaive(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Quarterstaff extends ItemQuarterstaff implements ICosmicRenderItem, IInfiniteDamage {
        Quarterstaff(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class ParryingDagger extends ItemParryingDagger implements ICosmicRenderItem, IInfiniteDamage {
        ParryingDagger(String name, ToolMaterialEx material) {
            super(name, "avaritia", material);
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
    static final class Caestus extends ItemCaestus implements ICosmicRenderItem, IInfiniteDamage {
        Caestus(String name, ToolMaterialEx material) {
            super(name, material);
            modId = "avaritia";
        }
        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }
        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }

        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }

        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }

        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }

        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }

    static final class Club extends ItemClub implements ICosmicRenderItem, IInfiniteDamage {
        Club(String name, ToolMaterialEx material) {
            super(name, material, material.getMaxUses());
            modId = "avaritia";
        }

        @Override
        public EnumRarity getRarity(ItemStack stack) {
            return ModItems.COSMIC_RARITY;
        }

        @Override
        public void setDamage(ItemStack stack, int damage) {
            super.setDamage(stack, 0);
        }
        @Override
        public boolean hasCustomEntity(ItemStack stack) {
            return true;
        }
        @Override
        public Entity createEntity(World world, Entity location, ItemStack stack) {
            return new EntityImmortalItem(world, location, stack);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public boolean hasEffect(ItemStack stack) {
            return false;
        }
        @SideOnly(Side.CLIENT)
        @Override
        public TextureAtlasSprite getMaskTexture(ItemStack stack, EntityLivingBase entity) {
            return SWMasks.get(stack, entity);
        }
        @SideOnly(Side.CLIENT)
        @Override
        public float getMaskOpacity(ItemStack stack, EntityLivingBase entity) {
            return 1.0F;
        }
    }
}
