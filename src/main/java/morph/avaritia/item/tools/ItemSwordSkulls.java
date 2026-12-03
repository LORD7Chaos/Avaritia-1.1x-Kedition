package morph.avaritia.item.tools;

import java.util.List;
import morph.avaritia.Avaritia;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.Item.ToolMaterial;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.world.World;

public class ItemSwordSkulls extends ItemSword {
   public ItemSwordSkulls() {
      super(ToolMaterial.DIAMOND);
      this.setTranslationKey("avaritia:skullfire_sword");
      this.setRegistryName("skullfire_sword");
      this.setCreativeTab(Avaritia.tab);
   }

   public EnumRarity getRarity(ItemStack stack) {
      return EnumRarity.EPIC;
   }

   public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
      tooltip.add(TextFormatting.DARK_GRAY + "" + TextFormatting.ITALIC + I18n.translateToLocal("tooltip.skullfire_sword.desc"));
   }
}
